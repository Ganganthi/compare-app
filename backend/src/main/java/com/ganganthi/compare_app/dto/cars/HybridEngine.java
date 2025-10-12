package com.ganganthi.compare_app.dto.cars;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class HybridEngine extends Engine {
    private CombustionEngine combustionEngine;
    private ElectricEngine electricEngine;
}
