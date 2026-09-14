#!/usr/bin/env bash

cd ep1 &> /dev/null

SRC="src"
BIN="bin"
IO="io"

mkdir -p $BIN

javac-introcs -d $BIN $SRC/Bezout.java $SRC/MDC.java
cd $BIN

case $1 in
    test)
        java-introcs MDC < ../$IO/input
        ;;
    diff)
        java-introcs MDC < ../$IO/input | diff - ../$IO/sol
        ;;
    *)
        java-introcs MDC
        ;;
    esac
