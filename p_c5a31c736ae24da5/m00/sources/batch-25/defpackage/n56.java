package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class n56 implements rf0 {
    public final Function1 a;
    public final String b;

    public n56(String str, Function1 function1) {
        this.a = function1;
        this.b = "must return ".concat(str);
    }

    public final boolean a(qa3 qa3Var) {
        return t73.d(((vk2) qa3Var).E, this.a.invoke(af1.e(qa3Var)));
    }

    public final String b(qa3 qa3Var) {
        return pb6.E(this, qa3Var);
    }

    public final String getDescription() {
        return this.b;
    }
}
