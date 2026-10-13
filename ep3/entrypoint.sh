#!/usr/bin/env bash

cd ep3 &> /dev/null

SRC="src"
BIN="bin"
IO="io"

mkdir -p $BIN

javac-introcs -d $BIN $SRC/*.java
cd $BIN

case $1 in
    *)
        java-introcs Main
        ;;
    esac
