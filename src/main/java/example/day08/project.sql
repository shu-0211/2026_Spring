-- =========================================================
-- 이음옥션 DB
-- MySQL 8.x 기준
-- =========================================================

CREATE DATABASE IF NOT EXISTS mydb0921

USE mydb0921;

CREATE DATABASE IF NOT EXISTS ieum_auction
    DEFAULT CHARACTER SET utf8mb4
    COLLATE utf8mb4_0900_ai_ci;

USE ieum_auction;


-- =========================================================
-- 1. 카테고리
-- 카테고리번호(PK), 카테고리명
-- =========================================================

CREATE TABLE category (
    category_id BIGINT UNSIGNED AUTO_INCREMENT,
    category_name VARCHAR(100) NOT NULL,

    CONSTRAINT pk_category
        PRIMARY KEY (category_id)
);


-- =========================================================
-- 2. 기관카테고리
-- 기관카테고리번호(PK), 기관유형
-- =========================================================

CREATE TABLE organization_category (
    organization_category_id BIGINT UNSIGNED AUTO_INCREMENT,
    organization_type VARCHAR(100) NOT NULL,

    CONSTRAINT pk_organization_category
        PRIMARY KEY (organization_category_id)
);


-- =========================================================
-- 3. 기관
-- 기관번호(PK)
-- 기관카테고리번호(FK)
-- 기관명
-- 협약일
-- 협약상태
-- 등록상품갯수
-- 사업자등록번호
-- 누적낙찰갯수
-- =========================================================

CREATE TABLE organization (
    organization_id BIGINT UNSIGNED AUTO_INCREMENT,
    organization_category_id BIGINT UNSIGNED NOT NULL,

    organization_name VARCHAR(150) NOT NULL,

    agreement_date DATE,

    agreement_status VARCHAR(20) NOT NULL,

    product_count INT UNSIGNED NOT NULL DEFAULT 0,

    business_registration_number VARCHAR(20) NOT NULL,

    successful_bid_count INT UNSIGNED NOT NULL DEFAULT 0,

    CONSTRAINT pk_organization
        PRIMARY KEY (organization_id),

    CONSTRAINT fk_organization_category
        FOREIGN KEY (organization_category_id)
        REFERENCES organization_category(organization_category_id)
);


-- =========================================================
-- 4. 협력기관
-- 협력기관번호(PK)
-- 기관번호(FK)
-- 기관소개
-- 협약정보(비고)
-- 협약서파일
-- 기관이미지
-- =========================================================

CREATE TABLE partner_organization (
    partner_organization_id BIGINT UNSIGNED AUTO_INCREMENT,
    organization_id BIGINT UNSIGNED NOT NULL,

    introduction TEXT,

    agreement_note TEXT,

    agreement_file VARCHAR(500),

    organization_image VARCHAR(500),

    CONSTRAINT pk_partner_organization
        PRIMARY KEY (partner_organization_id),

    CONSTRAINT fk_partner_organization
        FOREIGN KEY (organization_id)
        REFERENCES organization(organization_id)
);


-- =========================================================
-- 5. 협력기관관리 (담당자)
-- 협력기관관리번호(PK)
-- 협력기관번호(FK)
-- 담당자명
-- 직함
-- 이메일
-- 연락처
-- =========================================================

CREATE TABLE partner_manager (
    partner_manager_id BIGINT UNSIGNED AUTO_INCREMENT,
    partner_organization_id BIGINT UNSIGNED NOT NULL,

    manager_name VARCHAR(50) NOT NULL,

    position VARCHAR(50),

    email VARCHAR(254),

    phone VARCHAR(30),

    CONSTRAINT pk_partner_manager
        PRIMARY KEY (partner_manager_id),

    CONSTRAINT fk_partner_manager_organization
        FOREIGN KEY (partner_organization_id)
        REFERENCES partner_organization(partner_organization_id)
);


-- =========================================================
-- 6. 회원
-- 회원번호(PK)
-- 아이디
-- 비밀번호
-- 사용자명
-- 이메일
-- 사용자/관리자 여부
-- 계정활성화 여부
-- 최근수정시간
-- 계정생성시간
-- 로그인실패횟수
-- 계정잠금시간
-- 계정상태
-- =========================================================

CREATE TABLE member (
    member_id BIGINT UNSIGNED AUTO_INCREMENT,

    login_id VARCHAR(50) NOT NULL,

    password VARCHAR(255) NOT NULL
        COMMENT '평문 비밀번호 저장 금지. BCrypt 등의 해시값 저장',

    user_name VARCHAR(50) NOT NULL,

    email VARCHAR(254) NOT NULL,

    role VARCHAR(20) NOT NULL DEFAULT 'USER'
        COMMENT 'USER 또는 ADMIN',

    is_active BOOLEAN NOT NULL DEFAULT TRUE,

    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    login_fail_count INT UNSIGNED NOT NULL DEFAULT 0,

    locked_at DATETIME NULL,

    account_status VARCHAR(20) NOT NULL DEFAULT 'NORMAL'
        COMMENT 'NORMAL, SUSPENDED, LOCKED, WITHDRAWN',

    CONSTRAINT pk_member
        PRIMARY KEY (member_id),

    CONSTRAINT uk_member_login_id
        UNIQUE (login_id),

    CONSTRAINT uk_member_email
        UNIQUE (email)
);


