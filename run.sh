#!/usr/bin/env bash

EP=$(find . -maxdepth 1 -type d -name "$1")
shift

[ -n $EP ] && echo "Running $EP..." && source "$EP/entrypoint.sh"