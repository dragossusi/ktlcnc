import java.io.File
import org.gradle.api.Project

object NativePaths {
  fun getNativePaths(project: Project): List<String> {
    val home = project.requirePath("LINUXCNC_HOME", "linuxcnc.home")
    val jdk =
      project.getPath("LINUXCNC_JDK", "linuxcnc.jdk")
        ?: requireNotNull(System.getenv("JAVA_HOME")) { "Linuxcnc jdk not set" }
    return listOf(
      File(home, "lib").path,
      File(jdk, "lib").path,
    )
  }
}
