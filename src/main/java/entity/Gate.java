package entity;

import enumpack.GateType;
import lombok.AllArgsConstructor;
import lombok.Getter;

import enumpack.GateType;

public abstract class Gate {
    protected final String id;

    // Constructor
    public Gate(String id) {
        this.id = id;
    }

    // Getter
    public String getId() {
        return id;
    }

    // Abstract method that subclasses must implement
    public abstract GateType getType();
}
