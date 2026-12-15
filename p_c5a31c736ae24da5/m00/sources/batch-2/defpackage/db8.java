package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class db8 extends fb8 {
    public final transient int A;
    public final /* synthetic */ fb8 B;
    public final transient int z;

    public db8(fb8 fb8Var, int i, int i2) {
        this.B = fb8Var;
        this.z = i;
        this.A = i2;
    }

    @Override // defpackage.ra8
    public final Object[] a() {
        return this.B.a();
    }

    @Override // defpackage.ra8
    public final int b() {
        return this.B.b() + this.z;
    }

    @Override // defpackage.ra8
    public final int c() {
        return this.B.b() + this.z + this.A;
    }

    @Override // defpackage.fb8, java.util.List
    /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
    public final fb8 subList(int i, int i2) {
        q40.L(i, i2, this.A);
        int i3 = this.z;
        return this.B.subList(i + i3, i2 + i3);
    }

    @Override // java.util.List
    public final Object get(int i) {
        q40.K(i, this.A);
        return this.B.get(i + this.z);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A;
    }
}
