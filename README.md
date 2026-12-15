# Devlog

Vue 3와 Spring Boot를 활용한 개발 블로그형 게시판 프로젝트입니다.

## 프로젝트 구조

```text
devlog/
├── board-project/    # Frontend
└── devlog-api/       # Backend
```

## 기술 스택

### Frontend

- Vue 3
- Vue Router
- Vite
- Tailwind CSS
- AG Grid
- Axios

### Backend

- Java 17
- Spring Boot
- MyBatis
- MySQL
- Gradle
- BCrypt
- Session

## 주요 기능

- 회원가입
- 로그인 / 로그아웃
- 세션 기반 인증
- 게시글 작성 / 조회 / 수정 / 삭제
- 게시글 카테고리 분류
- 게시글 검색
- 댓글 작성 / 수정 / 삭제
- 작성자 권한 확인
- 게시글 페이지네이션
- 다크 모드

## 실행 방법

### Frontend

```bash
cd board-project
npm install
npm run dev
```

### Backend

```bash
cd devlog-api
gradlew bootRun
```

## 프로젝트 구성

Frontend와 Backend를 분리하여 구성했습니다.

- `board-project`: 사용자 화면 및 API 요청 처리
- `devlog-api`: REST API, 인증, 게시글 및 댓글 비즈니스 로직 처리