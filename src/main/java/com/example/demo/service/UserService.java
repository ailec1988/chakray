package com.example.demo.service;
import com.example.demo.model.Address;
import com.example.demo.model.User;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class UserService {

    private final List<User> users = new ArrayList<>();

    @PostConstruct
    public void init() {

        users.add(new User(
                UUID.randomUUID(),
                "user1@mail.com",
                "user1",
                "+1 55 555 555 55",
                "7c4a8d09ca3762af61e59520943dc26494f8941b",
                "AARR990101XXX",
                LocalDateTime.of(2026,1,1,0,0),
                List.of(
                        new Address(1,"workaddress","street No. 1","UK"),
                        new Address(2,"homeaddress","street No. 2","AU")
                )
        ));

        users.add(new User(
                UUID.randomUUID(),
                "user2@mail.com",
                "user2",
                "+1 55 555 555 56",
                "password",
                "BBBB990101XXX",
                LocalDateTime.of(2026,1,2,0,0),
                List.of()
        ));

        users.add(new User(
                UUID.randomUUID(),
                "user3@mail.com",
                "user3",
                "+1 55 555 555 57",
                "password",
                "CCCC990101XXX",
                LocalDateTime.of(2026,1,3,0,0),
                List.of()
        ));
    }

    public List<User> getUsers(String sortedBy) {
        if (sortedBy == null || sortedBy.isBlank())
            return users;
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
            return users;
        return users.stream()
                .sorted(comparator)
                .collect(Collectors.toList());
    }

    public List<User> getFilteredUsers(String filter){
        if (filter.isBlank())throw new IllegalArgumentException("Filter cannot be empty");
        Stream<User> stream = users.stream();
        stream = stream.filter(user -> applyFilter(user, filter));      
        return stream.toList();
    }

    private boolean applyFilter(User user, String filter) {
        String operator;
        if (filter.contains("co")) operator = "co";
        else if (filter.contains("eq")) operator = "eq";
        else if (filter.contains("sw")) operator = "sw";
        else if (filter.contains("ew")) operator = "ew";
        else throw new IllegalArgumentException("Invalid operator");
        String[] parts = filter.split(operator);
        String field = parts[0];
        String value = parts[1];
        String fieldValue = switch (field) {
            case "email" -> user.getEmail();
            case "id" -> user.getId().toString();
            case "name" -> user.getName();
            case "phone" -> user.getPhone();
            case "tax_id" -> user.getTaxId();
            case "created_at" -> user.getCreatedAt().toString();
            default -> throw new IllegalArgumentException("Invalid filter field");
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
        users.add(user);
        return user;
    }

}
