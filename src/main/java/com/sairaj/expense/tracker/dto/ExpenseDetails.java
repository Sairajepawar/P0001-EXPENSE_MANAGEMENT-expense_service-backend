package com.sairaj.expense.tracker.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class ExpenseDetails {
    /** Returned by list; ignored if sent in a create request. */
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private UUID id;
    @NotNull
    @Min(value=0)
    private double amount;
    @NotBlank
    private String category;
    @NotBlank
    @Size(
            min = 5,
            max = 255
    )
    private String description;
    private LocalDate expenseDate;
}
