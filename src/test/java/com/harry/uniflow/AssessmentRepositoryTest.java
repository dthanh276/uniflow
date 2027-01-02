package com.harry.uniflow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;

class AssessmentRepositoryTest {

    private final AssessmentRepository repository = new AssessmentRepository();
    private final Assessment quiz = new Assessment("Quiz", 20, null, null);
    private final Assessment exam = new Assessment("Exam", 50, null, null);

    @Test
    void findBySubject_nothingAdded_returnsEmptyList() {
        assertEquals(List.of(), repository.findBySubject("COMP2021"));
    }

    @Test
    void findBySubject_returnsAllInOrderAdded() {
        repository.add("COMP2021", quiz);
        repository.add("COMP2021", exam);

        assertEquals(List.of(quiz, exam), repository.findBySubject("COMP2021"));
    }

    @Test
    void add_lowercaseCode_isFoundByUppercase() {
        repository.add("comp2021", quiz);

        assertEquals(List.of(quiz), repository.findBySubject("COMP2021"));
    }

    @Test
    void findBySubject_doesNotReturnOtherSubjects() {
        repository.add("COMP2021", quiz);

        assertEquals(List.of(), repository.findBySubject("COMP2019"));
    }

    @Test
    void findBySubject_returnsUnmodifiableList() {
        repository.add("COMP2021", quiz);
        List<Assessment> result = repository.findBySubject("COMP2021");

        assertThrows(UnsupportedOperationException.class, () -> result.add(exam));
    }
}