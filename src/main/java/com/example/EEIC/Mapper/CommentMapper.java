package com.example.EEIC.Mapper;

import com.example.EEIC.Dtos.CommentResponse;
import com.example.EEIC.Dtos.ReplyResponse;
import com.example.EEIC.Entities.Comment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CommentMapper {

    @Mapping(target = "user", expression = "java(comment.getUser().getName())")
    ReplyResponse toReplyResponse(Comment comment);
    @Mapping(target = "commentUser",expression = "java(comment.getUser().getName())")
    @Mapping(target = "parentCommentId",expression = "java(comment.getParentComment() != null ? comment.getParentComment().getCommentId() : null)")
    CommentResponse toCommentResponse(Comment comment);
}
