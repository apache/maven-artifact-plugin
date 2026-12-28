/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */
package org.apache.maven.plugins.artifact.buildinfo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class CompareMojoFindIssueTest {
    @Test
    void sameLengthAndChecksumHasNoIssue() {
        assertNull(CompareMojo.findIssue("10", "abc", "10", "abc"));
    }

    @Test
    void missingReferenceIsReported() {
        assertEquals("missing reference file", CompareMojo.findIssue("10", "abc", null, null));
    }

    @Test
    void differentLengthIsReportedAsSize() {
        assertEquals("size", CompareMojo.findIssue("10", "abc", "11", "abc"));
    }

    @Test
    void differentChecksumIsReportedAsSha512() {
        assertEquals("sha512", CompareMojo.findIssue("10", "abc", "10", "def"));
    }

    @Test
    void missingActualLengthIsReportedAsSize() {
        assertEquals("size", CompareMojo.findIssue(null, "abc", "10", "abc"));
    }

    @Test
    void missingActualChecksumIsReportedAsSha512() {
        assertEquals("sha512", CompareMojo.findIssue("10", null, "10", "abc"));
    }
}
