package defpackage;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h06 extends e33 {
    public final /* synthetic */ i06 z;

    public h06(i06 i06Var) {
        this.z = i06Var;
    }

    public final boolean g() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        i06 i06Var = this.z;
        t78.l(i, i06Var.D);
        Object[] objArr = i06Var.B;
        int i2 = i * 2;
        int i3 = i06Var.C;
        Object obj = objArr[i2 + i3];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (i3 ^ 1)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.z.D;
    }
}
