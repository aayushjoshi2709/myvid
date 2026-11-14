package com.github.aayushjoshi2709.commentservice.dto;

import java.util.UUID;

public record CreateCommentDto(UUID videoId, UUID parentCommentId, String comment) {
}
