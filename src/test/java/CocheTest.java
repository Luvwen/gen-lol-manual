import com.genlolmanual.ejemplo.Coche;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CocheTest {
    @Test
    public void yearShouldBeAPositiveIntAndGreaterThanZero(){
        Coche cochePrueba = new Coche("Subaru", 1996);

        int result = cochePrueba.obtenerAño();

        assertEquals(1996, result);
        assertTrue(result > 0);
    }
}
