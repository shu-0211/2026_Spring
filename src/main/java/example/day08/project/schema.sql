-- DB 설계 초안의 테이블·관계 설명. 이번 작업은 SQL 주석만 추가하며 DB에 실행하지 않습니다.
-- 사회적가치 경매 플랫폼 DB 초안 / 2026-09-17
-- 대상 버전: MySQL 8.0.46, InnoDB, utf8mb4
-- 신규 빈 DB에 1회 실행. 기존 테이블 삭제/덮어쓰기 없음.
-- 모든 DATETIME은 UTC로 저장. 각 애플리케이션 연결도 UTC 설정.
CREATE DATABASE IF NOT EXISTS social_value_auction
  CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE social_value_auction;
SET time_zone = '+00:00';

-- 회원과 관리자 계정의 공통 저장 구조. 비밀번호는 해시만 저장하도록 설계합니다.
CREATE TABLE users (
  id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  email VARCHAR(254) NOT NULL,
  password_hash VARCHAR(255) NOT NULL COMMENT '평문 금지; 애플리케이션에서 해시',
  display_name VARCHAR(100) NOT NULL,
  role VARCHAR(20) NOT NULL DEFAULT 'USER',
  created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
  updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
  PRIMARY KEY (id),
  UNIQUE KEY uq_users_email (email),
  CONSTRAINT ck_users_role CHECK (role IN ('USER','ADMIN'))
) ENGINE=InnoDB COMMENT='구매 회원과 관리자; 가입 항목 추가 확정 필요';

-- 제작 기관과 협약 상태. 최종 상태 목록은 정책 확정 후 통일해야 합니다.
CREATE TABLE organizations (
  id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  name VARCHAR(200) NOT NULL,
  description TEXT NULL,
  contact_email VARCHAR(254) NULL,
  contact_phone VARCHAR(30) NULL,
  agreement_status VARCHAR(50) NULL COMMENT '최종 상태 목록 미정; 미확정은 NULL',
  created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
  updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
  PRIMARY KEY (id),
  KEY ix_organizations_name (name),
  CONSTRAINT ck_org_no_review CHECK (
    agreement_status IS NULL OR agreement_status NOT IN ('검토중','UNDER_REVIEW')
  )
) ENGINE=InnoDB COMMENT='참여 기관; 협약 검토중 상태 제외';

-- 상품을 분류하는 평면 카테고리 목록입니다.
CREATE TABLE categories (
  id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL,
  display_order INT UNSIGNED NOT NULL DEFAULT 0,
  PRIMARY KEY (id),
  UNIQUE KEY uq_categories_name (name)
) ENGINE=InnoDB COMMENT='평면 카테고리 초안; 실제 분류 목록 미정';

-- 상품 설명과 제작 기관/분류 관계. 시작 가격은 auctions에서 관리합니다.
CREATE TABLE products (
  id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  organization_id BIGINT UNSIGNED NOT NULL,
  category_id BIGINT UNSIGNED NOT NULL,
  name VARCHAR(200) NOT NULL,
  description TEXT NULL,
  created_by BIGINT UNSIGNED NOT NULL COMMENT '상품 등록 관리자',
  created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
  updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
  PRIMARY KEY (id),
  KEY ix_products_org (organization_id, id),
  KEY ix_products_category (category_id, created_at, id),
  KEY ix_products_created (created_at, id),
  CONSTRAINT fk_products_org FOREIGN KEY (organization_id) REFERENCES organizations(id),
  CONSTRAINT fk_products_category FOREIGN KEY (category_id) REFERENCES categories(id),
  CONSTRAINT fk_products_creator FOREIGN KEY (created_by) REFERENCES users(id)
) ENGINE=InnoDB COMMENT='취약계층 생산 상품; 공개 여부/임시 저장 없음';

