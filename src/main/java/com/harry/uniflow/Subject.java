package com.harry.uniflow;

public record Subject(String code, String name) {
    public Subject {
        if (code == null)
            throw new IllegalArgumentException("code is null");
        if (code.isBlank())
            throw new IllegalArgumentException("code is blank");
        if (name == null)
            throw new IllegalArgumentException("name is null");
        if (name.isBlank())
            throw new IllegalArgumentException("name is blank");
        code = code.toUpperCase();
    }
}
