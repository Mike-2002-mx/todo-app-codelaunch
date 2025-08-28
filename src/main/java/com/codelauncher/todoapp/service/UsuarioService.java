package com.codelauncher.todoapp.service;

import com.codelauncher.todoapp.model.Tarea;
import com.codelauncher.todoapp.model.Usuario;
import com.codelauncher.todoapp.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Usuario> getAllUsers() {
        return usuarioRepository.findAll();
    }

}
