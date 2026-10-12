#!/usr/bin/env bash

EP=$(find . -maxdepth 1 -type d -name "$1")
shift

[ -n $EP ] && source "$EP/entrypoint.sh"