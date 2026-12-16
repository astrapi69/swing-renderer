# Overview

<div style="text-align: center">

[![Java CI with Gradle](https://github.com/astrapi69/swing-renderer/actions/workflows/gradle.yml/badge.svg)](https://github.com/astrapi69/swing-renderer/actions/workflows/gradle.yml)
[![Coverage Status](https://codecov.io/gh/astrapi69/swing-renderer/branch/develop/graph/badge.svg)](https://codecov.io/gh/astrapi69/swing-renderer)
[![Open Issues](https://img.shields.io/github/issues/astrapi69/swing-renderer.svg?style=flat)](https://github.com/astrapi69/swing-renderer/issues)
[![Maven Central](https://img.shields.io/maven-central/v/io.github.astrapi69/swing-renderer)](https://central.sonatype.com/artifact/io.github.astrapi69/swing-renderer)
[![Javadocs](http://www.javadoc.io/badge/io.github.astrapi69/swing-renderer.svg)](http://www.javadoc.io/doc/io.github.astrapi69/swing-renderer)
[![MIT License](http://img.shields.io/badge/license-MIT-brightgreen.svg?style=flat)](http://opensource.org/licenses/MIT)
[![Donate](https://img.shields.io/badge/donate-❤-ff2244.svg)](https://www.paypal.com/cgi-bin/webscr?cmd=_s-xclick&hosted_button_id=GVBTWLRAZ7HB8)
[![Hits Of Code](https://hitsofcode.com/github/astrapi69/swing-renderer?branch=develop)](https://hitsofcode.com/github/astrapi69/swing-renderer/view?branch=develop)

</div>

Provides swing renderers classes.

> Please support this project by simply putting a Github <!-- Place this tag where you want the button to render. -->
<a class="github-button" href="https://github.com/astrapi69/swing-renderer" data-icon="octicon-star" aria-label="Star astrapi69/swing-renderer on GitHub">Star ⭐</a>
>
> Share this library with friends on Twitter and everywhere else you can
>
> If you love this project [![donation](https://img.shields.io/badge/donate-❤-ff2244.svg)](https://www.paypal.com/cgi-bin/webscr?cmd=_s-xclick&hosted_button_id=GVBTWLRAZ7HB8)

# Template from this project

You can derive your java library project from this you can easily and adapt to your specific project if you follow the
instruction from this [medium blog](https://asterios-raptis.medium.com/new-github-template-repository-feature-ec09afe261b8)

## Note

No animals were harmed in the making of this library.

## License

The source code comes under the liberal MIT License, making swing-renderer great for all types of applications.

## gradle dependency

Replace the variable ${latestVersion} with the current latest version: [![Maven Central](https://img.shields.io/maven-central/v/io.github.astrapi69/swing-renderer)](https://central.sonatype.com/artifact/io.github.astrapi69/swing-renderer)

You can first define the version in the ext section and add than the following gradle dependency to
your project `build.gradle` if you want to import the core functionality of swing-renderer:

define version in file gradle.properties

```
swingRendererVersion=${latestVersion}
```

or in build.gradle ext area

```
    swingRendererVersion = "${latestVersion}"
```

then add the dependency to the dependencies area

```
    implementation("io.github.astrapi69:swing-renderer:$swingRendererVersion")
```

## Maven dependency

The library is on Maven Central. Check out [Maven Central](https://central.sonatype.com/artifact/io.github.astrapi69/swing-renderer) for the latest release.

Add the following maven dependency to your project `pom.xml` if you want to import the core
functionality of swing-renderer:

Than you can add the dependency to your dependencies:

    <properties>
            ...
        <!-- swing-renderer version -->
        <swing-renderer.version>${latestVersion}</swing-renderer.version>
            ...
    </properties>
            ...
        <dependencies>
            ...
            <!-- swing-renderer DEPENDENCY -->
            <dependency>
                <groupId>io.github.astrapi69</groupId>
                <artifactId>swing-renderer</artifactId>
                <version>${swing-renderer.version}</version>
            </dependency>
            ...
        </dependencies>

## Support this project

If swing-renderer is useful to you, a star on [GitHub](https://github.com/astrapi69/swing-renderer) helps others find it.
Sharing it or reporting a bug helps just as much.

If you would like to contribute financially, the channels are on the repository's Sponsor button, which
reads [.github/FUNDING.yml](.github/FUNDING.yml): GitHub Sponsors, Liberapay, Ko-fi and PayPal.

## Semantic Versioning

The versions of swing-renderer are maintained with the Semantic Versioning guidelines.

Release version numbers will be incremented in the following format:

`<major>.<minor>.<patch>`

For detailed information on versioning you can visit the [wiki page](https://github.com/lightblueseas/mvn-parent-projects/wiki/Semantic-Versioning).

## Releasing

What a release consists of, in the order it is run:

1. **One pull request** with the CHANGELOG entry and `projectVersion` without `-SNAPSHOT`
   (`docs: changelog for vX.Y, and the version that carries it`), the build green on it.
2. **The release gate** on the head of that pull request: the family's `library-gate.yml` in
   [astrapi69/astrapi69](https://github.com/astrapi69/astrapi69), started by `workflow_dispatch`, once per
   consumer (swing-tree-component and mystic-crypt-ui), each building and testing against the candidate.
3. **Tag the merge commit** `RELEASE-X.Y` (`make tag-release CONFIRM=yes`, which refuses a `-SNAPSHOT`
   version) and push the tag. `publish.yml` uploads to the Central Portal, where the maintainer releases
   the deployment. A pushed tag is never moved or deleted; a failed run is fixed on the branch and re-run.
4. **`master` follows the release**: a fast-forward onto the tag where `master` is an ancestor,
   `git push origin "RELEASE-X.Y^{}:master"`, else a merge of the tag; never a force push, and
   `git diff RELEASE-X.Y master` stays empty.
5. **Verify on Central**: the pom, the jar and their `.asc`, and `gpg --verify` reporting the signing
   subkey.
6. **GitHub release** from the CHANGELOG entry, published after the verification.
7. **Open the next cycle**: `projectVersion` to the next `-SNAPSHOT`, with an empty CHANGELOG heading.
8. **Bump drafts in the consumers**: in every repository of the family that declares swing-renderer, a
   draft pull request that raises it to the release, so that a break shows the day the release appears.

## Want to Help and improve it? ###

The source code for swing-renderer are on GitHub. Please feel free to fork and send pull requests!

Create your own fork of [astrapi69/swing-renderer/fork](https://github.com/astrapi69/swing-renderer/fork)

To share your changes, [submit a pull request](https://github.com/astrapi69/swing-renderer/pull/new/develop).

Don't forget to add new units tests on your changes.

## Contacting the Developers

Do not hesitate to contact the swing-renderer developers with your questions, concerns, comments, bug reports, or feature requests.
- Feature requests, questions and bug reports can be reported at the [issues page](https://github.com/astrapi69/swing-renderer/issues).

## Similar projects

## Credits

## Git hooks

The repository's git hooks live in `.githooks`: `commit-msg` where present, and `pre-commit`, which refuses a
commit whose files Spotless would format. Activate them once per clone or worktree:

```bash
git config core.hooksPath .githooks
```
