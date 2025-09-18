This is spring boot project for bank management.
It provides Restful APIs to perform CRUD operation and get data by jdbc template.
###Create new Customer
**Endpoint:** /cust-details/create-cust
**Method:** POST
**RequestBody:** JSON
```json
[
  {
    "first_name": "Rahul",
    "last_name": "Sharma",
    "email": "rahul.sharma@example.com",
    "phone": "9876543210",
    "join_date": "2025-09-17T00:00:00.000+00:00"
  }
]
```
**Response:**
```json
[
  {
    "customer_id": 25,
    "first_name": "Rahul",
    "last_name": "Sharma",
    "email": "rahul.sharma@example.com",
    "phone": "9876543210",
    "join_date": "2025-09-17T00:00:00.000+00:00"
  }
]
```

**Description:** Creates a new customer record and saves it into the database.

###Update Customer details
**Endpoint:** /cust-details/update-cust/13
**Method:** PUT
**RequestBody** JSON
```json
{
  "first_name": "Kavita",
  "last_name": "Kumawat",
  "email": "kavita@example.com",
  "phone": "9876543210",
  "join_date": "2025-09-16"
}
```
**Response:** 
```json
{
  "customer_id": 13,
  "first_name": "Kavita",
  "last_name": "Kumawat",
  "email": "kavita@example.com",
  "phone": "9876543210",
  "join_date": "2025-09-16T00:00:00.000+00:00"
}
```
**Description:** Updates an existing customer's details by ID.

###Delete Customer details
**Endpoint:** /cust-details/delete-customer/21
**Method:** DELETE
**RequestBody** JSON
```json
{
  "message": "Customer with ID 21 deleted successfully"
}
```
**Description:** Delete an existing customer's details by ID.

###findCustomersAccountTypeAndBalance
**Endpoint:** /cust-details/get-cust-jdbc
**Method:** Get
**JsonResponse** 
```json
[
    {
        "customerName": "Jhon Deo",
        "accountType": "SAVINGS",
        "balance": 200000
    },
    {
        "customerName": "Kavita Kumawat",
        "accountType": "CURRENT",
        "balance": 30000
    }
]
```
**Description:** Get list of all customers with their account types and balances.

###Find Customer Accounts Balance Exceed
**Endpoint:** /cust-details/get-acc-jdbc?minBalance=10000
**Method:** Get
**Example Response** 
```json
[
    {
        "customerId": "10",
        "fullName": "Jhon Deo",
        "totalBalance": 200000
    },
    {
        "customerId": "11",
        "fullName": "Sonia Kumawat",
        "totalBalance": 30000
    },
    {
        "customerId": "12",
        "fullName": "Kavita Kumawat",
        "totalBalance": 450000
    }
]
```
**Description:** Get list of all customers with their account total balances exceeding.

###Get Customer Not Perform Transaction
**Endpoint:** /cust-details/get-loan-jdbc?year=2023&status=FIXED_DEPOSIT
**Method:** Get
**Example Response** 
```json
[
  {
    "customerName": "Vanshika Mittal",
    "loanAmount": 200000,
    "last_Transaction_Date": "2025-09-15"
  }
]
```
**Description:** Get customers who haven't performed any transactions but have active loans.

###Create branch
**Endpoint:** /branch/create-branch
**Method:** POST
**RequestBody:** JSON
```json
[
    {
  "branch_name": "Head Branch",
  "city": "Banglore"
    }
]
```
**Response:**
```json
[
    {
        "branch_id": 11,
        "branch_name": "Head Branch",
        "city": "Banglore"
    }
]
```
**Description:** Creates a new branch record and saves it into the database.

###Update branch details
**Endpoint:** /branch/update-branch/4
**Method:** PUT
**RequestBody** JSON
```json
{
  "branch_name": "Head Branch",
  "city": "Banglore"
}
```
**Response:**
```json
{
  "branch_id": 4,
  "branch_name": "Head Branch",
  "city": "Banglore"
}
```
**Description:** Updates an existing branch's details by ID.

