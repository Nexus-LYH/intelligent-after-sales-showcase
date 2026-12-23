# Intelligent After-Sales Showcase

Public source showcase of a simulated equipment after-sales and service collaboration platform. Customers use a portal to view authorized devices, submit repair requests, and confirm outcomes. Service staff use a workspace to accept, assign, process, and close tickets, and to collaborate on parts, inventory, quotes, and notifications.

This repository is intended as a portfolio piece. Database contents, account credentials, runtime artifacts, and local acceptance records stay in the deployment environment.

## Core modules

- `apps/customer` — customer portal for devices, repair submission, ticket progress, and confirmation.
- `apps/staff` — staff workspace for ticket queues, assignment, records, approvals, stock, finance, and notifications.
- `services/gateway` — public HTTP entry that routes browser traffic to internal services.
- `services/identity` — authentication, sessions, capabilities, and account administration.
- `services/asset` — companies, membership, models, and device ownership.
- `services/ticket` — repair tickets, private attachments, rounds, and lifecycle actions.
- `services/approval`, `services/stock`, `services/finance`, `services/notification`, `services/ai` — domain services for fees, inventory, money movement, messages, and related workflows.
- `services/trust` — shared TLS, chain configuration, and dedicated-instance checks.
- `ops` — portable CI guards and optional local operations helpers.

## Tech stack

- Frontend: Vue 3, TypeScript, Vite, Element Plus, HeroUI v3 styles, Tailwind CSS v4.
- Backend: Java 21, Spring Boot, Maven, MyBatis, MySQL.
- Portable checks: GitHub Actions workflow `.github/workflows/identity-build.yml`.

## Screenshots

Preview images belong in [`docs/images/`](docs/images/README.md). No screenshots are committed yet; add captures there and link them from this section when they are available.

## Portable setup

Requirements: Java 21, Maven 3.9+, Node.js 22.14.0.

Copy [`.env.example`](.env.example) to a private file outside Git and fill in local paths. Do not commit credentials, private configuration, or machine-specific directories.

```sh
# Backend portable build and unit checks
mvn --batch-mode --no-transfer-progress -f services/pom.xml \
  -pl trust,identity,asset,ticket,gateway -am \
  -Dtest=AuthCryptoTest,DomainPolicyTest,FeeMoneyPolicyTest,ApprovalBoundaryTest,ApprovalSettlementTest,CompletionTimingTest,SupplementTimingTest,ReopenWindowTest,StockExecutionBoundaryTest,StockEngineerQualificationTest,StockEngineerSecurityBoundaryTest,FinanceGatewayBoundaryTest,MembershipRoleGatewayBoundaryTest,MembershipRoleServiceTest,MembershipRoleRequestBoundaryTest,MembershipRoleErrorsTest,MembershipRoleEligibilityTest,FinanceQuoteBoundaryTest,FinanceQuoteSourceAdapterTest,FinanceFreezeCoordinatorTest,FinanceQuoteReferencesTest,FeeApprovalContextTest,FinanceVouchersTest,FeeCompletionPullTest,FinanceLaborExecutionStoreTest,FinanceLaborExecutionHttpTest,ConfigureFinanceCustomerTest,MysqlBoundaryTest,PrivateRootTest \
  -Dsurefire.failIfNoSpecifiedTests=false clean verify

mvn --batch-mode --no-transfer-progress -f services/pom.xml \
  -pl approval,stock,finance,notification,ai -am \
  -Dtest=*Test,!*MySqlTest,!StockLedgerMysqlReadTest \
  -Dsurefire.failIfNoSpecifiedTests=false clean verify

# Frontend install, unit tests, and production builds
npm ci --prefix apps/staff
npm ci --prefix apps/customer
npm test --prefix apps/staff
npm run build --prefix apps/staff
npm run build --prefix apps/customer
```

Frontend development servers:

```sh
npm run dev --prefix apps/customer
npm run dev --prefix apps/staff
```

Login and business flows need a running backend and MySQL. Service notes are in [`services/README.md`](services/README.md). Optional Windows local operations helpers are in [`ops/local/WINDOWS-LOCAL.md`](ops/local/WINDOWS-LOCAL.md); those helpers read paths from environment variables and example templates, not from a fixed machine directory.

Dedicated MySQL data-directory checks use `IAS_MYSQL_DATADIR`. Ticket private files use `IAS_TICKET_PRIVATE_ROOT`, defaulting to `runtime/private-files/ticket` when unset. Private credentials and chain configuration stay outside the repository; see `.env.example`.

## License

This project is released under the [MIT License](LICENSE).
