package com.harry.uniflow;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class SubjectRepositoryTest {

    private final SubjectRepository repository = new SubjectRepository();
    private final Subject subject = new Subject("COMP2021", "Test Subject");

    @Test
    void findByCode_returnsSavedSubject() {
        repository.save(subject);
        assertEquals(Optional.of(subject), repository.findByCode("COMP2021"));
    }

    @Test
    void findByCode_ignoresCase() {
        repository.save(subject);
        assertEquals(Optional.of(subject), repository.findByCode("comp2021"));
    }

    @Test
    void findByCode_emptyWhenNotSaved() {
        assertTrue(repository.findByCode("COMP9999").isEmpty());
    }

    @Test
    void save_throwsOnDuplicateCodeIgnoringCase() {
        repository.save(subject);
        Subject duplicate = new Subject("comp2021", "Other Name");

        assertThrows(DuplicateSubjectException.class, () -> repository.save(duplicate));
        assertEquals(Optional.of(subject), repository.findByCode("COMP2021"));
    }

    @Test
    void findAll_returnsUnmodifiableList() {
        repository.save(subject);
        List<Subject> all = repository.findAll();

        assertThrows(UnsupportedOperationException.class, () -> all.add(subject));
        assertEquals(List.of(subject), repository.findAll());
    }
}