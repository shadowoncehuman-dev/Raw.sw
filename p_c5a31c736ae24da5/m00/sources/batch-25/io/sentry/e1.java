package io.sentry;

import java.util.List;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface e1 {
    r5 A();

    x3 B();

    d7 C(d4 d4Var);

    void D(d dVar);

    void E(String str);

    j1 F();

    Map G();

    void H();

    List I();

    void J(Object obj, String str);

    List K();

    void L(h5 h5Var);

    io.sentry.protocol.e M();

    x3 N(c4 c4Var);

    String O();

    void P(e4 e4Var);

    void Q(io.sentry.protocol.w wVar);

    void R(q1 q1Var);

    List S();

    io.sentry.protocol.i0 T();

    List U();

    String V();

    void W(x3 x3Var);

    io.sentry.protocol.r c();

    void clear();

    void clearSession();

    /* JADX INFO: renamed from: clone */
    e1 m6clone();

    void e(String str, Boolean bool);

    void f(g gVar, l0 l0Var);

    Map getExtras();

    io.sentry.protocol.j h();

    io.sentry.protocol.w i();

    void j(String str, String str2);

    void k(io.sentry.protocol.w wVar);

    r6 l();

    void m(io.sentry.protocol.i0 i0Var);

    q1 n();

    void o(g gVar);

    void p(String str, String str2);

    d7 q();

    io.sentry.internal.debugmeta.c r();

    void s();

    void t(String str);

    io.sentry.featureflags.c u();

    o1 v();

    void w(String str);

    d7 x();

    Queue y();

    void z(Object obj, String str);
}
