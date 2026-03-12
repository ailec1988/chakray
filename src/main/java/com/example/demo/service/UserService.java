package com.example.demo.service;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import com.example.demo.utilities.util;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getUsers(String sortedBy) {
        if (sortedBy == null || sortedBy.isBlank())
            return userRepository.findAll();
        Comparator<User> comparator = switch (sortedBy) {
            case "email" -> Comparator.comparing(User::getEmail);
            case "id" -> Comparator.comparing(User::getId);
            case "name" -> Comparator.comparing(User::getName);
            case "phone" -> Comparator.comparing(User::getPhone);
            case "tax_id" -> Comparator.comparing(User::getTaxId);
            case "created_at" -> Comparator.comparing(User::getCreatedAt);
            default -> null;
        };
        if (comparator == null)
            return userRepository.findAll();
        return userRepository.findAll().stream()
                .sorted(comparator)
                .collect(Collectors.toList());
    }

    public List<User> getFilteredUsers(String filter){
        if (filter.isBlank())throw new IllegalArgumentException("Filter no puede estar vacio");
        Stream<User> stream = userRepository.findAll().stream();
        stream = stream.filter(user -> applyFilter(user, filter));      
        return stream.toList();
    }

    private boolean applyFilter(User user, String filter) {
        String operator;
        if (filter.contains(" co ")) operator = "co";
        else if (filter.contains(" eq ")) operator = "eq";
        else if (filter.contains(" sw ")) operator = "sw";
        else if (filter.contains(" ew ")) operator = "ew";
        else throw new IllegalArgumentException("Invalid operator");
        
        int opIndex = filter.indexOf(" " + operator + " ");
        if (opIndex == -1) throw new IllegalArgumentException("Formato de filtro invalido");
        String field = filter.substring(0, opIndex).trim();
        String value = filter.substring(opIndex + operator.length() + 2).trim(); // +2 para os espaços
        String fieldValue = switch (field) {
            case "email" -> user.getEmail();
            case "id" -> user.getId().toString();
            case "name" -> user.getName();
            case "phone" -> user.getPhone();
            case "tax_id" -> user.getTaxId();
            case "created_at" -> user.getCreatedAt().toString();
            default -> throw new IllegalArgumentException("Campo de fltro invalido");
        };
        return switch (operator) {
            case "co" -> fieldValue.contains(value);
            case "eq" -> fieldValue.equals(value);
            case "sw" -> fieldValue.startsWith(value);
            case "ew" -> fieldValue.endsWith(value);
            default -> false;
        };
    }

    public User createUser(User user) {
        Optional<User> existing = userRepository.findByTaxId(user.getTaxId());
        if (existing.isPresent()) {
            throw new IllegalArgumentException("taxId ya existe!");
        }
        user.setPassword(util.encrypt(user.getPassword()));
        userRepository.insert(user);
        return user;
    }

    public User updateUser(String id, User updatedUser) {
        Optional<User> userOpt = userRepository.findById(id);
        if (userOpt.isEmpty()) return null;
        if(!updatedUser.getTaxId().equals(userOpt.get().getTaxId())){
            Optional<User> existing = userRepository.findByTaxId(updatedUser.getTaxId());
            if (existing.isPresent()) {
                throw new IllegalArgumentException("taxId ya existe!");
            }
        }
        User user = userOpt.get();
        user.setTaxId(updatedUser.getTaxId());
        user.setEmail(updatedUser.getEmail());
        user.setName(updatedUser.getName());
        user.setPhone(updatedUser.getPhone());
        user.setPassword(util.encrypt(updatedUser.getPassword()));
        user.setAddresses(updatedUser.getAddresses());
        userRepository.update(user);
        return user;
    }

    public boolean deleteUser(String id) {
        return userRepository.delete(id);
    }

}
