--to delete old data
delete from CUSTOMER_TRANSACTION;

--insert test data
INSERT INTO CUSTOMER_TRANSACTION
(customer_id, customer_name, amount, transaction_date)
VALUES
(1, 'Neha', 120, '2026-01-12');

INSERT INTO CUSTOMER_TRANSACTION
(customer_id, customer_name, amount, transaction_date)
VALUES
(1, 'Neha', 75, '2026-02-15');

INSERT INTO CUSTOMER_TRANSACTION
(customer_id, customer_name, amount, transaction_date)
VALUES
(1, 'Neha', 200, '2026-03-05');

INSERT INTO CUSTOMER_TRANSACTION
(customer_id, customer_name, amount, transaction_date)
VALUES
(2, 'Janhavi', 95, '2026-01-20');

INSERT INTO CUSTOMER_TRANSACTION 
(customer_id, customer_name, amount, transaction_date)
VALUES
(2, 'Janhavi', 130, '2026-02-11');

INSERT INTO CUSTOMER_TRANSACTION
(customer_id, customer_name, amount, transaction_date)
VALUES
(2, 'Janhavi', 45, '2026-03-18');





