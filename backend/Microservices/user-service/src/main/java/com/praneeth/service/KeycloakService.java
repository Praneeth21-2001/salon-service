//package com.praneeth.service;
//
//import com.praneeth.payload.dto.*;
//import com.praneeth.payload.response.TokenResponse;
//import org.springframework.http.*;
//import org.springframework.stereotype.Service;
//import org.springframework.util.LinkedMultiValueMap;
//import org.springframework.util.MultiValueMap;
//import org.springframework.web.client.RestTemplate;
//import com.praneeth.payload.dto.SignUpDTO;
//import com.praneeth.payload.dto.UserRequest;
//import com.praneeth.payload.dto.Credential;
//import com.praneeth.payload.dto.KeycloakUserDTO;
//import com.praneeth.payload.dto.KeycloakRole;
//
//import java.util.ArrayList;
//import java.util.List;
//
//@Service
//public class KeycloakService {
//
//    private static final String KEYCLOAK_BASE_URL = "http://localhost:8080";
//    private static final String KEYCLOAK_ADMIN_API = KEYCLOAK_BASE_URL+"/admin/realms/master/users";
//    private static final String TOKEN_URL = KEYCLOAK_BASE_URL+"/realms/master/protocol/openid-connect/token";
//    private static final String CLIENT_ID ="salon-booking-client";
//    private static final String CLIENT_SECRET ="mtDFvdU8mTlpanwBO6UqPSrsOzJw1RUs";
//    private static final String GRANT_TYPE = "password";
//    private static final String scope = "openid profile email";
//
//    private static final String username = "praneeth";
//    private static final String password = "admin";
//    private static final String clientId ="81175d2b-c056-40d4-aa30-4a02974ac457";
//
//    private final RestTemplate restTemplate;
//    public KeycloakService(RestTemplate restTemplate) {
//        this.restTemplate = restTemplate;
//    }
//
//    public void createUser(SignUpDTO signUpDTO) throws Exception{
//
//        String ACCESS_TOKEN=getAdminAccessToken(username,
//                password,
//                GRANT_TYPE,null).getAccessToken();
//
//        Credential credential = new Credential();
//        credential.setTemporary(false);
//        credential.setType("password");
//        credential.setValue(signUpDTO.getPassword());
//
//        UserRequest userRequest = new UserRequest();
//        userRequest.setUsername(signUpDTO.getUsername());
//        userRequest.setEmail(signUpDTO.getEmail());
//        userRequest.setEnabled(true);
//        userRequest.setFirstName(signUpDTO.getFullName());
//        userRequest.getCredentials().add(credential);
//
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_JSON);
//        headers.setBearerAuth(ACCESS_TOKEN);
//
//        HttpEntity<UserRequest> requestEntity = new HttpEntity<>(userRequest,headers);
//
//        ResponseEntity<String> response = restTemplate.exchange(
//                KEYCLOAK_ADMIN_API,
//                HttpMethod.POST,
//                requestEntity,
//                String.class
//        );
//
//        if (response.getStatusCode()==HttpStatus.CREATED){
//            System.out.println("User Created Successfully");
//
//            KeycloakUserDTO user = fetchFirstUserByUsername(signUpDTO.getUsername(),ACCESS_TOKEN);
//
//            KeycloakRole role = getRoleByName(clientId,ACCESS_TOKEN,signUpDTO.getRole().toString());
//
//            List<KeycloakRole> roles = new ArrayList<>();
//            roles.add(role);
//
//            assignRoleToUser(user.getId(),
//                    clientId,
//                    roles,
//                    ACCESS_TOKEN);
//        }
//        else {
//            System.out.println("User Creation Failed");
//            throw new Exception(response.getBody());
//        }
//
//    }
//
//    public TokenResponse getAdminAccessToken(String username, String password, String grantType, String refreshToken) throws Exception {
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);  // ✅ FIXED
//
//        MultiValueMap<String, String> requestBody = new LinkedMultiValueMap<>();
//        requestBody.add("grant_type", grantType);
//        requestBody.add("client_id", CLIENT_ID);
//        requestBody.add("client_secret", CLIENT_SECRET);
//        requestBody.add("scope", scope);
//
//        // ✅ FIXED: Conditional params only
//        if ("password".equals(grantType)) {
//            requestBody.add("username", username);
//            requestBody.add("password", password);
//        } else if ("refresh_token".equals(grantType)) {
//            requestBody.add("refresh_token", refreshToken);
//        }
//
//        HttpEntity<MultiValueMap<String, String>> requestEntity = new HttpEntity<>(requestBody, headers);
//
//        ResponseEntity<TokenResponse> response = restTemplate.exchange(
//                TOKEN_URL, HttpMethod.POST, requestEntity, TokenResponse.class);
//
//        if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
//            return response.getBody();
//        }
//
//        throw new Exception("Failed to get access token: " + response.getBody());
//    }
//
//
//    public KeycloakRole getRoleByName(String clientId,
//                                      String token,
//                                      String role) throws Exception {
//        String url = KEYCLOAK_BASE_URL+"/admin/realms/master/clients/"+clientId+"/roles/"+role;
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.set("Authorization","Bearer "+token);
//        headers.setContentType(MediaType.APPLICATION_JSON);
//
//
//
//        HttpEntity<Void> requestEntity = new HttpEntity<>(headers);
//
//        ResponseEntity<KeycloakRole> response = restTemplate.exchange(
//                url,
//                HttpMethod.GET,
//                requestEntity,
//                KeycloakRole.class
//        );
//
//        return response.getBody();
//
//
//    }
//
//    public KeycloakUserDTO fetchFirstUserByUsername(String username,
//                                                    String token) throws Exception {
//        String url = KEYCLOAK_BASE_URL+"/admin/realms/master/users?username="+username;
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.setBearerAuth(token);
//        headers.setContentType(MediaType.APPLICATION_JSON);
//
//
//
//        HttpEntity<String> requestEntity = new HttpEntity<>(headers);
//
//        ResponseEntity<KeycloakUserDTO[]> response = restTemplate.exchange(
//                url,
//                HttpMethod.GET,
//                requestEntity,
//                KeycloakUserDTO[].class
//        );
//
//        KeycloakUserDTO[] users = response.getBody();
//
//        if (users!=null && users.length>0){
//            return users[0];
//        }
//
//        throw new Exception("User not found with usrname "+username);
//
//    }
//
//    public void assignRoleToUser(String userId,
//                                 String clientId,
//                                 List<KeycloakRole> roles,
//                                 String token) throws Exception {
//
//        String url = KEYCLOAK_BASE_URL+"/admin/realms/master/users/"+userId+"/role-mappings/clients/"+clientId;
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.setBearerAuth(token);
//        headers.setContentType(MediaType.APPLICATION_JSON);
//
//
//
//        HttpEntity<List<KeycloakRole>> requestEntity = new HttpEntity<>(roles,headers);
//
//
//
//       try{
//
//           ResponseEntity<String> response = restTemplate.exchange(
//                   url,
//                   HttpMethod.POST,
//                   requestEntity,
//                   String.class
//           );
//
//       }catch (Exception e){
//           throw new Exception("Failed to assign new role "+ e.getMessage());
//       }
//
//    }
//
//    public KeycloakUserDTO fetchUserProfileByJWT(String token) throws Exception {
//
//        String url = KEYCLOAK_BASE_URL + "/realms/master/protocol/openid-connect/userinfo";
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.set("Authorization", token);
//        headers.setContentType(MediaType.APPLICATION_JSON);
//
//
//        HttpEntity<String> requestEntity = new HttpEntity<>(headers);
//
//
//        try {
//
//            ResponseEntity<KeycloakUserDTO> response = restTemplate.exchange(
//                    url,
//                    HttpMethod.GET,
//                    requestEntity,
//                    KeycloakUserDTO.class
//            );
//            return response.getBody();
//
//        } catch (Exception e) {
//            throw new Exception("Failed to assign new role " + e.getMessage());
//        }
//    }
//
//
//}
//
//


