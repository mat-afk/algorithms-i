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
    test-base)
        IN=$(find "../$IO" -name "$2*.in")
        java-introcs Driver < $IN
        ;;
    draw)
        IN=$(find "../$IO" -name "$2*.in")
        java-introcs Driver --treap --draw < $IN
        ;;
    draw-base)
        IN=$(find "../$IO" -name "$2*.in")
        java-introcs Driver --draw < $IN
        ;;
    *)
        IN=$(find "../$IO" -name "$1*.in")
        java-introcs Driver --treap < $IN
        ;;
    esac
