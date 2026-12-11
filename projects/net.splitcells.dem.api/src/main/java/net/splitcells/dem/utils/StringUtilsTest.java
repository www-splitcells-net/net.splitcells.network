/* SPDX-License-Identifier: EPL-2.0 OR GPL-2.0-or-later
 * SPDX-FileCopyrightText: Contributors To The `net.splitcells.*` Projects
 */
package net.splitcells.dem.utils;

import net.splitcells.dem.testing.Assertions;
import org.junit.jupiter.api.Test;

import static net.splitcells.dem.data.atom.Bools.require;
import static net.splitcells.dem.data.atom.Bools.requireNot;
import static net.splitcells.dem.data.atom.Integers.requireEqualInts;
import static net.splitcells.dem.testing.Assertions.requireEquals;
import static net.splitcells.dem.testing.Assertions.requireThrow;
import static net.splitcells.dem.utils.StringUtils.*;

public class StringUtilsTest {

    @Test
    public void testIntToOrdinal() {
        requireEquals(intToOrdinal(1), "1st");
        requireEquals(intToOrdinal(2), "2nd");
        requireEquals(intToOrdinal(3), "3rd");
        requireEquals(intToOrdinal(4), "4th");
        requireThrow(() -> intToOrdinal(0));
        requireThrow(() -> intToOrdinal(-1));
    }

    @Test
    public void testCountChar() {
        requireEqualInts(1, countChar("abcdefg", 'a'));
        requireEqualInts(2, countChar("abcdefga", 'a'));
        requireEqualInts(2, countChar("aabcdefg", 'a'));
        requireEqualInts(0, countChar("bcdefg", 'a'));
    }

    @Test
    public void testMultiple() {
        requireEquals(multiple("23", 3), "232323");
    }

    @Test
    public void testParseInt() {
        requireEquals(StringUtils.parseInt("123"), 123);
    }

    @Test
    public void testIsInt() {
        require(StringUtils.isInt("123"));
        requireNot(StringUtils.isInt("++123"));
    }

    @Test
    public void testRemovePrefix() {
        requireEquals(removePrefix("ab", "abcd"), "cd");
        requireEquals(removePrefix("abcd", "abcd"), "");
        requireEquals(removePrefix("", "abcd"), "abcd");
        requireThrow(() -> removePrefix("cd", "abcd"));
        requireThrow(() -> removePrefix("abcde", "abcd"));
    }

    @Test
    public void testRemoveSuffix() {
        requireEquals(removeSuffix("cd", "abcd"), "ab");
        requireEquals(removeSuffix("abcd", "abcd"), "");
        requireEquals(removeSuffix("", "abcd"), "abcd");
        requireEquals(removeSuffix("ab", "abab"), "ab");
        requireThrow(() -> removeSuffix("ab", "abcd"));
        requireThrow(() -> removeSuffix("zabcd", "abcd"));
    }

    @Test
    public void testCreateUnifiedRawDiff() {
        requireEquals(createUnifiedRawDiff("a\nb", "a\nb"), "");
        requireEquals(createUnifiedRawDiff("a\nb", "a\nc")
                , "--- expected\n"
                        + "+++ actual\n"
                        + "@@ -1,2 +1,2 @@\n"
                        + " a\n"
                        + "-b\n"
                        + "+c");
        requireEquals(createUnifiedRawDiff("a\r\nb", "a\nb")
                , "--- expected\n"
                        + "+++ actual\n"
                        + "@@ -1,2 +1,2 @@\n"
                        + "-a\r\n"
                        + "+a\n"
                        + " b");
        requireEquals(createUnifiedRawDiff("a\nb", "a\nb\nc")
                , "--- expected\n"
                        + "+++ actual\n"
                        + "@@ -1,2 +1,3 @@\n"
                        + " a\n"
                        + " b\n"
                        + "+c");
    }
}
