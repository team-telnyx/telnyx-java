# Java CodeQL benchmark

With advanced setup inactive, set the repository variable `JAVA_CODEQL_BENCHMARK` to `true` before a pull request event from the same repository's `ci/java-codeql-fleet-20261231` branch to `master`. Remove the variable after collecting samples. The variable adds a read-only JVM baseline alongside the optimized preview. Neither job uploads results or databases. Leave default setup and `JAVA_CODEQL_ADVANCED` unchanged.

Compare successful baseline and JVM preview jobs from the same run and SHA. Check the main and test counts and path digests in the job summaries, then compare the rule and finding digests in the logs. Investigate any differences before interpreting timings. Archive membership confirms that the database contains the tracked SDK source paths. It does not measure query coverage.

Compare median trace and analysis seconds separately over repeated paired runs. The trace includes Gradle startup and dependency resolution. Analysis time includes the interval from Gradle completion through the analyze action. Record runner resources and any timeouts or memory failures alongside the timings.
