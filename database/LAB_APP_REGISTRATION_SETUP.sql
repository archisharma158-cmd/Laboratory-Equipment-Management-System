-- Approved by the project owner for USER_ID generation.
-- Run while connected as SYSTEM in SQL Developer.
-- This script does not recreate tables, triggers, constraints or relationships.

DECLARE
  v_sequence_count NUMBER;
  v_next_user_id NUMBER;
BEGIN
  SELECT COUNT(*)
  INTO v_sequence_count
  FROM USER_SEQUENCES
  WHERE SEQUENCE_NAME = 'LAB_USER_SEQ';

  IF v_sequence_count = 0 THEN
    SELECT NVL(MAX(USER_ID), 0) + 1
    INTO v_next_user_id
    FROM SYSTEM.USER_ACCOUNT;

    EXECUTE IMMEDIATE
      'CREATE SEQUENCE SYSTEM.LAB_USER_SEQ ' ||
      'START WITH ' || v_next_user_id ||
      ' INCREMENT BY 1 NOCACHE NOCYCLE';
  END IF;
END;
/

GRANT SELECT ON SYSTEM.LAB_USER_SEQ TO LAB_APP;
