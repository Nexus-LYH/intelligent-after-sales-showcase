# Customer portal

Vue 3 customer application for authorized devices, repair submission, ticket progress, supplements, confirmation, cancellation, and reopen requests.

## Commands

```sh
npm ci
npm run typecheck
npm run build
npm run dev
```

Start this app first so the internal server listens on loopback `5180`, then start `apps/staff`. The browser entry is `http://127.0.0.1:5173/customer/`. Do not use `5180` as a separate browser origin.

This application reuses staff authentication, API, and shell source. Production output uses base `/customer/`.

`npm run browser` runs the synthetic Chrome UI check shared with the staff scripts. It does not connect to a database and is not gateway acceptance.
