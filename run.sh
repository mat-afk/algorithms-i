#!/bin/bash

EP=$(find . -maxdepth 1 -type d -name "$1")

[ -n $EP ] && echo "Running $1..." && bash "$EP/entrypoint.sh" $2