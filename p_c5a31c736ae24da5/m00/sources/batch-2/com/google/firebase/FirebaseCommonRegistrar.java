package com.google.firebase;

import android.content.Context;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.cu;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static String a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        String string;
        ArrayList arrayList = new ArrayList();
        jn0 jn0VarB = kn0.b(hc1.class);
        jn0VarB.a(new xd1(2, 0, cu.class));
        jn0VarB.g = new x61(11);
        arrayList.add(jn0VarB.b());
        nh5 nh5Var = new nh5(rv.class, Executor.class);
        jn0 jn0Var = new jn0(x81.class, new Class[]{qr2.class, rr2.class});
        jn0Var.a(xd1.a(Context.class));
        jn0Var.a(xd1.a(l92.class));
        jn0Var.a(new xd1(2, 0, pr2.class));
        jn0Var.a(new xd1(1, 1, hc1.class));
        jn0Var.a(new xd1(nh5Var, 1, 0));
        jn0Var.g = new v81(nh5Var, 0);
        arrayList.add(jn0Var.b());
        arrayList.add(q23.l("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(q23.l("fire-core", "22.0.1"));
        arrayList.add(q23.l("device-name", a(Build.PRODUCT)));
        arrayList.add(q23.l("device-model", a(Build.DEVICE)));
        arrayList.add(q23.l("device-brand", a(Build.BRAND)));
        arrayList.add(q23.s("android-target-sdk", new c82(2)));
        arrayList.add(q23.s("android-min-sdk", new c82(3)));
        arrayList.add(q23.s("android-platform", new c82(4)));
        arrayList.add(q23.s("android-installer", new c82(5)));
        try {
            string = co3.B.toString();
        } catch (NoClassDefFoundError unused) {
            string = null;
        }
        if (string != null) {
            arrayList.add(q23.l("kotlin", string));
        }
        return arrayList;
    }
}
