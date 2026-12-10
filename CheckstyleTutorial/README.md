# Checkstyle Tutorial and Mini Lab (VS Code version)

The handout is written for IntelliJ IDEA. This folder does the same
assignment in VS Code. Every step below says what the handout asks for, what
to do in VS Code, and whether it is done.

```
CheckstyleTutorial/
├── checkstyle-14.5.0-all.jar      Checkstyle itself (not committed: *.jar is in .gitignore)
├── .vscode/
│   ├── settings.json              4-space indents, 80-column ruler, final newline
│   └── tasks.json                 "Checkstyle: Sun Checks" / "Google Checks" tasks
├── src/
│   ├── CheckstyleExample.java     the lab file (fixed)
│   ├── sun_checks.xml             Sun style config (matches the 14.5.0 jar)
│   └── google_checks.xml          Google style config (matches the 14.5.0 jar)
└── results/                       command-line results, before and after the fixes
```

## Step 0: Prerequisites

- [x] JDK installed. Check with `java -version` (this Mac has Temurin 25).
- [x] VS Code with the **Extension Pack for Java** (`vscjava.vscode-java-pack`).
- [x] Open **this folder** in VS Code: *File → Open Folder… →
      `CS-202/CheckstyleTutorial`*. VS Code only reads the `.vscode` settings
      and tasks of the folder you open, so opening the whole `CS-202` repo
      will not load them.

## Part 1: Checkstyle from the command line

### 1. Download Checkstyle

- [x] From <https://github.com/checkstyle/checkstyle/releases/>, under
      **Assets** of the latest release, download `checkstyle-14.5.0-all.jar`.
      Put it in `CheckstyleTutorial/`.
- [x] Download the Sun and Google config files into `src/`, next to the
      source file. The handout links the `master` branch. These copies come
      from the `checkstyle-14.5.0` tag so they match the jar.

The jar is not committed. To download everything again on another computer:

```bash
cd "CheckstyleTutorial" && curl -L -o checkstyle-14.5.0-all.jar https://github.com/checkstyle/checkstyle/releases/download/checkstyle-14.5.0/checkstyle-14.5.0-all.jar
```

### 2. Run a check from the terminal

