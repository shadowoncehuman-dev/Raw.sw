package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r33 extends w23 {
    public final x23 a(Object obj) {
        obj.getClass();
        c(obj);
        return this;
    }

    public final s33 g() {
        int i = ((w23) this).b;
        if (i == 0) {
            int i2 = s33.z;
            return n06.G;
        }
        Object[] objArr = ((w23) this).a;
        if (i != 1) {
            s33 s33VarJ = s33.j(i, objArr);
            ((w23) this).b = s33VarJ.size();
            ((w23) this).c = true;
            return s33VarJ;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = s33.z;
        return new xq6(obj);
    }
}
