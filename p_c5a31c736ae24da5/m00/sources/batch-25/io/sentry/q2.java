package io.sentry;

import io.sentry.android.core.SentryAndroidOptions;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class q2 implements r0, w0, y0, z3, r1, s1, k5, ILogger {
    public static final q2 x = new q2();
    public static final q2 y = new q2();
    public static final q2 z = new q2();
    public static final q2 A = new q2();
    public static final q2 B = new q2();

    public v3 b(b7 b7Var, List list, r6 r6Var) {
        return null;
    }

    @Override // io.sentry.s1
    public io.sentry.transport.g c(SentryAndroidOptions sentryAndroidOptions, io.sentry.internal.debugmeta.c cVar) {
        return new io.sentry.transport.c(sentryAndroidOptions, new io.sentry.transport.p(sentryAndroidOptions.getMonotonicTicker(), sentryAndroidOptions), sentryAndroidOptions.getTransportGate(), cVar);
    }

    public io.sentry.protocol.w i() {
        return io.sentry.protocol.w.y;
    }

    public boolean isRunning() {
        return false;
    }

    public void k(r5 r5Var, Throwable th, String str, Object... objArr) {
        PrintStream printStream = System.out;
        String str2 = String.format(str, objArr);
        String string = th.toString();
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        printStream.println(r5Var + ": " + str2 + " \n " + string + "\n" + stringWriter.toString());
    }

    public void m(r5 r5Var, String str, Throwable th) {
        if (th == null) {
            t(r5Var, str, new Object[0]);
            return;
        }
        PrintStream printStream = System.out;
        String str2 = String.format(str, th.toString());
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        printStream.println(r5Var + ": " + str2 + "\n" + stringWriter.toString());
    }

    public io.sentry.protocol.w p(Boolean bool) {
        return io.sentry.protocol.w.y;
    }

    public void t(r5 r5Var, String str, Object... objArr) {
        System.out.println(r5Var + ": " + String.format(str, objArr));
    }

    @Override // io.sentry.y0
    public io.sentry.protocol.w u(io.sentry.protocol.k kVar, l0 l0Var) {
        return io.sentry.protocol.w.y;
    }

    public boolean w() {
        return false;
    }

    public boolean x(r5 r5Var) {
        return true;
    }

    public y3 x0() {
        return y2.a;
    }

    public void B() {
    }

    public void close() {
    }

    public void e() {
    }

    public void flush() {
    }

    public void m0() {
    }

    public void o0() {
    }

    public void pause() {
    }

    public void q0() {
    }

    public void start() {
    }

    public void stop() {
    }

    public void G(io.sentry.protocol.w wVar) {
    }

    public void J(io.sentry.android.replay.b bVar) {
    }

    public void a(q1 q1Var) {
    }

    public void q(boolean z2) {
    }

    public void u0(String str) {
    }
}
