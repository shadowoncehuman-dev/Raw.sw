package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class y46 extends x46 implements mk2 {
    public final int x;

    public y46(int i, rt0 rt0Var) {
        super(rt0Var);
        this.x = i;
    }

    public final int getArity() {
        return this.x;
    }

    public final String toString() {
        return getCompletion() == null ? iz5.a.h(this) : super.toString();
    }
}
