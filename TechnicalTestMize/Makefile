# Compile all Java files
.PHONY: all
all: compile

compile:
	@echo "Compiling Java sources..."
	javac -cp "lib/*" -d out -sourcepath src src\com\mizeTech\Main.java

run: compile
	@echo "Running application..."
	java -cp "out;lib/*" com.mizeTech.Main