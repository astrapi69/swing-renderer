## Change log
----------------------

Version 3.5-SNAPSHOT
-------------

CHANGED:

- update of dependency gen-tree to new major version 12, which needs Java 25 as this library does
- the javadoc jar holds no web fonts any more, which made it about 4 MB larger; the pages use the fonts of the system

Version 3.4
-------------

The labels of `NewGenericBaseTreeNodeCellRenderer` follow the look and feel. Like 3.3 this version needs Java 25, and its
public API is compatible with 3.3.

FIXED:

- `NewGenericBaseTreeNodeCellRenderer` draws its labels as the tree of the JDK does: in the colors of the
  current look and feel, one that is set later included, and with the background of the selection, for a node
  without a value as well. A row that is not selected shows the background of its tree. Up to 3.3 a selected
  label was blue and every other one black in every look and feel, which could hardly be read in a dark one,
  nor a selected label in Nimbus. `getSelectedLabelForeground()` and `getLabelForeground()` return null now,
  for the color of the look and feel; a subclass that overrides them keeps its own colors, except in a
  disabled tree, whose labels are drawn disabled now. The other tree renderers of this library draw as before
  (#29)
- the module descriptor requires Lombok only to compile. Up to 3.3 it required it at run time as well, although no
  POM names it, so an application on the module path had to bring it. component-model 2.1, which this library
  depends on, still requires it

CHANGED:

- the labels of `NewGenericBaseTreeNodeCellRenderer` have the font of their tree, up to 3.3 they had the one of
  a label: `JTree.setFont` reaches them now, and in Metal their text is plain instead of bold. Their size
  changes with it, by a few pixels in Metal and Nimbus (#29)
- dependencies raised: commons-lang3 3.20.0 -> 3.22.0, component-model 2 -> 2.1, data-api 5 -> 5.1, gen-tree
  11.1 -> 11.1.2, icon-img-extensions 4.1 -> 4.2, swing-base-components 5.2.1 -> 5.3.1 and tree-api 2.1 -> 2.2.1;
  the tests run on JUnit 6.1.3, from the milestone 5.11.0-M2
- two builds of one commit with the JDK `.sdkmanrc` names give the same bytes, in any directory, locale and time
  zone: `scripts/check-reproducible.sh` builds a commit twice and compares the artifacts. For that the manifest of the
  jar no longer names the build time, the operating system and the patch level of the JDK
- the build compares the public API with the last release and fails on an incompatible change within a
  major version
- Gradle 9.9.4, from 9.7.0

Version 3.3
-------------

FIXED:

- `NewGenericBaseTreeNodeCellRenderer` shows the icon of a leaf: a leaf takes `selectedIconPath` when it is
  selected and set, else `iconPath` when set, else the default leaf icon, as the documentation of
  `GenericTreeElement.iconPath` promises (#24)
- a tree element whose icon path names no resource no longer makes the renderer throw a
  `NullPointerException`: the default icon is shown instead, and the failed lookup is remembered so it is
  not retried on every paint. A tree holding such an element could not be painted before (#24)

CHANGED:

- releases go to Maven Central through the Central Portal, as in the rest of the family: the
  `com.gradleup.nmcp` plugin uploads, the maintainer releases each deployment in the Portal, and a
  `RELEASE-*` tag runs the publish workflow, which signs with the signing subkey that the secret
  `GPG_KEY_ID` names (#18)
- dependencies raised: swing-base-components 5.1 -> 5.2.1, and for the tests file-worker 17.2 -> 21.1 and
  silly-io 3.6 -> 5.0
- a test class that leaves no result now fails the build (#11)
- the GitHub Actions are pinned by their commit, the Gradle dependency graph is submitted to GitHub, and a
  pre-commit hook refuses a commit whose files Spotless would format (#1, #3)
- the README links and the funding text were brought up to date; the template's `HELP.md` and the
  OSSRH credentials are gone (#7, #9, #15)

Version 3.2
-------------

ADDED:

- new libs.versions.toml file for new automatic catalog versions update

CHANGED:

- update gradle to new version 8.8
- update of gradle-plugin dependency 'com.diffplug.spotless:spotless-plugin-gradle' to new minor version 7.0.0.BETA1

Version 3.1
-------------

CHANGED:

- update gradle to new version 8.5-rc-3
- update of gradle-plugin dependency 'io.freefair.gradle:lombok-plugin' to new version 8.4
- update of gradle-plugin dependency 'com.github.ben-manes.versions.gradle.plugin' to new version 0.50.0
- update of gradle-plugin dependency 'org.ajoberstar.grgit:grgit-gradle' to new version 5.2.1
- update of gradle-plugin dependency 'com.diffplug.spotless:spotless-plugin-gradle' to new version 6.22.0
- update of dependency gen-tree to new major version 9
- update of test dependency file-worker to new minor version 17.1
- update of test dependency silly-io to new major version 3
- update of test dependency 'com.github.meanbeanlib:meanbean' to the new version 3.0.0-M9
- update of test dependency junit-jupiter to new milestone version 5.10.1


Version 3
-------------

CHANGED:

- update gradle to new version 8.4-rc-1
- package structure that fits the module name

Version 2
-------------

ADDED:

- new class module-info.java that provides this library as a module

CHANGED:

- update of JDK to newer version 17
- update gradle to new version 8.3
- update of gradle-plugin dependency 'io.freefair.gradle:lombok-plugin' to new version 8.3
- update of gradle-plugin dependency 'com.github.ben-manes.versions.gradle.plugin' to new version 0.48.0
- update of gradle-plugin dependency 'com.diffplug.spotless:spotless-plugin-gradle' to new version 6.21.0

Version 1.2
-------------

ADDED:

- new dependency tree-api in new minor version 1.2

CHANGED:

- update to jdk version 11
- update of gradle to new version 7.6
- update of gradle-plugin dependency 'com.diffplug.spotless:spotless-plugin-gradle' to new version 6.12.1
- update of gradle-plugin dependency 'org.ajoberstar.grgit:grgit-gradle' in version 5.0.0
- update of gradle-plugin dependency 'com.github.ben-manes.versions.gradle.plugin' to new version 0.44.0
- update of gradle-plugin dependency 'io.freefair.gradle:lombok-plugin' to new version 6.6.1

Version 1.1
-------------

ADDED:

- new dependency io.github.astrapi69:component-model in new major version 1

CHANGED:

- removed model classes CheckableItem and CheckableValue that now imported from the new model dependency

Version 1
-------------

ADDED:

- new CHANGELOG.md file created
- moved all renderer classes from swing-tree-component and swing-components repositories to this one

Notable links:
[keep a changelog](http://keepachangelog.com/en/1.0.0/) Don’t let your friends dump git logs into changelogs
