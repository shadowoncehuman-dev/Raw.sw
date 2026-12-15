package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wm0 extends ym0 {
    public static ym0 f(int i) {
        if (i < 0) {
            return ym0.b;
        }
        return i > 0 ? ym0.c : ym0.a;
    }

    @Override // defpackage.ym0
    public final ym0 a(int i, int i2) {
        return f(Integer.compare(i, i2));
    }

    @Override // defpackage.ym0
    public final ym0 b(Object obj, Object obj2, Comparator comparator) {
        return f(comparator.compare(obj, obj2));
    }

    @Override // defpackage.ym0
    public final ym0 c(boolean z, boolean z2) {
        return f(Boolean.compare(z, z2));
    }

    @Override // defpackage.ym0
    public final ym0 d(boolean z, boolean z2) {
        return f(Boolean.compare(z2, z));
    }

    @Override // defpackage.ym0
    public final int e() {
        return 0;
    }
}
