package com.kheirallah.ai_assistant.document.repository;

import com.kheirallah.ai_assistant.document.entity.Document;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentRepository extends JpaRepository<Document,Long> {

}
