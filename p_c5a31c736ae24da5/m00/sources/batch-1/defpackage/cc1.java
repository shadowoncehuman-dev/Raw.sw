package defpackage;

import android.content.Context;
import android.media.Spatializer;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cc1 {
    public static final jy4 k = new vm0(new uy(3));
    public ey1 a;
    public h71 b;
    public final Object c;
    public final Context d;
    public final vo4 e;
    public wb1 f;
    public Thread g;
    public cj2 h;
    public yn i;
    public Boolean j;

    public cc1(Context context) {
        vo4 vo4Var = new vo4(13);
        wb1 wb1Var = wb1.F0;
        this.c = new Object();
        this.d = context.getApplicationContext();
        this.e = vo4Var;
        if (wb1Var != null) {
            this.f = wb1Var;
        } else {
            wb1Var.getClass();
            vb1 vb1Var = new vb1(wb1Var);
            vb1Var.e(wb1Var);
            this.f = new wb1(vb1Var);
        }
        this.i = yn.i;
        boolean z = this.f.A0;
    }

    public static int a(ue2 ue2Var, e33 e33Var) {
        for (int i = 0; i < e33Var.size(); i++) {
            for (int i2 = 0; i2 < ue2Var.c.size(); i2++) {
                if (((fo3) ue2Var.c.get(i2)).b.equals(e33Var.get(i))) {
                    return i;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static void b(nd7 nd7Var, wb1 wb1Var, HashMap map) {
        for (int i = 0; i < nd7Var.a; i++) {
            rd7 rd7Var = (rd7) ((vd7) wb1Var).H.get(nd7Var.a(i));
            if (rd7Var != null) {
                md7 md7Var = rd7Var.a;
                rd7 rd7Var2 = (rd7) map.get(Integer.valueOf(md7Var.c));
                if (rd7Var2 == null || (rd7Var2.b.isEmpty() && !rd7Var.b.isEmpty())) {
                    map.put(Integer.valueOf(md7Var.c), rd7Var);
                }
            }
        }
    }

    public static int c(ue2 ue2Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(ue2Var.d)) {
            return 4;
        }
        String strF = f(str);
        String strF2 = f(ue2Var.d);
        if (strF2 == null || strF == null) {
            return (z && strF2 == null) ? 1 : 0;
        }
        if (strF2.startsWith(strF) || strF.startsWith(strF2)) {
            return 3;
        }
        String str2 = sq7.a;
        return strF2.split("-", 2)[0].equals(strF.split("-", 2)[0]) ? 2 : 0;
    }

    public static String f(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static boolean h(wb1 wb1Var, int i, ue2 ue2Var) {
        if ((i & 3584) == 0) {
            return false;
        }
        td7 td7Var = ((vd7) wb1Var).w;
        if (td7Var.c && (i & 2048) == 0) {
            return false;
        }
        if (td7Var.b) {
            boolean z = (ue2Var.I == 0 && ue2Var.J == 0) ? false : true;
            boolean z2 = (i & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0;
            if (z && !z2) {
                return false;
            }
        }
        return true;
    }

    public static Pair i(int i, s14 s14Var, int[][][] iArr, zb1 zb1Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccessO;
        s14 s14Var2 = s14Var;
        ArrayList arrayList = new ArrayList();
        int i3 = s14Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == s14Var2.b[i4]) {
                nd7 nd7Var = s14Var2.c[i4];
                for (int i5 = 0; i5 < nd7Var.a; i5++) {
                    md7 md7VarA = nd7Var.a(i5);
                    g06 g06VarJ = zb1Var.j(i4, md7VarA, iArr[i4][i5]);
                    int i6 = md7VarA.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        ac1 ac1Var = (ac1) g06VarJ.get(i7);
                        int iA = ac1Var.a();
                        if (zArr[i7] || iA == 0) {
                            i2 = i3;
                        } else {
                            if (iA == 1) {
                                randomAccessO = e33.o(ac1Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(ac1Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    ac1 ac1Var2 = (ac1) g06VarJ.get(i8);
                                    int i9 = i3;
                                    if (ac1Var2.a() == 2 && ac1Var.b(ac1Var2)) {
                                        arrayList2.add(ac1Var2);
                                        zArr[i8] = true;
                                    }
                                    i8++;
                                    i3 = i9;
                                }
                                randomAccessO = arrayList2;
                            }
                            i2 = i3;
                            arrayList.add(randomAccessO);
                        }
                        i7++;
                        i3 = i2;
                    }
                }
            }
            i4++;
            s14Var2 = s14Var;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((ac1) list.get(i10)).z;
        }
        ac1 ac1Var3 = (ac1) list.get(0);
        return Pair.create(new iy1(ac1Var3.y, iArr2), Integer.valueOf(ac1Var3.x));
    }

    public final wb1 d() {
        wb1 wb1Var;
        synchronized (this.c) {
            wb1Var = this.f;
        }
        return wb1Var;
    }

    public final void e() {
        boolean z;
        ey1 ey1Var;
        cj2 cj2Var;
        synchronized (this.c) {
            try {
                z = this.f.A0 && Build.VERSION.SDK_INT >= 32 && (cj2Var = this.h) != null && cj2Var.y;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z || (ey1Var = this.a) == null) {
            return;
        }
        ey1Var.E.e(10);
    }

    public final void g() {
        cj2 cj2Var;
        xb1 xb1Var;
        synchronized (this.c) {
            try {
                Thread thread = this.g;
                if (thread != null) {
                    t78.r("DefaultTrackSelector is accessed on the wrong thread.", thread == Thread.currentThread());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (Build.VERSION.SDK_INT >= 32 && (cj2Var = this.h) != null) {
            Handler handler = (Handler) cj2Var.A;
            Spatializer spatializer = (Spatializer) cj2Var.z;
            if (spatializer != null && (xb1Var = (xb1) cj2Var.B) != null && handler != null) {
                n5.h(spatializer, xb1Var);
                handler.removeCallbacksAndMessages(null);
            }
            this.h = null;
        }
        this.a = null;
        this.b = null;
    }

    public final void j(vd7 vd7Var) {
        if (vd7Var instanceof wb1) {
            k((wb1) vd7Var);
        }
        vb1 vb1Var = new vb1(d());
        vb1Var.e(vd7Var);
        k(new wb1(vb1Var));
    }

    public final void k(wb1 wb1Var) {
        boolean zEquals;
        synchronized (this.c) {
            zEquals = this.f.equals(wb1Var);
            this.f = wb1Var;
        }
        if (zEquals) {
            return;
        }
        if (wb1Var.A0 && this.d == null) {
            q40.I("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        ey1 ey1Var = this.a;
        if (ey1Var != null) {
            ey1Var.E.e(10);
        }
    }
}
