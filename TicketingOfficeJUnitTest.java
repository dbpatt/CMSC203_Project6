package BobsCircus;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TicketingOfficeJUnitTest {

    private TicketingOffice ticketingOffice;

    @BeforeEach
    public void setUp() {
        ticketingOffice = new TicketingOffice("Yellow", 90.0, 45.0, "images/ticketoffice.png");
    }

    @Test
    public void testGetColor() {
        assertEquals("Yellow", ticketingOffice.getColor());
    }

    @Test
    public void testGetLength() {
        assertEquals(90.0, ticketingOffice.getLength());
    }

    @Test
    public void testGetWidth() {
        assertEquals(45.0, ticketingOffice.getWidth());
    }

    @Test
    public void testGetBuildingType() {
        assertEquals("Ticketing Office", ticketingOffice.getBuildingType());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/ticketoffice.png", ticketingOffice.getImagePath());
    }

    @Test
    public void testSetColor() {
        ticketingOffice.setColor("Orange");
        assertEquals("Orange", ticketingOffice.getColor());
    }

    @Test
    public void testSetSize() {
        ticketingOffice.setSize(160.0, 80.0);
        assertEquals(160.0, ticketingOffice.getLength());
        assertEquals(80.0, ticketingOffice.getWidth());
    }

    @Test
    public void testSetBuildingType() {
        ticketingOffice.setBuildingType("West Office");
        assertEquals("West Office", ticketingOffice.getBuildingType());
    }

    @Test
    public void testToString() {
        String expected = "\nBuilding Type: Ticketing Office \nColor: Yellow \nSize: 90.0 x 45.0\n";
        assertEquals(expected, ticketingOffice.toString());
    }
}