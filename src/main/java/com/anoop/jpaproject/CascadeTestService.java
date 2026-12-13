package com.anoop.jpaproject;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityNotFoundException;

import java.util.List;
import java.util.Optional;

@Service
public class CascadeTestService {

    private final UserRepository userRepository;

    public CascadeTestService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public User saveUser() {



        // the below code used for save or say when new record need to create and cascade type   cascade = CascadeType.PERSIST then use ;

        // User user = new User();
        // user.setName("anoop kumar");

        // Address address1 = new Address();
        // address1.setCity("jamu1");
        // address1.setUser(user);
        // Address address2 = new Address();
        // address2.setCity("Koderma2");
        // address2.setUser(user);

        // List<Address> addresses  = List.of(address1, address2);

        // user.setAddresses(addresses);



     // the below code use for update the record

    // User user = userRepository.findById(6L).get();

    // List<Address> addresses = user.getAddresses();

    //   Address address = addresses.get(0);
    //   address.setCity("bangalore");
    //   Address address2 = addresses.get(1);
    //   address2.setCity("jharkhand");



        
        return userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public User getUserById(Long id) {
        return userRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Transactional
    public User updateUser(Long id, User updatedUser) {
        User existingUser = getUserById(id);
        existingUser.setName(updatedUser.getName());
        return userRepository.save(existingUser);
    }

    @Transactional
    public void deleteUser(Long id) {
        getUserById(id);
        userRepository.deleteById(id);
    }
}

