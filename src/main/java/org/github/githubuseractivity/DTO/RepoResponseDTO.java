package org.github.githubuseractivity.DTO;

public record RepoResponseDTO(String id, String name, String full_name, boolean isPrivate, String html_url,
                              String description
        , String collaborators_url, String git_url, String ssh_url, String clone_url) {
}
