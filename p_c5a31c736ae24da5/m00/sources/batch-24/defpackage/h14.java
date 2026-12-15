package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h14 extends j14 implements Iterator, ni3 {
    public final /* synthetic */ int B;

    public h14(k14 k14Var, int i) {
        this.B = i;
        k14Var.getClass();
        this.A = k14Var;
        this.y = -1;
        this.z = k14Var.E;
        f();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.B) {
            case BinaryTag.BOOLEAN /* 0 */:
                b();
                int i = this.x;
                k14 k14Var = (k14) this.A;
                if (i >= k14Var.C) {
                    of7.c();
                    return null;
                }
                this.x = i + 1;
                this.y = i;
                i14 i14Var = new i14(k14Var, i);
                f();
                return i14Var;
            case 1:
                b();
                int i2 = this.x;
                k14 k14Var2 = (k14) this.A;
                if (i2 >= k14Var2.C) {
                    of7.c();
                    return null;
                }
                this.x = i2 + 1;
                this.y = i2;
                Object obj = k14Var2.x[i2];
                f();
                return obj;
            default:
                b();
                int i3 = this.x;
                k14 k14Var3 = (k14) this.A;
                if (i3 >= k14Var3.C) {
                    of7.c();
                    return null;
                }
                this.x = i3 + 1;
                this.y = i3;
                Object[] objArr = k14Var3.y;
                objArr.getClass();
                Object obj2 = objArr[this.y];
                f();
                return obj2;
        }
    }
}
