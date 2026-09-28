# 사회적가치 경매 플랫폼 DB 설계 초안

작성: 2026-09-17
저장 위치: 바탕화면/정규프로젝트1/DB
기준: 9월 17일 회의, 사용자·관리자 와이어프레임, 승인한 9개 테이블 구성

## 목적과 구현 상태

사회적 약자·취약계층이 직접 만든 상품을 경매로 판매하여 판로 확대와 자립을 지원한다.
schema.sql은 사용자가 지정한 MySQL 8.0.46을 대상으로 한 신규 DB 생성 스크립트다.
DB 접속 정보와 MySQL 실행 환경이 없어 실제 서버에 적용하지 않았다.
정적 구조 점검만 수행했으며 MySQL 실행·동시성 테스트는 별도로 필요하다.
기존 파일을 이동하거나 삭제하지 않았다. 앞으로 프로젝트 산출물은 바탕화면의 정규프로젝트1에 저장한다.

## 파일 사용법

1. MySQL의 새 개발 환경에서 schema.sql을 실행한다.
2. queries.sql로 화면용 조회 형태를 확인한다.
3. 이미 테이블이 있는 환경에서는 재실행하지 말고 별도 마이그레이션을 작성한다.
4. 생성 스크립트는 테이블을 삭제하지 않는다. MySQL DDL 전체가 한 트랜잭션으로 롤백되지는 않으므로 실패 시 생성 상태를 확인한다.
5. DB 관리자 계정으로 초기 생성하고 앱에서는 필요한 최소 권한 계정을 사용한다.
6. 모든 DB 연결의 time_zone을 +00:00으로 설정한다. 입력 일시는 UTC로 변환하고 한국 화면에서 Asia/Seoul로 표시한다.

## 테이블과 주요 컬럼

| 테이블 | 주요 컬럼 | 역할 |
|---|---|---|
| users | id, email, password_hash, display_name, role | 회원·관리자 로그인 |
| organizations | id, name, description, contact_email, contact_phone, agreement_status | 기관·협약 정보 |
| categories | id, name, display_order | 상품 카테고리 |
| products | id, organization_id, category_id, name, description, created_by | 생산 상품 정보 |
| product_images | id, product_id, image_url, alt_text, display_order | 상품 이미지와 대표 이미지 순서 |
| auctions | id, product_id, start_price, starts_at, ends_at, lifecycle, created_by | 경매 조건과 처리 상태 |
| bids | id, auction_id, bidder_id, amount, request_key | 성공한 입찰 이력 |
| auction_results | auction_id, outcome, winning_bid_id, winner_id, final_price | 낙찰·유찰 결과 |
| auction_logs | id, auction_id, actor_user_id, event_type, details | 경매 운영 로그 |

생성·변경 시각과 보조 인덱스는 SQL에 포함했다.
관리자 등록 여부는 외래키만으로 보장되지 않는다. 상품·경매 등록 API에서 role=ADMIN을 검증해야 한다.

## 관계

- 기관 1 : N 상품
- 카테고리 1 : N 상품
- 상품 1 : N 이미지
- 상품 1 : N 경매 이력
- 상품 하나당 결과 미확정 ACTIVE 경매는 최대 하나
- 경매 1 : N 입찰
- 회원 1 : N 입찰
- 경매 1 : 0..1 결과
- 낙찰 결과는 같은 경매의 같은 입찰자·금액을 가진 입찰을 참조
- 경매 1 : N 로그

물리 삭제는 외래키로 제한한다. 사용자·기관·입찰 기록을 연쇄 삭제하지 않는다.
회원 탈퇴·개인정보 보존 정책은 미정이므로 삭제 기능을 임의 구현하지 않았다.

## 회의 결과 반영

- 시작 가격은 auctions.start_price 한 곳에서만 저장한다.
  UI에서는 상품 등록 폼에서 입력하되 상품·이미지·경매 생성은 하나의 트랜잭션으로 처리한다.
- 최소 입찰 단위는 1,000원 상수다. 변경 가능한 설정 컬럼을 만들지 않았다.
- 최초 금액과 호가 계산 방식은 미확정이다.
  따라서 amount % 1000 = 0 같은 절대 금액 조건을 임의로 강제하지 않았다.
  정책 확정 후 서버가 현재가와 시작가를 기준으로 1,000원 단위 조건을 검증한다.
- 마감 임박은 진행 중이며 종료까지 3시간 이하인 경우다. 종료 시각에는 제외한다.
- current_price는 유효 입찰 최대 금액, 입찰이 없으면 start_price다.
- bid_count는 성공한 입찰 레코드 수다.
- 공개 여부, 임시 저장, 가격 범위 필터용 별도 설정은 없다.
- 기관 협약 상태의 검토중은 금지한다. 나머지 상태 목록은 미정이라 NULL을 허용한다.
- 기관 상세와 수정은 같은 organizations를 조회·수정하는 API로 구성한다.
- 검색·마이페이지·정렬·탈퇴·입찰 하단 전용 기능은 추가하지 않았다.
- 추천 상품은 선정 로직이 미정이므로 수동 추천 플래그나 확정되지 않은 점수 컬럼을 넣지 않았다.
- 결제·배송·정산·생산자 개인정보 테이블은 이번 범위에 없다.

## 저장 상태와 화면 상태

auctions.lifecycle는 설계 제안 코드다.
- ACTIVE: 경매 결과 미확정. 시작 전과 진행 중, 종료 후 처리 대기를 포함한다.
- CLOSED: 결과 확정.
- CANCELLED: 운영상 취소. 취소 조건은 미확정이며 UI 기능 확정을 뜻하지 않는다.

