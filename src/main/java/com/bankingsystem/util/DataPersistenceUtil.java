package com.bankingsystem.util;

import com.bankingsystem.service.BankingOperationsServices;

import java.io.*;

public class DataPersistenceUtil {
    public static void saveData(BankingOperationsServices system, String filePath) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(system);
            System.out.println("System state saved successfully to " + filePath);
        } catch (IOException e) {
            System.err.println("Error saving system state: " + e.getMessage());
        }
    }

    public static BankingOperationsServices loadData(String filePath) {
        File file = new File(filePath);
        if (!file.exists()) {
            System.out.println("No previous data found. Starting fresh.");
            return BankingOperationsServices.getInstance();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            BankingOperationsServices system = (BankingOperationsServices) ois.readObject();
            System.out.println("System state loaded successfully from " + filePath);
            BankingOperationsServices.setInstance(system);
            return system;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading system state: " + e.getMessage());
            return BankingOperationsServices.getInstance(); // return new instance on failure
        }
    }
}
