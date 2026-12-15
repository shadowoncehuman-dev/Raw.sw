package defpackage;

import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gy4 extends d3 implements RandomAccess {
    public final x80[] x;
    public final int[] y;

    public gy4(x80[] x80VarArr, int[] iArr) {
        this.x = x80VarArr;
        this.y = iArr;
    }

    @Override // defpackage.d3
    public final int a() {
        return this.x.length;
    }

    @Override // defpackage.d3, java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof x80) {
            return super.contains((x80) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.x[i];
    }

    @Override // defpackage.d3, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof x80) {
            return super.indexOf((x80) obj);
        }
        return -1;
    }

    @Override // defpackage.d3, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof x80) {
            return super.lastIndexOf((x80) obj);
        }
        return -1;
    }
}
