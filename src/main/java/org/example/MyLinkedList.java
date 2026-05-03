package org.example;

import java.util.List;
import java.util.Objects;

public class MyLinkedList<T> implements MyLinkedListInterface<T> {
    private int size = 0;
    private Node<T> head = null;
    private Node<T> tail = null;

    private static class Node<T> {
        private T value;
        private Node<T> prev = null;
        private Node<T> next = null;

        Node(Node<T> prev, T value, Node<T> next) {
            this.value = value;
            this.prev = prev;
            this.next = next;
        }

    }

    private Node<T> searchNodeByIndex(int index) {
        int i = 0;
        Node<T> node = head;

        while (i < index) {
            node = node.next;
            i++;
        }

        return node;
    }

    private Node<T> searchNodeByValue(T value) {
        Node<T> node = head;

        while (node != null) {

            if (value == null) {

                if (node.value == null) {
                    return node;
                }
            }

            if (Objects.equals(node.value, value)) {
                return node;
            }

            node = node.next;
        }
        return null;
    }

    private void indexIsCorrectForExisting(int index) {

        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Индекс не существует");
        }

    }

    private void indexIsCorrectForNonExisting(int index) {

        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Индекс не существует");
        }

    }

    @Override
    public void add(T value) {
        Node<T> newNode = new Node<>(tail, value, null);

        if (tail == null) {
            head = newNode;
        } else {
            tail.next = newNode;
        }

        tail = newNode;
        size++;

    }

    @Override
    public void add(T value, int index) {
        indexIsCorrectForNonExisting(index);

        if (isEmpty() || size == index) {
            add(value);
            return;
        }

        if (index == 0) {
            Node<T> newNode = new Node<>(null, value, head);
            head.prev = newNode;
            head = newNode;
            size++;
            return;
        }

        Node<T> node = searchNodeByIndex(index);
        Node<T> newNode = new Node<>(node.prev, value, node);
        node.prev.next = newNode;
        node.prev = newNode;
        size++;

    }

    @Override
    public void addAll(List<T> list) {

        for (T value: list) {
            add(value);
        }

    }

    @Override
    public T get(int index) {
        indexIsCorrectForExisting(index);

        Node<T> node = head;
        int i = 0;

        while (i < index) {
            node = node.next;
            i++;
        }

        return node.value;
    }

    @Override
    public T set(T value, int index) {
        indexIsCorrectForExisting(index);

        Node<T> node = searchNodeByIndex(index);
        T oldValue = node.value;
        node.value = value;
        return oldValue;
    }

    @Override
    public T remove(int index) {
        indexIsCorrectForExisting(index);

        T removedValue;

        if (index == 0) {
            removedValue = head.value;
            Node<T> oldNode = head;
            head = head.next;
            size--;
            oldNode = null;
            return removedValue;
        }

        if (index == size - 1) {
            removedValue = tail.value;
            tail = tail.prev;
            size--;
            return removedValue;
        }

        Node<T> node = searchNodeByIndex(index);
        node.prev.next = node.next;
        node.next.prev = node.prev;
        size--;
        return node.value;
    }

    @Override
    public boolean remove(T object) {
        Node<T> node = searchNodeByValue(object);

        if (node == null) {
            return false;
        }

        if (node.prev == null && node.next == null) {
            head = null;
            tail = null;
        }

        if (node.prev != null) {
            node.prev.next = node.next;
        } else {
            head = node.next;
        }

        if (node.next != null) {
            node.next.prev = node.prev;
        } else {
            tail = node.prev;
        }

        node.prev = null;
        node.next = null;
        size--;
        return true;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return (size == 0);
    }
}