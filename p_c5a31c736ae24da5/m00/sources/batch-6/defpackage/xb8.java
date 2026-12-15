package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xb8 implements Iterator {
    public final /* synthetic */ int x;
    public int y = 0;
    public final /* synthetic */ Object z;

    public /* synthetic */ xb8(int i, Object obj) {
        this.x = i;
        this.z = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.x) {
            case 0:
                return this.y < ((ac8) this.z).x.length();
            case 1:
                return this.y < ((ac8) this.z).x.length();
            default:
                return this.y < ((wa8) this.z).n();
        }
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        int i = this.x;
        Object obj = this.z;
        switch (i) {
            case 0:
                String str = ((ac8) obj).x;
                int i2 = this.y;
                if (i2 < str.length()) {
                    this.y = i2 + 1;
                    return new ac8(String.valueOf(i2));
                }
                of7.c();
                return null;
            case 1:
                ac8 ac8Var = (ac8) obj;
                String str2 = ac8Var.x;
                int i3 = this.y;
                if (i3 < str2.length()) {
                    this.y = i3 + 1;
                    return new ac8(String.valueOf(ac8Var.x.charAt(i3)));
                }
                of7.c();
                return null;
            default:
                wa8 wa8Var = (wa8) obj;
                int i4 = this.y;
                int iN = wa8Var.n();
                int i5 = this.y;
                if (i4 < iN) {
                    this.y = i5 + 1;
                    return wa8Var.o(i5);
                }
                a66.k(dr0.m(new StringBuilder(String.valueOf(i5).length() + 21), "Out of bounds index: ", i5));
                return null;
        }
    }
}
