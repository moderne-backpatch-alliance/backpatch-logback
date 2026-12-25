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
package ch.qos.logback.classic.boolex;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class JaninoEventEvaluatorRemovedTest {

    @Test
    public void classicJaninoEvaluatorIsGone() {
        assertThrows(ClassNotFoundException.class, () -> Class.forName("ch.qos.logback.classic.boolex.JaninoEventEvaluator"));
    }

    @Test
    public void coreJaninoEvaluatorBaseIsGone() {
        assertThrows(ClassNotFoundException.class, () -> Class.forName("ch.qos.logback.core.boolex.JaninoEventEvaluatorBase"));
    }
}
