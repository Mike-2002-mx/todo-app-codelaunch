package com.codelauncher.todoapp.service;

import com.codelauncher.todoapp.dto.TareaRequest;
import com.codelauncher.todoapp.model.Tarea;
import com.codelauncher.todoapp.model.Usuario;
import com.codelauncher.todoapp.repository.TareaRepository;
import com.codelauncher.todoapp.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TareaService {

    @Autowired
    private TareaRepository tareaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Tarea> getAll(){
        return tareaRepository.findAll();
    }

    public Tarea crearTarea(TareaRequest tarea, String idUsuario){
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id" + idUsuario));

        //Guardar tarea
        Tarea tarea1 = mapToEntity(tarea);
        tarea1.setHecha(false);
        Tarea nuevaTarea = tareaRepository.save(tarea1);

        usuario.getTareas().add(nuevaTarea);
        usuarioRepository.save(usuario);

        return  nuevaTarea;
    }

    public  Tarea actualizarTarea(String idTarea, TareaRequest tareaRequest){
        Tarea tarea = tareaRepository.findById(idTarea)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada con id " + idTarea));

        tarea.setTitulo(tareaRequest.getTitulo());
        tarea.setDescripcion(tareaRequest.getDescripcion());

        return tareaRepository.save(tarea);
    }

    public List<Tarea> tareasPorUsuario(String idUsuario) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id " + idUsuario));

        return usuario.getTareas();
    }

    public Tarea marcarTarea(String idTarea) {
        // Buscar la tarea en su colección
        Tarea tarea = tareaRepository.findById(idTarea)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada con id " + idTarea));

        // Cambiar estado
        boolean hecha = tarea.isHecha();
        tarea.setHecha(!hecha);

        return tareaRepository.save(tarea);
    }

    public void eliminarTarea(String idTarea) {
        Tarea tarea = tareaRepository.findById(idTarea)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada con id " + idTarea));

        tareaRepository.deleteById(idTarea);
    }

    private Tarea mapToEntity(TareaRequest tareaRequest){
        Tarea tarea = new Tarea();
        tarea.setDescripcion(tareaRequest.getDescripcion());
        tarea.setTitulo(tareaRequest.getTitulo());
        return  tarea;
    }

}
