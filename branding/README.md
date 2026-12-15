# SaifCord Android branding

The installer is built from the pinned Valenced Manager source with a SaifCord
branding overlay. The manager is separately licensed under OSL-3.0; the
Valenced Discord patch bundle/core retain their upstream licenses. See
`UPSTREAM.md` and the upstream repositories for notices.

- The installer label, launcher icon, and home-screen logo use SaifCord artwork.
- The default client package is `app.saifcord`, allowing it beside official
  Discord (`com.discord`).
- The replacement option targets `com.discord`. Android normally requires
  uninstalling official Discord first because its signing certificate differs;
  uninstalling can remove local app data.
- Both options currently use the pinned Valenced patch bundle.

The CI artifact is the branded installer/patching manager APK, not the final
patched Discord APK. The embedded icon inside the patched Discord client still
comes from the upstream Valenced bundle and is not yet replaced with the
SaifCord logo. Do not claim that second icon is branded until a SaifCord-signed
custom Reseam bundle is built and tested.
