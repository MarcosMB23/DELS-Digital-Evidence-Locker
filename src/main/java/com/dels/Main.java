package com.dels;

import com.dels.manager.EvidenceManager;
import com.dels.model.Evidence;
import com.dels.utils.HashUtils;
import java.util.Scanner;
import com.dels.ui.TerminalUI;
import com.dels.db.DatabaseManager;

public class Main {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        EvidenceManager evidenceManager = new EvidenceManager();
        
        TerminalUI.showLoadingScreen();
        TerminalUI.showBanner();
        DatabaseManager.initializeDatabase();

        while (true) {

            TerminalUI.showMenu(); // <--- Llamamos al menú rediseñado
            String option = scanner.nextLine();
            

            switch (option) {
                case "1":
                    System.out.println("\n--- AGREGAR NUEVA EVIDENCIA ---");
                    try {
                        
                        System.out.print("Ingrese ID del caso (número): ");
                        Long id = Long.parseLong(scanner.nextLine()); 
                        System.out.print("Ingrese descripción de la evidencia: ");
                        String description = scanner.nextLine();
                        System.out.print("Ingrese ruta exacta del archivo: ");
                        String filePath = scanner.nextLine();
                        System.out.print("Ingrese nombre del oficial a cargo: ");
                        String officer = scanner.nextLine();
                        System.out.println("Calculando Hash SHA-256...");
                        String calculatedHash = HashUtils.computeSHA256(filePath);
                        Evidence newEvidence = new Evidence(id, description, calculatedHash, officer);
                        evidenceManager.addEvidence(newEvidence);
                        System.out.println("Exito: Evidencia guardada. Hash: " + calculatedHash);

                    } catch (NumberFormatException e) {
                        System.out.println("Error: El ID debe ser un número válido.");
                    } catch (Exception e) {
                        
                        System.out.println("Error crítico al procesar el archivo: Verifique que la ruta sea correcta.");
                    }
                    break;

                case "2":
                    System.out.println("\n--- LISTA DE EVIDENCIAS ---");
                    
                    
                    java.util.List<Evidence> list = evidenceManager.getAllEvidence();
                    
                   
                    if (list.isEmpty()) {
                        System.out.println("El sistema no tiene evidencias registradas actualmente.");
                    } else {
                        
                        for (Evidence ev : list) {
                            System.out.println("ID: " + ev.getId() + 
                                               " | Desc: " + ev.getDescription() + 
                                               " | Oficial: " + ev.getOfficerName() + 
                                               " | Hash: " + ev.getFileHash());
                        }
                    }
                    break;

                case "3":
                    System.out.println("Saliendo del sistema DELS...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Error: Opción no válida. Ingrese 1, 2 o 3.");
                    break;
            }
        }
    }
}
