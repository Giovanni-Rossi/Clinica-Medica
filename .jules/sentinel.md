## 2026-04-19 - Authentication Status Enforcement
**Vulnerability:** The `isEnabled()` method in `UserDetails` implementations was hardcoded to `return true;`, bypassing the account's active status.
**Learning:** Hardcoded boolean returns in security configurations create a gap between the database state and the security context, allowing disabled accounts to remain active.
**Prevention:** Always delegate `UserDetails` status methods (isEnabled, isAccountNonLocked, etc.) to the underlying domain entity.
