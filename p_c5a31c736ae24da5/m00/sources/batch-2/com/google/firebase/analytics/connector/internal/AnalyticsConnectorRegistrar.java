package com.google.firebase.analytics.connector.internal;

import android.content.Context;
import android.os.Bundle;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.dk4;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static w9 lambda$getComponents$0(vn0 vn0Var) {
        l92 l92Var = (l92) vn0Var.a(l92.class);
        Context context = (Context) vn0Var.a(Context.class);
        i27 i27Var = (i27) vn0Var.a(i27.class);
        lq7.l(l92Var);
        lq7.l(context);
        lq7.l(i27Var);
        lq7.l(context.getApplicationContext());
        if (x9.b == null) {
            synchronized (x9.class) {
                try {
                    if (x9.b == null) {
                        Bundle bundle = new Bundle(1);
                        l92Var.a();
                        if ("[DEFAULT]".equals(l92Var.b)) {
                            ((lu1) i27Var).b(af8.A, ha8.a);
                            bundle.putBoolean("dataCollectionDefaultEnabled", l92Var.j());
                        }
                        x9.b = new x9(hf8.c(context, bundle).b);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return x9.b;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<kn0> getComponents() {
        jn0 jn0VarB = kn0.b(w9.class);
        jn0VarB.a(xd1.a(l92.class));
        jn0VarB.a(xd1.a(Context.class));
        jn0VarB.a(xd1.a(i27.class));
        jn0VarB.g = dk4.A;
        if (jn0VarB.b == 0) {
            jn0VarB.b = 2;
            return Arrays.asList(jn0VarB.b(), q23.l("fire-analytics", "23.0.0"));
        }
        a66.m("Instantiation type has already been set.");
        return null;
    }
}
