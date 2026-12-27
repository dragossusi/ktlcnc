import org.gradle.api.Project

object NativePaths {
    fun getNativePaths(rootProject: Project): List<String> {
        val home = rootProject.requirePath(
            "LINUXCNC_HOME",
            "linuxcnc.home"
        )

        val jdk = rootProject.getPath(
            "LINUXCNC_JDK",
            "linuxcnc.jdk"
        ) ?: requireNotNull(System.getenv("JAVA_HOME")) {
            "Linuxcnc jdk not set"
        }

        return listOf(
            "$home/lib",
            "$jdk/lib",
            //native path
            //linuxcnc/lib
            //jdk/lib
        )
    }

    private fun requireEnv(name: String) = System.getenv(name)
        ?: throw IllegalArgumentException("$name env not set")
}