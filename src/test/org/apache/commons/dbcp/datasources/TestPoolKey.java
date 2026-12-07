/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.apache.commons.dbcp.datasources;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

/**
 * Tests for PoolKey.
 *
 * @version $Revision$ $Date$
 */
public class TestPoolKey extends TestCase {
    public TestPoolKey(String testName) {
        super(testName);
    }

    public static Test suite() {
        return new TestSuite(TestPoolKey.class);
    }

    /**
     * toString() must not display the user name.
     */
    public void testToStringDoesNotDisplayUserName() {
        PoolKey key = new PoolKey("myDataSource", "secretUserName");
        String s = key.toString();
        assertTrue(s, s.indexOf("myDataSource") >= 0);
        assertTrue(s, s.indexOf("secretUserName") < 0);
    }

    public void testEqualsAndHashCodeStillUseUserName() {
        PoolKey key1 = new PoolKey("myDataSource", "user1");
        PoolKey key2 = new PoolKey("myDataSource", "user1");
        PoolKey key3 = new PoolKey("myDataSource", "user2");
        assertEquals(key1, key2);
        assertEquals(key1.hashCode(), key2.hashCode());
        assertFalse(key1.equals(key3));
    }
}
