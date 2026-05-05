package BobsCircus;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AcrobaticJUnitTest {

    private Acrobatic acrobatic;

    @BeforeEach
    public void setUp() {
        acrobatic = new Acrobatic("Marco", 28, 6, "Acrobat", "images/acrobat.png");
    }

    @Test
    public void testGetName() {
        assertEquals("Marco", acrobatic.getName());
    }

    @Test
    public void testGetAge() {
        assertEquals(28, acrobatic.getAge());
    }

    @Test
    public void testGetYearsWorked() {
        assertEquals(6, acrobatic.getYearsWorked());
    }

    @Test
    public void testGetJob() {
        assertEquals("Acrobat", acrobatic.getJob());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/acrobat.png", acrobatic.getImagePath());
    }

    @Test
    public void testToString() {
        String expected = "Acrobatic - Name: Marco, Age: 28, Job: Acrobat, Years Worked: 6";
        assertEquals(expected, acrobatic.toString());
    }
}