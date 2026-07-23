package com.iopakage;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
@Data
@AllArgsConstructor
public class User implements Comparable<User>, Serializable {
    private String name;
    private String password;
    private LocalDate dateOfBirth;

    @Override
    public int compareTo(User o) {
        return Integer.compare(this.dateOfBirth.getYear(), o.dateOfBirth.getYear());
    }
}
