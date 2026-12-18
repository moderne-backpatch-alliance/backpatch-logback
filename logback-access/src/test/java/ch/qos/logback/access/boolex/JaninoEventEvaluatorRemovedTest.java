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
package ch.qos.logback.access.boolex;

import java.io.ByteArrayInputStream;

import org.junit.Test;

import ch.qos.logback.access.joran.JoranConfigurator;
import ch.qos.logback.access.spi.AccessContext;
import ch.qos.logback.core.joran.spi.JoranException;
import ch.qos.logback.core.status.Status;
import ch.qos.logback.core.status.StatusChecker;

public class JaninoEventEvaluatorRemovedTest {

    AccessContext context = new AccessContext();
    StatusChecker checker = new StatusChecker(context);

    @Test(expected = ClassNotFoundException.class)
    public void accessJaninoEvaluatorIsGone() throws ClassNotFoundException {
        Class.forName("ch.qos.logback.access.boolex.JaninoEventEvaluator");
    }

    @Test
    public void evaluatorWithoutClassIsNotCreated() throws JoranException {
        String xml = "<configuration><evaluator name='E'><expression>true</expression></evaluator></configuration>";
        JoranConfigurator jc = new JoranConfigurator();
        jc.setContext(context);
        jc.doConfigure(new ByteArrayInputStream(xml.getBytes()));
        checker.assertContainsMatch(Status.ERROR, "Mandatory \"class\" attribute not set for <evaluator>");
    }
}
