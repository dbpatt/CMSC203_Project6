package BobsCircus;

import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LionJUnitTest {

    private Lion lion;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUp() {
        lion = new Lion("Mufasa", 7, "Panthera leo", "Tan", "images/lion.png");
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(originalOut);
        outputStream.reset();
    }

    @Test
    public void testGetName() {
        assertEquals("Mufasa", lion.getName());
    }

    @Test
    public void testGetAge() {
        assertEquals(7, lion.getAge());
    }

    @Test
    public void testGetSpecies() {
        assertEquals("Panthera leo", lion.getSpecies());
    }

    @Test
    public void testGetColor() {
        assertEquals("Tan", lion.getColor());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/lion.png", lion.getImagePath());
    }

    @Test
    public void testToString() {
        String expected = "Lion [Name: Mufasa, Age: 7, Species: Panthera leo, Color: Tan]";
        assertEquals(expected, lion.toString());
    }

    @Test
    public void testMakeSound() {
        lion.makeSound();
        assertTrue(outputStream.toString().contains("Roar!"));
    }

    @Test
    public void testMove() {
        lion.move();
        assertTrue(outputStream.toString().contains("Runs around."));
    }
}