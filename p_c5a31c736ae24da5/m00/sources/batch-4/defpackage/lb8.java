package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lb8 extends fb8 {
    public static final lb8 B = new lb8(0, new Object[0]);
    public final transient int A;
    public final transient Object[] z;

    public lb8(int i, Object[] objArr) {
        this.z = objArr;
        this.A = i;
    }

    public final Object[] a() {
        return this.z;
    }

    public final int b() {
        return 0;
    }

    public final int c() {
        return this.A;
    }

    public final int d(Object[] objArr) {
        Object[] objArr2 = this.z;
        int i = this.A;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        q40.K(i, this.A);
        Object obj = this.z[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A;
    }
}
