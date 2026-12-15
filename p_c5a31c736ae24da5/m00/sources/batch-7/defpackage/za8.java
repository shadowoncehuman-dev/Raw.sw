package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class za8 extends fb8 {
    public final transient fb8 z;

    public za8(fb8 fb8Var) {
        this.z = fb8Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.z.contains(obj);
    }

    public final fb8 f() {
        return this.z;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
    public final fb8 subList(int i, int i2) {
        fb8 fb8Var = this.z;
        q40.L(i, i2, fb8Var.size());
        return fb8Var.g(fb8Var.size() - i2, fb8Var.size() - i).f();
    }

    @Override // java.util.List
    public final Object get(int i) {
        fb8 fb8Var = this.z;
        q40.K(i, fb8Var.size());
        return fb8Var.get((fb8Var.size() - 1) - i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        fb8 fb8Var = this.z;
        int iLastIndexOf = fb8Var.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return (fb8Var.size() - 1) - iLastIndexOf;
        }
        return -1;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        fb8 fb8Var = this.z;
        int iIndexOf = fb8Var.indexOf(obj);
        if (iIndexOf >= 0) {
            return (fb8Var.size() - 1) - iIndexOf;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.z.size();
    }
}
