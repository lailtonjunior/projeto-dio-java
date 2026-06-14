package com.lailton.taskmanager.dto;

import com.lailton.taskmanager.entity.TaskPriority;
import com.lailton.taskmanager.entity.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskResponse {

    private Long id;
    private String titulo;
    private String descricao;
    private TaskStatus status;
    private TaskPriority prioridade;
    private LocalDateTime dataCriacao;
    private LocalDate dataLimite;
}
