/*
 * Copyright (C) 2011-2015 René Jeschke <rene_jeschke@yahoo.de>
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.github.rjeschke.txtmark;

/**
 * Utility class for Block line manipulation operations.
 *
 * @author René Jeschke <rene_jeschke@yahoo.de>
 */
class BlockLineUtils
{
    /**
     * Removes leading empty lines from a block.
     *
     * @param block The block to process
     * @return <code>true</code> if an empty line was removed.
     */
    public static boolean removeLeadingEmptyLines(final Block block)
    {
        boolean wasEmpty = false;
        Line line = block.lines;
        while (line != null && line.isEmpty)
        {
            block.removeLine(line);
            line = block.lines;
            wasEmpty = true;
        }
        return wasEmpty;
    }

    /**
     * Removes trailing empty lines from a block.
     *
     * @param block The block to process
     */
    public static void removeTrailingEmptyLines(final Block block)
    {
        Line line = block.lineTail;
        while (line != null && line.isEmpty)
        {
            block.removeLine(line);
            line = block.lineTail;
        }
    }

    /**
     * Removes leading and trailing empty lines from a block.
     *
     * @param block The block to process
     */
    public static void removeSurroundingEmptyLines(final Block block)
    {
        if (block.lines != null)
        {
            removeTrailingEmptyLines(block);
            removeLeadingEmptyLines(block);
        }
    }

    /**
     * Used for nested lists. Removes list markers and up to 4 leading spaces.
     *
     * @param block The block to process
     * @param configuration txtmark configuration
     */
    public static void removeListIndent(final Block block, final Configuration configuration)
    {
        Line line = block.lines;
        while (line != null)
        {
            if (!line.isEmpty)
            {
                switch (line.getLineType(configuration))
                {
                case ULIST:
                    line.value = line.value.substring(line.leading + 2);
                    break;
                case OLIST:
                    line.value = line.value.substring(line.value.indexOf('.') + 2);
                    break;
                default:
                    line.value = line.value.substring(Math.min(line.leading, 4));
                    break;
                }
                line.initLeading();
            }
            line = line.next;
        }
    }

    /**
     * Used for nested block quotes. Removes '>' char.
     *
     * @param block The block to process
     */
    public static void removeBlockQuotePrefix(final Block block)
    {
        Line line = block.lines;
        while (line != null)
        {
            if (!line.isEmpty)
            {
                if (line.value.charAt(line.leading) == '>')
                {
                    int rem = line.leading + 1;
                    if (line.leading + 1 < line.value.length() && line.value.charAt(line.leading + 1) == ' ')
                    {
                        rem++;
                    }
                    line.value = line.value.substring(rem);
                    line.initLeading();
                }
            }
            line = line.next;
        }
    }
}
