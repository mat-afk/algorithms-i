#!/usr/bin/env bash

cd ep4 &> /dev/null

SRC="src"
BIN="bin"
IO="io"

mkdir -p $BIN

javac-introcs -d $BIN $SRC/*.java
cd $BIN

case $1 in
    test)
        IN=$(find "../$IO" -name "$2*.in")
        java-introcs Driver --treap < $IN
        ;;
    draw)
        IN=$(find "../$IO" -name "$2*.in")
        java-introcs Driver --draw < $IN
        ;;
    *)
        java-introcs Driver
        ;;
    esac
