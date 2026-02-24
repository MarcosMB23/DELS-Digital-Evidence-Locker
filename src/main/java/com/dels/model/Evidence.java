package com.dels.model; 

public class Evidence {
    private Long id;  
    private String description; 
    private String fileHash;
    private String officerName;

    // El constructor
    public Evidence(Long id, String description, String fileHash, String officerName) {
        this.id = id;
        this.description = description;
        this.fileHash = fileHash;
        this.officerName = officerName;

    }

    //Getters
    public Long getId() { return id; }
    public String getDescription() { return description; }
    public String getFileHash() { return fileHash; }
    public String getOfficerName() { return officerName; }

    //Setters
    public void setDescription(String description) { this.description = description; }
    public void setOfficerName(String officerName) { this.officerName = officerName; }

}
