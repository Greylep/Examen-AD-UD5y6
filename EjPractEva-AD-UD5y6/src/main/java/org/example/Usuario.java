package org.example;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "usuarios")
public class Usuario {
    @Id
    private String id;
    private String username;
    private String password;
    private String rol;

    // Getters y Setters...
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getRol() { return rol; }
}