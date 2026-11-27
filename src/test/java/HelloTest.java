import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HelloTest {

    @Test
    public void testHelloApplication() {

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOutput = System.out;

        System.setOut(new PrintStream(output));

        Hello.main(new String[]{});

        System.setOut(originalOutput);

        String expectedOutput =
                "Hello DevOps!\n" +
                "DVP Week 11 CI/CD Pipeline\n" +
                "Build successfully completed using Maven!";
                "Webhook Testing";

        String actualOutput = output.toString()
                .replace("\r\n", "\n")
                .trim();

        assertEquals(expectedOutput, actualOutput);
    }
}
