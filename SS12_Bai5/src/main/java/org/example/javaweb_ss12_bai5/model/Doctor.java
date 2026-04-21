package org.example.javaweb_ss12_bai5.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Doctor {
    private String id;
    private String name;
    private String specialization;
    private int experience;
    private String phone;
    private String address;
    private String joinDate;
    private String avatar;
}
