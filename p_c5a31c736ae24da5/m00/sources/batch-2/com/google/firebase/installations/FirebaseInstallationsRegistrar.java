package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static q92 lambda$getComponents$0(vn0 vn0Var) {
        return new p92((l92) vn0Var.a(l92.class), vn0Var.e(qr2.class), (ExecutorService) vn0Var.n(new nh5(rv.class, ExecutorService.class)), new oj6((Executor) vn0Var.n(new nh5(l20.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<kn0> getComponents() {
        jn0 jn0VarB = kn0.b(q92.class);
        jn0VarB.a = LIBRARY_NAME;
        jn0VarB.a(xd1.a(l92.class));
        jn0VarB.a(new xd1(0, 1, qr2.class));
        jn0VarB.a(new xd1(new nh5(rv.class, ExecutorService.class), 1, 0));
        jn0VarB.a(new xd1(new nh5(l20.class, Executor.class), 1, 0));
        jn0VarB.g = new c82(6);
        kn0 kn0VarB = jn0VarB.b();
        pr2 pr2Var = new pr2(0);
        jn0 jn0VarB2 = kn0.b(pr2.class);
        jn0VarB2.c = 1;
        jn0VarB2.g = new in0(0, pr2Var);
        return Arrays.asList(kn0VarB, jn0VarB2.b(), q23.l(LIBRARY_NAME, "19.1.0"));
    }
}
