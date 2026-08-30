package io.github.piotrhoppe.netbeans_readme_project;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.logging.Logger;
import java.util.stream.Stream;
import org.netbeans.api.project.Project;
import org.netbeans.spi.project.ProjectFactory;
import org.netbeans.spi.project.ProjectState;
import org.openide.filesystems.FileObject;
import org.openide.util.lookup.ServiceProvider;

/**
 *
 * @author Piotr Hoppe <piotrhoppe@users.noreply.github.com>
 */
@ServiceProvider(service = ProjectFactory.class)
public class ReadMeProjectFactory implements ProjectFactory {
    public static final String PROJECT_FILE = "readme";
    private static final Logger LOG = Logger.getLogger(ReadMeProjectFactory.class.getName());

    @Override
    public boolean isProject(FileObject projectDirectory) {
        Path projectDir = Paths.get(projectDirectory.getPath());

        try (Stream<Path> files = Files.list(projectDir)) {
            if (files.filter(Files::isRegularFile).filter(path -> path.getFileName().toString().toLowerCase().contains("readme")).count() > 0) {
                return true;
            }
        } catch (IOException e) {
            System.err.println("IO Error: " + e.getMessage());
        }
        return false;
    }

    @Override
    public Project loadProject(FileObject projectDirectory, ProjectState state) throws IOException {
        return isProject(projectDirectory) ? new ReadMeProject(projectDirectory, state) : null;
    }

    @Override
    public void saveProject(Project project) throws IOException, ClassCastException {

    }

}
