package BobsCircus;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ArenaJUnitTest {

    private Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Arena("Blue", 120.0, 60.0, "images/arena.png");
    }

    @Test
    public void testGetColor() {
        assertEquals("Blue", arena.getColor());
    }

    @Test
    public void testGetLength() {
        assertEquals(120.0, arena.getLength());
    }

    @Test
    public void testGetWidth() {
        assertEquals(60.0, arena.getWidth());
    }

    @Test
    public void testGetBuildingType() {
        assertEquals("Arena", arena.getBuildingType());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/arena.png", arena.getImagePath());
    }

    @Test
    public void testSetColor() {
        arena.setColor("Red");
        assertEquals("Red", arena.getColor());
    }

    @Test
    public void testSetSize() {
        arena.setSize(200.0, 100.0);
        assertEquals(200.0, arena.getLength());
        assertEquals(100.0, arena.getWidth());
    }

    @Test
    public void testSetBuildingType() {
        arena.setBuildingType("Grand Arena");
        assertEquals("Grand Arena", arena.getBuildingType());
    }

    @Test
    public void testToString() {
        String expected = "\nBuilding Type: Arena \nColor: Blue \nSize: 120.0 x 60.0\n";
        assertEquals(expected, arena.toString());
    }
}