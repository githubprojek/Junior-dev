package com.juniorjava.application.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.juniorjava.application.models.UsersModel;
import com.juniorjava.application.repository.UserRepository;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;

    public List<UsersModel> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<UsersModel> getUserByNik(String nik) {
        return userRepository.findById(nik);
    }

    public UsersModel createUser(UsersModel newUser) {
        return userRepository.save(newUser);
    }

    public UsersModel updateUser(String nik, UsersModel updatedUser){
        UsersModel users = userRepository.findById(nik).orElseThrow(()-> new RuntimeException("User not found with nik: " + nik));
        users.setFullName(updatedUser.getFullName());
        users.setGender(updatedUser.getGender());
        users.setBirthDate(updatedUser.getBirthDate());
        users.setAddress(updatedUser.getAddress());
        users.setCountry(updatedUser.getCountry());

        return userRepository.save(users);
    }
    
    public void deleteUserByNik(String nik) {
        userRepository.deleteById(nik);
    }

   public List<UsersModel> searchUser(String nik, String fullName) {
    // Kalau keduanya kosong, tampilkan semua data
    if (nik.isEmpty() && fullName.isEmpty()) {
        return userRepository.findAll();
    }
    
    // Kalau hanya NIK yang diisi
    if (!nik.isEmpty() && fullName.isEmpty()) {
        return userRepository.findByNikContaining(nik);
    }
    
    // Kalau hanya Nama yang diisi
    if (nik.isEmpty() && !fullName.isEmpty()) {
        return userRepository.findByFullNameContainingIgnoreCase(fullName);
    }
    
    // Kalau keduanya diisi
    return userRepository.findByNikContainingOrFullNameContainingIgnoreCase(nik, fullName);
}
}
