package defpackage;

import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i66 implements x37, w37 {
    public static final TreeMap F = new TreeMap();
    public final double[] A;
    public final String[] B;
    public final byte[][] C;
    public final int[] D;
    public int E;
    public final int x;
    public volatile String y;
    public final long[] z;

    public i66(int i) {
        this.x = i;
        int i2 = i + 1;
        this.D = new int[i2];
        this.z = new long[i2];
        this.A = new double[i2];
        this.B = new String[i2];
        this.C = new byte[i2][];
    }

    public final void C(int i, double d) {
        this.D[i] = 3;
        this.A[i] = d;
    }

    public final void X(byte[] bArr, int i) {
        this.D[i] = 5;
        this.C[i] = bArr;
    }

    @Override // defpackage.x37
    public final String e() {
        String str = this.y;
        if (str != null) {
            return str;
        }
        a66.m("Required value was null.");
        return null;
    }

    public final void h(int i, long j) {
        this.D[i] = 2;
        this.z[i] = j;
    }

    @Override // defpackage.x37
    public final void i(w37 w37Var) {
        int i = this.E;
        if (1 > i) {
            return;
        }
        int i2 = 1;
        while (true) {
            int i3 = this.D[i2];
            if (i3 == 1) {
                w37Var.k(i2);
            } else if (i3 == 2) {
                w37Var.h(i2, this.z[i2]);
            } else if (i3 == 3) {
                w37Var.C(i2, this.A[i2]);
            } else if (i3 == 4) {
                String str = this.B[i2];
                if (str == null) {
                    p70.s("Required value was null.");
                    return;
                }
                w37Var.u(i2, str);
            } else if (i3 == 5) {
                byte[] bArr = this.C[i2];
                if (bArr == null) {
                    p70.s("Required value was null.");
                    return;
                }
                w37Var.X(bArr, i2);
            }
            if (i2 == i) {
                return;
            } else {
                i2++;
            }
        }
    }

    public final void k(int i) {
        this.D[i] = 1;
    }

    public final void p() {
        TreeMap treeMap = F;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.x), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                it.getClass();
                while (true) {
                    int i = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i;
                }
            }
        }
    }

    public final void u(int i, String str) {
        str.getClass();
        this.D[i] = 4;
        this.B[i] = str;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
