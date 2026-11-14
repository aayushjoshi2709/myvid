package com.github.aayushjoshi2709.commentservice.service;

import com.github.aayushjoshi2709.commentservice.dto.CreateCommentDto;
import com.github.aayushjoshi2709.commentservice.dto.GetCommentDto;
import com.github.aayushjoshi2709.commentservice.dto.UpdateCommentDto;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.UUID;

public interface CommentService {
    public GetCommentDto findById(@PathVariable UUID id);

    public Page<GetCommentDto> findAll(UUID videoId, UUID parentCommentId, Integer size, Integer page);

    public GetCommentDto create(CreateCommentDto createCommentDto);

    public GetCommentDto update(UUID id, UpdateCommentDto updateCommentDto);

    public void delete(UUID id);
}