-- 이미지 파일 자체가 아닌 URL과 표시 순서를 보관합니다.
CREATE TABLE product_images (
  id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  product_id BIGINT UNSIGNED NOT NULL,
  image_url VARCHAR(2048) NOT NULL,
  alt_text VARCHAR(255) NULL,
  display_order INT UNSIGNED NOT NULL DEFAULT 0 COMMENT '가장 낮은 순서가 대표 이미지',
  created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
  PRIMARY KEY (id),
  UNIQUE KEY uq_product_image_order (product_id, display_order),
  CONSTRAINT fk_images_product FOREIGN KEY (product_id) REFERENCES products(id)
) ENGINE=InnoDB COMMENT='이미지 파일 대신 URL과 표시 순서 저장';

-- 상품별 경매 조건과 생명주기. 시각/입찰 시작 정책은 실제 API 구현 전에 대조해야 합니다.
CREATE TABLE auctions (
  id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  product_id BIGINT UNSIGNED NOT NULL,
  start_price BIGINT UNSIGNED NOT NULL COMMENT '원 단위 정수; UI의 시작 가격',
  starts_at DATETIME(6) NOT NULL,
  ends_at DATETIME(6) NOT NULL,
  lifecycle VARCHAR(20) NOT NULL DEFAULT 'ACTIVE'
    COMMENT 'ACTIVE=결과 미확정; 대기/진행/종료대기는 시간으로 계산',
  active_product_id BIGINT UNSIGNED GENERATED ALWAYS AS
    (CASE WHEN lifecycle = 'ACTIVE' THEN product_id ELSE NULL END) STORED,
  created_by BIGINT UNSIGNED NOT NULL,
  created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
  updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
  PRIMARY KEY (id),
  UNIQUE KEY uq_one_active_auction (active_product_id),
  KEY ix_auctions_product (product_id, id),
  KEY ix_auctions_closing (lifecycle, ends_at, id),
  KEY ix_auctions_starting (lifecycle, starts_at, id),
  CONSTRAINT fk_auctions_product FOREIGN KEY (product_id) REFERENCES products(id),
  CONSTRAINT fk_auctions_creator FOREIGN KEY (created_by) REFERENCES users(id),
  CONSTRAINT ck_auctions_price CHECK (start_price > 0),
  CONSTRAINT ck_auctions_period CHECK (ends_at > starts_at),
  CONSTRAINT ck_auctions_lifecycle CHECK (lifecycle IN ('ACTIVE','CLOSED','CANCELLED'))
) ENGINE=InnoDB COMMENT='가격은 상품이 아닌 경매 소유; 입찰 단위는 1000원 상수';

-- 입찰 이력과 중복 요청 식별자. 최고가·마감 검증은 서버 트랜잭션 책임입니다.
CREATE TABLE bids (
  id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  auction_id BIGINT UNSIGNED NOT NULL,
  bidder_id BIGINT UNSIGNED NOT NULL,
  amount BIGINT UNSIGNED NOT NULL COMMENT '원 단위 정수',
  request_key CHAR(36) CHARACTER SET ascii COLLATE ascii_bin NOT NULL
    COMMENT '클라이언트 요청 UUID; 재시도는 같은 키 사용',
  created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
  PRIMARY KEY (id),
  UNIQUE KEY uq_bid_request (bidder_id, request_key),
  UNIQUE KEY uq_bid_auction_amount (auction_id, amount),
  UNIQUE KEY uq_bid_result_reference (id, auction_id, bidder_id, amount),
  KEY ix_bids_auction_time (auction_id, created_at, id),
  KEY ix_bids_member_time (bidder_id, created_at, id),
  CONSTRAINT fk_bids_auction FOREIGN KEY (auction_id) REFERENCES auctions(id),
  CONSTRAINT fk_bids_user FOREIGN KEY (bidder_id) REFERENCES users(id),
  CONSTRAINT ck_bids_amount CHECK (amount > 0)
) ENGINE=InnoDB COMMENT='성공한 유효 입찰만 저장; 갱신/삭제 대신 이력 보존';

