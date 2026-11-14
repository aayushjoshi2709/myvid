package com.github.aayushjoshi2709.commentservice.entity;


import com.github.aayushjoshi2709.commentservice.entity.common.Common;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.UUID;


@Entity
@Table(name="comments")
@Data
public class Comment extends Common {
    @Column(name="comment", length=500, nullable = false)
    private String comment;

    @Column(name="userId")
    private UUID userId;

    @Column(name="videoId")
    private UUID videoId;

    @Column(name="parentCommentId")
    private UUID parentCommentId;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private User userDetails;

    @Column(name= "likeCount", nullable = false)
    private Integer LikeCount = 0;
}
