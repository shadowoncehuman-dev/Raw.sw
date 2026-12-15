package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w46 implements gh5 {
    public final Set a;
    public final gh5 b;

    public w46(Set set, gh5 gh5Var) {
        this.a = set;
        this.b = gh5Var;
    }

    public final void a(iu1 iu1Var) {
        if (this.a.contains(f21.class)) {
            this.b.a(iu1Var);
        } else {
            jf4.h(iu1Var, ".", "Attempting to publish an undeclared event ");
        }
    }
}
