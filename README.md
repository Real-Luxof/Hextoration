# Hextoration
Resurrection, reconstruction, restoration!  
All in Hex Casting.  

# NOTICE
If you're planning on contributing to this project, I recommend you use IntelliJ IDEA because it works flawlessly. However, if you're using planning on using VS Code with the Language Support for Java(TM) by Red Hat (like me), know that:
- You have to reload a few projects or your entire workspace if you want to see changes in the `common` subproject appear in `fabric`, `forge`, or `neoforge`.
- The Gradle For Java extension seems to hate this place, so don't bother.
- There's tasks for Stonecutter commands already set up (I have personally bound Tasks: Run Tasks to Ctrl + R -> T). Identical run configs as well if you don't fancy tasks.
- There's run configs to build the mod and run the various subprojects.  
That aside, you can find `gradlew build`'s outputs in the root `build/libs/` instead of `[subproject]/versions/[version]/build/libs`.
