package BobsCircus;

import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BirdJUnitTest {

    private Bird bird;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUp() {
        bird = new Bird("Polly", 3, "Parrot", "Green", "images/bird.png");
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(originalOut);
        outputStream.reset();
    }

    @Test
    public void testGetName() {
        assertEquals("Polly", bird.getName());
    }

    @Test
    public void testGetAge() {
        assertEquals(3, bird.getAge());
    }

    @Test
    public void testGetSpecies() {
        assertEquals("Parrot", bird.getSpecies());
    }

    @Test
    public void testGetColor() {
        assertEquals("Green", bird.getColor());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/bird.png", bird.getImagePath());
    }

    @Test
    public void testToString() {
        String expected = "Bird [Name: Polly, Age: 3, Species: Parrot, Color: Green]";
        assertEquals(expected, bird.toString());
    }

    @Test
    public void testMakeSound() {
        bird.makeSound();
        assertTrue(outputStream.toString().contains("Chirp!"));
    }

    @Test
    public void testMove() {
        bird.move();
        assertTrue(outputStream.toString().contains("Flies around."));
    }
}