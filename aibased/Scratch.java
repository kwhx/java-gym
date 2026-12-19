// Digital Bank Account & Settlement Engine
//A digital bank runs a `30`-day end-of-day batch settlement for a single customer account.
// The account starts with a checking balance of `2500.00`, a savings balance of `1000.00`, an overdraft debt of `0.00`, a reward points balance of `0`, and `isPremium = true`.
// It also tracks the total count of failed transactions, total fees charged, total interest earned, total cashback earned,
//      total auto-transfers from savings, the maximum checking balance ever observed at the end of a day, and the minimum checking balance ever observed at the end of a day
//      (both initialized to the starting checking balance `2500.00`).
//
//On each day `d` from `1` to `30`, events happen in this exact order:
//- **Income & Deposits**: Every `15`th day (`15`, `30`), a salary of `1850.00` is deposited into checking.
//      On days divisible by `10`, a freelance payout of `320.50` is deposited into checking.
//- **Recurring Bills & Daily Spend**: Every day, the customer spends a base living amount of `45.00` plus `(d % 4) * 12.50`. On day `5`, rent of `950.00` is due.
//      On day `12`, utilities of `135.75` are due. On day `20`, a loan EMI of `420.00` is due. On days divisible by `7`, a streaming/cloud subscription of `19.99` is due.
//- **Processing Each Day's Debit**: Add up all debits due on day `d` into a single daily debit amount.
//      If the customer is premium, they earn `2` reward points for every full `10` dollars of the daily debit; otherwise, they earn `1` reward point for every full `10` dollars.
//      Also, if the daily debit is strictly greater than `200.00`, the customer earns `1.5%` cashback on that daily debit (added directly to checking *before* subtracting the debit)
//      and tracked in total cashback earned.
//- **Savings Protection & Overdraft**: Attempt to subtract the daily debit from checking.
//      If checking would drop below `0.00`, first check if savings has enough money to cover the exact shortfall (plus a `2.00` transfer fee for non-premium accounts, or `0.00` for premium accounts).
//      If savings can cover it, move the needed amount from savings to checking (counting `1` auto-transfer and adding any fee to total fees charged) so checking becomes `0.00` after the debit.
//      If savings cannot cover it, the debit still executes only partially by draining checking to `0.00`,
//      moving the remaining unpaid shortfall into overdraft debt, charging a `25.00` penalty fee onto overdraft debt (added to total fees charged), and counting `1` failed transaction.
//- **Overdraft Auto-Repayment**: If overdraft debt is strictly greater than `0.00` and checking is strictly greater than `0.00`, pay off as much overdraft debt as possible using checking.
//- **Weekly Savings Interest & Monthly Fees**: Every `7`th day (`7`, `14`, `21`, `28`), savings earns `0.5%` interest (added to savings and tracked in total interest earned).
//      On day `30`, if the account is not premium and the ending checking balance is strictly below `500.00`, deduct a `12.00` maintenance fee from checking (adding to total fees charged; if checking is insufficient, add the unpaid portion to overdraft debt).
//- **Daily Tracking**: At the end of each day `d`, update the maximum and minimum checking balances observed.
//      If the customer's ending checking balance is strictly below `100.00`, count that day as a low-balance day.
//
//After all `30` days, compute the customer's net worth (`checking + savings - overdraftDebt`) and assign a final account health tier
//      based on the remainder of the truncated whole-dollar net worth divided by `5`: `"Platinum"` for `0`, `"Gold"` for `1`, `"Silver"` for `2`, `"Bronze"` for `3`, or `"Watchlist"` for `4`.
//      Also determine an overall risk flag: `"High"` if failed transactions is at least `2` or overdraft debt is strictly greater than `0.00`; `"Medium"` if low-balance days is at least `5` or total fees charged is at least `25.00`; or `"Low"` otherwise.
//
//Print each on its own line in this exact order:
//1. Final checking balance
//2. Final savings balance
//3. Final overdraft debt
//4. Net worth
//5. Total reward points
//6. Total cashback earned
//7. Total interest earned
//8. Total fees charged
//9. Total auto-transfers from savings
//10. Total failed transactions
//11. Low-balance days count
//12. Maximum checking balance observed
//13. Minimum checking balance observed
//14. Account health tier
//15. Overall risk flag