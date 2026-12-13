package Controllers;

import Pojo.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/users") // Base URL for all endpoints in this controller
public class SampleController {

  private final List<User> users = new ArrayList<>(List.of(
    new User(1L, "Alice", "alice@example.com"),
    new User(2L, "Bob", "bob@example.com")
  ));

  // GET all users: GET /api/users
  @GetMapping
  public List<User> getAllUsers() {
    return users;
  }

  // GET single user by ID: GET /api/users/1
  @GetMapping("/{id}")
  public ResponseEntity<User> getUserById(@PathVariable Long id) {
    return users.stream()
      .filter(user -> user.id().equals(id))
      .findFirst()
      .map(ResponseEntity::ok)
      .orElse(ResponseEntity.notFound().build());
  }

  // CREATE a new user: POST /api/users
  @PostMapping
  public ResponseEntity<User> createUser(@RequestBody User newUser) {
    users.add(newUser);
    return ResponseEntity.status(HttpStatus.CREATED).body(newUser);
  }

  // UPDATE an existing user: PUT /api/users/1
  @PutMapping("/{id}")
  public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User updatedUser) {
    for (int i = 0; i < users.size(); i++) {
      if (users.get(i).id().equals(id)) {
        User user = new User(id, updatedUser.name(), updatedUser.email());
        users.set(i, user);
        return ResponseEntity.ok(user);
      }
    }
    return ResponseEntity.notFound().build();
  }

  // DELETE a user: DELETE /api/users/1
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
    boolean removed = users.removeIf(user -> user.id().equals(id));
    return removed ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
}
