#!/bin/bash

SRC="src"
BIN="bin"
IO="io"

mkdir -p $BIN

javac-introcs -d $BIN $SRC/Bezout.java $SRC/MDC.java
cd $BIN
java-introcs MDC < ../$IO/input | diff - ../$IO/sol
