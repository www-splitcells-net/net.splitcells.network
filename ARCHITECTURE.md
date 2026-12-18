----
* SPDX-License-Identifier: EPL-2.0 OR GPL-2.0-or-later
* SPDX-FileCopyrightText: Contributors To The `net.splitcells.*` Projects
----
# Architecture of this Project
> This is the manual for human and AI developers of this project.
## Project Structure
```
net.splitcells.network                            # This repository
├── bin                                           # Commands of this repository
└── projects                                      # Projects of this repository
    ├── net.splitcells.cin                        # Crisis Network: a game based on optimization networks
    ├── net.splitcells.dem                        # Dependency Manager: the standard base framework
    ├── net.splitcells.dem.api                    # Dependency Manager APIs: APIs of the standard base framework
    ├── net.splitcells.dem.ext                    # Dependency Manager Extensions: additional implementations of the standard base framework 
    ├── net.splitcells.dem.source                 # Java source code checker
    ├── net.splitcells.gel.core                   # Generic Allocator Core: basis for the optimization framework
    ├── net.splitcells.gel.doc                    # Generic Allocator Documentation
    ├── net.splitcells.gel.editor                 # Generic Allocator Editor
    ├── net.splitcells.gel.ext                    # Generic Allocator Extensions: additional implementations for the Generic Allocator
    ├── net.splitcells.gel.quickstart             # Generic Allocator Quickstart examples
    ├── net.splitcells.gel.ui                     # Generic Allocator User Interface
    ├── net.splitcells.maven.plugin.check         # Maven plugin for checking source code
    ├── net.splitcells.maven.plugin.resource.list # Maven plugin for Resource Inventories
    ├── net.splitcells.network                    # Network's main namespace, guidelines and documentation
    ├── net.splitcells.network.system             # Network System: bundling all projects into one for deployment
    ├── net.splitcells.network.worker             # Network Worker: Commands for working on the repos and servers of the project cluster
    ├── net.splitcells.network.worker.via.java    # Network Worker via Java: Java implementation of the Network Worker
    ├── net.splitcells.pom.java.defaults          # Standard Maven POM for Java projects
    ├── net.splitcells.pom.java.deployable        # Maven POM for deployable Java projects
    ├── net.splitcells.pom.java.minimal           # Minimal Maven POM for Java projects
    ├── net.splitcells.project                    # Splitcell's project files structure standard
    ├── net.splitcells.sep                        # State network simulation, analysis and optimization: managing optimization networks
    ├── net.splitcells.shell                      # Shell project: terminal commands management
    ├── net.splitcells.shell.lib                  # Shell library: terminal programs for operating system administration
    ├── net.splitcells.website.content.default    # Default content of the website
    ├── net.splitcells.website.content.minimal    # Minimal content of the website
    ├── net.splitcells.website.server             # Webserver Server
    └── net.splitcells.worker.container.pom       # Maven POM for the Network Worker's containers
```
## Guidelines
> This ia an inventory of all the project's guidelines.
### Intro
* [Introduction and inventory of all projects](../net.splitcells.network.hub/README.md)
* [Entry point to all guidelines](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/index.xml)
### General
* [Architecture Organization: Inherently Broken and Rotten by Design](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/inherently-broken-and-rotten-by-design.xml)
* [Complexity Management](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/complexity-management.xml)
* [Projects](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/project.xml)
* [Task Management](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/task-management.xml)
* [Backwards Compatibility](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/backwards-compatibility.xml)
* [Licensing decisions](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/licensing.xml)
* [Skills for AI assistants](.claude/skills)
### Code, Build and Infrastructure
* [General Code Guidelines](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/program-code.xml)
* [Testing](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/test.xml)
* [Dependencies](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/dependency.xml)
* [Technologies used by the project](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/technology-stack.xml)
* [File and folder structure of projects](projects/net.splitcells.project/src/main/md/net/splitcells/project/guidelines/file-structure.md)
* [Supported file formats](projects/net.splitcells.network/src/main/md/net/splitcells/network/guidelines/source-types.md)
### Documentation and Writing
* [General Documentation Guidlines](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/documentation.xml)
* [Style of texts and titles](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/writing.xml)
* [Web Design](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/web-design.xml)
### Standards Usage
* [ANTLR4 grammar](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/standard-usage/antlr4.xml)
* [Bash](projects/net.splitcells.network/src/main/md/net/splitcells/network/guidelines/standard-usage/bash.md)
* [Changelog](projects/net.splitcells.network/src/main/md/net/splitcells/network/guidelines/standard-usage/changelog.md)
* [Dotfile management via Chezmoi](projects/net.splitcells.network/src/main/md/net/splitcells/network/guidelines/standard-usage/chezmoi.md)
* [CommonMark](projects/net.splitcells.network/src/main/md/net/splitcells/network/guidelines/standard-usage/commonmark.md)
* [CSS](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/standard-usage/css.xml)
* [Filesystem conventions](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/standard-usage/filesystem.xml)
* [HTML](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/standard-usage/html.xml)
* [Java](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/standard-usage/java.xml)
* [jQuer](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/standard-usage/jquery.xml)
* [Refactoring-friendly linking](projects/net.splitcells.network/src/main/md/net/splitcells/network/guidelines/standard-usage/linking.md)
* [Maven](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/standard-usage/maven.xml)
* [Python](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/standard-usage/python.xml)
* [Shell](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/standard-usage/shell.xml)
* [Additional shell guidelines](projects/net.splitcells.shell/src/main/md/net/splitcells/shell/guidelines/code.md)
* [SSH](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/standard-usage/ssh.xml)
* [SVG](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/standard-usage/svg.xml)
* [XML](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/standard-usage/xml.xml)
* [XSL](projects/net.splitcells.network/src/main/xml/net/splitcells/network/guidelines/standard-usage/xslt.xml)
* [git](projects/net.splitcells.network/src/main/md/net/splitcells/network/guidelines/gist/git.md)
* [PGP](projects/net.splitcells.network/src/main/md/net/splitcells/network/guidelines/gist/pgp.md)
### Project Specifics
* [Meaning of shell command verbs](projects/net.splitcells.shell/src/main/md/net/splitcells/shell/guidelines/dictionary.md)
* [Problem Modelling Guidelines](projects/net.splitcells.gel.doc/src/main/xml/net/splitcells/gel/problem/guidelines.xml)
* [Interactive Optimization](projects/net.splitcells.gel.doc/src/main/xml/net/splitcells/gel/optimization/interactive/guidelines.xml)
* [Optimization Guidelines](projects/net.splitcells.sep/src/main/xml/net/splitcells/sep/guidelines.xml)
* [Crisis Network Guidelines](projects/net.splitcells.cin/src/main/xml/net/splitcells/cin/guidelines.xml)
