/* SPDX-License-Identifier: EPL-2.0 OR GPL-2.0-or-later
 * SPDX-FileCopyrightText: Contributors To The `net.splitcells.*` Projects
 */
package net.splitcells.website.server.projects.extension.impls;

import net.splitcells.dem.data.set.Set;
import net.splitcells.dem.resource.Trail;
import net.splitcells.website.server.projects.ProjectsRenderer;
import net.splitcells.website.server.projects.ProjectsRendererI;
import net.splitcells.website.server.projects.RenderRequest;
import net.splitcells.website.server.projects.RenderResponse;
import net.splitcells.website.server.projects.extension.ProjectsRendererExtension;
import net.splitcells.website.server.security.authorization.AdminRole;

import java.nio.file.Path;
import java.util.Optional;

import static net.splitcells.dem.data.set.Sets.setOfUniques;
import static net.splitcells.dem.resource.Trail.trail;
import static net.splitcells.website.server.projects.RenderResponse.renderResponse;
import static net.splitcells.website.server.security.authorization.AdminRole.ADMIN_ROLE;
import static net.splitcells.website.server.security.authorization.Authorization.missesRole;

/**
 * Rebuilds the file layout of the webserver.
 * This is the list of files, when all pages of the webserver are rendered.
 * Only {@link AdminRole#ADMIN_ROLE} is allowed to rebuild the layout,
 * in order to prevent DoS attacks.
 */
public class BuildLayoutExtension implements ProjectsRendererExtension {
    private static final Trail PATH = trail("net/splitcells/website/layout/build.html");

    public static BuildLayoutExtension buildLayoutExtension() {
        return new BuildLayoutExtension();
    }

    private BuildLayoutExtension() {

    }

    @Override public RenderResponse render(RenderRequest request, ProjectsRenderer projectsRenderer) {
        if (!request.trail().equalContents(PATH)) {
            return renderResponse(Optional.empty());
        }
        if (missesRole(request.userSession(), ADMIN_ROLE)) {
            return projectsRenderer.renderMissingAccessRights(request);
        }
        projectsRenderer.build();
        return renderResponse(projectsRenderer.render("/"));
    }

    @Override public boolean requiresAuthentication(RenderRequest request) {
        return request.trail().equalContents(PATH);
    }

    @Override
    public Set<Path> projectPaths(ProjectsRendererI projectsRenderer) {
        return setOfUniques(Path.of(PATH.unixPathString()));
    }

    @Override
    public Set<Path> projectPaths(ProjectPathsRequest request) {
        return setOfUniques(Path.of(PATH.unixPathString()));
    }
}
