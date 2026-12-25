package edu.course.lab04;

import org.junit.jupiter.api.Test;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

class MutableKeyTest {

    private static class MutableKey {

        private int number;

        public MutableKey(int number) {
            this.number = number;
        }

        public void setNumber(int number) {
            this.number = number;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }

            if (!(obj instanceof MutableKey)) {
                return false;
            }

            MutableKey other = (MutableKey) obj;

            return number == other.number;
        }

        @Override
        public int hashCode() {
            return number;
        }
    }

    @Test
    void changingKeyBreaksLookup() {
        HashMap<MutableKey, String> map = new HashMap<>();

        MutableKey key = new MutableKey(1);

        map.put(key, "Task");

        assertEquals("Task", map.get(key));

        key.setNumber(2);

        assertNull(map.get(key));
        assertFalse(map.containsKey(key));

        assertEquals(1, map.size());

        key.setNumber(1);

        assertEquals("Task", map.get(key));
    }
}