/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Handling;

/**
 *
 * @author L01I509FR8S500
 */
import java.io.*;

public class FileHandlingExample {
    public static void main(String[] args) {
        
        String fileName = "data.txt";

        // === Task 1: Membuat file dan menulis ke dalamnya ===
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("Ini adalah Matkul PBO.\n");
            writer.write("Program file handling menggunakan Java.");
            System.out.println("File berhasil dibuat dan ditulisi teks.");
        } catch (IOException e) {
            System.out.println("Terjadi error saat menulis ke file: " + e.getMessage());
        }

        // === Task 2: Membaca isi file dan menampilkannya ===
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            System.out.println("\nIsi file data.txt:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } 
        
        // === Task 3: Menangani FileNotFound dan I/O error ===
        catch (FileNotFoundException e) {
            System.out.println("Error: File tidak ditemukan.");
        } catch (IOException e) {
            System.out.println("Terjadi error saat membaca file: " + e.getMessage());
        }
        
    }
}