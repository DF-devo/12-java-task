
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IntegerDecodeTest {

    @Test
    void EmptyAndWrongInputTest() {
        assertThrows(NumberFormatException.class, () -> Integer.decode(""));
        assertThrows(NumberFormatException.class, () -> Integer.decode(" "));
        assertThrows(NumberFormatException.class, () -> Integer.decode("abc"));
        assertThrows(NumberFormatException.class, () -> Integer.decode("1a"));
    }

    @Test
    void UsualNumbersTest() {
        assertEquals(0, Integer.decode("0"));
        assertEquals(1, Integer.decode("1"));
        assertEquals(-1, Integer.decode("-1"));
        assertEquals(1, Integer.decode("+1"));
        assertEquals(1_000_000, Integer.decode("1000000"));
    }


    @Test
    void MAXMINTest() {
        assertEquals(Integer.MAX_VALUE, Integer.decode("2147483647"));
        assertEquals(Integer.MIN_VALUE, Integer.decode("-2147483648"));
        assertEquals(Integer.MAX_VALUE, Integer.decode("0x7FFFFFFF"));
    }

    @Test
    void OverflowTest() {
        assertThrows(NumberFormatException.class, () -> Integer.decode("2147483648"));
        assertThrows(NumberFormatException.class, () -> Integer.decode("-2147483649"));
        assertThrows(NumberFormatException.class, () -> Integer.decode("0xFFFFFFFFFFFFFFFF"));
    }

    @Test
    void Hex0xTest() {
        assertEquals(255, Integer.decode("0xFF"));
        assertEquals(255, Integer.decode("0xff"));
        ;
        assertEquals(2748, Integer.decode("0xabc"));
        assertEquals(-255, Integer.decode("-0xFF"));
        assertEquals(255, Integer.decode("+0xFF"));
    }

    @Test
    void Hex0XTest() {
        assertEquals(255, Integer.decode("0XFF"));
        assertEquals(255, Integer.decode("0Xff"));
        assertEquals(2748, Integer.decode("0Xabc"));
    }

    @Test
    void HexHashTest() {
        assertEquals(255, Integer.decode("#FF"));
        assertEquals(255, Integer.decode("#ff"));
        assertEquals(2748, Integer.decode("#abc"));
    }

    @Test
    void OctalNumbersTest() {
        assertEquals(0, Integer.decode("00"));
        assertEquals(1, Integer.decode("01"));
        assertEquals(63, Integer.decode("077"));
        assertEquals(-63, Integer.decode("-077"));
        assertEquals(63, Integer.decode("+077"));
    }

    @Test
    void signInWrongPosition() {
        assertThrows(NumberFormatException.class, () -> Integer.decode("0x-FF"));
        assertThrows(NumberFormatException.class, () -> Integer.decode("0X+1"));
        assertThrows(NumberFormatException.class, () -> Integer.decode("#-1"));
        assertThrows(NumberFormatException.class, () -> Integer.decode("0-1"));
        assertThrows(NumberFormatException.class, () -> Integer.decode("0+1"));
    }
}
