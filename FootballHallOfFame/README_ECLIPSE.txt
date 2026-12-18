ECLIPSE IMPORT - EASIEST METHOD

1. Extract the ZIP file to a normal folder (for example Desktop).
2. Open Eclipse.
3. Choose File > Import...
4. Expand General and select Existing Projects into Workspace. Click Next.
5. Select Select root directory, then Browse... and choose the extracted
   FootballHallOfFame folder (the folder containing .project and src).
6. Make sure FootballHallOfFame is checked. Click Finish.
7. In Package Explorer, expand FootballHallOfFame > src > main.
8. Right-click Main.java > Run As > Java Application.

IMPORTANT
- Do NOT create another Java project and copy the src folder into the wrong
  location if you use the import method above.
- If Eclipse asks to switch workspace, you may stay in your current workspace.
- The project uses Java 17 compliance metadata. If your Eclipse only has a
  different JDK installed, right-click project > Properties > Java Build Path
  > Libraries and select an installed JRE, then check Project > Properties
  > Java Compiler to use a compatible compiler level.
- No external libraries are required.

The source code was compiled successfully with javac 21.
