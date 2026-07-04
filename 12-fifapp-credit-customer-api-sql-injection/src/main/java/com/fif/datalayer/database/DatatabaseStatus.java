package com.fif.datalayer.database;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class DatatabaseStatus {
    private boolean status;
    private String databaseName;
    private String message;

}
