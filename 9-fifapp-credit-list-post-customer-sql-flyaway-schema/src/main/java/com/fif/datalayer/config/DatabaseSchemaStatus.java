package com.fif.datalayer.config;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class DatabaseSchemaStatus {
    private String schemaName;
    private List<String> tables;
    private String message;
}
