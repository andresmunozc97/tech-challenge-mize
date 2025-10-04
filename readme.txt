Instructions to compile and launch the technical test.

There is two ways to compile and launch the program, by using the makefile provided or by manually inserting the commands in the terminal. This is an step by step guide to launch correctly the service.

1.- Open a terminal in the TechnicalTestMize folder.

2.- This step can be performed in two ways as explained before:
	2.1.- Execute the command:
		make run
	This will automatically compile and run the program. Adittionally if you only want to compile you can run the command
		make compile

	2.2.- If you cannot execute make commands, try inserting this commands manually:
		javac -cp "lib/*" -d out -sourcepath src src\com\mizeTech\Main.java
		java -cp "out;lib/*" com.mizeTech.Main
	The first command will compile the program and the second one will run it.

3.- Once the program is running it will ask you to either press enter to ask for the rates (via memory, files or web in that order of priority) or type exit and enter to end the service.