-- =========================================================
-- 7. 상품
-- 상품번호(PK)
-- 기관번호(FK)
-- 카테고리번호(FK)
-- 상품명
-- 상품상태
-- 시작가
-- 최종낙찰가
-- 상품등록일
-- 최종수정일
-- =========================================================

CREATE TABLE product (
    product_id BIGINT UNSIGNED AUTO_INCREMENT,

    organization_id BIGINT UNSIGNED NOT NULL,

    category_id BIGINT UNSIGNED NOT NULL,

    product_name VARCHAR(200) NOT NULL,

    product_status VARCHAR(20) NOT NULL,

    starting_price BIGINT UNSIGNED NOT NULL,

    final_bid_price BIGINT UNSIGNED NULL,

    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT pk_product
        PRIMARY KEY (product_id),

    CONSTRAINT fk_product_organization
        FOREIGN KEY (organization_id)
        REFERENCES organization(organization_id),

    CONSTRAINT fk_product_category
        FOREIGN KEY (category_id)
        REFERENCES category(category_id)
);


-- =========================================================
-- 8. 상품이미지
-- 상품이미지번호(PK)
-- 상품번호(FK)
-- 대표이미지
-- 이미지1
-- 이미지2
-- 이미지3
-- 이미지4
-- =========================================================

CREATE TABLE product_image (
    product_image_id BIGINT UNSIGNED AUTO_INCREMENT,

    product_id BIGINT UNSIGNED NOT NULL,

    main_image VARCHAR(500) NOT NULL,

    image1 VARCHAR(500),

    image2 VARCHAR(500),

    image3 VARCHAR(500),

    image4 VARCHAR(500),

    CONSTRAINT pk_product_image
        PRIMARY KEY (product_image_id),

    CONSTRAINT fk_product_image_product
        FOREIGN KEY (product_id)
        REFERENCES product(product_id)
);


-- =========================================================
-- 9. 상품설명
-- 상품설명번호(PK)
-- 상품번호(FK)
-- 간단한 상품설명
-- 상세설명
-- 상품제작배경
-- =========================================================

CREATE TABLE product_description (
    product_description_id BIGINT UNSIGNED AUTO_INCREMENT,

    product_id BIGINT UNSIGNED NOT NULL,

    short_description VARCHAR(500),

    detail_description TEXT,

    production_background TEXT,

    CONSTRAINT pk_product_description
        PRIMARY KEY (product_description_id),

    CONSTRAINT fk_product_description_product
        FOREIGN KEY (product_id)
        REFERENCES product(product_id)
);


-- =========================================================
-- 10. 경매
-- 경매번호(PK)
-- 상품번호(FK)
-- 경매시작시간
-- 낙찰확정시간
-- 종료시간
-- 상태(진행중 / 종료)
-- =========================================================

CREATE TABLE auction (
    auction_id BIGINT UNSIGNED AUTO_INCREMENT,

    product_id BIGINT UNSIGNED NOT NULL,

    start_time DATETIME NULL,

    confirmed_at DATETIME NULL,

    end_time DATETIME NULL,

    auction_status VARCHAR(20) NOT NULL DEFAULT 'PROGRESS'
        COMMENT 'PROGRESS 또는 END',

    CONSTRAINT pk_auction
        PRIMARY KEY (auction_id),

    CONSTRAINT fk_auction_product
        FOREIGN KEY (product_id)
        REFERENCES product(product_id)
);


-- =========================================================
-- 11. 입찰기록
-- 입찰번호(PK)
-- 경매번호(FK)
-- 입찰회원번호(FK)
-- 입찰금액
-- 입찰주문시간
-- =========================================================

CREATE TABLE bid (
    bid_id BIGINT UNSIGNED AUTO_INCREMENT,

    auction_id BIGINT UNSIGNED NOT NULL,

    member_id BIGINT UNSIGNED NOT NULL,

    bid_amount BIGINT UNSIGNED NOT NULL,

    bid_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT pk_bid
        PRIMARY KEY (bid_id),

    CONSTRAINT fk_bid_auction
        FOREIGN KEY (auction_id)
        REFERENCES auction(auction_id),

    CONSTRAINT fk_bid_member
        FOREIGN KEY (member_id)
        REFERENCES member(member_id)
);/