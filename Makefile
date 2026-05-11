# DDIA Project - KISS Makefile

.PHONY: run clean

# Usage: make run CH=03 SEC=01
run:
	@mvn exec:java -Dexec.mainClass="ch$(CH).s$(SEC).Main"

clean:
	mvn clean
	rm -rf sstable/ policy.log
