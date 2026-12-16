package com.vitorbarros.dscatalog.dto;

import com.vitorbarros.dscatalog.models.User;
import jakarta.persistence.Entity;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.HashSet;
import java.util.Set;


public class UserDTO {

    private Long id;
    @NotBlank(message = "Campo Obrigatório")
    private String firstName;
    @NotBlank(message = "Campo Obrigatório")
    private String lastName;
    @Email(message = "Email Invalido")
    private String email;


    Set<RoleDTO> roles = new HashSet<>();


    public UserDTO(){

    }

    public UserDTO(Long id, String firstName, String lastName, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;


    }

    public UserDTO(User entity){

        this.id = entity.getId();
        this.firstName = entity.getFirstName();
        this.lastName = entity.getLastName();
        this.email = entity.getEmail();

        entity.getRoles().forEach(role-> this.roles.add(new RoleDTO(role)));

    }


    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }


    public Set<RoleDTO> getRoles() {
        return roles;
    }


    public void setEmail(String email) {
        this.email = email;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setId(Long id) {
        this.id = id;
    }

}
