package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c80 implements p36 {
    public final gi2 x;
    public final int y;

    public c80(gi2 gi2Var, int i) {
        this.x = gi2Var;
        this.y = i;
    }

    @Override // defpackage.p36
    public final Class a() {
        return gi2.class;
    }

    @Override // defpackage.p36
    public final int e() {
        return this.y;
    }

    @Override // defpackage.p36
    public final Object get() {
        return this.x;
    }

    @Override // defpackage.p36
    public final void recycle() {
        this.x.v();
    }
}
