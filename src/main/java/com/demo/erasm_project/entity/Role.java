package com.demo.erasm_project.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "roles")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int roleId;

    private String name;
    private String roleDescription;

    public Role() {
    }

    public Role(String name, String roleDescription) {
        this.name = name;
        this.roleDescription = roleDescription;
    }

    public Role(int roleId, String name, String roleDescription) {
        this.roleId = roleId;
        this.name = name;
        this.roleDescription = roleDescription;
    }

    public int getRoleId() {
        return roleId;
    }

    public void setRoleId(int roleId) {
        this.roleId = roleId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRoleDescription() {
        return roleDescription;
    }

    public void setRoleDescription(String roleDescription) {
        this.roleDescription = roleDescription;
    }

    @Override
    public String toString() {
        return "Role{roleId=" + roleId
                + ", name='" + name + '\''
                + ", roleDescription='" + roleDescription + '\''
                + '}';
    }
}