In VS Code open the terminal (`` Ctrl+` ``), then:

```bash
cd src
```

```bash
java -jar ../checkstyle-14.5.0-all.jar -c sun_checks.xml CheckstyleExample.java -o ../results/sun_results.txt
```

```bash
java -jar ../checkstyle-14.5.0-all.jar -c google_checks.xml CheckstyleExample.java -o ../results/google_results.txt
```

The handout's command says `checkstyle-<release_number>.jar`. The file you
download is named `...-all.jar`, so use that name. Leave out
`-o <file>` to print the results in the terminal instead.

- [x] Done. The saved results are in `results/`:

| Results file | Rules | Violations |
| --- | --- | --- |
| `sun_results_before.txt` | Sun, original file | **14** |
| `google_results_before.txt` | Google, original file | **52** |
| `sun_results_after.txt` | Sun, fixed file | **1** (package-info.java, exempt) |
| `google_results_after.txt` | Google, fixed file | 40 (not part of the lab) |

## Part 2: Setting up the editor (IntelliJ steps → VS Code)

| Handout (IntelliJ) | VS Code equivalent | Status |
| --- | --- | --- |
| Install the **CheckStyle-IDEA** plugin | The downloaded jar plus two tasks in `.vscode/tasks.json`. They list each violation in the **Problems** panel and underline it in the editor. | [x] |
| Settings → Tools → Checkstyle → tick **Treat Checkstyle errors as warnings** | `"severity": "warning"` in each task's problem matcher | [x] |
| Tick **Sun Checks** as the active configuration | **Checkstyle: Sun Checks** is the default test task | [x] |
| New project **CheckstyleTutorial** | This folder | [x] |
| `src` → New → Java Class **CheckstyleExample**, paste in the given code | `src/CheckstyleExample.java` (the copy from Canvas) | [x] |
| Click the **CheckStyle** tool window at the bottom left | Terminal panel (raw output) plus Problems panel (`⇧⌘M`) | [x] |

## Part 3: Using Checkstyle in VS Code

1. `⇧⌘P` → **Tasks: Run Task** → **Checkstyle: Sun Checks**. This is the
   handout's "Rules → Sun Checks → green arrow".
2. Open the **Problems** panel (`⇧⌘M`). Each line is one violation. Click it to
   jump to the code.
3. `⇧⌘P` → **Tasks: Run Task** → **Checkstyle: Google Checks**. Compare the
   count with Sun's. The two style guides check for different things, for
   example 2-space indents in Google and 4-space indents in Sun, so the
   number and kinds of errors change.
4. Switch back to **Checkstyle: Sun Checks** for the mini lab.

Tip: once Sun Checks is the default test task, you can also run it with
`⇧⌘P` → **Tasks: Run Test Task**.

## Part 4: Mini lab (fix every Sun Checks error)

### Rules from the handout

- Don't delete a line to hide an error, unless deleting it doesn't change what
  the program does.
- The output must stay the same.
- You may add lines, change lines, and add or remove white space.
- The `package-info.java` error doesn't need fixing.

### Workflow

1. **Before** changing anything, run the program and save its output (see
   "Proof the output is unchanged" below).
2. Run **Checkstyle: Sun Checks**. Work down the Problems list one item at a
   time. The rule name in `[brackets]` says what is wrong.
3. Run the check again after each group of fixes until only `JavadocPackage`
   remains.
4. Run the program again and compare the output with step 1.

### The 14 Sun errors and how each was fixed

| # | Line | Rule | What was wrong | Fix |
| --- | --- | --- | --- | --- |
| 1 | 1 | `NewlineAtEndOfFile` | File ended right after the last `}` | Added a newline at the end. `files.insertFinalNewline` now does this on save. |
| 2 | 1 | `JavadocPackage` | No `package-info.java` | **Exempt.** The handout says you can leave it. |
| 3 | 10 | `FinalClass` | The class has only a private constructor, so it should be `final` | `public final class CheckstyleExample` |
| 4 | 16 | `MissingJavadocMethod` | `main` had no Javadoc | Added a `/** ... */` block with `@param args` and `@throws IOException` |
| 5 | 16 | `FinalParameters` | The parameter `args` was not `final` | `main(final String[] args)`. `args` is never reassigned, so this is safe. |
| 6 | 18 | `LineLength` (168 > 80) | Long string literal | Split it into three pieces joined with `+`. Sun's `OperatorWrap` rule wants the `+` at the start of the next line. The joined text is the same. |
| 7 | 20 | `RightCurly` | `}` and `else` were on separate lines | Fixed by removing the empty `else` (see 8) |
| 8 | 21 | `EmptyBlock` | `else {}` has no statements | **Deleted `else {}`.** An empty `else` does nothing, so deleting it doesn't change the program. The handout allows this. |
| 9 | 21 | `WhitespaceAround` | `{` not followed by a space | Fixed by 8 |
| 10 | 21 | `WhitespaceAround` | `}` not preceded by a space | Fixed by 8 |
| 11 | 32 | `LeftCurly` | `{` of `while (portNotFound)` was on its own line | Moved it to the end of the `while` line |
| 12 | 37 | `RightCurly` | `}` and `catch` were on separate lines | `} catch (Exception e) {` |
| 13 | 39 | `LineLength` (106 > 80) | Long string literal | Split it into two pieces. The second piece keeps all **38 spaces** and the `\n`, so the printed text is unchanged. |
| 14 | 60 | `LeftCurly` | `{` of `while (true)` was two lines below it, after a blank line | `while (true) {`. Only a blank line was removed. |

Result: `Checkstyle ends with 1 errors.` The one left is `JavadocPackage`
(see `results/sun_results_after.txt`).

### Proof the output is unchanged

The original and the fixed program were each compiled and run in all three
cases, and their output was compared byte for byte:

| Case | How it was run | Result |
| --- | --- | --- |
| No port | `java src/CheckstyleExample.java` | identical |
| Free port | `java src/CheckstyleExample.java 18731` | identical (`Server listening on port: 18731`) |
| Port already in use | Same port while another copy holds it, then type a new port at `Enter port:` | identical |

To check it yourself, run the no-port case from the terminal (or the
**Run CheckstyleExample (no port)** task):

```bash
java src/CheckstyleExample.java
```

With a port, the program prints `Server listening on port: N` and then loops
forever on purpose. Press `Ctrl+C` to stop it.

## Part 5: Before you submit

- [ ] Open the folder in VS Code and run **Checkstyle: Sun Checks** once
      yourself. Make sure the Problems panel shows only the
      `package-info.java` warning. Take a screenshot if your instructor wants
      one.
- [ ] Commit the work. The repo's `.gitignore` keeps the jar out.
- [ ] Submit whatever Canvas asks for: usually the fixed
      `CheckstyleExample.java`, and maybe the results files or a screenshot.
