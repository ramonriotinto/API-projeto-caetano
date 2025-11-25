package com.example.projetoC.features.comments.service

import com.example.projetoC.features.comments.dto.CommentsResponse
import com.example.projetoC.features.comments.dto.CreateCommentsRequest
import com.example.projetoC.features.comments.dto.UpdateCommentsRequest
import com.example.projetoC.features.comments.entities.CommentsEntity
import com.example.projetoC.features.comments.exceptions.CommentsNotFoundException
import com.example.projetoC.features.comments.repository.CommentsRepository
import com.example.projetoC.features.users.service.IUserService
import com.example.projetoC.features.users.exceptions.AccessDeniedException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
class CommentsServiceImpl(
    private val commentRepository: CommentsRepository,
    private val userService: IUserService,
) : ICommentsService {

    override fun createComment(createCommentRequest: CreateCommentsRequest, currentUserLogin: String): CommentsResponse {
        val currentUser = userService.findByLogin(currentUserLogin)
            ?: throw IllegalArgumentException("Usuário não encontrado")

        val comment = CommentsEntity(
            description = createCommentRequest.description,
            date = LocalDateTime.now().toString(),
            user = currentUser,
        )

        val savedComment = commentRepository.save(comment)
        return savedComment.toResponse()
    }

    override fun findAllComments(): List<CommentsResponse> {
        return commentRepository.findAll().map { it.toResponse() }
    }

    override fun findCommentById(currentUserLogin: String, id: Long): CommentsResponse {
        val currentUser = userService.findByLogin(currentUserLogin)
            ?: throw IllegalArgumentException("Usuário não encontrado")

        val comment = commentRepository.findById(id)
            .orElseThrow { CommentsNotFoundException("Comentário não encontrado") }

        return comment.toResponse()
    }

    override fun updateComment(currentUserLogin: String, id: Long, updateRequest: UpdateCommentsRequest): CommentsResponse {
        val currentUser = userService.findByLogin(currentUserLogin)
            ?: throw IllegalArgumentException("Usuário não encontrado")

        val existingComment = commentRepository.findById(id)
            .orElseThrow { CommentsNotFoundException("Comentário não encontrado") }

        if (existingComment.user?.id != currentUser.id && !currentUser.superUser) {
            throw AccessDeniedException("Você não tem permissão para atualizar este comentário")
        }

        val updatedComment = existingComment.copy(
            description = updateRequest.description ?: existingComment.description
        )

        val savedComment = commentRepository.save(updatedComment)
        return savedComment.toResponse()
    }

    @Transactional
    override fun deleteComment(currentUserLogin: String, id: Long) {
        val currentUser = userService.findByLogin(currentUserLogin)
            ?: throw IllegalArgumentException("Usuário não encontrado")

        val comment = commentRepository.findById(id)
            .orElseThrow { CommentsNotFoundException("Comentário não encontrado") }

        if (comment.user?.id != currentUser.id && !currentUser.superUser) {
            throw AccessDeniedException("Você não tem permissão para deletar este comentário")
        }

        commentRepository.deleteById(id)
    }

    override fun findCommentsByUser(currentUserLogin: String, userId: Long): List<CommentsResponse> {
        val currentUser = userService.findByLogin(currentUserLogin)
            ?: throw IllegalArgumentException("Usuário não encontrado")

        if (currentUser.id != userId && !currentUser.superUser) {
            throw AccessDeniedException("Você não tem permissão para visualizar estes comentários")
        }

        return commentRepository.findByUserId(userId).map { it.toResponse() }
    }

    private fun CommentsEntity.toResponse(): CommentsResponse {
        return CommentsResponse(
            id = this.id,
            description = this.description,
            date = this.date,
            userId = this.user?.id,
            userName = this.user?.name,
        )
    }
}