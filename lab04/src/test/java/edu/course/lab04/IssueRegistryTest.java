package edu.course.lab04;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IssueRegistryTest {

    @Test
    void equalKeysFindSameValue() {
        IssueRegistry registry = new IssueRegistry();

        IssueId first = new IssueId("WEB", 1);
        IssueId second = new IssueId("WEB", 1);

        ProjectTask task = new ProjectTask("Website");

        registry.put(first, task);

        assertNotSame(first, second);
        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
        assertSame(task, registry.get(second));
    }

    @Test
    void equalKeyReplacesValue() {
        IssueRegistry registry = new IssueRegistry();

        IssueId first = new IssueId("WEB", 1);
        IssueId second = new IssueId("WEB", 1);

        registry.put(first, new ProjectTask("Old task"));
        registry.put(second, new ProjectTask("New task"));

        assertEquals(1, registry.size());

        assertEquals("New task",
                registry.get(first).getTitle());
    }

    @Test
    void collisionKeepsDifferentValues() {
        IssueRegistry registry = new IssueRegistry();

        IssueId first = new IssueId("Aa", 1);
        IssueId second = new IssueId("BB", 1);

        assertNotEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());

        ProjectTask firstTask = new ProjectTask("First");
        ProjectTask secondTask = new ProjectTask("Second");

        registry.put(first, firstTask);
        registry.put(second, secondTask);

        assertEquals(2, registry.size());

        assertSame(firstTask,
                registry.get(new IssueId("Aa", 1)));

        assertSame(secondTask,
                registry.get(new IssueId("BB", 1)));
    }

    @Test
    void keyIsNotEqualToNullOrOtherType() {
        IssueId id = new IssueId("WEB", 1);

        assertFalse(id.equals(null));
        assertFalse(id.equals("WEB-1"));
    }

    @Test
    void differentKeysAreNotEqual() {
        IssueId first = new IssueId("WEB", 1);
        IssueId second = new IssueId("WEB", 2);
        IssueId third = new IssueId("APP", 1);

        assertNotEquals(first, second);
        assertNotEquals(first, third);
    }

    @Test
    void registryContainsKey() {
        IssueRegistry registry = new IssueRegistry();

        registry.put(new IssueId("WEB", 1),
                new ProjectTask("Website"));

        assertTrue(registry.containsKey(
                new IssueId("WEB", 1)));

        assertFalse(registry.containsKey(
                new IssueId("WEB", 2)));
    }

    @Test
    void removesTask() {
        IssueRegistry registry = new IssueRegistry();

        IssueId id = new IssueId("WEB", 1);
        ProjectTask task = new ProjectTask("Website");

        registry.put(id, task);

        assertSame(task,
                registry.remove(new IssueId("WEB", 1)));

        assertFalse(registry.containsKey(id));
        assertNull(registry.get(id));
        assertEquals(0, registry.size());
    }

    @Test
    void missingKeyReturnsNull() {
        IssueRegistry registry = new IssueRegistry();

        IssueId id = new IssueId("WEB", 1);

        assertNull(registry.get(id));
        assertNull(registry.remove(id));
        assertEquals(0, registry.size());
    }

    @Test
    void rejectsInvalidKey() {
        assertThrows(IllegalArgumentException.class,
                () -> new IssueId(null, 1));

        assertThrows(IllegalArgumentException.class,
                () -> new IssueId("", 1));

        assertThrows(IllegalArgumentException.class,
                () -> new IssueId("WEB", 0));

        assertThrows(IllegalArgumentException.class,
                () -> new IssueId("WEB", -1));
    }

    @Test
    void rejectsNullKeyOrTask() {
        IssueRegistry registry = new IssueRegistry();

        assertThrows(IllegalArgumentException.class,
                () -> registry.put(null,
                        new ProjectTask("Website")));

        assertThrows(IllegalArgumentException.class,
                () -> registry.put(
                        new IssueId("WEB", 1), null));
    }

    @Test
    void keyHasReadableStringRepresentation() {
        IssueId id = new IssueId("WEB", 1);

        assertEquals("WEB-1", id.toString());
    }
}