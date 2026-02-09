#!/usr/bin/env bash
set -euo pipefail
: "${KEYSTORE_PATH:=./keystore/alliance-release.jks}"
: "${KEY_ALIAS:=alliance}"
: "${KEYSTORE_PASSWORD:=altere_aqui}"
: "${KEY_PASSWORD:=altere_aqui}"

./gradlew assembleRelease \
  -Pandroid.injected.signing.store.file="$KEYSTORE_PATH" \
  -Pandroid.injected.signing.store.password="$KEYSTORE_PASSWORD" \
  -Pandroid.injected.signing.key.alias="$KEY_ALIAS" \
  -Pandroid.injected.signing.key.password="$KEY_PASSWORD"
