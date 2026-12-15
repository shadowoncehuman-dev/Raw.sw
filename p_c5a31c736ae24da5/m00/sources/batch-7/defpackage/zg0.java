package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zg0 {
    public int a;
    public int b;
    public Object c;
    public int d;

    public zg0() {
        int iHighestOneBit = Integer.bitCount(8) != 1 ? Integer.highestOneBit(7) << 1 : 8;
        this.d = iHighestOneBit - 1;
        this.c = new int[iHighestOneBit];
    }

    public void a(int i) {
        int[] iArr = (int[]) this.c;
        int i2 = this.b;
        iArr[i2] = i;
        int i3 = this.d & (i2 + 1);
        this.b = i3;
        int i4 = this.a;
        if (i3 == i4) {
            int length = iArr.length;
            int i5 = length - i4;
            int i6 = length << 1;
            if (i6 < 0) {
                of7.n("Max array capacity exceeded");
                return;
            }
            int[] iArr2 = new int[i6];
            zk.S(0, i4, length, iArr, iArr2);
            zk.S(i5, 0, this.a, (int[]) this.c, iArr2);
            this.c = iArr2;
            this.a = 0;
            this.b = length;
            this.d = i6 - 1;
        }
    }

    public void b(dq0 dq0Var) {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        objArr[i] = dq0Var;
        int i2 = this.d & (i + 1);
        this.b = i2;
        int i3 = this.a;
        if (i2 == i3) {
            int length = objArr.length;
            int i4 = length - i3;
            int i5 = length << 1;
            if (i5 < 0) {
                of7.n("Max array capacity exceeded");
                return;
            }
            Object[] objArr2 = new Object[i5];
            zk.T(0, i3, length, objArr, objArr2);
            zk.T(i4, 0, this.a, (Object[]) this.c, objArr2);
            this.c = objArr2;
            this.a = 0;
            this.b = length;
            this.d = i5 - 1;
        }
    }

    public void c(int i, int i2) {
        if (i < 0) {
            p70.s("Layout positions must be non-negative");
            return;
        }
        if (i2 < 0) {
            p70.s("Pixel distance must be non-negative");
            return;
        }
        int i3 = this.d;
        int i4 = i3 * 2;
        int[] iArr = (int[]) this.c;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.c = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i4 >= iArr.length) {
            int[] iArr3 = new int[i3 * 4];
            this.c = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = (int[]) this.c;
        iArr4[i4] = i;
        iArr4[i4 + 1] = i2;
        this.d++;
    }

    public void d(RecyclerView recyclerView, boolean z) {
        this.d = 0;
        int[] iArr = (int[]) this.c;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        cx5 cx5Var = recyclerView.K;
        if (recyclerView.J == null || cx5Var == null || !cx5Var.i) {
            return;
        }
        if (z) {
            if (!recyclerView.B.l()) {
                cx5Var.i(recyclerView.J.a(), this);
            }
        } else if (!recyclerView.L()) {
            cx5Var.h(this.a, this.b, recyclerView.D0, this);
        }
        int i = this.d;
        if (i > cx5Var.j) {
            cx5Var.j = i;
            cx5Var.k = z;
            recyclerView.z.n();
        }
    }
}
