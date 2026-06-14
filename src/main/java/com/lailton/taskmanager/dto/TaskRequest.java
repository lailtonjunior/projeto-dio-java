package com.lailton.taskmanager.dto;

import com.lailton.taskmanager.entity.TaskPriority;
import com.lailton.taskmanager.entity.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskRequest {

    @NotBlank(message = "O titulo e obrigatorio.")
    @Size(max = 150, message = "O titulo deve ter no maximo 150 caracteres.")
    private String titulo;

    private String descricao;

    @NotNull(message = "O status e obrigatorio.")
    private TaskStatus status;

    @NotNull(message = "A prioridade e obrigatoria.")
    private TaskPriority prioridade;

    private LocalDate dataLimite;
}
