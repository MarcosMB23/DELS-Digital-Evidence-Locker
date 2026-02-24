package com.dels.manager;

import com.dels.model.Evidence;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import com.dels.db.DatabaseManager;

public class EvidenceManager {
    private List<Evidence> evidenceList;

    public EvidenceManager() {
        this.evidenceList = new ArrayList<>();
    }

    public void addEvidence(Evidence evidence) {
        this.evidenceList.add(evidence);
        String sql = "INSERT INTO evidences (id, description, file_hash, officer_name) VALUES (?, ?, ?, ?)";

        
        try (Connection conn = DatabaseManager.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            
            pstmt.setLong(1, evidence.getId());
            pstmt.setString(2, evidence.getDescription());
            pstmt.setString(3, evidence.getFileHash());
            pstmt.setString(4, evidence.getOfficerName());

            pstmt.executeUpdate();
            
            System.out.println("[OK] Registro insertado exitosamente en la base de datos SQLite.");

        } catch (SQLException e) {
            System.out.println("Error CRÍTICO al guardar en SQLite: " + e.getMessage());
        }
    }

    public List<Evidence> getAllEvidence() {
        List<Evidence> allEvidence = new ArrayList<>();
        String sql = "SELECT id, description, file_hash, officer_name FROM evidences";

        try (Connection conn = DatabaseManager.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            var rs = pstmt.executeQuery();
            while (rs.next()) {
                Evidence evidence = new Evidence(
                        rs.getLong("id"),
                        rs.getString("description"),
                        rs.getString("file_hash"),
                        rs.getString("officer_name")
                );
                allEvidence.add(evidence);
            }

        } catch (SQLException e) {
            System.out.println("Error CRÍTICO al leer de SQLite: " + e.getMessage());
        }

        return allEvidence;
    }

    public Evidence getEvidenceById(Long id) {
        for (Evidence evidence : evidenceList) {
            if (evidence.getId().equals(id)) {
                return evidence;
            }
        }
        return null; // No se encontró la evidencia
    }

}