package com.praneeth.service;

import com.praneeth.payload.dto.SignUpDTO;
import com.praneeth.payload.dto.UserRequest;
import com.praneeth.payload.dto.Credential;
import com.praneeth.payload.dto.KeycloakUserDTO;
import com.praneeth.payload.dto.KeycloakRole;
import com.praneeth.payload.response.TokenResponse;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class KeycloakService {

    private static final String KEYCLOAK_BASE_URL = "http://localhost:8080";

    private static final String KEYCLOAK_ADMIN_API =
            KEYCLOAK_BASE_URL + "/admin/realms/master/users";

    private static final String TOKEN_URL =
            KEYCLOAK_BASE_URL + "/realms/master/protocol/openid-connect/token";

    private static final String CLIENT_ID = "salon-booking-client";
    private static final String CLIENT_SECRET = "mtDFvdU8mTlpanwBO6UqPSrsOzJw1RUs";
    private static final String GRANT_TYPE = "password";
    private static final String scope = "openid profile email";

    // Admin user to call admin APIs
    private static final String username = "praneeth";
    private static final String password = "admin";

    // INTERNAL ID of salon-booking-client (Clients → salon-booking-client → Details → ID)
    private static final String clientId = "81175d2b-c056-40d4-aa30-4a02974ac457";

    private final RestTemplate restTemplate;

    public KeycloakService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public void createUser(SignUpDTO signUpDTO) throws Exception {

        String ACCESS_TOKEN = getAdminAccessToken(
                username,
                password,
                GRANT_TYPE,
                null
        ).getAccessToken();

        Credential credential = new Credential();
        credential.setTemporary(false);
        credential.setType("password");
        credential.setValue(signUpDTO.getPassword());

        UserRequest userRequest = new UserRequest();
        userRequest.setUsername(signUpDTO.getUsername());
        userRequest.setEmail(signUpDTO.getEmail());
        userRequest.setEnabled(true);
        userRequest.setFirstName(signUpDTO.getFullName());
        userRequest.getCredentials().add(credential);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(ACCESS_TOKEN);

        HttpEntity<UserRequest> requestEntity = new HttpEntity<>(userRequest, headers);

        ResponseEntity<String> response = restTemplate.exchange(
                KEYCLOAK_ADMIN_API,
                HttpMethod.POST,
                requestEntity,
                String.class
        );

        if (response.getStatusCode() == HttpStatus.CREATED) {
            System.out.println("User Created Successfully");

            // Fetch created user
            KeycloakUserDTO user = fetchFirstUserByUsername(
                    signUpDTO.getUsername(),
                    ACCESS_TOKEN
            );

            // Get client role (CUSTOMER / ADMIN etc.)
            KeycloakRole role = getRoleByName(
                    clientId,
                    ACCESS_TOKEN,
                    signUpDTO.getRole().toString()
            );

            List<KeycloakRole> roles = new ArrayList<>();
            roles.add(role);

            // Assign role to user
            assignRoleToUser(
                    user.getId(),
                    clientId,
                    roles,
                    ACCESS_TOKEN
            );
        } else {
            System.out.println("User Creation Failed");
            throw new Exception(response.getBody());
        }
    }

    public TokenResponse getAdminAccessToken(String username,
                                             String password,
                                             String grantType,
                                             String refreshToken) throws Exception {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> requestBody = new LinkedMultiValueMap<>();
        requestBody.add("grant_type", grantType);
        requestBody.add("client_id", CLIENT_ID);
        requestBody.add("client_secret", CLIENT_SECRET);
        requestBody.add("scope", scope);

        if ("password".equals(grantType)) {
            requestBody.add("username", username);
            requestBody.add("password", password);
        } else if ("refresh_token".equals(grantType)) {
            requestBody.add("refresh_token", refreshToken);
        }

        HttpEntity<MultiValueMap<String, String>> requestEntity =
                new HttpEntity<>(requestBody, headers);

        ResponseEntity<TokenResponse> response = restTemplate.exchange(
                TOKEN_URL,
                HttpMethod.POST,
                requestEntity,
                TokenResponse.class
        );

        if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
            return response.getBody();
        }

        throw new Exception("Failed to get access token: " + response.getBody());
    }

    public KeycloakRole getRoleByName(String clientId,
                                      String token,
                                      String role) throws Exception {

        String url = KEYCLOAK_BASE_URL
                + "/admin/realms/master/clients/"
                + clientId + "/roles/" + role;

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Void> requestEntity = new HttpEntity<>(headers);

        ResponseEntity<KeycloakRole> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                requestEntity,
                KeycloakRole.class
        );

        return response.getBody();
    }

    public KeycloakUserDTO fetchFirstUserByUsername(String username,
                                                    String token) throws Exception {

        String url = KEYCLOAK_BASE_URL
                + "/admin/realms/master/users?username="
                + username;

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> requestEntity = new HttpEntity<>(headers);

        ResponseEntity<KeycloakUserDTO[]> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                requestEntity,
                KeycloakUserDTO[].class
        );

        KeycloakUserDTO[] users = response.getBody();

        if (users != null && users.length > 0) {
            return users[0];
        }

        throw new Exception("User not found with username " + username);
    }

    public void assignRoleToUser(String userId,
                                 String clientId,
                                 List<KeycloakRole> roles,
                                 String token) throws Exception {

        String url = KEYCLOAK_BASE_URL
                + "/admin/realms/master/users/"
                + userId + "/role-mappings/clients/"
                + clientId;

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<List<KeycloakRole>> requestEntity =
                new HttpEntity<>(roles, headers);

        try {
            restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    requestEntity,
                    String.class
            );
        } catch (Exception e) {
            throw new Exception("Failed to assign new role " + e.getMessage());
        }
    }

    public KeycloakUserDTO fetchUserProfileByJWT(String token) throws Exception {

        String url = KEYCLOAK_BASE_URL
                + "/realms/master/protocol/openid-connect/userinfo";

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", token);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> requestEntity = new HttpEntity<>(headers);

        try {
            ResponseEntity<KeycloakUserDTO> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    requestEntity,
                    KeycloakUserDTO.class
            );
            return response.getBody();
        } catch (Exception e) {
            throw new Exception("Failed to fetch user profile " + e.getMessage());
        }
    }
}
