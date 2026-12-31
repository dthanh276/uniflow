package com.harry.uniflow;

import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@Repository
public class SubjectRepository {
    private final Map<String, Subject> subjects = new HashMap<>();

    public void save(Subject subject) {
        String code = subject.code().toUpperCase();
        if (subjects.containsKey(code))
            throw new DuplicateSubjectException(code);
        subjects.put(code, subject);
    }

    public List<Subject> findAll() {
        List<Subject> result = List.copyOf(subjects.values());
        return result;
    }

    public Optional<Subject> findByCode(String code) {
        Subject result = subjects.get(code.toUpperCase());
        return Optional.ofNullable(result);
    }

    public boolean delete(String code) {
        return subjects.remove(code.toUpperCase()) != null;
    }

    public Optional<Subject> update(String code,String name){
        String key = code.toUpperCase();
        if (!subjects.containsKey(key)) return Optional.empty();
        Subject updated = new Subject(key,name);
        subjects.put(key,updated);
        return Optional.of(updated);
    }

}