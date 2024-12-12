package org.poo.inputClasses;

import org.poo.fileio.CommerciantInput;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

public class Commerciant {
    private int id;
    private String description;
    private List<String> commerciants;

    public Commerciant(CommerciantInput commerciantData) {
        this.id = commerciantData.getId();
        this.description = commerciantData.getDescription();
        this.commerciants = commerciantData.getCommerciants();
    }
}
