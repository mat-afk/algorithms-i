#!/usr/bin/env bash

cd ep2 &> /dev/null

SRC="src"
BIN="bin"
IO="io"

mkdir -p $BIN

javac-introcs -d $BIN $SRC/Pentomino.java
cd $BIN

case $1 in
    test)
        TEST_FILE=$(find "../$IO" -name "test$2*.in")
        java-introcs Pentomino < $TEST_FILE
        ;;
    plot)
        TEST_FILE=$(find "../$IO" -name "test$2*.in")
        java-introcs Pentomino < $TEST_FILE | java-introcs Plotter
        ;;
    *)
        java-introcs Pentomino
        ;;
    esac
