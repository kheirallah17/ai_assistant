package com.kheirallah.ai_assistant.document.repository;

import com.kheirallah.ai_assistant.document.entity.DocumentChunk;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentChunkRepository extends JpaRepository<DocumentChunk,Long> {

}
