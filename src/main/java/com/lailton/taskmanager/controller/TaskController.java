package com.lailton.taskmanager.controller;

import com.lailton.taskmanager.dto.TaskRequest;
import com.lailton.taskmanager.dto.TaskResponse;
import com.lailton.taskmanager.entity.TaskStatus;
import com.lailton.taskmanager.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
@Tag(name = "Tasks", description = "Endpoints para gerenciamento de tarefas")
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    @Operation(summary = "Criar tarefa", description = "Cria uma nova tarefa.")
    public ResponseEntity<TaskResponse> criar(@Valid @RequestBody TaskRequest request) {
        TaskResponse response = taskService.criar(request);
        return ResponseEntity
                .created(URI.create("/tasks/" + response.getId()))
                .body(response);
    }

    @GetMapping
    @Operation(summary = "Listar tarefas", description = "Lista todas as tarefas. Opcionalmente, permite filtrar por status.")
    public ResponseEntity<List<TaskResponse>> listar(@RequestParam(required = false) TaskStatus status) {
        List<TaskResponse> response = status == null
                ? taskService.listarTodas()
                : taskService.listarPorStatus(status);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar tarefa por ID", description = "Busca uma tarefa pelo identificador informado.")
    public ResponseEntity<TaskResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar tarefa", description = "Atualiza completamente uma tarefa existente.")
    public ResponseEntity<TaskResponse> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody TaskRequest request
    ) {
        return ResponseEntity.ok(taskService.atualizar(id, request));
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Atualizar status", description = "Atualiza apenas o status de uma tarefa.")
    public ResponseEntity<TaskResponse> atualizarStatus(
            @PathVariable Long id,
            @RequestParam TaskStatus status
    ) {
        return ResponseEntity.ok(taskService.atualizarStatus(id, status));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar tarefa", description = "Remove uma tarefa existente.")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        taskService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
