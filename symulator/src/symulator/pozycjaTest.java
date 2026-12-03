package symulator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class pozycjaTest {

    @Test
    public void testPrzemiescWlasciwyKierunekIOdcinek() {
        pozycja p = new pozycja(0, 0);
        pozycja cel = new pozycja(3, 4);


        p.ZmianaPozycji(cel,0.1);

        assertEquals(0.6, p.getX(), 0.0001);
        assertEquals(0.8, p.getY(), 0.0001);
    }

    @Test
    public void testZatrzymanieWCelu() {
        pozycja p = new pozycja(0, 0);
        pozycja cel = new pozycja(3, 4);


        for (int i = 0; i < 5; i++) {
            p.ZmianaPozycji(cel, 0.1);
        }

        assertEquals(3.0, p.getX(), 0.0001);
        assertEquals(4.0, p.getY(), 0.0001);
    }

    @Test
    public void testBrakPrzeskokuCelu() {
        pozycja p = new pozycja(0, 0);
        pozycja cel = new pozycja(3, 4);


        p.ZmianaPozycji(cel, 0.1);

        assertEquals(3.0, p.getX(), 0.0001);
        assertEquals(4.0, p.getY(), 0.0001);
    }
}