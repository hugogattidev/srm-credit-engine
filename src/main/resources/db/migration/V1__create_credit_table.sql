CREATE TABLE credit (
    id UUID PRIMARY KEY,

    customer_name VARCHAR(150) NOT NULL,

    customer_document VARCHAR(20) NOT NULL,

    credit_value NUMERIC(15,2) NOT NULL,

    number_of_installments INT NOT NULL,

    installment_value NUMERIC(15,2) NOT NULL,

    interest_rate NUMERIC(5,2) NOT NULL,

    created_at TIMESTAMP NOT NULL
);