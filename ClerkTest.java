package BobsCircus;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ClerkTest {

    private Clerk clerk;

    @BeforeEach
    public void setUp() {
        clerk = new Clerk("Bob", 42, 10, "Clerk", "images/clerk.png");
    }

    @Test
    public void testGetName() {
        assertEquals("Bob", clerk.getName());
    }

    @Test
    public void testGetAge() {
        assertEquals(42, clerk.getAge());
    }

    @Test
    public void testGetYearsWorked() {
        assertEquals(10, clerk.getYearsWorked());
    }

    @Test
    public void testGetJob() {
        assertEquals("Clerk", clerk.getJob());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/clerk.png", clerk.getImagePath());
    }

    @Test
    public void testToString() {
        String expected = "Clerk - Name: Bob, Age: 42, Job: Clerk, Years Worked: 10";
        assertEquals(expected, clerk.toString());
    }
}