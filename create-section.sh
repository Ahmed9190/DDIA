#!/bin/bash
# Simple DDIA Section Creator
# Usage: ./create-section.sh <chapter_num> <section_num>
# Example: ./create-section.sh 03 04

CH=$(printf "%02d" $1)
SEC=$(printf "%02d" $2)
DIR="src/main/java/ch$CH/s$SEC"

mkdir -p "$DIR"
cat <<EOF > "$DIR/Main.java"
package ch$CH.s$SEC;

public class Main {
    public static void main(String[] args) {
        System.out.println("DDIA Chapter $CH, Section $SEC");
    }
}
EOF

echo "Created $DIR/Main.java"
