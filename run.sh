#!/bin/sh

(
  cd "$(dirname "$0")" # Ensure compile steps are run within the repository directory
  mvn -q -B package -Ddir=/tmp/my-shell
)

exec java --enable-native-access=ALL-UNNAMED --enable-preview -jar /tmp/my-shell/my-shell.jar "$@"
