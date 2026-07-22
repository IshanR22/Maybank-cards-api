
IF NOT EXISTS (SELECT * FROM sys.databases WHERE name = 'TESTDB')
    CREATE DATABASE TESTDB;
GO

USE TESTDB;
GO

IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'card')
CREATE TABLE card (
    id              BIGINT IDENTITY(1,1) PRIMARY KEY,
    card_number     NVARCHAR(19)  NOT NULL UNIQUE,
    cardholder_name NVARCHAR(100) NOT NULL,
    card_type       NVARCHAR(20)  NOT NULL,
    credit_limit    DECIMAL(12,2) NOT NULL,
    status          NVARCHAR(20)  NOT NULL,
    created_at      DATETIME2     NOT NULL DEFAULT SYSUTCDATETIME(),
    updated_at      DATETIME2     NULL
);
GO


DECLARE @i INT = 1;
WHILE @i <= 25
BEGIN
    INSERT INTO card (card_number, cardholder_name, card_type, credit_limit, status)
    VALUES (
        CONCAT('411111111111', RIGHT(CONCAT('0000', @i), 4)),
        CONCAT('Test User ', @i),
        CASE @i % 3 WHEN 0 THEN 'VISA' WHEN 1 THEN 'MASTERCARD' ELSE 'AMEX' END,
        1000.00 * @i,
        'ACTIVE'
    );
    SET @i = @i + 1;
END
GO
