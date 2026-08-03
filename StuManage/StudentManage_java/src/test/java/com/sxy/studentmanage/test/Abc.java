package com.sxy.studentmanage.test;

import java.util.Objects;

public class Abc   {
    private String key;
    private String value;

    public Abc() {
    }

    public Abc(String value, String key) {
        this.value = value;
        this.key = key;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Abc abc = (Abc) o;
        return Objects.equals(key, abc.key) && Objects.equals(value, abc.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, value);
    }
}
