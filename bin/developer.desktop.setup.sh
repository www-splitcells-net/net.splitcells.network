#!/usr/bin/env sh
# SPDX-License-Identifier: EPL-2.0 OR GPL-2.0-or-later
# SPDX-FileCopyrightText: Contributors To The `net.splitcells.*` Projects

# Sets up the developer's desktop environment, which is specific to this project.
# Do not blindly execute this.
# The main advantage of this script is the fact, that it documents and supports a working setup on Ubuntu LTS.

# On Ubuntu the snap installation of gitui does not seem to work.
# Ubuntu's Java and Maven are highly unlikely to match this project's required versions.

# On Ubuntu apt might install Java JRE via Maven, which creates the following misleading error: Fatal error compiling: error: release version 21 not supported
# Also do not forget to restart all shells, if problems persist.
# TODO Consider development via container as main one.

# Generic Tooling
curl --proto '=https' --tlsv1.2 -sSf https://sh.rustup.rs | sh
sudo apt install make
cargo install gitui --locked
command -v sudo && command -v snap && sudo snap install claude-code
sudo apt install tea # This is a Codeberg client, that is used for creating pull requests.

# For now Claude-Desktop is only installed by hand, when needed.
# As the echo command cannot be executed multiple times without side effects these commands are disabled,
# so these are only used manually
#
# sudo apt install -y curl gnupg
# sudo curl -fsSLo /usr/share/keyrings/claude-desktop-archive-keyring.asc https://downloads.claude.ai/claude-desktop/key.asc
# echo "deb [arch=amd64,arm64 signed-by=/usr/share/keyrings/claude-desktop-archive-keyring.asc] https://downloads.claude.ai/claude-desktop/apt/stable stable main" | sudo tee /etc/apt/sources.list.d/claude-desktop.list
# sudo apt update && sudo apt install -y claude-desktop

# Java and Maven
sudo apt install -y openjdk-25-jdk
curl -s "https://get.sdkman.io" | bash
source "/home/mavo-stream/.sdkman/bin/sdkman-init.sh"
sdk install maven
sdk install mvnd
mvnd --stop
  # Reset Maven Daemon just in case, there is an instance running with an incorrect config.
  # This can be the case, if mvnd was already present.

# TODO This did not work and configuring the Gnome Terminal GUI directly instead worked.
# chsh -s "$(command -v fish)" # That fish as the default terminal for better autocompletion.
# TODO fish_add_path -a /home/mavo-stream/.sdkman/candidates/maven/current/bin
# TODO fish_add_path -a /home/mavo-stream/.sdkman/candidates/mvnd/current/bin