package Exercises_0;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Exercise_04 {
    
    public static void main (String[] args) {

        People person = new People("John", "Doe Érnez", 30);
        System.out.println("PERSON DATA: " + person);

        People clonedPerson = null;

        // Serialize the object to a byte array
        //  * Creates a array of bytes in memory
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            // * Define the ObjectOutputStream to write the object to the byte array
            ObjectOutputStream oos = new ObjectOutputStream(baos);
            // * Write the object to the byte array
            oos.writeObject(person);
            oos.flush();
            
            // Deserialize the object from the byte array
            // * Creates a input stream from the byte array
            ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
            // * Define the ObjectInputStream to read the object from the byte array
            ObjectInputStream ois = new ObjectInputStream(bais);
            // * Read the object from the byte array and cast it to People
            clonedPerson = (People) ois.readObject();

        } catch (Exception e) {
            System.err.println("ERROR: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("CLONED PERSON DATA: " + clonedPerson);

        // Modify the cloned object's name to demonstrate that it's a separate instance
        clonedPerson.setName("Jane");
        System.out.println("PERSON NAME: " + person.getName() + "\nCLONED PERSON NAME: " + clonedPerson.getName());
        

    }
}
