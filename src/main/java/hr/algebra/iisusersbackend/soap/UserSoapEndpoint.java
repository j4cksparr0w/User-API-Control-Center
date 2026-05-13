package hr.algebra.iisusersbackend.soap;

import hr.algebra.iisusersbackend.dto.UserSearchResult;
import hr.algebra.iisusersbackend.service.UserXmlSearchService;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.util.ArrayList;
import java.util.List;

@Endpoint
public class UserSoapEndpoint {

    private static final String NAMESPACE = "http://algebra.hr/iis/users";

    private final UserXmlSearchService userXmlSearchService;

    public UserSoapEndpoint(UserXmlSearchService userXmlSearchService) {
        this.userXmlSearchService = userXmlSearchService;
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "SearchUsersRequest")
    @ResponsePayload
    public SearchUsersResponse searchUsers(@RequestPayload SearchUsersRequest request) {
        List<UserSearchResult> results = userXmlSearchService.searchUsersByTerm(request.getTerm());
        List<SoapUser> users = new ArrayList<>();

        for (UserSearchResult result : results) {
            users.add(new SoapUser(
                    result.getId(),
                    result.getFirstName(),
                    result.getLastName(),
                    result.getEmail(),
                    result.getUsername(),
                    result.getRole()
            ));
        }

        SearchUsersResponse response = new SearchUsersResponse();
        response.setUsers(users);

        return response;
    }
}