#!/bin/sh
set -eu
: "${CP:?Provide intermediary Minecraft 1.21.11, Minecraft libraries, Fabric Loader, Mixin and Mod Menu on CP}"
mkdir -p build/classes build/test
javac -encoding UTF-8 --release 21 -proc:none -cp "$CP" -d build/classes $(find src -name '*.java')
javac --release 21 -cp build/classes -d build/test test/Test.java
java -ea -cp build/classes:build/test v2.Test
jar cf TotemCounter-v2.1.2-1.21.11.jar -C build/classes . -C res .
