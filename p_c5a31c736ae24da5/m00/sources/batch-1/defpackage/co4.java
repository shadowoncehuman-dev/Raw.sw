package defpackage;

import com.facebook.react.bridge.ReactApplicationContext;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class co4 implements w63 {
    public final /* synthetic */ String a;
    public final /* synthetic */ ReactApplicationContext b;
    public final /* synthetic */ int c;

    public co4(String str, ReactApplicationContext reactApplicationContext, int i) {
        this.a = str;
        this.b = reactApplicationContext;
        this.c = i;
    }

    public final m46 a(vv5 vv5Var) {
        m46 m46VarB = vv5Var.b(vv5Var.e);
        o46 o46Var = m46VarB.D;
        if (o46Var == null) {
            a66.m("Required value was null.");
            return null;
        }
        jc5 jc5Var = new jc5(o46Var, new do4(this.a, this.b, this.c));
        k46 k46VarP = m46VarB.p();
        k46VarP.g = jc5Var;
        return k46VarP.a();
    }
}
