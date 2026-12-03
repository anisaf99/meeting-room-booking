-- =========================================
-- 1. CREATE ROLES
-- =========================================

INSERT INTO MST_ROLE (ROLE_NAME)
VALUES ('ADMIN');

INSERT INTO MST_ROLE (ROLE_NAME)
VALUES ('EMPLOYEE');


-- =========================================
-- 2. CREATE USERS
-- =========================================

INSERT INTO MST_USER (
    EMPLOYEE_CODE,
    FULL_NAME,
    EMAIL,
    ROLE_ID
)
SELECT
    'ADM001',
    'Administrator',
    'admin@roombooking.com',
    ROLE_ID
FROM MST_ROLE
WHERE ROLE_NAME = 'ADMIN';

INSERT INTO MST_USER (
    EMPLOYEE_CODE,
    FULL_NAME,
    EMAIL,
    ROLE_ID
)
SELECT
    'EMP001',
    'Yeonjun',
    'yeonjun@roombooking.com',
    ROLE_ID
FROM MST_ROLE
WHERE ROLE_NAME = 'EMPLOYEE';


-- =========================================
-- 3. CREATE MEETING ROOMS
-- =========================================

INSERT INTO MST_ROOM (
    ROOM_NAME,
    CAPACITY,
    LOCATION,
    IS_ACTIVE
)
VALUES ('Merapi', 10, 'Floor 1', TRUE);

INSERT INTO MST_ROOM (
    ROOM_NAME,
    CAPACITY,
    LOCATION,
    IS_ACTIVE
)
VALUES ('Semeru', 15, 'Floor 2', TRUE);

INSERT INTO MST_ROOM (
    ROOM_NAME,
    CAPACITY,
    LOCATION,
    IS_ACTIVE
)
VALUES ('Rinjani', 8, 'Floor 3', TRUE);


-- =========================================
-- 4. CREATE FACILITIES
-- =========================================

INSERT INTO MST_FACILITY (
    FACILITY_NAME,
    DESCRIPTION
)
VALUES ('Projector', 'Projector for presentations');

INSERT INTO MST_FACILITY (
    FACILITY_NAME,
    DESCRIPTION
)
VALUES ('Whiteboard', 'Whiteboard for discussions');

INSERT INTO MST_FACILITY (
    FACILITY_NAME,
    DESCRIPTION
)
VALUES ('Video Conference', 'Video conferencing equipment');

INSERT INTO MST_FACILITY (
    FACILITY_NAME,
    DESCRIPTION
)
VALUES ('Smart TV', 'Display for presentations');

INSERT INTO MST_FACILITY (
    FACILITY_NAME,
    DESCRIPTION
)
VALUES ('Conference Phone', 'Phone for conference calls');


-- =========================================
-- 5. ASSIGN FACILITIES TO ROOMS
-- =========================================

-- Merapi: 3 facilities

INSERT INTO ROOM_FACILITY (ROOM_ID, FACILITY_ID)
SELECT R.ROOM_ID, F.FACILITY_ID
FROM MST_ROOM R
CROSS JOIN MST_FACILITY F
WHERE R.ROOM_NAME = 'Merapi'
AND F.FACILITY_NAME = 'Projector';

INSERT INTO ROOM_FACILITY (ROOM_ID, FACILITY_ID)
SELECT R.ROOM_ID, F.FACILITY_ID
FROM MST_ROOM R
CROSS JOIN MST_FACILITY F
WHERE R.ROOM_NAME = 'Merapi'
AND F.FACILITY_NAME = 'Whiteboard';

INSERT INTO ROOM_FACILITY (ROOM_ID, FACILITY_ID)
SELECT R.ROOM_ID, F.FACILITY_ID
FROM MST_ROOM R
CROSS JOIN MST_FACILITY F
WHERE R.ROOM_NAME = 'Merapi'
AND F.FACILITY_NAME = 'Video Conference';


-- Semeru: 2 facilities

INSERT INTO ROOM_FACILITY (ROOM_ID, FACILITY_ID)
SELECT R.ROOM_ID, F.FACILITY_ID
FROM MST_ROOM R
CROSS JOIN MST_FACILITY F
WHERE R.ROOM_NAME = 'Semeru'
AND F.FACILITY_NAME = 'Smart TV';

INSERT INTO ROOM_FACILITY (ROOM_ID, FACILITY_ID)
SELECT R.ROOM_ID, F.FACILITY_ID
FROM MST_ROOM R
CROSS JOIN MST_FACILITY F
WHERE R.ROOM_NAME = 'Semeru'
AND F.FACILITY_NAME = 'Conference Phone';

-- Rinjani intentionally has no facilities assigned.
-- This lets us test LEFT JOIN and COUNT = 0.


-- =========================================
-- 6. CREATE INITIAL BOOKING
-- =========================================

INSERT INTO TRX_BOOKING (
    ROOM_ID,
    USER_ID,
    START_TIME,
    END_TIME,
    PURPOSE,
    STATUS,
    CREATED_AT
)
SELECT
    R.ROOM_ID,
    U.USER_ID,
    TIMESTAMP '2026-12-07 09:00:00',
    TIMESTAMP '2026-12-07 10:00:00',
    'Project Discussion',
    'PENDING',
    CURRENT_TIMESTAMP
FROM MST_ROOM R
CROSS JOIN MST_USER U
WHERE R.ROOM_NAME = 'Merapi'
AND U.EMPLOYEE_CODE = 'EMP001';


-- =========================================
-- 7. CREATE BOOKING HISTORY
-- =========================================

INSERT INTO TRX_BOOKING_HISTORY (
    BOOKING_ID,
    OLD_STATUS,
    NEW_STATUS,
    ACTION_BY,
    ACTION_DATE,
    REMARKS
)
SELECT
    B.BOOKING_ID,
    NULL,
    'PENDING',
    U.FULL_NAME,
    CURRENT_TIMESTAMP,
    'Booking created'
FROM TRX_BOOKING B
JOIN MST_USER U
    ON B.USER_ID = U.USER_ID
WHERE B.PURPOSE = 'Project Discussion'
AND U.EMPLOYEE_CODE = 'EMP001';