package defpackage;

import io.github.expo.modules.v2.jsi.AttachedRuntime;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class g00 {
    public final int[] a;
    public final int b;
    public final int c;
    public final int d;
    public final List e;

    public g00(int... iArr) {
        List listB1;
        this.a = iArr;
        Integer numF0 = zk.f0(0, iArr);
        this.b = numF0 != null ? numF0.intValue() : -1;
        Integer numF1 = zk.f0(1, iArr);
        this.c = numF1 != null ? numF1.intValue() : -1;
        Integer numF2 = zk.f0(2, iArr);
        this.d = numF2 != null ? numF2.intValue() : -1;
        if (iArr.length <= 3) {
            listB1 = dr1.x;
        } else {
            if (iArr.length > 1024) {
                throw new IllegalArgumentException("BinaryVersion with length more than 1024 are not supported. Provided length " + iArr.length + '.');
            }
            listB1 = gl0.b1(new c3(new al(iArr), 3, iArr.length));
        }
        this.e = listB1;
    }

    public final boolean a(int i, int i2, int i3) {
        int i4 = this.b;
        if (i4 > i) {
            return true;
        }
        if (i4 < i) {
            return false;
        }
        int i5 = this.c;
        if (i5 > i2) {
            return true;
        }
        return i5 >= i2 && this.d >= i3;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        g00 g00Var = (g00) obj;
        return this.b == g00Var.b && this.c == g00Var.c && this.d == g00Var.d && t73.d(this.e, g00Var.e);
    }

    public final int hashCode() {
        int i = this.b;
        int i2 = (i * 31) + this.c + i;
        int i3 = (i2 * 31) + this.d + i2;
        return this.e.hashCode() + (i3 * 31) + i3;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        for (int i : this.a) {
            if (i == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList.isEmpty() ? AttachedRuntime.DEFAULT_ENGINE_NAME : gl0.H0(arrayList, ".", null, null, null, 62);
    }
}
