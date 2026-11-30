import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;


public class MyTests {

    private Path tehDatabase;
    private FileWriter databaseWriter;
    public int count = 0;

    @BeforeEach
    void setUp() throws Exception {

    }



    @Test
    public void emptyInfoTest(){
        Person testPerson  = new Person("john", 12, "cairo", "");
        Assertions.assertAll(
                ()-> Assertions.assertTrue(testPerson.getOccupation().isEmpty()),
                ()-> Assertions.assertNull(testPerson.getOccupation())
        );
    }


    @Test
    public void test2() throws IOException {
        Person testPerson1 = new Person("Maya",34,"New York","Babysitter");
        Person testPerson2 = new Person("John",34,"Berlin","HR");
        databaseWriter(testPerson1);
        databaseWriter(testPerson2);

    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "\t","\n"})
    void blankPeronInfoDetection(String input){
        Person person = new Person(input,0,input,input);
        Assertions.assertAll(
                        ()->Assertions.assertTrue(person.getName().isEmpty()),
                        ()->Assertions.assertNull(person.getName()),
                        ()->Assertions.assertTrue(person.getCity().isEmpty()),
                        ()->Assertions.assertNull(person.getCity()),
                        ()->Assertions.assertTrue(person.getOccupation().isEmpty()),
                        ()->Assertions.assertNull(person.getOccupation()),
                        ()->Assertions.assertNotEquals(0,person.getAge())
        );
    }


    private void databaseWriter(Person person) throws IOException {
        tehDatabase = Path.of("Datas.txt");
        databaseWriter = new FileWriter(tehDatabase.toFile(),true);
        count+=1;
        databaseWriter.write(count + " - " + person.toString() + "\n");
    }

    //@ParameterizedTest
}
