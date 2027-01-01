# Development guide

## Set up

You need JDK 21 or later. The Maven wrapper downloads Maven.

```sh
./mvnw verify
```

## Checks

| Command | What it does |
| --- | --- |
| `./mvnw verify` | Everything CI runs |
| `./mvnw spotless:apply` | Format |
| `./mvnw test` | Tests only |

Before opening a pull request, run them all:

```sh
./mvnw verify
```

## Layout

| Path | What it is |
| --- | --- |
| `src/main/java/` | The library. Change the `com.example` group to a domain you own |
| `src/test/java/` | Tests |

## Releases

Maintainers do not edit versions by hand. After each merge, [Release Please](https://github.com/googleapis/release-please) updates a release pull request with the next version and the [changelog](../CHANGELOG.md), from the titles of the merged pull requests. Merging that pull request creates the tag and the GitHub release.

GitHub does not start CI by itself on a pull request opened by a workflow. When the release pull request asks for it, review the changes and choose **Approve workflows to run**.

The tag is the release: [JitPack](https://jitpack.io/) builds it on demand. To publish on Maven Central, add the [Central Publishing plugin](https://central.sonatype.org/publish/publish-portal-maven/), which needs a verified domain and a signing key.
