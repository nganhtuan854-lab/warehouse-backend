package com.warehouse.warehousebackend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "users")
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer userId;       // User_id

    private String username;
    private String password;      // password (đã mã hóa trong DB)
    private String employeeName;  // employee_name
    private String lastLogin;     // last_login (có thể là String hoặc LocalDateTime)

    @Column(name = "Role_ID")
    private Integer roleId;
}