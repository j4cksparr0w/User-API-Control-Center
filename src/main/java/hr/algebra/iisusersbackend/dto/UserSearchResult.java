package hr.algebra.iisusersbackend.dto;

public class UserSearchResult {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String username;
    private String role;

    public UserSearchResult() {
    }

    public UserSearchResult(Long id, String firstName, String lastName, String email, String username, String role) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.username = username;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }
}