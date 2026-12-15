package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ lf7 lambda$getComponents$0(vn0 vn0Var) {
        pf7.b((Context) vn0Var.a(Context.class));
        return pf7.a().c(b90.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ lf7 lambda$getComponents$1(vn0 vn0Var) {
        pf7.b((Context) vn0Var.a(Context.class));
        return pf7.a().c(b90.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ lf7 lambda$getComponents$2(vn0 vn0Var) {
        pf7.b((Context) vn0Var.a(Context.class));
        return pf7.a().c(b90.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<kn0> getComponents() {
        jn0 jn0VarB = kn0.b(lf7.class);
        jn0VarB.a = LIBRARY_NAME;
        jn0VarB.a(xd1.a(Context.class));
        jn0VarB.g = new a66(29);
        kn0 kn0VarB = jn0VarB.b();
        jn0 jn0VarA = kn0.a(new nh5(mq3.class, lf7.class));
        jn0VarA.a(xd1.a(Context.class));
        jn0VarA.g = new of7(0);
        kn0 kn0VarB2 = jn0VarA.b();
        jn0 jn0VarA2 = kn0.a(new nh5(jf7.class, lf7.class));
        jn0VarA2.a(xd1.a(Context.class));
        jn0VarA2.g = new of7(1);
        return Arrays.asList(kn0VarB, kn0VarB2, jn0VarA2.b(), q23.l(LIBRARY_NAME, "18.2.0"));
    }
}
