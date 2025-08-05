package org.github.githubuseractivity;

import lombok.RequiredArgsConstructor;
import org.github.githubuseractivity.service.GithubRestService;
import org.github.githubuseractivity.service.UserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@RequiredArgsConstructor
public class GithubuseractivityApplication {
    public static void main(String[] args) {
        SpringApplication.run(GithubuseractivityApplication.class, args);
    }
}
