package com.example.projetoC.features.comments.service

import com.example.projetoC.features.comments.dto.CommentsResponse
import com.example.projetoC.features.comments.dto.CreateCommentsRequest
import com.example.projetoC.features.comments.dto.UpdateCommentsRequest

interface ICommentsService {
    fun createComment(createCommentRequest: CreateCommentsRequest, currentUserLogin: String): CommentsResponse

    fun findAllComments(): List<CommentsResponse>

    fun findCommentById(currentUserLogin: String, id: Long): CommentsResponse

    fun updateComment(currentUserLogin: String, id: Long, updateRequest: UpdateCommentsRequest): CommentsResponse

    fun deleteComment(currentUserLogin: String, id: Long)

    fun findCommentsByUser(currentUserLogin: String, userId: Long): List<CommentsResponse>
}