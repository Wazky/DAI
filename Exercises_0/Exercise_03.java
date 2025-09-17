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

        File file = new File("Exercises_0/TextFile.txt");

        // Write the object's data to the file using DataOutputStream
        dataOutputStreamWrite(file, person);
        // Read the object's data from the file using DataInputStream
        dataInputStreamRead(file);
        // Write the object using ObjectOutputStream
        objectOutputStreamWrite(file, person);
        // Read the object using ObjectInputStream
        objectInputStreamRead(file);


    }

    private static void dataOutputStreamWrite(File file, People person) {
        try (FileOutputStream fos = new FileOutputStream(file)) {

            DataOutputStream dos = new DataOutputStream(fos);
            dos.writeUTF(person.getName());
            dos.writeUTF(person.getSurname());
            dos.writeInt(person.getAge());
            dos.flush();

        } catch (FileNotFoundException e) {
            System.err.println("ERROR: " + e.getMessage());

        } catch (IOException e) {
            System.err.println("ERROR: " + e.getMessage());
            e.printStackTrace();
        }

    }

    private static void dataInputStreamRead(File file) {
        try (FileInputStream fis = new FileInputStream(file)) {

            DataInputStream dis = new DataInputStream(fis);
            String name = dis.readUTF();
            String surname = dis.readUTF();
            int age = dis.readInt();

            System.out.println("READ DATA: Name = " + name + ", Surname = " + surname + ", Age = " + age);
            System.out.println("RECONSTRUCTED PERSON: " + new People(name, surname, age).toString());
        } catch (FileNotFoundException e) {
            System.err.println("ERROR: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("ERROR: " + e.getMessage());
            e.printStackTrace();
        }   
        
    }

    private static void objectOutputStreamWrite(File file, People person) {
        try (FileOutputStream fos = new FileOutputStream(file)) {

            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(person);
            oos.flush();

        } catch (FileNotFoundException e) {
            System.err.println("ERROR: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void objectInputStreamRead(File file) {
        try (FileInputStream fis = new FileInputStream(file)) {

            ObjectInputStream ois = new ObjectInputStream(fis);
            People person = (People) ois.readObject();
            System.out.println("READ OBJECT: " + person.toString());

        } catch (FileNotFoundException e) {
            System.err.println("ERROR: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.err.println("ERROR: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }

}   