###Delete branch details
**Endpoint:** /branch/branch/11
**Method:** DELETE
**Example Response** JSON
```json
{
  "branch_id": 11,
  "branch_name": "Head Branch",
  "city": "Banglore"
}
```
**Description:** Delete an existing branch's details by ID.

###Get accounts opened at each branch
**Endpoint:** /branch/get-branch-jdbc
**Method:** Get
**Example Response** 
```json
[
    {
        "branchName": "Head Branch",
        "city": "Banglore",
        "totalAccount": 2
    },
    {
        "branchName": "Head Branch",
        "city": "Banglore",
        "totalAccount": 1
    }
]
```
**Description:** Get branches with a total number of accounts opened at each branch.

###Create new transaction
**Endpoint:** /trans/create-trans
**Method:** POST
**RequestBody:** JSON
```json
[
  {
    "account": {
      "account_id": 1
    },
    "amount": 2000,
    "txn_date": "2025-09-17T12:30:00",
    "type": "DEPOSIT"
  }
]

```
**Response:**
```json
[
  {
    "txn_id": 10,
    "account": {
      "account_id": 1,
      "customerEntity": null,
      "branchesEntity": null,
      "account_type": null,
      "balance": 0,
      "opened_date": null
    },
    "amount": 2000,
    "txn_date": "2025-09-17T12:30:00.000+00:00",
    "relatedAccount": null,
    "type": "DEPOSIT"
  }
]
```

**Description:** Creates a new transaction record and saves it into the database.

###Update Transaction details
**Endpoint:** /trans/update-trans/1
**Method:** PUT
**RequestBody** JSON
```json
{
  "account": {
    "account_id": 1
  },
  "amount": 5000,
  "txn_date": "2025-09-17T12:30:00",
  "type": "DEPOSIT"
}

```
**Response:**
```json
{
  "txn_id": 1,
  "account": {
    "account_id": 1,
    "customerEntity": {
      "customer_id": 10,
      "first_name": "Jhon",
      "last_name": "Deo",
      "email": "jhon234@gmail.com",
      "phone": "2233145576",
      "join_date": "2025-09-13T22:15:00.000+00:00"
    },
    "branchesEntity": {
      "branch_id": 1,
      "branch_name": "Head Branch",
      "city": "Banglore"
    },
    "account_type": "SAVINGS",
    "balance": 200000,
    "opened_date": "2025-01-22T21:08:40.000+00:00"
  },
  "amount": 5000,
  "txn_date": "2025-09-17T12:30:00.000+00:00",
  "relatedAccount": null,
  "type": "DEPOSIT"
}
```
**Description:** Updates an existing transaction details by ID.

###Delete Transaction details
**Endpoint:** /trans/trans/2
**Method:** DELETE
**Example Response** JSON
```json
{
  "txn_id": 2,
  "account": {
    "account_id": 2,
    "customerEntity": {
      "customer_id": 11,
      "first_name": "Kavita",
      "last_name": "Kumawat",
      "email": "kavita@example.com",
      "phone": "9876543210",
      "join_date": "2025-09-16T00:00:00.000+00:00"
    },
    "branchesEntity": {
      "branch_id": 1,
      "branch_name": "Head Branch",
      "city": "Banglore"
    },
    "account_type": "CURRENT",
    "balance": 30000,
    "opened_date": "2025-08-19T20:15:40.000+00:00"
  },
  "amount": 40000,
  "txn_date": "2025-02-14T22:55:00.000+00:00",
  "relatedAccount": {
    "account_id": 4,
    "customerEntity": {
      "customer_id": 13,
      "first_name": "Anita",
      "last_name": "Sharma",
      "email": "anita@gmail.com",
      "phone": "3467823901",
      "join_date": "2025-04-05T02:50:20.000+00:00"
    },
    "branchesEntity": {
      "branch_id": 5,
      "branch_name": "Post-office-kota",
      "city": "Kota"
    },
    "account_type": "SAVINGS",
    "balance": 700000,
    "opened_date": "2025-02-14T22:55:00.000+00:00"
  },
  "type": "DEPOSIT"
}
```
**Description:** Delete an existing transaction's details by ID.

