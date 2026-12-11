#!/usr/bin/env sh
# SPDX-License-Identifier: EPL-2.0 OR GPL-2.0-or-later
# SPDX-FileCopyrightText: Contributors To The `net.splitcells.*` Projects

set -e

git add . && git diff --quiet && git diff --cached --quiet || sh -c "echo There are changes left to commit. ; exit 1"

bin/ai.prompt.sh "Maintain the changelogs."
bin/ai.prompt.sh "Search for security vulnerabilities in all source code."
bin/ai.prompt.sh "Review the commits of the last 7 days."