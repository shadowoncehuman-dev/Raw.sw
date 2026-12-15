package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class i47 extends tt0 implements mk2 {
    private final int arity;

    public i47(int i, rt0 rt0Var) {
        super(rt0Var);
        this.arity = i;
    }

    @Override // defpackage.mk2
    public int getArity() {
        return this.arity;
    }

    @Override // defpackage.bx
    public String toString() {
        return getCompletion() == null ? iz5.a.h(this) : super.toString();
    }
}
