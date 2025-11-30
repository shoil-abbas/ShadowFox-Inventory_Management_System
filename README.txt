Inventory Management System (Swing) - MVC structure

Project structure:
src/
 ├── model/
 │     └── InventoryItem.java
 ├── view/
 │     └── InventoryView.java
 ├── controller/
 │     └── InventoryController.java
 └── Main.java

How to compile and run (from project root):

1) Change directory to src
   cd src

2) Compile:
   javac model/*.java view/*.java controller/*.java Main.java

3) Run:
   java Main

Note: Keep the folder structure intact. If you use an IDE (IntelliJ/Eclipse/VSCode), import src as project source root.
