package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xq6 extends s33 {
    public final transient Object A;

    public xq6(Object obj) {
        obj.getClass();
        this.A = obj;
    }

    public final e33 a() {
        return e33.o(this.A);
    }

    public final int b(int i, Object[] objArr) {
        objArr[i] = this.A;
        return i + 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.A.equals(obj);
    }

    public final boolean g() {
        return false;
    }

    public final em7 h() {
        return new f93(this.A);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.A.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.A.toString() + ']';
    }
}
