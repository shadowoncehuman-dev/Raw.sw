package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j06 extends s33 {
    public final transient i33 A;
    public final transient k06 B;

    public j06(i33 i33Var, k06 k06Var) {
        this.A = i33Var;
        this.B = k06Var;
    }

    public final e33 a() {
        return this.B;
    }

    public final int b(int i, Object[] objArr) {
        return this.B.b(i, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.A.get(obj) != null;
    }

    public final boolean g() {
        return true;
    }

    public final em7 h() {
        return this.B.m(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.A.size();
    }
}
