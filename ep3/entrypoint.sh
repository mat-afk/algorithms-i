#!/usr/bin/env bash

cd ep3 &> /dev/null

SRC="src"
BIN="bin"
IO="io"

mkdir -p $BIN

javac-introcs -d $BIN $SRC/*.java
cd $BIN

case $1 in
    test)
        IN=$(find "../$IO" -name "test$2*.in")
        OUT=$(find "../$IO" -name "test$2*.out")

        java-introcs PolygonDriver < $IN > $OUT
        ;;
    plot)
        IN=$(find "../$IO" -name "test$2*.in")
        OUT=$(find "../$IO" -name "test$2*.out")
        
        java-introcs PolygonDriver < $IN > $OUT
        java-introcs PolygonVisualizer < $OUT
        ;;
    *)
        java-introcs Main
        ;;
    esac
