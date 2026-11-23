package io.github.piotrhoppe.netbeans_readme_project;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;
import org.netbeans.api.project.Project;
import org.netbeans.spi.project.ProjectFactory;
import org.netbeans.spi.project.ProjectState;
import org.openide.filesystems.FileObject;
import org.openide.util.lookup.ServiceProvider;
import org.netbeans.api.project.ProjectManager;
import org.netbeans.spi.project.ProjectFactory2;
import org.openide.util.ImageUtilities;

/**
 *
 * @author Piotr Hoppe <piotrhoppe@users.noreply.github.com>
 */
@ServiceProvider(service = ProjectFactory.class, position = Integer.MAX_VALUE)
public class ReadMeProjectFactory implements ProjectFactory2 {

    @Override
    public ProjectManager.Result isProject2(FileObject projectDirectory) {
        if (!isProject(projectDirectory)) {
            return null;
        }

        return new ProjectManager.Result(
                projectDirectory.getNameExt(),
                "io-github-piotrhoppe-readme-project",
                ImageUtilities.loadImageIcon(
                        ReadMeProject.PROJECT_ICON,
                        true));
    }

    @Override
    public boolean isProject(FileObject projectDirectory) {
        Path projectDir = Paths.get(projectDirectory.getPath());

        try (Stream<Path> files = Files.list(projectDir)) {
            if (files.filter(Files::isRegularFile).filter(path -> isReadMeFile(path)).count() > 0) {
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
    
    private boolean isReadMeFile(Path path) {
//        String fileName = path.getFileName().toString();
//
//        return fileName.equalsIgnoreCase("readme") || fileName.equalsIgnoreCase("readme.md");
        String fileName = path.getFileName().toString().toLowerCase();
        if (fileName.startsWith("readme") && (fileName.indexOf(".") == 6 || fileName.length() == 6)) {
            return true;
        }
        return false;
    }

}
