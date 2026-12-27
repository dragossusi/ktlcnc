import org.gradle.api.Project

fun Project.getString(key: String): String? = property(key)?.toString()

fun Project.getPath(
    env: String,
    property: String
): String? = System.getenv(env)
    ?: rootProject.getString(property)

fun Project.requirePath(
    env: String,
    property: String
): String {
    return System.getenv(env)
        ?: rootProject.getString(property)
        ?: throw IllegalStateException("$env not set")
}