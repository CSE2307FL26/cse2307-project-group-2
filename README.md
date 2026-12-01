# project26

## Team Members:

* Alexander Yang
* Eric Zhuang
* Lucas Olmeta

## User stories

1. A bank customer should be able to deposit into an existing account. (Shook)
2. A bank customer should be able to withdraw from an account. (Alex)
3. A bank customer should be able to check their account balance for any account that they currently have. (Eric)
4. A bank customer should be able to view their transaction history for an account. (Lucas)
5. A bank customer should be able to create an additional account with the bank. (Alex)
6. A bank customer should be able to close an existing account. (Eric)
7. A bank customer should be able to transfer money from one account to another. (Lucas)
8. A bank administrator should be able to collect fees from existing accounts when necessary. (Alex)
9. A bank administrator should be able to add an interest payment to an existing account when necessary. (Alex)
10. A bank customer should be able to create a user profile with a username and password. (Lucas)
11. A bank customer should be able to log in with their username and password and see only their own accounts. (Lucas)
12. A bank administrator should be able to view a list of all customers and the balance of each of their accounts. (Eric)
13. A bank customer should be able to close the app and still have all of their accounts, balances, and transaction history the next time they open it. (Eric)
14. A bank administrator should be able to log in with a separate administrator account so that only administrators can see every customer's accounts. (Eric)
15. A bank customer should be able to see the date and time of each transaction in their transaction history. (Eric)
16. A bank customer should be able to see fees and interest payments labeled as "Fee" and "Interest" in their transaction history. (Alex)
17. A bank administrator should be able to add interest to every open account at once. (Alex)
18. A bank customer should be able to see their new balance right after every deposit or withdrawal. (Lucas)
19. A bank customer should be able to give each of their accounts a name, like "Savings". (Lucas)

## What user stories were completed this iteration?

* Story 8: Collect fees from an account (Alex)
* Story 9: Add an interest payment to an account (Alex)
* Story 10: A bank customer should be able to create a user profile with a username and password (Lucas)
* Story 11: A bank customer should be able to log in with their username and password and see only their own accounts (Lucas)
* Story 12: Administrator can view all customers and their account balances (Eric)
* Story 13: Accounts, balances and transaction history are saved after closing the app (Eric)

### Completed in iteration 1

* Story 2: Withdraw from an account (Alex)
* Story 3: Check the balance of any account (Eric)
* Story 4: View an account's transaction history (Lucas)
* Story 5: Create an additional account (Alex)
* Story 6: Close an existing account (Eric)
* Story 7: Transfer money between accounts (Lucas)

## What user stories do you intend to complete next iteration?

14. A bank administrator should be able to log in with a separate administrator account so that only administrators can see every customer's accounts. (Eric)
15. A bank customer should be able to see the date and time of each transaction in their transaction history. (Eric)
16. A bank customer should be able to see fees and interest payments labeled as "Fee" and "Interest" in their transaction history. (Alex)
17. A bank administrator should be able to add interest to every open account at once. (Alex)
18. A bank customer should be able to see their new balance right after every deposit or withdrawal. (Lucas)
19. A bank customer should be able to give each of their accounts a name, like "Savings". (Lucas)

## Is there anything that you implemented but doesn't currently work?

1. The administrator options (9, 10 and 11) are shown to everyone, because there is no administrator login yet (story 14).
2. If `bank.json` is empty or edited by hand so it is no longer valid JSON, the app will not start. Delete `bank.json` to start over with a new account.

## What commands are needed to compile and run your code from the command line?
```
./runApp.sh
```
