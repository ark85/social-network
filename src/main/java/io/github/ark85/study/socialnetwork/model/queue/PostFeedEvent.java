package io.github.ark85.study.socialnetwork.model.queue;

import io.github.ark85.study.socialnetwork.model.Post;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PostFeedEvent {
    private UUID userId;
    private Post post;
}
