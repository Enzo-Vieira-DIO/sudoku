#!/bin/bash
# Sudoku runner script

set -e

# Build
echo "Building..."
mvn clean compile -q

# Check args
if [ $# -eq 0 ]; then
    echo "Usage: ./run.sh \"0,0;4,true 1,0;7,false ...\" [--gui|-g]"
    exit 1
fi

# Run
ARGS="$@"
echo "Running: java -cp target/classes br.com.dio.Main $ARGS"
java -cp target/classes br.com.dio.Main $ARGS