-- 종료 결과와 낙찰 입찰 참조를 보존합니다. 이 테이블 정의만으로 낙찰이 자동 실행되지는 않습니다.
CREATE TABLE auction_results (
  auction_id BIGINT UNSIGNED NOT NULL,
  outcome VARCHAR(20) NOT NULL,
  winning_bid_id BIGINT UNSIGNED NULL,
  winner_id BIGINT UNSIGNED NULL,
  final_price BIGINT UNSIGNED NULL,
  finalized_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
  PRIMARY KEY (auction_id),
  CONSTRAINT fk_results_auction FOREIGN KEY (auction_id) REFERENCES auctions(id),
  CONSTRAINT fk_results_winning_bid
    FOREIGN KEY (winning_bid_id, auction_id, winner_id, final_price)
    REFERENCES bids(id, auction_id, bidder_id, amount),
  CONSTRAINT ck_results_shape CHECK (
    (outcome = 'SOLD' AND winning_bid_id IS NOT NULL AND winner_id IS NOT NULL
     AND final_price IS NOT NULL AND final_price > 0)
    OR
    (outcome = 'UNSOLD' AND winning_bid_id IS NULL AND winner_id IS NULL
     AND final_price IS NULL)
  )
) ENGINE=InnoDB COMMENT='경매당 결과 하나; 최고 입찰 여부는 종료 트랜잭션에서 검증';

-- 경매 운영 이벤트와 부가 정보를 기록하는 구조입니다.
CREATE TABLE auction_logs (
  id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  auction_id BIGINT UNSIGNED NOT NULL,
  actor_user_id BIGINT UNSIGNED NULL COMMENT '시스템 처리이면 NULL',
  event_type VARCHAR(50) NOT NULL COMMENT '이벤트 목록은 상세 설계에서 확정',
  details JSON NULL COMMENT '비밀번호/토큰/불필요한 개인정보 기록 금지',
  created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
  PRIMARY KEY (id),
  KEY ix_logs_auction_time (auction_id, created_at, id),
  KEY ix_logs_event_time (event_type, created_at, id),
  CONSTRAINT fk_logs_auction FOREIGN KEY (auction_id) REFERENCES auctions(id),
  CONSTRAINT fk_logs_actor FOREIGN KEY (actor_user_id) REFERENCES users(id)
) ENGINE=InnoDB COMMENT='추가 전용 경매 운영 이력; 보관 정책 미정';

-- 화면용 파생 정보: 중복 저장 없이 한 쿼리에서 조회
-- 목록용 현재가·상태·남은 시간을 조회 시 계산합니다. 시간 갱신을 클라이언트에 전송하는 기능은 아닙니다.
CREATE VIEW v_auction_cards AS
SELECT a.id AS auction_id, p.id AS product_id, p.name AS product_name,
       p.category_id, o.id AS organization_id, o.name AS seller_name,
       a.start_price, COALESCE(b.current_price, a.start_price) AS current_price,
       COALESCE(b.bid_count, 0) AS bid_count,
       a.starts_at, a.ends_at, p.created_at AS product_created_at,
       CASE
         WHEN a.lifecycle = 'CANCELLED' THEN 'CANCELLED'
         WHEN a.lifecycle = 'CLOSED' THEN 'CLOSED'
         WHEN UTC_TIMESTAMP(6) < a.starts_at THEN 'WAITING'
         WHEN UTC_TIMESTAMP(6) >= a.ends_at THEN 'ENDED_PENDING'
         ELSE 'RUNNING'
       END AS display_status,
       CASE WHEN a.lifecycle = 'ACTIVE'
                  AND a.starts_at <= UTC_TIMESTAMP(6)
                  AND a.ends_at > UTC_TIMESTAMP(6)
                  AND a.ends_at <= UTC_TIMESTAMP(6) + INTERVAL 3 HOUR
            THEN 1 ELSE 0 END AS is_closing_soon,
       GREATEST(0, TIMESTAMPDIFF(SECOND, UTC_TIMESTAMP(6), a.ends_at)) AS remaining_seconds,
       (SELECT pi.image_url FROM product_images pi WHERE pi.product_id = p.id
        ORDER BY pi.display_order LIMIT 1) AS thumbnail_url
FROM auctions a
JOIN products p ON p.id = a.product_id
JOIN organizations o ON o.id = p.organization_id
LEFT JOIN (
  SELECT auction_id, MAX(amount) AS current_price, COUNT(*) AS bid_count
  FROM bids GROUP BY auction_id
) b ON b.auction_id = a.id;
