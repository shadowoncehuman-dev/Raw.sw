package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g06 extends e33 {
    public static final g06 B = new g06(0, new Object[0]);
    public final transient int A;
    public final transient Object[] z;

    public g06(int i, Object[] objArr) {
        this.z = objArr;
        this.A = i;
    }

    public final int b(int i, Object[] objArr) {
        Object[] objArr2 = this.z;
        int i2 = this.A;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    public final Object[] c() {
        return this.z;
    }

    public final int d() {
        return this.A;
    }

    public final int f() {
        return 0;
    }

    public final boolean g() {
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        t78.l(i, this.A);
        Object obj = this.z[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A;
    }
}
