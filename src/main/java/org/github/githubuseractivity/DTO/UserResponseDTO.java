package org.github.githubuseractivity.DTO;

public record UserResponseDTO(String login,Long id,String node_id,String avatar_url,String url,String html_url,
                              String followers_url,String following_url,String repos_url,String events_url,
                              String type,int public_repos,int followers,int following,String created_at,
                              String updated_at,int total_private_repos,int collaborators) {
    
}
