# radiusward-analytics

The analytics pages of the radiusward Admin Console: sessions, traffic and authentication outcomes over time. It is a
library, not an application: [radiusward-console](https://github.com/radiusward/radiusward-console) depends on it and
serves its pages under the same login and roles. It is the console module `analytics`
(`AnalyticsModule`); `console.modules.analytics.enabled=false` switches it off.

Today it has one page, `/analytics`, for anyone with the `viewer` role, rendered in the console's layout from
[radiusward-console-common](https://github.com/radiusward/radiusward-console-common). The Druid queries and charts
come next.

## Build

```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 25)   # JDK 25
./mvnw install          # needs radiusward-console-common installed first
```

The tests run the pages in Quarkus with a test identity; no database and no Docker. CI
(`.github/workflows/ci.yml`) runs them on every push to `main` and every pull request, with radiusward-console-common
installed from its `main` branch.

## License

Apache License 2.0, see [LICENSE](LICENSE).
