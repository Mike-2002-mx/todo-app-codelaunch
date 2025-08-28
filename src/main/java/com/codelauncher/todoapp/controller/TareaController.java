package com.codelauncher.todoapp.controller;

import com.codelauncher.todoapp.dto.TareaRequest;
import com.codelauncher.todoapp.model.Tarea;
import com.codelauncher.todoapp.service.TareaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/tasks")
@Tag(name = "Task", description = "Provides methods for managing tasks")
public class TareaController {

    private final TareaService tareaService;

    public TareaController(TareaService tareaService) {
        this.tareaService = tareaService;
    }

    @Operation(summary = "Get All task")
    @ApiResponse(responseCode = "200", description = "Tasks retrieved successfully", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = Tarea.class)))
    })
    @GetMapping()
    public ResponseEntity<List<Tarea>> getAll() {
        List<Tarea> tareas = tareaService.getAll();
        return ResponseEntity.ok(tareas);
    }

    @Operation(summary = "Get task by user")
    @ApiResponse(responseCode = "200", description = "Task retrieved successfully", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = Tarea.class)))
    })
    @GetMapping("taskByUser/{idUsuario}")
    public ResponseEntity<List<Tarea>> obtenerTareas(@PathVariable String idUsuario) {
        List<Tarea> tareas = tareaService.tareasPorUsuario(idUsuario);
        return ResponseEntity.ok(tareas);
    }

    @Operation(summary = "Add a new task")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Task created successfully", content = @Content(schema = @Schema(implementation = Tarea.class))),
            @ApiResponse(responseCode = "400", description = "Bad request", content = @Content(schema = @Schema(implementation = ExceptionHandler.class)))
    })
    @PostMapping("/{idUsuario}")
    public ResponseEntity<Tarea> crearTarea(@RequestBody TareaRequest tarea, @PathVariable String idUsuario)  {
        Tarea nuevaTarea = tareaService.crearTarea(tarea, idUsuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaTarea);
    }

    @Operation(summary = "Mark task as complete")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Task complete successfully", content = @Content(schema = @Schema(implementation = Tarea.class))),
            @ApiResponse(responseCode = "404", description = "Task not found", content = @Content(schema = @Schema(implementation = ExceptionHandler.class)))
    })
    @PatchMapping("/{idTarea}")
    public ResponseEntity<Tarea> marcarTarea(
            @PathVariable String idTarea
    ) {
        Tarea tarea = tareaService.marcarTarea(idTarea);
        return ResponseEntity.ok(tarea);
    }

    @Operation(summary = "Update a existing task")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Task updated successfully", content = @Content(schema = @Schema(implementation = Tarea.class))),
            @ApiResponse(responseCode = "404", description = "Task not found", content = @Content(schema = @Schema(implementation = ExceptionHandler.class)))
    })
    @PutMapping("/{idTarea}")
    public ResponseEntity<Tarea> actualizarTarea(
            @PathVariable String idTarea,
            @RequestBody TareaRequest tareaRequest
    ) {
        Tarea tareaActualizada = tareaService.actualizarTarea(idTarea, tareaRequest);
        return ResponseEntity.ok(tareaActualizada);
    }

    @Operation(summary = "Delete a existing task")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Task delete successfully", content = @Content(schema = @Schema(implementation = Tarea.class))),
            @ApiResponse(responseCode = "404", description = "Task not found", content = @Content(schema = @Schema(implementation = ExceptionHandler.class)))
    })
    @DeleteMapping("/{idTarea}")
    public ResponseEntity<Void> eliminarTarea(
            @PathVariable String idTarea
    ) {
        tareaService.eliminarTarea(idTarea);
        return ResponseEntity.noContent().build();
    }

}
