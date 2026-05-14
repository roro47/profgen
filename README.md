# Profgen (Standalone)

Standalone build of the Android profgen tool, extracted from [Android Studio's tools/base](https://android.googlesource.com/platform/tools/base/+/refs/heads/mirror-goog-studio-master-dev/profgen/).

Profgen consumes a human-readable ART profile format and produces a corresponding binary profile for ART to consume on a device, given an APK and (optionally) a name obfuscation map.

## Building

```bash
./gradlew build
```

## Running

```bash
./gradlew :profgen-cli:run --args="bin --apk app.apk --output profile.prof baseline-prof.txt"
```

## Testing

```bash
./gradlew test
```

## License

Apache License 2.0 — see the source file headers for details.
