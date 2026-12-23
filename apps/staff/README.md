# Staff workspace

Vue 3 staff application for after-sales operations: authentication, assets, tickets, approvals, stock, finance, and notifications.

## Commands

```sh
npm ci
npm run typecheck
npm test
npm run build
npm run dev
```

The development server listens on `127.0.0.1:5173`. `/staff/` is the staff app. `/customer/` is forwarded to the customer Vite server on `5180`. `/api` is proxied to the gateway on `127.0.0.1:8080`.

The customer application reuses authentication, API, and shell source from this directory. Install both lockfiles before a production build.

## Configuration

`IAS_GATEWAY_URL` can override the development proxy target. Credentials stay in the browser session and are not stored in source, `.env` files committed to Git, or local result artifacts.

Optional synthetic Chrome checks remain under `scripts/*-ui-check.mjs` and related callback scripts. They use intercepted HTTP fixtures and are not a substitute for backend acceptance.
