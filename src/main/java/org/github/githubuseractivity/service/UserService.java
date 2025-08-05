package org.github.githubuseractivity.service;

import lombok.RequiredArgsConstructor;
import org.github.githubuseractivity.DTO.RepoResponseDTO;
import org.github.githubuseractivity.DTO.UserLoginDTO;
import org.github.githubuseractivity.DTO.UserResponseDTO;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final GithubRestService githubService;

    public UserResponseDTO login(UserLoginDTO loginDTO) {
        isNull(loginDTO.userToken());
        return githubService.login(loginDTO.userToken());
    }

    public UserResponseDTO findByUserName(UserLoginDTO loginDTO) {
        isNull(loginDTO.username());
        return githubService.getUserByUsername(loginDTO.username());
    }

    public List<UserResponseDTO> findUserFollowers(UserLoginDTO loginDTO) {
        isNull(loginDTO.username());
        return githubService.getFollowers(loginDTO.username());
    }

    public List<UserResponseDTO> findUserFollowing(UserLoginDTO loginDTO) {
        isNull(loginDTO.username());
        return githubService.getFollowing(loginDTO.username());
    }

    public List<RepoResponseDTO> findUserRepos(UserLoginDTO loginDTO) {
        isNull(loginDTO.username());
        return githubService.getUserRepos(loginDTO.username());
    }

    private void isNull(String str) {
        if (!StringUtils.hasLength(str)) {
            throw new NullPointerException("input is empty or null");
        }
    }

}
