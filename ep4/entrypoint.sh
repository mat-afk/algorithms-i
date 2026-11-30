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
    compare)
        IN=$(find "../$IO" -name "$2*.in")

        if [[ -z "$IN" ]]; then
            echo "Arquivo de entrada não encontrado."
            exit 1
        fi

        echo "Comparando algoritmos para: $IN"
        echo

        echo "Algoritmo ingênuo:"
        /usr/bin/time -f "Tempo: %e s" java-introcs Driver < "$IN"

        echo
        echo "Treap:"
        /usr/bin/time -f "Tempo: %e s" java-introcs Driver --treap < "$IN"
        ;;
    gen)
        N=$2
        /usr/bin/time -f "Tempo: %e s" python3 ../gen_all_active.py $N | java-introcs Driver --treap
        ;;
    *)
        IN=$(find "../$IO" -name "$1*.in")
        java-introcs Driver --treap < $IN
        ;;
    esac
