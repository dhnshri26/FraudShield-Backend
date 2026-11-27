
package com.fraudshield.service;

import com.fraudshield.entity.User;

public interface UserService {

    User getUserByUsername(String username);

    User updateProfile(String username, String newUsername, String newEmail);

    void changePassword(
            String username,
            String currentPassword,
            String newPassword
    );
}
