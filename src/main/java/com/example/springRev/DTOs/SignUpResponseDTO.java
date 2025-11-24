package com.example.springRev.DTOs;

public class SignUpResponseDTO {
    private String id, email;
    private boolean is_active;
    public SignUpResponseDTO(){};
    public SignUpResponseDTO(String id, String email, boolean is_active){
        this.email = email;
        this.is_active = is_active;
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isIs_active() {
        return is_active;
    }

    public void setIs_active(boolean is_active) {
        this.is_active = is_active;
    }
}
