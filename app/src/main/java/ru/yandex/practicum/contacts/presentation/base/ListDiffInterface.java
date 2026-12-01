package ru.yandex.practicum.contacts.presentation.base;

public interface ListDiffInterface <T extends ListDiffInterface<T>> {
    public boolean theSameAs(T t);
    public boolean equals(Object object);


}
