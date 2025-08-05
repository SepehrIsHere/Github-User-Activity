package org.github.githubuseractivity.service;

import lombok.RequiredArgsConstructor;
import org.github.githubuseractivity.DTO.RepoResponseDTO;
import org.github.githubuseractivity.DTO.UserResponseDTO;
import org.github.githubuseractivity.constants.GithubURLs;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
@RequiredArgsConstructor
public class GithubRestService {
    @Value("${github.header.name}")
    private String headerName;
    @Value("${github.header.version}")
    private String headerVersion;
    private final RestTemplate restTemplate;
    private final GithubURLs urls;

    public UserResponseDTO login(String userToken) {
        HttpHeaders headers = getBasicHeaders();
        headers.set("Authorization", "Bearer " + userToken);
        HttpEntity<String> entity = new HttpEntity<>(headers);
        UserResponseDTO response = doExchange(urls.getLOGIN_BY_TOKEN(), HttpMethod.GET, entity, UserResponseDTO.class);
        if (Objects.isNull(response)) {
            throw new NullPointerException("response is null");
        } else
            return response;
    }

    public UserResponseDTO getUserByUsername(String username) {
        HttpHeaders headers = getBasicHeaders();
        HttpEntity<String> entity = new HttpEntity<>(headers);
        UserResponseDTO response = restTemplate.exchange(urls.getLOGIN_BY_USERNAME(), HttpMethod.GET, entity, UserResponseDTO.class, Map.of("username", username)).getBody();
        return isNull(response);
    }

    public List<UserResponseDTO> getFollowers(String username) {
        HttpHeaders header = getBasicHeaders();
        HttpEntity<String> entity = new HttpEntity<>(header);
        List<UserResponseDTO> response = Collections.singletonList(restTemplate.exchange(urls.getFIND_USER_FOLLOWERS(), HttpMethod.GET, entity, UserResponseDTO.class, Map.of("username", username)).getBody());
        if (Objects.isNull(response)) {
            throw new NullPointerException("response is null");
        } else {
            return response;
        }
    }

    public List<UserResponseDTO> getFollowing(String username) {
        HttpHeaders header = getBasicHeaders();
        HttpEntity<String> entity = new HttpEntity<>(header);
        List<UserResponseDTO> response = Collections.singletonList(restTemplate.exchange(urls.getFIND_USER_FOLLOWING(), HttpMethod.GET, entity, UserResponseDTO.class, Map.of("username", username)).getBody());
        if (Objects.isNull(response)) {
            throw new NullPointerException("response is null");
        } else {
            return response;
        }
    }

    public List<RepoResponseDTO> getUserRepos(String username) {
        HttpHeaders header = getBasicHeaders();
        HttpEntity<String> entity = new HttpEntity<>(header);
        List<RepoResponseDTO> response = Collections.singletonList(restTemplate.exchange(urls.getFIND_USER_FOLLOWING(), HttpMethod.GET, entity, RepoResponseDTO.class, Map.of("username", username)).getBody());
        if (Objects.isNull(response)) {
            throw new NullPointerException("response is null");
        } else {
            return response;
        }
    }

    public RepoResponseDTO getDetailsOnRepo(String username, String repo) {
        HttpHeaders header = getBasicHeaders();
        HttpEntity<String> entity = new HttpEntity<>(header);
        RepoResponseDTO response = restTemplate.exchange(urls.getREPO_DETAILS(), HttpMethod.GET, entity, RepoResponseDTO.class, Map.of("username", username, "repo", repo)).getBody();
        if (Objects.isNull(response)) {
            throw new NullPointerException("response is null");
        } else {
            return response;
        }
    }



    private HttpHeaders getBasicHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(headerName, headerVersion);
        return headers;
    }

    private <T> T doExchange(String url, HttpMethod httpMethod, HttpEntity<?> entity, Class<T> responseType) {
        return restTemplate.exchange(url, httpMethod, entity, responseType).getBody();
    }

    private UserResponseDTO isNull(UserResponseDTO response) {
        if (Objects.isNull(response)) {
            throw new NullPointerException("object is null");
        } else {
            return response;
        }
    }
}
