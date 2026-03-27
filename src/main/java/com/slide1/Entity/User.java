package com.slide1.Entity;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@Entity
@Table(name = "users")
public class User {
    @Id
    @Column(name = "Id", nullable = false, unique = true)
    private String id;
    @Column(name = "Password", nullable = false)
    private String password;
    @Column(name = "FullName", nullable = false)
    private String fullName;
    @Column(name = "Email", nullable = false)
    private String email;
    @Column(name = "Admin", nullable = false)
    private boolean admin;


    @OneToMany(mappedBy = "user")
    private List<Favorite> favorite;
    

}