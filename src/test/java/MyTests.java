import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;


public class MyTests {

    private Path tehDatabase;
    private FileWriter databaseWriter;
    public int count = 0;



    @Test
    public void emptyInfoTest(){
        Person testPerson  = new Person("john", 12, "cairo", "");
        Assertions.assertTrue(testPerson.getOccupation().isEmpty());
    }


    @Test
    public void test2() throws IOException {
        Person testPerson1 = new Person("Maya",34,"New York","Babysitter");
        Person testPerson2 = new Person("John",34,"Berlin","HR");
        databaseWriter(testPerson1);
        databaseWriter(testPerson2);

    }


    private void databaseWriter(Person person) throws IOException {
        tehDatabase = Path.of("Datas.txt");
        databaseWriter = new FileWriter(tehDatabase.toFile(),true);
        count+=1;
        databaseWriter.write(count + " - " + person.toString() + "\n");
    }
}
