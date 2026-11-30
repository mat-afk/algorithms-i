#!/usr/bin/env bash

cd ep4 &> /dev/null

SRC="src"
BIN="bin"
IO="io"

mkdir -p $BIN

javac-introcs -d $BIN $SRC/*.java
cd $BIN

case $1 in
    test|t)
        IN=$(find "../$IO" -name "$2*.in")
        java-introcs Driver --treap < $IN
        ;;
    test-base|tb)
        IN=$(find "../$IO" -name "$2*.in")
        java-introcs Driver < $IN
        ;;
    draw|d)
        IN=$(find "../$IO" -name "$2*.in")
        java-introcs Driver --treap --draw < $IN
        ;;
    draw-base|db)
        IN=$(find "../$IO" -name "$2*.in")
        java-introcs Driver --draw < $IN
        ;;
    compare|comp|c)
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
    generate|gen|g)
        N=$2
        /usr/bin/time -f "Tempo: %e s" python3 ../gen_all_active.py $N | java-introcs Driver --treap
        ;;
    compare-gen|comp-gen|cg)
        N=$2

        echo "Comparando algoritmos com python3 gen_all_active.py $N:"
        echo

        IN="/tmp/test.in"
        python3 ../gen_all_active.py $N > $IN

        echo "Algoritmo ingênuo:"
        /usr/bin/time -f "Tempo: %e s" java-introcs Driver < "$IN"

        echo
        echo "Treap:"
        /usr/bin/time -f "Tempo: %e s" java-introcs Driver --treap < "$IN"
        ;;
    *)
        IN=$(find "../$IO" -name "$1*.in")
        java-introcs Driver --treap < $IN
        ;;
    esac
