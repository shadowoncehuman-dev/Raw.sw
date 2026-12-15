package defpackage;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ml2 implements Runnable {
    public static final ThreadLocal B = new ThreadLocal();
    public static final y94 C = new y94(7);
    public ArrayList A;
    public ArrayList x;
    public long y;
    public long z;

    public static rx5 c(RecyclerView recyclerView, int i, long j) {
        int iG = recyclerView.C.G();
        for (int i2 = 0; i2 < iG; i2++) {
            rx5 rx5VarJ = RecyclerView.J(recyclerView.C.F(i2));
            if (rx5VarJ.c == i && !rx5VarJ.f()) {
                return null;
            }
        }
        ox0 ox0Var = recyclerView.z;
        try {
            recyclerView.Q();
            rx5 rx5VarL = ox0Var.l(i, j);
            if (rx5VarL != null) {
                if (!rx5VarL.e() || rx5VarL.f()) {
                    ox0Var.a(rx5VarL, false);
                } else {
                    ox0Var.i(rx5VarL.a);
                }
            }
            return rx5VarL;
        } finally {
            recyclerView.R(false);
        }
    }

    public final void a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.P && this.y == 0) {
            this.y = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        zg0 zg0Var = recyclerView.C0;
        zg0Var.a = i;
        zg0Var.b = i2;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ca */
    public final void b(long j) {
        ll2 ll2Var;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        ll2 ll2Var2;
        ArrayList arrayList = this.A;
        ArrayList arrayList2 = this.x;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i2);
            int windowVisibility = recyclerView3.getWindowVisibility();
            zg0 zg0Var = recyclerView3.C0;
            if (windowVisibility == 0) {
                zg0Var.d(recyclerView3, false);
                i += zg0Var.d;
            }
        }
        arrayList.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                zg0 zg0Var2 = recyclerView4.C0;
                int iAbs = Math.abs(zg0Var2.b) + Math.abs(zg0Var2.a);
                for (int i5 = 0; i5 < zg0Var2.d * 2; i5 += 2) {
                    if (i3 >= arrayList.size()) {
                        ll2Var2 = new ll2();
                        arrayList.add(ll2Var2);
                    } else {
                        ll2Var2 = (ll2) arrayList.get(i3);
                    }
                    int[] iArr = (int[]) zg0Var2.c;
                    int i6 = iArr[i5 + 1];
                    ll2Var2.a = i6 <= iAbs;
                    ll2Var2.b = iAbs;
                    ll2Var2.c = i6;
                    ll2Var2.d = recyclerView4;
                    ll2Var2.e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList, C);
        for (int i7 = 0; i7 < arrayList.size() && (recyclerView = (ll2Var = (ll2) arrayList.get(i7)).d) != null; i7++) {
            rx5 rx5VarC = c(recyclerView, ll2Var.e, ll2Var.a ? Long.MAX_VALUE : j);
            if (rx5VarC != null && rx5VarC.b != null && rx5VarC.e() && !rx5VarC.f() && (recyclerView2 = (RecyclerView) rx5VarC.b.get()) != null) {
                if (recyclerView2.c0 && recyclerView2.C.G() != 0) {
                    ox0 ox0Var = recyclerView2.z;
                    yw5 yw5Var = recyclerView2.l0;
                    if (yw5Var != null) {
                        yw5Var.e();
                    }
                    cx5 cx5Var = recyclerView2.K;
                    if (cx5Var != null) {
                        cx5Var.i0(ox0Var);
                        recyclerView2.K.j0(ox0Var);
                    }
                    ((ArrayList) ox0Var.z).clear();
                    ox0Var.g();
                }
                zg0 zg0Var3 = recyclerView2.C0;
                zg0Var3.d(recyclerView2, true);
                if (zg0Var3.d != 0) {
                    try {
                        int i8 = hd7.a;
                        Trace.beginSection("RV Nested Prefetch");
                        nx5 nx5Var = recyclerView2.D0;
                        uw5 uw5Var = recyclerView2.J;
                        nx5Var.d = 1;
                        nx5Var.e = uw5Var.a();
                        nx5Var.g = false;
                        nx5Var.h = false;
                        nx5Var.i = false;
                        for (int i9 = 0; i9 < zg0Var3.d * 2; i9 += 2) {
                            c(recyclerView2, ((int[]) zg0Var3.c)[i9], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i10 = hd7.a;
                        Trace.endSection();
                        throw th;
                    }
                }
            }
            ll2Var.a = false;
            ll2Var.b = 0;
            ll2Var.c = 0;
            ll2Var.d = null;
            ll2Var.e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.x;
        try {
            int i = hd7.a;
            Trace.beginSection("RV Prefetch");
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long jMax = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i2);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.z);
                }
            }
            this.y = 0L;
        } finally {
            this.y = 0L;
            int i3 = hd7.a;
            Trace.endSection();
        }
    }
}
