import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import de.pascalschwenke.zooapp.Cat;
import de.pascalschwenke.zooapp.Dog;
import de.pascalschwenke.zooapp.Zoo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ZooTest {

    private Zoo zoo;

    @BeforeEach
    void setUp() {
        zoo = new Zoo();
        zoo.addAnimal(new Dog("Bello", 3, "Labrador"));
        zoo.addAnimal(new Cat("Minka", 2, "Indoor"));
    }

    @AfterEach
    void tearDown() {
        zoo = null; // Speicher freigeben
    }

    @Test
    void testInvalidAnimalNameThrowsException() {
        // Prüft, ob ein leerer Name eine IllegalArgumentException wirft
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Dog("", 3, "Bulldog");
        });
        assertEquals("Der Name darf nicht leer oder null sein.", exception.getMessage());
    }

    @Test
    void testMakeAllSpeakReturnsExpectedOutput() {
        // Erwartete Ausgabe: Name + " sagt: " + Laut
        String output = zoo.makeAllSpeak();
        assertTrue(output.contains("Bello sagt: Woof"));
        assertTrue(output.contains("Minka sagt: Miau"));
    }
}














/* Peter Enis */