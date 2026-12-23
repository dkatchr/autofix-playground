package demo;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class JsonTest {
    @Test
    public void writesNumbers() throws Exception {
        assertEquals("1", Json.write(1));
    }
}
