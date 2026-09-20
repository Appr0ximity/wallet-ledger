CREATE OR REPLACE FUNCTION reject_mutation() RETURNS trigger AS $$
BEGIN
    RAISE EXCEPTION 'cannot perform operations UPDATE/DELETE on table ledger_entries';
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER reject_mut_trigger
    BEFORE UPDATE OR DELETE ON ledger_entries
    FOR EACH ROW EXECUTE FUNCTION reject_mutation();

CREATE OR REPLACE FUNCTION assert_transaction_balanced() RETURNS trigger AS $$
DECLARE
    net BIGINT;
BEGIN
    SELECT SUM(CASE WHEN direction = 'D' THEN amount_minor ELSE -amount_minor END)
      INTO net
      FROM ledger_entries
     WHERE transaction_id = NEW.transaction_id;

    IF net <> 0 THEN
        RAISE EXCEPTION 'unbalanced transaction %: net = %', NEW.transaction_id, net;
    END IF;
    RETURN NULL;
END;
$$ LANGUAGE plpgsql;

CREATE CONSTRAINT TRIGGER assert_transaction_balanced_trigger
    AFTER INSERT ON ledger_entries DEFERRABLE INITIALLY DEFERRED
    FOR EACH ROW EXECUTE FUNCTION assert_transaction_balanced();
