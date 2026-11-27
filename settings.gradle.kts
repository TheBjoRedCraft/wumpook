include("wumpook-api")
include("wumpook-test")

if (!providers.gradleProperty("jitpack").isPresent) {
    include(":wumpook-test-remote")
}