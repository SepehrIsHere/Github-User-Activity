package org.github.githubuseractivity.constants;

import lombok.Getter;
import org.springframework.stereotype.Component;

@Getter
@Component
public class GithubURLs {
    private final String BASE_URL = "https://api.github.com/";
    private final String LOGIN_BY_TOKEN = BASE_URL + "user";
    private final String LOGIN_BY_USERNAME = BASE_URL + "users/{username}}";
    private final String FIND_USER_FOLLOWERS = LOGIN_BY_USERNAME + "/followers";
    private final String FIND_USER_FOLLOWING = LOGIN_BY_USERNAME + "/following";
    private final String FIND_USER_REPOS = LOGIN_BY_USERNAME + "/repos";
    private final String REPO_DETAILS = BASE_URL + "repos/{owner}/{repo}";
    private final String REPO_CONTRIBUTORS = BASE_URL + "{owner}/{repo}/contributors";
    private final String REPO_BRANCHES = BASE_URL + "/repos/{owner}/{repo}/branches";

}
