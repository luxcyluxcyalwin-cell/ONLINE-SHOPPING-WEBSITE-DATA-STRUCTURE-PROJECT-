ShopSmart Java source files

IMPORTANT: Main.java must be used with the matching class files included in this ZIP. It will not compile against the older versions already in your C:\OnlineShopping folder.

Steps:
1. Make a backup of C:\OnlineShopping.
2. Extract all .java files from this ZIP.
3. Copy ALL .java files from this ZIP into C:\OnlineShopping and choose Replace for matching files.
4. Open the C:\OnlineShopping terminal in VS Code.
5. Run: del *.class   (PowerShell: Remove-Item *.class -ErrorAction SilentlyContinue)
6. Run: javac *.java
7. Run: java Main

Do not copy Main.java alone unless the other Java classes already match this version.
