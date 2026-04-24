# Sentinel's Journal

## 2026-04-24 - Mass Assignment and Privilege Escalation in Controllers
**Vulnerability:** Manual JSON parsing in controllers allowed users to specify 'id', 'papel' (role), and 'enabled' status in request bodies.
**Learning:** Standard framework protections (like Jackson annotations) can be bypassed when using manual parsing structures like `JSONObject`.
**Prevention:** Avoid manual parsing of sensitive fields from user-provided JSON; assign roles and identifiers programmatically.
