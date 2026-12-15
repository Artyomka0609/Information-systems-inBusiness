#!/usr/bin/env bash
set -eu
cd "$(dirname "$0")"
mkdir -p out
javac --release 21 -encoding UTF-8 -d out src/ru/edu/pr12/*.java
java -cp out ru.edu.pr12.SelfCheck "$@"
