/* SPDX-License-Identifier: EPL-2.0 OR GPL-2.0-or-later
 * SPDX-FileCopyrightText: Contributors To The `net.splitcells.*` Projects
 */
package net.splitcells.website.server.project.renderer.extension;

import lombok.val;
import net.splitcells.dem.data.set.Set;
import net.splitcells.dem.data.set.Sets;
import net.splitcells.dem.resource.ContentType;
import net.splitcells.website.server.Config;
import net.splitcells.website.server.project.ProjectRenderer;
import net.splitcells.website.server.processor.BinaryMessage;
import net.splitcells.website.server.projects.ProjectsRenderer;

import java.nio.file.Path;
import java.util.Optional;

import static net.splitcells.dem.resource.ContentType.HTML_TEXT;
import static net.splitcells.website.server.processor.BinaryMessage.binaryMessage;

/**
 * Projects the file tree located "src/main/resources/html/" of the project's folder.
 * <p>
 * TODO Split resources into actual HTML documents and other binary data.
 */
public class ResourceProjectRendererExtension implements ProjectRendererExtension {
    public static ResourceProjectRendererExtension resourceRenderer() {
        return new ResourceProjectRendererExtension();
    }

    private ResourceProjectRendererExtension() {

    }

    @Override
    public Optional<BinaryMessage> renderFile(String path, ProjectRenderer projectRenderer, Config config) {
        return loadResource(path, projectRenderer);
    }

    private Optional<BinaryMessage> loadResource(String path, ProjectRenderer projectRenderer) {
        val legacyPath = Path.of("src/main/resources/html/").resolve(path);
        final Path requestedFile;
        if (projectRenderer.projectFileSystem().isFile(legacyPath)) {
            requestedFile = legacyPath;
        } else {
            requestedFile = Path.of("src/main/resources/").resolve(path);
        }
        if (projectRenderer.projectFileSystem().isFile(requestedFile)) {
            final String format;
            if (path.endsWith(".svg")) {
                format = "image/svg+xml";
            } else if (path.endsWith(".jpg")) {
                format = "image/jpeg";
            } else if (path.endsWith(".css")) {
                format = ContentType.CSS.codeName();
            } else if (path.endsWith(".js")) {
                format = ContentType.JS.codeName();
            } else if (path.endsWith(".txt")) {
                format = ContentType.TEXT.codeName();
            } else if (path.endsWith(".json")) {
                format = ContentType.JSON.codeName();
            } else if (path.endsWith(".gif")) {
                format = ContentType.GIF.codeName();
            } else if (path.endsWith(".zip")) {
                format = ContentType.ZIP.codeName();
            } else {
                format = HTML_TEXT.codeName();
            }
            return Optional.of(binaryMessage(projectRenderer.projectFileSystem().readFileAsBytes(requestedFile)
                    , format));
        }
        return Optional.empty();
    }

    @Override public Optional<BinaryMessage> sourceCode(String path, ProjectsRenderer projectsRenderer, ProjectRenderer projectRenderer) {
        return loadResource(path, projectRenderer);
    }

    @Override
    public Set<Path> projectPaths(ProjectRenderer projectRenderer) {
        final var projectPaths = Sets.<Path>setOfUniques();
        final var htmlPath = Path.of("src/main/resources/html/").normalize();
        if (projectRenderer.projectFileSystem().isDirectory(htmlPath)) {
            projectRenderer.projectFileSystem().walkRecursively(htmlPath)
                    .filter(p -> projectRenderer.projectFileSystem().isFile(p))
                    .map(htmlPath::relativize)
                    .forEach(projectPaths::addAll);
        }
        final var bareResourcePath = Path.of("src/main/resources/").normalize();
        if (projectRenderer.projectFileSystem().isDirectory(bareResourcePath)) {
            projectRenderer.projectFileSystem().walkRecursively(bareResourcePath)
                    .filter(p -> bareResourcePath.startsWith(htmlPath))
                    .filter(p -> projectRenderer.projectFileSystem().isFile(p))
                    .map(bareResourcePath::relativize)
                    .forEach(projectPaths::addAll);
        }
        return projectPaths;
    }
}
