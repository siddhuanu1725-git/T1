import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class GreetTest {
    @Test
    public void testSays() {
        Greet greet = new Greet();
        String result = greet.says();
        assertEquals("hell ma'am", result);
    }
}
