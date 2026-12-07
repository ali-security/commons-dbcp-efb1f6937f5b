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

package org.apache.commons.dbcp;

import java.sql.Connection;
import java.util.Properties;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

/**
 * Tests for DriverConnectionFactory.
 *
 * @version $Revision$ $Date$
 */
public class TestDriverConnectionFactory extends TestCase {
    private static final String URL = "jdbc:apache:commons:testdriver";

    public TestDriverConnectionFactory(String testName) {
        super(testName);
    }

    public static Test suite() {
        return new TestSuite(TestDriverConnectionFactory.class);
    }

    /**
     * toString() must not display the "user" or "password" connection properties.
     */
    public void testToStringDoesNotDisplayCredentials() throws Exception {
        TesterDriver.addUser("secretUserName", "secretPassword");
        Properties props = new Properties();
        props.setProperty("user", "secretUserName");
        props.setProperty("password", "secretPassword");
        props.setProperty("otherProperty", "otherValue");
        DriverConnectionFactory factory = new DriverConnectionFactory(new TesterDriver(), URL, props);

        String s = factory.toString();
        assertTrue(s, s.indexOf(URL) >= 0);
        assertTrue(s, s.indexOf("otherProperty=otherValue") >= 0);
        assertTrue(s, s.indexOf("secretUserName") < 0);
        assertTrue(s, s.indexOf("secretPassword") < 0);

        // The factory's own properties are left untouched and still used to connect
        assertEquals("secretUserName", props.getProperty("user"));
        assertEquals("secretPassword", props.getProperty("password"));
        Connection conn = factory.createConnection();
        assertNotNull(conn);
        assertEquals("secretUserName", ((TesterConnection) conn).getUsername());
        conn.close();
    }

    public void testToStringNullProperties() throws Exception {
        DriverConnectionFactory factory = new DriverConnectionFactory(new TesterDriver(), URL, null);
        String s = factory.toString();
        assertTrue(s, s.endsWith(";" + URL + ";null]"));
    }
}
