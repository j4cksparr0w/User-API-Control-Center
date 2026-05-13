package hr.algebra.iisusersbackend.controller;

import hr.algebra.iisusersbackend.dto.UserSearchResult;
import hr.algebra.iisusersbackend.service.UserXmlSearchService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users/xml")
public class UserXmlSearchController {

    private final UserXmlSearchService service;

    public UserXmlSearchController(UserXmlSearchService service) {
        this.service = service;
    }

    @GetMapping("/generate")
    public String generateXmlFile() {
        return service.generateUsersXmlFile();
    }

    @GetMapping("/search/{term}")
    public List<UserSearchResult> searchUsers(@PathVariable String term) {
        return service.searchUsersByTerm(term);
    }
}