v_auction_cards는 ACTIVE 경매를 UTC 시각과 비교해 WAITING, RUNNING, ENDED_PENDING으로 구분한다.
실제 종료 후 스케줄러가 늦어져도 입찰 검증은 ends_at으로 즉시 차단한다.
CLOSED와 결과 저장의 원자성은 서버 트랜잭션에서 보장한다.

## 안전한 입찰 처리 순서 — 서버 구현 필수

DB 테이블만으로 실시간 갱신·동시 입찰 정책이 완성되지는 않는다.

1. 로그인 세션에서 회원 ID를 얻는다. 클라이언트가 보낸 bidder_id를 신뢰하지 않는다.
2. 트랜잭션 시작.
3. SELECT ... FROM auctions WHERE id = ? FOR UPDATE 로 경매 행 잠금.
4. 기존 bidder_id + request_key가 있으면 auction_id와 amount가 일치하는지 확인한다.
   동일 요청이면 기존 성공 결과를 반환하고, 다른 내용이면 충돌 오류를 반환한다.
5. 잠금을 얻은 뒤 새 SQL 문에서 UTC_TIMESTAMP(6)를 조회한다.
   잠금 대기 전 시각을 재사용하면 마감 후 입찰이 들어갈 수 있다.
6. lifecycle=ACTIVE 및 starts_at <= 현재시각 < ends_at 확인.
7. 최고 입찰을 잠금 읽기로 조회한다:
   SELECT id, amount FROM bids WHERE auction_id=? ORDER BY amount DESC LIMIT 1 FOR UPDATE
   경매 행을 먼저 잠그는 순서를 모든 입찰·종료·취소 처리에서 통일한다.
8. 최초 입찰/최소 증가 금액 정책과 금액 범위 검증.
9. bids 삽입과 필요한 성공 로그 저장을 동일 트랜잭션으로 수행.
10. COMMIT 후 실시간 알림 전달. 화면은 재접속 시 DB 상태를 다시 조회한다.

성공 입찰은 추가 전용으로 다룬다. 롤백된 실패 로그가 필요하면 실패 이후 별도 기록하며 개인정보를 최소화한다.
유니크 키는 중복을 막지만 최고가·시간·권한 검증을 대신하지 않는다.
동시성 정책의 시간 기준은 잠금 획득 후 입찰 검증 시각으로 제안하며 팀 확인이 필요하다.

## 경매 종료 처리 — 서버 구현 필수

1. 경매 행 FOR UPDATE.
2. ACTIVE이며 현재 UTC 시각이 ends_at 이상인지 확인.
3. 결과가 이미 있으면 기존 결과를 반환.
4. 최신 최고 입찰을 잠금 읽기로 조회.
5. 입찰이 있으면 SOLD + winning_bid_id/winner_id/final_price,
   없으면 UNSOLD + 세 필드 NULL 저장. 이 낙찰 정책은 설계 제안이다.
6. lifecycle=CLOSED와 종료 로그를 같은 트랜잭션으로 반영하고 COMMIT.

복합 외래키는 다른 경매·다른 회원·다른 금액의 입찰을 결과로 연결하는 오류를 막는다.
최고 입찰 선택과 무입찰 유찰 조건까지 DB CHECK가 검증하지는 않는다.
낙찰 결과 화면의 1차 포함 여부는 별도지만 결과 보존 구조는 준비한다.

## 설계 가정 — 확정 정책과 구분

- 기관 하나에 여러 상품이 연결되고 상품은 기관 하나에 속한다.
- 상품당 동시에 결과 미확정 경매 하나만 허용한다. 종료 후 재경매는 새 행으로 남긴다.
- 경매 한 건의 낙찰자는 한 명이다. 수량 분할 낙찰은 범위 밖이다.
- categories는 평면 분류다. 계층 카테고리·세부 필터는 명세 확인 후 확장한다.
- 이메일 로그인, 표시 이름, 선택적 기관 연락처는 초안이다. 실제 폼과 대조한다.
- 추천 로직, 협약 상태 목록, 입찰 규칙, 취소 정책, 정산 구조는 미확정이다.
- 입찰 발생 후 시작가·시간·상품 교체는 허용하지 않는 방안을 제안한다.
  관리자 변경 규칙을 확정하고 서버에서 검증해야 한다.

## 검증 계획

수행: 9개 테이블 정의, FK 참조, 결과 제약, 중복 키, 제외 컬럼, 파일 저장 확인.
미수행: MySQL 실행, 실제 쿼리 계획 및 부하·동시성 테스트.

서버 준비 후 확인:
- 신규 DB 생성 성공과 SHOW CREATE TABLE 결과
- 중복 이메일/요청 UUID/동일 경매 금액 차단
- 종료가 시작보다 빠른 경매 차단
- 다른 경매 입찰을 낙찰 결과로 연결 시 실패
- SOLD의 NULL 값, UNSOLD의 낙찰자 입력 차단
- 두 세션 동시 입찰 시 일관된 최고가
- 잠금 대기 중 경매 종료 시 신규 입찰 차단
- 동일 요청 재시도는 입찰 건수를 늘리지 않음
- 종료 3시간 경계/정확한 종료 시각/한국 표시 시각
- 경매 종료 작업 재실행 시 결과 중복 없음

## 공식 참고 문서

MySQL CHECK 제약(8.0.16 이상):
https://dev.mysql.com/blog-archive/mysql-8-0-16-introducing-check-constraint/
MySQL 8.0 Reference Manual:
https://dev.mysql.com/doc/refman/8.0/en/
