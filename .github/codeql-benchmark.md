# Java CodeQL benchmark

## Run one paired experiment

With advanced setup inactive, use a same-repository PR from `ci/java-codeql-experiments` to `master`. Choose one exact title below before opening, reopening or synchronizing the PR. Editing the title or adding a label alone does not trigger a scan. No repository variable is needed for this branch. Leave default setup and `JAVA_CODEQL_ADVANCED` unchanged.

| Exact PR title | Change from baseline |
| --- | --- |
| `CodeQL benchmark: workers` | Cap Gradle at two workers. Keep project parallelism enabled. |
| `CodeQL benchmark: memory` | Lower Gradle's maximum heap from 12 GiB to 8 GiB. |
| `CodeQL benchmark: kotlin` | Use a separate Kotlin daemon and disable fallback to in-process compilation. Watch aggregate memory and extraction coverage. |
| `CodeQL benchmark: dependencies` | Pre-resolve external main and test compile dependencies in a temporary copy. Transfer only the Gradle module store into a fresh Gradle home. |
| `CodeQL benchmark: runner` | Use the fixed `ubuntu-24.04-8core` label. Requires the `codeql-larger-runner` PR label and an already approved, available hosted runner with that name. Skip if unavailable. Check CPU and memory in both summaries. |
| `CodeQL benchmark: optimized` | Compare the existing combined tuning against baseline. Use the other profiles to isolate individual effects. |

The baseline runs first on `ubuntu-latest` with Java 21, the repository's worker defaults and in-process Kotlin. Both jobs force fresh `classes testClasses` under manual tracing. Build, configuration and CodeQL dependency/TRAP caches stay off. Neither job uses PR secrets, persists checkout credentials, saves a shared Gradle cache or uploads SARIF or databases. The dependency experiment models a warm module store locally. It includes seeding in total time and cannot measure remote cache transfer costs.

The original `ci/java-codeql-fleet-20261231` preview still uses `JAVA_CODEQL_BENCHMARK=true` to add its optional baseline. Compare that legacy pair manually.

## Interpret results

1. Require both jobs to succeed. Rerun **all jobs** for each sample. The experiment checks a baseline digest bound to the merge SHA, run ID and attempt. It covers separate sorted main and test path sets, rule IDs and finding identities including duplicate counts. An identity uses the rule, primary URI and region. Inspect digest differences before using timings. Archive membership confirms source presence only. It cannot prove equivalent query coverage or data flow.
2. Collect at least three paired samples on the same SHA per profile. Record runner resources, tool versions, cache state, failures and timeouts. Discard comparisons with different analysis modes or tool versions. A missing baseline, incomplete archive or finding mismatch disqualifies a candidate.
3. Compare median trace, analysis and total seconds separately. Trace includes Gradle startup and dependency resolution. Analysis starts when Gradle finishes. Total runs from the first measurement step through evidence collection, excluding queue and post-job cleanup. The candidate target is **under 1,800 seconds**. Check hosted job duration as well. The 150-minute timeout allows slower samples to finish. A fast trace alone does not establish a win.

## Incremental analysis

[GitHub's incremental analysis guide](https://docs.github.com/en/code-security/how-tos/find-and-fix-code-vulnerabilities/scan-from-the-command-line/incremental-analysis) describes automatic handling by the CodeQL action. Inspect init and analyze logs for the effective mode and fallback on both jobs. Record unknown status if the logs are inconclusive. A quick run or a warm Gradle cache does not demonstrate incremental CodeQL analysis.

This PR-only benchmark has no controlled, compatible default-branch overlay database. It cannot isolate overlay reuse. Leave the pinned action in control and do not force undocumented flags, filter to changed files or reuse compiled outputs. Only evaluate a dedicated incremental variant once support for this manual JVM build and a compatible base can be verified against a full same-SHA reference with matching source and security evidence.
