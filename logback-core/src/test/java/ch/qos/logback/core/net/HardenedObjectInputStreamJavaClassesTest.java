/**
 * Logback: the reliable, generic, fast and flexible logging framework.
 * Copyright (C) 1999-2015, QOS.ch. All rights reserved.
 *
 * This program and the accompanying materials are dual-licensed under
 * either the terms of the Eclipse Public License v1.0 as published by
 * the Eclipse Foundation
 *
 *   or (per the licensee's choosing)
 *
 * under the terms of the GNU Lesser General Public License version 2.1
 * as published by the Free Software Foundation.
 */
package ch.qos.logback.core.net;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InvalidClassException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;

import org.junit.jupiter.api.Test;

public class HardenedObjectInputStreamJavaClassesTest {

    String[] whitelist = new String[] { HardenedObjectInputStreamJavaClassesTest.class.getName() };

    @Test
    public void listedJavaClassesAreRead() throws Exception {
        ArrayList<Object> list = new ArrayList<>();
        list.add("a");
        list.add(Integer.valueOf(1));
        HashMap<String, Object> map = new HashMap<>();
        map.put("list", list);
        map.put("long", Long.valueOf(2));
        assertEquals(map, readWith(map));
    }

    @Test
    public void unlistedJavaUtilClassIsRefused() {
        assertThrows(InvalidClassException.class, () -> readWith(new HashSet<String>()));
        assertThrows(InvalidClassException.class, () -> readWith(new LinkedList<String>()));
        assertThrows(InvalidClassException.class, () -> readWith(new Date()));
    }

    @Test
    public void unlistedJavaLangClassIsRefused() {
        assertThrows(InvalidClassException.class, () -> readWith(new StackTraceElement("c", "m", "f", 1)));
    }

    private Object readWith(Serializable o) throws Exception {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try (ObjectOutputStream objectOut = new ObjectOutputStream(out)) {
            objectOut.writeObject(o);
        }
        try (HardenedObjectInputStream ois = new HardenedObjectInputStream(new ByteArrayInputStream(out.toByteArray()), whitelist)) {
            return ois.readObject();
        }
    }
}
