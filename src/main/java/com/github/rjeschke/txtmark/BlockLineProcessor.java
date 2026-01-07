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
 * Helper class for Block line processing operations.
 * This class was extracted to reduce complexity in the Block class.
 *
 * @author René Jeschke <rene_jeschke@yahoo.de>
 */
class BlockLineProcessor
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
            removeLine(block, line);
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
            removeLine(block, line);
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
     * Removes the given line from the block.
     *
     * @param block The block to process
     * @param line Line to remove.
     */
    public static void removeLine(final Block block, final Line line)
    {
        if (line.previous == null)
        {
            block.lines = line.next;
        }
        else
        {
            line.previous.next = line.next;
        }
        if (line.next == null)
        {
            block.lineTail = line.previous;
        }
        else
        {
            line.next.previous = line.previous;
        }
        line.previous = line.next = null;
    }

    /**
     * Appends the given line to the block.
     *
     * @param block The block to process
     * @param line Line to append.
     */
    public static void appendLine(final Block block, final Line line)
    {
        if (block.lineTail == null)
        {
            block.lines = block.lineTail = line;
        }
        else
        {
            block.lineTail.nextEmpty = line.isEmpty;
            line.prevEmpty = block.lineTail.isEmpty;
            line.previous = block.lineTail;
            block.lineTail.next = line;
            block.lineTail = line;
        }
    }
}
