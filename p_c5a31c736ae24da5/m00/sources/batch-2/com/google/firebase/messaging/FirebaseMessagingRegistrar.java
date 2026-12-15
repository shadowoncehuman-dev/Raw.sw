package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(nh5 nh5Var, vn0 vn0Var) {
        l92 l92Var = (l92) vn0Var.a(l92.class);
        if (vn0Var.a(s92.class) == null) {
            return new FirebaseMessaging(l92Var, vn0Var.e(hc1.class), vn0Var.e(rr2.class), (q92) vn0Var.a(q92.class), vn0Var.m(nh5Var), (i27) vn0Var.a(i27.class));
        }
        q80.b();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<kn0> getComponents() {
        nh5 nh5Var = new nh5(jf7.class, lf7.class);
        jn0 jn0VarB = kn0.b(FirebaseMessaging.class);
        jn0VarB.a = LIBRARY_NAME;
        jn0VarB.a(xd1.a(l92.class));
        jn0VarB.a(new xd1(0, 0, s92.class));
        jn0VarB.a(new xd1(0, 1, hc1.class));
        jn0VarB.a(new xd1(0, 1, rr2.class));
        jn0VarB.a(xd1.a(q92.class));
        jn0VarB.a(new xd1(nh5Var, 0, 1));
        jn0VarB.a(xd1.a(i27.class));
        jn0VarB.g = new v81(nh5Var, 1);
        if (jn0VarB.b == 0) {
            jn0VarB.b = 1;
            return Arrays.asList(jn0VarB.b(), q23.l(LIBRARY_NAME, "25.0.1"));
        }
        a66.m("Instantiation type has already been set.");
        return null;
    }
}
