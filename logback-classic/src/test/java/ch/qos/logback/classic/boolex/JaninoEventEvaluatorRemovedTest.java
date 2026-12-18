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

import static org.junit.Assert.assertNull;

import java.util.Map;

import org.junit.Test;

import ch.qos.logback.classic.ClassicTestConstants;
import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.joran.JoranConfigurator;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.spi.JoranException;
import ch.qos.logback.core.status.Status;
import ch.qos.logback.core.status.StatusChecker;

public class JaninoEventEvaluatorRemovedTest {

    LoggerContext loggerContext = new LoggerContext();
    StatusChecker checker = new StatusChecker(loggerContext);

    @Test(expected = ClassNotFoundException.class)
    public void classicJaninoEvaluatorIsGone() throws ClassNotFoundException {
        Class.forName("ch.qos.logback.classic.boolex.JaninoEventEvaluator");
    }

    @Test(expected = ClassNotFoundException.class)
    public void coreJaninoEvaluatorBaseIsGone() throws ClassNotFoundException {
        Class.forName("ch.qos.logback.core.boolex.JaninoEventEvaluatorBase");
    }

    @Test
    public void evaluatorWithoutClassIsNotCreated() throws JoranException {
        configure("ignore.xml");
        checker.assertContainsMatch(Status.ERROR, "Mandatory \"class\" attribute not set for <evaluator>");
        Map<?, ?> evaluatorMap = (Map<?, ?>) loggerContext.getObject(CoreConstants.EVALUATOR_MAP);
        assertNull(evaluatorMap.get("IGNORE_EVAL"));
    }

    @Test
    public void evaluatorFilterHasNoDefaultEvaluatorClass() throws JoranException {
        configure("evaluatorFilter.xml");
        checker.assertContainsMatch(Status.ERROR, "Could not find an appropriate class for property \\[Evaluator\\]");
    }

    private void configure(String file) throws JoranException {
        JoranConfigurator jc = new JoranConfigurator();
        jc.setContext(loggerContext);
        jc.doConfigure(ClassicTestConstants.JORAN_INPUT_PREFIX + file);
    }
}
