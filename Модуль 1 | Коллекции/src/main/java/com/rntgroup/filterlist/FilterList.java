package com.rntgroup.filterlist;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/** Список с фильтрацией при обходе. */
public class FilterList<E> extends AbstractList<E> {
  private final List<E> elements;
  private final Set<E> blocked;

  public FilterList(Collection<E> objects, Collection<E> predicate) {
    elements = new ArrayList<>(objects);
    blocked = new HashSet<>(predicate);
  }

  public int size() {
    return elements.size();
  }

  public E get(int index) {
    return elements.get(index);
  }

  public Object[] toArray() {
    return elements.toArray();
  }

  public <T> T[] toArray(T[] array) {
    return elements.toArray(array);
  }

  public boolean contains(Object value) {
    return elements.contains(value);
  }

  public int indexOf(Object value) {
    return elements.indexOf(Objects.requireNonNull(value));
  }

  public int lastIndexOf(Object value) {
    return elements.lastIndexOf(Objects.requireNonNull(value));
  }

  @Override
  public E set(int index, E value) {
    Objects.requireNonNull(value);
    E old = elements.get(index);
    if (!blocked.contains(value)) {
      elements.set(index, value);
    }
    return old;
  }

  @Override
  public boolean add(E value) {
    int before = size();
    add(before, value);
    return size() != before;
  }

  // добавляем разрешенные элементы
  @Override
  public void add(int index, E value) {
    checkPosition(index);
    Objects.requireNonNull(value);
    if (!blocked.contains(value)) {
      elements.add(index, value);
      modCount++;
    }
  }

  public boolean addAll(Collection<? extends E> values) {
    return addAll(size(), values);
  }

  @Override
  public boolean addAll(int index, Collection<? extends E> values) {
    checkPosition(index);
    List<E> allowed = new ArrayList<>();
    for (E value : values) {
      Objects.requireNonNull(value);
      if (!blocked.contains(value)) {
        allowed.add(value);
      }
    }
    if (!elements.addAll(index, allowed)) {
      return false;
    }
    modCount++;
    return true;
  }

  // удаляем разрешенные элементы
  @Override
  public E remove(int index) {
    E value = elements.get(index);
    if (!blocked.contains(value)) {
      elements.remove(index);
      modCount++;
    }
    return value;
  }

  @Override
  public boolean remove(Object value) {
    Objects.requireNonNull(value);
    if (blocked.contains(value) || !elements.remove(value)) {
      return false;
    }
    modCount++;
    return true;
  }

  public void clear() {
    removeRange(0, size());
  }

  protected void removeRange(int fromIndex, int toIndex) {
    if (fromIndex == toIndex) {
      return;
    }
    elements.subList(fromIndex, toIndex).clear();
    modCount++;
  }

  private void checkPosition(int index) {
    if (index < 0 || index > size()) {
      throw new IndexOutOfBoundsException("Index: " + index);
    }
  }

  public Iterator<E> iterator() {
    return listIterator();
  }

  public Iterator<E> iterate() {
    return iterator();
  }

  // начинаем обход с позиции
  @Override
  public ListIterator<E> listIterator(int index) {
    checkPosition(index);
    return new ListIterator<E>() {
      private int cursor = index;
      private int last = -1;
      private int expected = modCount;

      private void checkChange() {
        if (expected != modCount) {
          throw new ConcurrentModificationException();
        }
      }

      public int nextIndex() {
        checkChange();
        int i = cursor;
        while (i < size() && blocked.contains(get(i))) {
          i++;
        }
        return i;
      }

      public int previousIndex() {
        checkChange();
        int i = cursor - 1;
        while (i >= 0 && blocked.contains(get(i))) {
          i--;
        }
        return i;
      }

      public boolean hasNext() {
        return nextIndex() < size();
      }

      public boolean hasPrevious() {
        return previousIndex() >= 0;
      }

      public E next() {
        int i = nextIndex();
        if (i == size()) {
          throw new NoSuchElementException();
        }
        last = i;
        cursor = i + 1;
        return get(i);
      }

      public E previous() {
        int i = previousIndex();
        if (i < 0) {
          throw new NoSuchElementException();
        }
        last = i;
        cursor = i;
        return get(i);
      }

      public void remove() {
        checkChange();
        if (last < 0) {
          throw new IllegalStateException();
        }
        FilterList.this.remove(last);
        if (last < cursor) {
          cursor--;
        }
        last = -1;
        expected = modCount;
      }

      public void set(E value) {
        checkChange();
        if (last < 0) {
          throw new IllegalStateException();
        }
        FilterList.this.set(last, value);
      }

      public void add(E value) {
        int i = nextIndex();
        FilterList.this.add(i, value);
        if (modCount != expected) {
          cursor = i + 1;
          last = i;
          expected = modCount;
        }
      }
    };
  }

  public List<E> subList(int fromIndex, int toIndex) {
    return Collections.unmodifiableList(new ArrayList<>(elements.subList(fromIndex, toIndex)));
  }
}
