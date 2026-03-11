package com.example.demo.repository;
import com.example.demo.model.User;
import com.example.demo.model.Address;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class UserRepository {

    private List<User> users = new ArrayList<>();

    @PostConstruct
    public void loadUsers() {
        users.add(new User(
                "user1@mail.com",
                "user1",
                "+15555555555",
                "7c4a8d09ca3762af61e59520943dc26494f8941b",
                "AARR990101XXX",
                LocalDateTime.of(2026,1,1,0,0),
                List.of(
                        new Address(1,"workaddress","street No. 1","UK"),
                        new Address(2,"homeaddress","street No. 2","AU")
                )
        ));
        users.add(new User(
                "user2@mail.com",
                "user2",
                "+15555555556",
                "password",
                "BBBB990101XXX",
                LocalDateTime.of(2026,1,2,0,0),
                List.of()
        ));
        users.add(new User(
                "user3@mail.com",
                "user3",
                "+15555555557",
                "password",
                "CCCC990101XXX",
                LocalDateTime.of(2026,1,3,0,0),
                List.of()
        ));
    }

    public List<User> findAll() {
        return users;
    }

    public Optional<User> findById(String id) {
        return users.stream()
                .filter(user -> user.getId().toString().equals(id))
                .findFirst();
    }

    public void insert(User user) {
        users.add(user);
    }

    public void update(User updatedUser) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId().toString().equals(updatedUser.getId().toString())) {
                users.set(i, updatedUser);
                break;
            }
        }
    }

    public boolean delete(String id) {
       return users.removeIf(user -> user.getId().toString().equals(id));
    }

    public Optional<User> findByTaxId(String taxId) {
        return users.stream()
                .filter(u -> u.getTaxId().equalsIgnoreCase(taxId))
                .findFirst();
    }

}