###Get average transaction amount per account type
**Endpoint:** /trans/get-trans-jdbc
**Method:** Get
**Example Response**
```json
[
    {
        "averageTransactionAmount": 39750,
        "accountType": "SAVINGS"
    },
    {
        "averageTransactionAmount": 38250,
        "accountType": "FIXED_DEPOSIT"
    }
]
```
**Description:** Calculate the average transaction amount per account type.

###Get transactions
**Endpoint:** /trans/get-trans-amount-jdbc?amount=5000
**Method:** Get
**Example Response**
```json
[
    {
        "transactionId": 3,
        "amount": 70000,
        "senderAccount": 3,
        "receiverAccount": 2
    },
    {
        "transactionId": 4,
        "amount": 25000,
        "senderAccount": 8,
        "receiverAccount": 9
    }
]
```
**Description:** Get transactions above 5000 that were transfers between accounts. 

###Get total deposits for current year
**Endpoint:** /trans/get-total-deposit-jdbc?type=DEPOSIT
**Method:** Get
**Example Response**
```json
[
    {
        "totalDeposit": 5000,
        "month": "2025-09-17"
    },
    {
        "totalDeposit": 150000,
        "month": "2025-04-21"
    }
]
```
**Description:** Show monthly total deposits for the current year.

###Create new loan
**Endpoint:** /loan-detail/create-loan
**Method:** POST
**RequestBody:** JSON
```json
[
  {
    "customer": {
      "customer_id": 11,
      "first_name": "Kavita",
      "last_name": "Kumawat",
      "email": "kavita@example.com",
      "phone": "9876543210",
      "join_date": "2025-01-01"
    },
    "branch_id": 1,
    "amount": 500000,
    "interest_rate": 7.5,
    "start_date": "2025-09-01",
    "end_date": "2030-09-01",
    "status": "ACTIVE"
  }
]

```
**Response:**
```json
[
  {
    "loan_id": 4,
    "customer": {
      "customer_id": 11,
      "first_name": "Kavita",
      "last_name": "Kumawat",
      "email": "kavita@example.com",
      "phone": "9876543210",
      "join_date": "2025-01-01T00:00:00.000+00:00"
    },
    "branch_id": 1,
    "amount": 500000,
    "interest_rate": 7.5,
    "start_date": "2025-09-01T00:00:00.000+00:00",
    "end_date": "2030-09-01T00:00:00.000+00:00",
    "status": "ACTIVE"
  }
]
```

**Description:** Creates a new loan record and saves it into the database.

###Update loan details
**Endpoint:** /loan-detail/update-loan/2
**Method:** PUT
**RequestBody** JSON
```json
{
  "customer": {
    "customer_id": 11
  },
  "branch_id": 1,
  "amount": 75000,
  "interest_rate": 7.5,
  "start_date": "2025-09-01",
  "end_date": "2026-09-01",
  "status": "ACTIVE"
}

```
**Example Response:**
```json
{
  "loan_id": 2,
  "customer": {
    "customer_id": 11,
    "first_name": null,
    "last_name": null,
    "email": null,
    "phone": null,
    "join_date": null
  },
  "branch_id": 1,
  "amount": 75000,
  "interest_rate": 7.5,
  "start_date": "2025-09-01T00:00:00.000+00:00",
  "end_date": "2026-09-01T00:00:00.000+00:00",
  "status": "ACTIVE"
}
```
**Description:** Updates an existing loan details by ID.

