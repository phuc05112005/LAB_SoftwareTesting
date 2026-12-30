/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fpoly;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.assertTrue;
/**
 *
 * @author phuc0
 */
public class AppTest {
    private final App app = new App();
   
    @ParameterizedTest(name = "isEvenNumber({0}) phai tra ve true")
    @ValueSource(ints = {2, 4})
    public void testIsEvenNumber(int number) {
        assertTrue(app.isEvenNumber(number));
    }
}