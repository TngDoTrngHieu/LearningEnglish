/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.th.repositories;

import com.th.pojo.Users;
/**
 *
 * @author hieu
 */
public interface UserRepository {
    Users getUserByEmail(String email);

    Users addUser(Users user);

    Users getUserById(int id);

    boolean updateUser(Users user);
    
    boolean authenticate(String username, String password);
}

