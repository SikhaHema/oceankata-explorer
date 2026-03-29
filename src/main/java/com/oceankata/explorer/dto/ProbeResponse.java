package com.oceankata.explorer.dto;

import com.oceankata.explorer.model.Direction;
import com.oceankata.explorer.model.Position;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class ProbeResponse {
    private int x;
    private int y;
    private Direction direction;
    private List<Position> visited;
}