###Delete loan details
**Endpoint:** /loan-detail/loan/1
**Method:** DELETE
**Example Response** JSON
```json
{
  "loan_id": 1,
  "customer": {
    "customer_id": 10,
    "first_name": "Jhon",
    "last_name": "Deo",
    "email": "jhon234@gmail.com",
    "phone": "2233145576",
    "join_date": "2025-09-13T22:15:00.000+00:00"
  },
  "branch_id": 1,
  "amount": 430000,
  "interest_rate": 12.0,
  "start_date": "2025-02-17T21:20:11.000+00:00",
  "end_date": "2025-09-11T22:25:10.000+00:00",
  "status": "CLOSED"
}
```
**Description:** Delete an existing loan details by ID.

###Create new account
**Endpoint:** /accounts/create-Accounts
**Method:** POST
**RequestBody:** JSON
```json
[
  {
    "customerEntity": {
      "customer_id": 11
    },
    "branchesEntity": {
      "branch_id": 1
    },
    "account_type": "SAVINGS",
    "balance": 25000,
    "opened_date": "2025-09-17"
  }
]

```
**Response:**
```json
[
  {
    "account_id": 12,
    "customerEntity": {
      "customer_id": 11,
      "first_name": null,
      "last_name": null,
      "email": null,
      "phone": null,
      "join_date": null
    },
    "branchesEntity": {
      "branch_id": 1,
      "branch_name": null,
      "city": null
    },
    "account_type": "SAVINGS",
    "balance": 25000,
    "opened_date": "2025-09-17T00:00:00.000+00:00"
  }
]
```

**Description:** Creates a new account record and saves it into the database.

###Update account details
**Endpoint:** /update-accounts/2
**Method:** PUT
**RequestBody** JSON
```json
{
  "customerEntity": {
    "customer_id": 1
  },
  "branchesEntity": {
    "branch_id": 2
  },
  "account_type": "SAVINGS",
  "balance": 15000,
  "opened_date": "2025-09-17T00:00:00.000+00:00"
}


```
**Example Response:**
```json
{
  "account_id": 10,
  "customerEntity": {
    "customer_id": 1,
    "first_name": "John",
    "last_name": "Doe",
    "email": "john.doe@example.com",
    "phone": "9876543210",
    "join_date": "2025-01-05T00:00:00.000+00:00"
  },
  "branchesEntity": {
    "branch_id": 2,
    "branch_name": "Main Branch",
    "location": "New Delhi"
  },
  "account_type": "SAVINGS",
  "balance": 15000,
  "opened_date": "2025-09-17T00:00:00.000+00:00"
}
```
**Description:** Updates an existing account details by ID.

###Delete account details
**Endpoint:** /accounts/account/1
**Method:** DELETE
**Example Response** JSON
```json
{
  "account_id": 10,
  "customerEntity": {
    "customer_id": 1,
    "first_name": "John",
    "last_name": "Doe",
    "email": "john.doe@example.com",
    "phone": "9876543210",
    "join_date": "2025-01-05T00:00:00.000+00:00"
  },
  "branchesEntity": {
    "branch_id": 2,
    "branch_name": "Main Branch",
    "location": "New Delhi"
  },
  "account_type": "SAVINGS",
  "balance": 15000,
  "opened_date": "2025-09-17T00:00:00.000+00:00"
}

```
**Description:** Delete an existing account details by ID.

###Get customer have not performed any transaction
**Endpoint:** /accounts/get-month-jdbc
**Method:** Get
**Example Response**
```json
[
    {
        "account_id": 3,
        "openDate": "2025-09-15",
        "transactionId": 3
    }
]
```
**Description:** customers who haven't performed any transactions but have active loans.

###Get customer have both a loan and a fixed deposit account
**Endpoint:** /accounts/get-cust-loan-jdbc?account_type=FIXED_DEPOSIT
**Method:** Get
**Example Response**

**Description:** Get customer have both a loan and a fixed deposit account.






