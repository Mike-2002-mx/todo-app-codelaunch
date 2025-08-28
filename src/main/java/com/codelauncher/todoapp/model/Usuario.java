package com.codelauncher.todoapp.model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Document(collection = "usuarios")
public class Usuario implements UserDetails {
    @Id
    private String id;

    @Indexed(unique = true)
    private String email;
    private String password;

    @DBRef
    private List<Tarea> tareas = new ArrayList<>();

    //Constructores
    public Usuario() {
    }

    public Usuario(String id, String email, String password, List<Tarea> tareas) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.tareas = tareas;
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

    @Override
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Tarea> getTareas() {
        return tareas;
    }

    public void setTareas(List<Tarea> tareas) {
        this.tareas = tareas;
    }

    //Lista vacia porque no tiene autoridades
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.emptyList();
    }

    //Retorna email en vez de username
    @Override
    public String getUsername() {
        return email;
    }

}
