package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.soloader.SoLoader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ck4 implements bk4, dt6, ev0, ob8, xc8, so1 {
    public final /* synthetic */ int x;
    public static final /* synthetic */ ck4 y = new ck4(12);
    public static final /* synthetic */ ck4 z = new ck4(13);
    public static final /* synthetic */ ck4 A = new ck4(14);
    public static final /* synthetic */ ck4 B = new ck4(15);
    public static final /* synthetic */ ck4 C = new ck4(16);
    public static final /* synthetic */ ck4 D = new ck4(17);
    public static final /* synthetic */ ck4 E = new ck4(18);
    public static final /* synthetic */ ck4 F = new ck4(19);
    public static final /* synthetic */ ck4 G = new ck4(20);
    public static final /* synthetic */ ck4 H = new ck4(21);
    public static final /* synthetic */ ck4 I = new ck4(22);
    public static final /* synthetic */ ck4 J = new ck4(23);

    public /* synthetic */ ck4(int i) {
        this.x = i;
    }

    public static final String d(byte[] bArr, byte[][] bArr2, int i) {
        int i2;
        boolean z2;
        int i3;
        int i4;
        byte[] bArr3 = PublicSuffixDatabase.e;
        int length = bArr.length;
        int i5 = 0;
        while (i5 < length) {
            int i6 = (i5 + length) / 2;
            while (i6 > -1 && bArr[i6] != 10) {
                i6--;
            }
            int i7 = i6 + 1;
            int i8 = 1;
            while (true) {
                i2 = i7 + i8;
                if (bArr[i2] == 10) {
                    break;
                }
                i8++;
            }
            int i9 = i2 - i7;
            int i10 = i;
            boolean z3 = false;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (z3) {
                    i3 = 46;
                    z2 = false;
                } else {
                    byte b = bArr2[i10][i11];
                    byte[] bArr4 = rq7.a;
                    int i13 = b & 255;
                    z2 = z3;
                    i3 = i13;
                }
                byte b2 = bArr[i7 + i12];
                byte[] bArr5 = rq7.a;
                i4 = i3 - (b2 & 255);
                if (i4 != 0) {
                    break;
                }
                i12++;
                i11++;
                if (i12 == i9) {
                    break;
                }
                if (bArr2[i10].length != i11) {
                    z3 = z2;
                } else {
                    if (i10 == bArr2.length - 1) {
                        break;
                    }
                    i10++;
                    i11 = -1;
                    z3 = true;
                }
            }
            if (i4 >= 0) {
                if (i4 <= 0) {
                    int i14 = i9 - i12;
                    int length2 = bArr2[i10].length - i11;
                    int length3 = bArr2.length;
                    for (int i15 = i10 + 1; i15 < length3; i15++) {
                        length2 += bArr2[i15].length;
                    }
                    if (length2 >= i14) {
                        if (length2 <= i14) {
                            Charset charset = StandardCharsets.UTF_8;
                            charset.getClass();
                            return new String(bArr, i7, i9, charset);
                        }
                    }
                }
                i5 = i2 + 1;
            }
            length = i6;
        }
        return null;
    }

    public static ArrayList e(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((vg5) obj) != vg5.y) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((vg5) it.next()).x);
        }
        return arrayList2;
    }

    public static byte[] f(List list) {
        list.getClass();
        v50 v50Var = new v50();
        for (String str : e(list)) {
            v50Var.F0(str.length());
            v50Var.L0(str);
        }
        return v50Var.Z(v50Var.y);
    }

    public static yv4 g() {
        xv4 xv4VarC = zv4.c();
        gn4 gn4Var = (gn4) gn4.b.getValue();
        gn4Var.getClass();
        xv4VarC.c.add(gn4Var);
        jf4 jf4Var = dn4.d;
        jf4Var.getClass();
        xv4VarC.e = jf4Var;
        return new yv4(xv4VarC);
    }

    public static String h(eg6 eg6Var) {
        eg6Var.getClass();
        int iOrdinal = eg6Var.ordinal();
        if (iOrdinal == 0) {
            return "topScrollBeginDrag";
        }
        if (iOrdinal == 1) {
            return "topScrollEndDrag";
        }
        if (iOrdinal == 2) {
            return "topScroll";
        }
        if (iOrdinal == 3) {
            return "topMomentumScrollBegin";
        }
        if (iOrdinal == 4) {
            return "topMomentumScrollEnd";
        }
        c82.b();
        return null;
    }

    public static boolean j() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    @Override // defpackage.ob8
    public /* synthetic */ String S(String str, String str2) {
        return null;
    }

    @Override // defpackage.xc8
    public Object a() {
        switch (this.x) {
            case 13:
                List list = xf8.a;
                Boolean bool = (Boolean) wq8.a.b();
                bool.getClass();
                return bool;
            case 14:
                List list2 = xf8.a;
                ap8.y.get();
                return (String) dp8.n.b();
            case 15:
                List list3 = xf8.a;
                ap8.y.get();
                return Integer.valueOf((int) ((Long) dp8.O.b()).longValue());
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                List list4 = xf8.a;
                ap8.y.get();
                Long l = (Long) dp8.i.b();
                l.getClass();
                return l;
            case 17:
                List list5 = xf8.a;
                ap8.y.get();
                Long l2 = (Long) dp8.m.b();
                l2.getClass();
                return l2;
            case 18:
                List list6 = xf8.a;
                kq8.y.a();
                return Integer.valueOf((int) ((Long) lq8.d.b()).longValue());
            case 19:
                List list7 = xf8.a;
                ap8.y.get();
                return Integer.valueOf((int) ((Long) dp8.p.b()).longValue());
            case 20:
                List list8 = xf8.a;
                ap8.y.get();
                Long l3 = (Long) dp8.Z.b();
                l3.getClass();
                return l3;
            case 21:
                List list9 = xf8.a;
                ap8.y.get();
                return Integer.valueOf((int) ((Long) dp8.i0.b()).longValue());
            case 22:
                List list10 = xf8.a;
                Boolean bool2 = (Boolean) cr8.a.b();
                bool2.getClass();
                return bool2;
            default:
                List list11 = xf8.a;
                Boolean bool3 = (Boolean) vo8.a.b();
                bool3.getClass();
                return bool3;
        }
    }

    @Override // defpackage.bk4
    public boolean b(String str) {
        return SoLoader.l(0, str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b */
    /* JADX WARN: Code duplicated, block: B:8:0x001d */
    @Override // defpackage.so1
    public a5 c(Context context, String str, ro1 ro1Var) {
        a5 a5Var = new a5();
        a5Var.a = ro1Var.d(context, str);
        int i = 1;
        int iC = ro1Var.c(context, str, true);
        a5Var.b = iC;
        int i2 = a5Var.a;
        if (i2 == 0) {
            i2 = 0;
            if (iC == 0) {
                i = 0;
            } else if (i2 >= iC) {
                i = -1;
            }
        } else if (i2 >= iC) {
            i = -1;
        }
        a5Var.c = i;
        return a5Var;
    }

    public long i() {
        switch (this.x) {
            case 10:
                return SystemClock.elapsedRealtime();
            default:
                return System.currentTimeMillis();
        }
    }

    public String toString() {
        switch (this.x) {
            case 7:
                return "NO_SOURCE";
            default:
                return super.toString();
        }
    }
}
