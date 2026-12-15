# FamilyControl WiFi

Local-first Android parental controls with a browser-based parent dashboard.

## MVP
- Visible child-side app with explicit setup and local pairing.
- Authenticated encrypted local connection; no port forwarding.
- Battery and connectivity status.
- Android-supported device lock with explicit administrator enrollment; unlocking uses the device's normal credentials.
- Usage summaries only with explicit permission.
- No covert capture, private message access, or background camera/microphone access.
- Optional screen sharing only with visible Android consent in a later release.

## Build plan
Native Android app, embedded dashboard, GitHub Actions build. Verify Android version, supported management APIs, background service restrictions and local networking on the target device before release.

## Acceptance criteria
No factory reset for initial test. No hardcoded passwords. No personal data in repository. Local emergency access remains available. Test authentication, replay protection, connection loss and lock recovery before deployment.

Status: planning initialized; implementation and APK build pending.
