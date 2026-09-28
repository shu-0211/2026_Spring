-- 화면별 조회 형태를 설명하는 예시 모음입니다. 주석으로 된 바인딩 예시는 연결할 API에서 사용합니다.
-- 조회 예시 / schema.sql을 먼저 적용
-- 대상 DB 및 세션 시간대를 선택합니다. 실제 실행은 개발 DB 준비와 승인 후 수행합니다.
USE social_value_auction;
SET time_zone = '+00:00';

-- 1. 마감 임박: 종료까지 3시간 이하, 이미 종료된 상품 제외
SELECT * FROM v_auction_cards
WHERE is_closing_soon = 1 ORDER BY ends_at, auction_id LIMIT 9;

-- 2. 진행 중인 경매: 현재가/남은 시간/입찰 건수 포함
SELECT * FROM v_auction_cards
WHERE display_status = 'RUNNING' ORDER BY ends_at, auction_id LIMIT 9;

-- 3. 새로 등록된 상품: 노출 가능 경매의 상품 등록 시각 기준
SELECT * FROM v_auction_cards
WHERE display_status IN ('WAITING','RUNNING')
ORDER BY product_created_at DESC, auction_id DESC LIMIT 9;

-- 4. 상품 목록: 3x3, 두 번째 묶음 예시. UI 정렬 기능과 무관한 고정 순서
SELECT * FROM v_auction_cards
WHERE display_status IN ('WAITING','RUNNING')
ORDER BY product_created_at DESC, auction_id DESC LIMIT 9 OFFSET 9;

-- 5. 상세 입찰 내역: 실제 API에서는 ?를 바인딩하여 사용
-- SELECT id, amount, created_at FROM bids
-- WHERE auction_id = ? ORDER BY created_at DESC, id DESC LIMIT 20;
-- 회원 이메일/실명은 공개 입찰 목록에 반환하지 않음.

-- 6. 관리자 로그: 관리자 권한 확인 후 실행
-- SELECT id, actor_user_id, event_type, details, created_at FROM auction_logs
-- WHERE auction_id = ? ORDER BY created_at DESC, id DESC LIMIT 50;

-- 7. 최근 낙찰 결과
-- 낙찰 결과를 경매·상품과 연결해 관리자 요약에 필요한 필드만 조회합니다.
SELECT r.auction_id, p.name, r.winner_id, r.final_price, r.finalized_at
FROM auction_results r
JOIN auctions a ON a.id = r.auction_id
JOIN products p ON p.id = a.product_id
WHERE r.outcome = 'SOLD' ORDER BY r.finalized_at DESC LIMIT 10;

-- 추천 로직은 미확정. 임의 추천 SQL을 확정 기능으로 제공하지 않음.
-- 현재가/남은시간 쿼리는 실시간 통신을 구현하지 않음.
