#!/usr/bin/env bash

cd ep2 &> /dev/null

SRC="src"
BIN="bin"
IO="io"

mkdir -p $BIN

javac-introcs -d $BIN $SRC/Pentomino.java $SRC/PentominoPieces.java
cd $BIN

case $1 in
    *)
        java-introcs Pentomino
        ;;
    esac
