-- Questions table for Ask Question (Masala) feature
CREATE TABLE questions (
    id BIGSERIAL PRIMARY KEY,
    user_id VARCHAR(255) NOT NULL,
    user_name VARCHAR(255) NOT NULL,
    question_text TEXT NOT NULL,
    answer_text TEXT,
    answered_by VARCHAR(255),
    status VARCHAR(50) NOT NULL DEFAULT 'PENDING',
    category VARCHAR(50) NOT NULL DEFAULT 'GENERAL',
    answered_at TIMESTAMP,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT chk_question_status CHECK (status IN ('PENDING', 'ANSWERED')),
    CONSTRAINT chk_question_category CHECK (category IN ('SALAT', 'FASTING', 'ZAKAT', 'HAJJ', 'AQEEDAH', 'QURAN', 'HADITH', 'FIQH', 'GENERAL'))
);

-- Indexes for questions
CREATE INDEX idx_questions_created_at ON questions(created_at DESC);
CREATE INDEX idx_questions_answered_at ON questions(answered_at DESC);
CREATE INDEX idx_questions_user_id ON questions(user_id);
CREATE INDEX idx_questions_status ON questions(status);
CREATE INDEX idx_questions_category ON questions(category);
CREATE INDEX idx_questions_status_created_at ON questions(status, created_at DESC);
CREATE INDEX idx_questions_status_category ON questions(status, category);
CREATE INDEX idx_questions_category_answered_at ON questions(category, answered_at DESC);
CREATE INDEX idx_questions_user_id_status ON questions(user_id, status);
