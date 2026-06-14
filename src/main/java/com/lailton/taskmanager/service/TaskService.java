package com.lailton.taskmanager.service;

import com.lailton.taskmanager.dto.TaskRequest;
import com.lailton.taskmanager.dto.TaskResponse;
import com.lailton.taskmanager.entity.Task;
import com.lailton.taskmanager.entity.TaskStatus;
import com.lailton.taskmanager.exception.ResourceNotFoundException;
import com.lailton.taskmanager.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    @Transactional
    public TaskResponse criar(TaskRequest request) {
        Task task = Task.builder()
                .titulo(request.getTitulo())
                .descricao(request.getDescricao())
                .status(request.getStatus())
                .prioridade(request.getPrioridade())
                .dataLimite(request.getDataLimite())
                .build();

        return toResponse(taskRepository.save(task));
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> listarTodas() {
        return taskRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> listarPorStatus(TaskStatus status) {
        return taskRepository.findByStatus(status)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public TaskResponse buscarPorId(Long id) {
        return toResponse(buscarEntidadePorId(id));
    }

    @Transactional
    public TaskResponse atualizar(Long id, TaskRequest request) {
        Task task = buscarEntidadePorId(id);

        task.setTitulo(request.getTitulo());
        task.setDescricao(request.getDescricao());
        task.setStatus(request.getStatus());
        task.setPrioridade(request.getPrioridade());
        task.setDataLimite(request.getDataLimite());

        return toResponse(taskRepository.save(task));
    }

    @Transactional
    public TaskResponse atualizarStatus(Long id, TaskStatus status) {
        Task task = buscarEntidadePorId(id);
        task.setStatus(status);
        return toResponse(taskRepository.save(task));
    }

    @Transactional
    public void deletar(Long id) {
        Task task = buscarEntidadePorId(id);
        taskRepository.delete(task);
    }

    private Task buscarEntidadePorId(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarefa nao encontrada com o ID: " + id));
    }

    private TaskResponse toResponse(Task task) {
        return TaskResponse.builder()
                .id(task.getId())
                .titulo(task.getTitulo())
                .descricao(task.getDescricao())
                .status(task.getStatus())
                .prioridade(task.getPrioridade())
                .dataCriacao(task.getDataCriacao())
                .dataLimite(task.getDataLimite())
                .build();
    }
}
