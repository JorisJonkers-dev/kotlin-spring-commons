# Changelog

## [0.11.2](https://github.com/JorisJonkers-dev/kotlin-spring-commons/compare/v0.11.1...v0.11.2) (2026-12-30)


### Bug Fixes

* **ci:** cancel superseded runs and skip label events ([#76](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/76)) ([bae533c](https://github.com/JorisJonkers-dev/kotlin-spring-commons/commit/bae533ceec66b440a4ca683175926fad87bac283))
* **deps:** update dependency io.micrometer:micrometer-core to v1.15.12 [security] ([#82](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/82)) ([4d0abc3](https://github.com/JorisJonkers-dev/kotlin-spring-commons/commit/4d0abc3533e17778314fdfa4bd72ad337da4c5ac))
* **deps:** update dependency io.opentelemetry:opentelemetry-api to v1.67.0 [security] ([#86](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/86)) ([29259e8](https://github.com/JorisJonkers-dev/kotlin-spring-commons/commit/29259e8669468a0aa03acde1feee7155ac2f957d))
* **deps:** update dependency org.springframework.security:spring-security-web to v7.0.6 [security] ([#83](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/83)) ([757b4eb](https://github.com/JorisJonkers-dev/kotlin-spring-commons/commit/757b4ebf86185c75c889861950830ebee4d614a5))
* **deps:** update dependency org.springframework.security:spring-security-web to v7.0.9 [security] ([#95](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/95)) ([05a3b0a](https://github.com/JorisJonkers-dev/kotlin-spring-commons/commit/05a3b0ac251f2622b615bfcbcc71c33159376eea))
* **deps:** update dependency tools.jackson.core:jackson-databind to v3.1.7 [security] ([#84](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/84)) ([d2f2f9a](https://github.com/JorisJonkers-dev/kotlin-spring-commons/commit/d2f2f9af3d2058d952f2806e53aa4aec3834bb5d))
* **deps:** update minor and patch dependencies ([#89](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/89)) ([0a0dfb7](https://github.com/JorisJonkers-dev/kotlin-spring-commons/commit/0a0dfb731ddd3c0e1822d3851c994e80e2fb8103))
* **deps:** update spring.boot to v4.0.7 [security] ([#85](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/85)) ([7b4019d](https://github.com/JorisJonkers-dev/kotlin-spring-commons/commit/7b4019d510ef0a044fd4ac0aaff5d73efa58b39f))

## [0.11.1](https://github.com/JorisJonkers-dev/kotlin-spring-commons/compare/v0.11.0...v0.11.1) (2026-11-12)


### Bug Fixes

* **hygiene:** never cancel a run of the required hygiene checks ([#72](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/72)) ([16ff4bb](https://github.com/JorisJonkers-dev/kotlin-spring-commons/commit/16ff4bb285d9631feef8a54ef153d698fcad50e1))

## [0.11.0](https://github.com/JorisJonkers-dev/kotlin-spring-commons/compare/v0.10.0...v0.11.0) (2026-10-20)


### Features

* **identity:** the Principal adapter, as a Spring Security filter and authentication type ([#56](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/56)) ([69c2aaf](https://github.com/JorisJonkers-dev/kotlin-spring-commons/commit/69c2aaf6f03776cf9a791744967d9d0deea0dc73))

## [0.10.0](https://github.com/JorisJonkers-dev/kotlin-spring-commons/compare/v0.9.3...v0.10.0) (2026-10-16)


### ⚠ BREAKING CHANGES

* remove the unused MatchCandidate type from sync-core. No pass or service ever produced one, and no consumer in the estate uses it.

### Tests

* keep only tests that specify behaviour ([#49](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/49)) ([5d8a11c](https://github.com/JorisJonkers-dev/kotlin-spring-commons/commit/5d8a11caabe3c3dfa0911b3db303fa98405f6c55)), closes [#48](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/48)

## [0.9.3](https://github.com/JorisJonkers-dev/kotlin-spring-commons/compare/v0.9.2...v0.9.3) (2026-08-27)


### Bug Fixes

* **web:** make exception handlers proxyable so ProblemDetail survives CGLIB ([#37](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/37)) ([76e9884](https://github.com/JorisJonkers-dev/kotlin-spring-commons/commit/76e9884f14f9b2f3d0dbc774ba593e9eb4bd83cc))

## [0.9.2](https://github.com/JorisJonkers-dev/kotlin-spring-commons/compare/v0.9.1...v0.9.2) (2026-08-27)


### Bug Fixes

* **web:** stop returning exception internals in problem details ([#34](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/34)) ([b7a99c4](https://github.com/JorisJonkers-dev/kotlin-spring-commons/commit/b7a99c4534912ce13bb45cbec799e593e924f272))

## [0.9.1](https://github.com/JorisJonkers-dev/kotlin-spring-commons/compare/v0.9.0...v0.9.1) (2026-08-27)


### Bug Fixes

* **email:** register EmailService instead of silently skipping it ([#35](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/35)) ([5b61eba](https://github.com/JorisJonkers-dev/kotlin-spring-commons/commit/5b61eba91558d8f8fecb2bfaca7ff08f758220fc))
* renormalize gradlew.bat line endings ([#30](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/30)) ([1ed87b6](https://github.com/JorisJonkers-dev/kotlin-spring-commons/commit/1ed87b6a4b7652cc0ce282d8c7c7e5360c5aa692))

## [0.9.0](https://github.com/JorisJonkers-dev/kotlin-spring-commons/compare/v0.8.0...v0.9.0) (2026-06-30)


### Features

* **sync:** generic hexagonal sync framework (sync-core + sync-spring) ([#10](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/10)) ([b81797b](https://github.com/JorisJonkers-dev/kotlin-spring-commons/commit/b81797b2dc3e876132421f6e42a1656c7c16fcf3))

## [0.8.0](https://github.com/JorisJonkers-dev/kotlin-spring-commons/compare/v0.7.1...v0.8.0) (2026-06-29)


### Features

* add system test harness module ([#8](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/8)) ([a67518b](https://github.com/JorisJonkers-dev/kotlin-spring-commons/commit/a67518b1ea46c2e6d6d469cc40a3910671f38486))

## [0.7.1](https://github.com/JorisJonkers-dev/kotlin-spring-commons/compare/v0.7.0...v0.7.1) (2026-06-29)


### Bug Fixes

* align repo hygiene and CI warnings ([#5](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/5)) ([b86de94](https://github.com/JorisJonkers-dev/kotlin-spring-commons/commit/b86de942553ff7412ad2c68be55afb1de3ac6798))

## [0.7.0](https://github.com/JorisJonkers-dev/kotlin-spring-commons/compare/v0.6.5...v0.7.0) (2026-06-28)


### Features

* publish commons under JorisJonkers Maven coordinates ([#3](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/3)) ([8df8420](https://github.com/JorisJonkers-dev/kotlin-spring-commons/commit/8df842016d9ac12043b85af3cf1094e5e5e457dd))

## [0.6.5](https://github.com/JorisJonkers-dev/kotlin-spring-commons/compare/v0.6.4...v0.6.5) (2026-06-17)


### Bug Fixes

* **web:** GlobalExceptionHandler outranks Boot's built-in problem-details handler ([#25](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/25)) ([adbf8f2](https://github.com/JorisJonkers-dev/kotlin-spring-commons/commit/adbf8f2d8b1739e65875c594257df6d2e1935a31))

## [0.6.4](https://github.com/JorisJonkers-dev/kotlin-spring-commons/compare/v0.6.3...v0.6.4) (2026-06-17)


### Bug Fixes

* **web:** map HandlerMethodValidationException to 422 ([#23](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/23)) ([44a6343](https://github.com/JorisJonkers-dev/kotlin-spring-commons/commit/44a634357f3cbfd30cce571d76fffc01aca7e748))

## [0.6.3](https://github.com/JorisJonkers-dev/kotlin-spring-commons/compare/v0.6.2...v0.6.3) (2026-06-17)


### Bug Fixes

* **web:** expose spring-security-web transitively (api) ([#21](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/21)) ([c9fd3e7](https://github.com/JorisJonkers-dev/kotlin-spring-commons/commit/c9fd3e72e7fdd30a7069ad5ed1172713c367cd3e))

## [0.6.2](https://github.com/JorisJonkers-dev/kotlin-spring-commons/compare/v0.6.1...v0.6.2) (2026-06-16)


### Bug Fixes

* **ci:** stop Release and Publish workflows racing to publish ([#19](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/19)) ([7a68a13](https://github.com/JorisJonkers-dev/kotlin-spring-commons/commit/7a68a1364693627f5aec1301b6d28ea1da502ad6))

## [0.6.1](https://github.com/JorisJonkers-dev/kotlin-spring-commons/compare/v0.6.0...v0.6.1) (2026-06-16)


### Bug Fixes

* **web:** load WebUtilitiesAutoConfiguration without springdoc on the classpath ([#17](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/17)) ([e67bea0](https://github.com/JorisJonkers-dev/kotlin-spring-commons/commit/e67bea04c100e511e58e53f0be64776dde46388f))

## [0.6.0](https://github.com/JorisJonkers-dev/kotlin-spring-commons/compare/v0.5.0...v0.6.0) (2026-06-16)


### Features

* **identity:** shared forward-auth identity module ([#15](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/15)) ([86103ff](https://github.com/JorisJonkers-dev/kotlin-spring-commons/commit/86103ffec0771e3cf27ba9b351e8c7d894b08a81))

## [0.5.0](https://github.com/JorisJonkers-dev/kotlin-spring-commons/compare/v0.4.0...v0.5.0) (2026-06-09)


### Features

* vault transit jwks, problemdetail/csrf/rate-limit, system-test support (round 3) ([#10](https://github.com/JorisJonkers-dev/kotlin-spring-commons/issues/10)) ([0c4ec8a](https://github.com/JorisJonkers-dev/kotlin-spring-commons/commit/0c4ec8aea81666c26eaae42c1215de2eaf33fd7c))
