package com.example.rewriteunsafe;

import org.openrewrite.Recipe;
import org.openrewrite.TreeVisitor;
import org.openrewrite.ExecutionContext;
import org.openrewrite.java.JavaIsoVisitor;
import org.openrewrite.java.JavaTemplate;
import org.openrewrite.java.JavaVisitor;
import org.openrewrite.java.MethodMatcher;
import org.openrewrite.java.tree.J;

public class RewriteUnsafe extends Recipe {
    public RewriteUnsafe() {
        super();
    }

    private static final MethodMatcher UNSAFE_DEFINE_CLASS = new MethodMatcher("sun.misc.Unsafe defineClass(String, byte[], int, int, ..)");

    @Override
    public String getDisplayName() {
        return "Replace Unsafe.defineClass with MethodHandles.Lookup.defineClass";
    }

    @Override
    public String getDescription() {
        return "Replaces usage of Unsafe.defineClass with MethodHandles.Lookup.defineClass for Java 21 compatibility.";
    }

    @Override
    public TreeVisitor<?, ExecutionContext> getVisitor() {
        return new JavaIsoVisitor<ExecutionContext>() {
            private final JavaTemplate methodHandlesTemplate = JavaTemplate
                .builder("MethodHandles.lookup().defineClass(#{any(byte[])})")
                .imports("java.lang.invoke.MethodHandles")
                .build();

            @Override
            public J.MethodInvocation visitMethodInvocation(J.MethodInvocation method, ExecutionContext ctx) {
                J.MethodInvocation mi = super.visitMethodInvocation(method, ctx);
                
                if (!UNSAFE_DEFINE_CLASS.matches(mi)) {
                    return mi;
                }

                maybeRemoveImport("sun.misc.Unsafe");
                return methodHandlesTemplate.apply(
                    updateCursor(mi),
                    mi.getCoordinates().replace(),
                    mi.getArguments().get(1)
                );
            }
        };
    }

    @Override
    public J.MethodInvocation visitMethodInvocation(J.MethodInvocation method, ExecutionContext ctx) {
        J.MethodInvocation mi = super.visitMethodInvocation(method, ctx);

        if (UNSAFE_DEFINE_CLASS.matches(mi)) {
            System.out.println("!!!!Matched Unsafe.defineClass in: " + mi);
            maybeRemoveImport("sun.misc.Unsafe");
            return methodHandlesTemplate.apply(
                updateCursor(mi),
                mi.getCoordinates().replace(),
                mi.getArguments().get(1)
            );
        } else {
            System.out.println("!!!Did not match: " + mi);
        }

        return mi;
    }
}