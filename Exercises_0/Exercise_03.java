package Exercises_0;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Exercise_03 {

    public static void main (String[] args) {
        
        People person = new People("John", "Doe Érnez", 30);
        System.out.println("PERSON: " + person.toString());

        String dataFileName = "Person_Data.bin";
        String objectFileName = "Person_Object.bin";

        File dataFile = new File("Exercises_0/" + dataFileName);
        File objectFile = new File("Exercises_0/" + objectFileName);

        dataWrite(dataFile, objectFile, person);
        dataRead(dataFile, objectFile,person);

    }

    /**
     * Write person atributes using DataOutputStream,
     * and the whole object using ObjectOutputStream
     * 
     * @param dataFile the file to write atributes
     * @param objectFile the file to write the object
     * @param person the person object to write
     */
    private static void dataWrite(File dataFile, File objectFile, People person) {
        try (FileOutputStream fosData = new FileOutputStream(dataFile);
            FileOutputStream fosObject = new FileOutputStream(objectFile)) {

            dataOutputStreamWrite(fosData, person);
            objectOutputStreamWrite(fosObject, person);

        } catch (FileNotFoundException e) {
            System.err.println("ERROR: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void dataOutputStreamWrite(FileOutputStream fos, People person) throws IOException {
    
        try (DataOutputStream dos = new DataOutputStream(fos)) {
        
            dos.writeUTF(person.getName());
            dos.writeUTF(person.getSurname());
            dos.writeInt(person.getAge());
            dos.flush();
        }        
    }

    private static void objectOutputStreamWrite(FileOutputStream fos, People person) throws IOException {
    
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(person);
        oos.flush();

    }

    /**
     * Read person atributes using DataInputStream,
     * and the whole object using ObjectInputStream
     * 
     * @param dataFile the file to read atributes
     * @param objectFile the file to read the object
     * @param person the person object to read
     */
    private static void dataRead(File dataFile, File objectFile,People person) {
        try (FileInputStream fisData = new FileInputStream(dataFile);
            FileInputStream fisObject = new FileInputStream(objectFile)) {
            
            dataInputStreamRead(fisData);
            objectInputStreamRead(fisObject);

        } catch (FileNotFoundException e) {
            System.err.println("ERROR: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void dataInputStreamRead(FileInputStream fis) throws IOException {

        DataInputStream dis = new DataInputStream(fis);
        String name = dis.readUTF();
        String surname = dis.readUTF();
        int age = dis.readInt();

        System.out.println("READ DATA: Name = " + name + ", Surname = " + surname + ", Age = " + age);
        
    }

    private static void objectInputStreamRead(FileInputStream fis) throws IOException {
        
        People person;
        
        try (ObjectInputStream ois = new ObjectInputStream(fis)) {
            person = (People) ois.readObject();
        } catch (ClassNotFoundException e) {
            throw new IOException("Class not found during deserialization", e);
        }
        
        System.out.println("READ OBJECT: " + person.toString());

    }

}   