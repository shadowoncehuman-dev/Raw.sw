package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import com.github.penfeizhou.animation.io.Reader;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import expo.modules.crypto.aes.enums.DataFormat;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x78 {
    public static final zr0 b = new zr0("KotlinTypeRefiner", 1);
    public static final byte[] c = {0, 0, 0, 0, 16, 0, -128, 0, 0, -86, 0, 56, -101, 113};
    public static final byte[] d = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};
    public static volatile boolean e;
    public final /* synthetic */ int a;

    public /* synthetic */ x78(int i) {
        this.a = i;
    }

    public static final boolean A(vn3 vn3Var) {
        li0 li0VarA = vn3Var.L().a();
        if (li0VarA != null && ((a53.b(li0VarA) && a53.e(li0VarA) && !af1.g((if4) li0VarA).equals(vy6.h)) || a53.f(vn3Var))) {
            return true;
        }
        li0 li0VarA2 = vn3Var.L().a();
        ai7 ai7Var = li0VarA2 instanceof ai7 ? (ai7) li0VarA2 : null;
        return ai7Var != null && A(ml6.u(ai7Var));
    }

    public static final if4 B(nf4 nf4Var, nf2 nf2Var) {
        ja4 ja4VarS;
        nf4Var.getClass();
        nf2Var.getClass();
        of2 of2Var = nf2Var.a;
        if (!of2Var.c()) {
            zp3 zp3Var = nf4Var.e0(nf2Var.b()).E;
            vi4 vi4VarF = of2Var.f();
            qo4 qo4Var = qo4.x;
            li0 li0VarE = zp3Var.e(vi4VarF, qo4Var);
            if4 if4Var = li0VarE instanceof if4 ? (if4) li0VarE : null;
            if (if4Var != null) {
                return if4Var;
            }
            if4 if4VarB = B(nf4Var, nf2Var.b());
            li0 li0VarE2 = (if4VarB == null || (ja4VarS = if4VarB.S()) == null) ? null : ja4VarS.e(of2Var.f(), qo4Var);
            if (li0VarE2 instanceof if4) {
                return (if4) li0VarE2;
            }
        }
        return null;
    }

    public static Float C(pq3 pq3Var, float f) {
        if (pq3Var == null) {
            return null;
        }
        int iOrdinal = pq3Var.b.ordinal();
        if (iOrdinal == 0) {
            return Float.valueOf(ak4.E(pq3Var.a(0.0f)) / f);
        }
        if (iOrdinal == 1) {
            return Float.valueOf(pq3Var.a(1.0f));
        }
        c82.b();
        return null;
    }

    public static x53 D(int i, b12 b12Var, y05 y05Var) throws b15 {
        x53 x53VarC = x53.c(b12Var, y05Var);
        while (true) {
            int i2 = x53VarC.x;
            if (i2 == i) {
                return x53VarC;
            }
            bv0.t("Ignoring unknown WAV chunk: ", i2, "WavHeaderReader");
            long j = x53VarC.y;
            long j2 = 8 + j;
            if (j % 2 != 0) {
                j2 = 9 + j;
            }
            if (j2 > 2147483647L) {
                throw b15.c("Chunk is too large (~2GB+) to skip; id: " + i2);
            }
            b12Var.t((int) j2);
            x53VarC = x53.c(b12Var, y05Var);
        }
    }

    public static final Class E(f51 f51Var) {
        if (!(f51Var instanceof if4) || !a53.b(f51Var)) {
            return null;
        }
        if4 if4Var = (if4) f51Var;
        Class clsJ = uq7.j(if4Var);
        if (clsJ != null) {
            return clsJ;
        }
        StringBuilder sb = new StringBuilder("Class object for the class ");
        sb.append(if4Var.getName());
        uh0 uh0VarF = af1.f((li0) f51Var);
        sb.append(" cannot be found (classId=");
        sb.append(uh0VarF);
        sb.append(')');
        throw new rn3(sb.toString());
    }

    public static final Class F(vn3 vn3Var) {
        bq6 bq6VarG;
        Class clsE = E(vn3Var.L().a());
        if (clsE == null) {
            return null;
        }
        if (oi7.e(vn3Var) && ((bq6VarG = a53.g(vn3Var)) == null || oi7.e(bq6VarG) || gn3.G(bq6VarG))) {
            return null;
        }
        return clsE;
    }

    public static final lh7 G(fk3 fk3Var) {
        em5 bm5Var;
        lh7 lh7VarG;
        fk3Var.getClass();
        zh3 zh3VarL = fk3Var.l();
        nh3 nh3Var = zh3VarL instanceof nh3 ? (nh3) zh3VarL : null;
        if (nh3Var == null) {
            c82.q(fk3Var, "Unsupported type: ");
            return null;
        }
        boolean zH = fk3Var.h();
        List<lk3> listK = fk3Var.k();
        ArrayList arrayList = new ArrayList(il0.j0(listK, 10));
        for (lk3 lk3Var : listK) {
            if (lk3Var.a == null) {
                lh7VarG = new lh7(dm5.a, new vm5(6));
            } else {
                fk3 fk3Var2 = lk3Var.b;
                if (fk3Var2 == null) {
                    c82.q(fk3Var, "Type argument is missing for ");
                    return null;
                }
                lh7VarG = G(fk3Var2);
            }
            arrayList.add(lh7VarG);
        }
        if (arrayList.isEmpty()) {
            bm5Var = new cm5(yh7.q(nh3Var), zH, null);
        } else {
            Class clsQ = yh7.q(nh3Var);
            ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((lh7) it.next()).a);
            }
            bm5Var = new bm5(clsQ, zH, null, arrayList2);
        }
        return new lh7(bm5Var, new gf4(19, fk3Var));
    }

    public static final boolean H(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (str.equals(u17.f0(str2, "?", ""))) {
            return true;
        }
        if (u17.a0(str2, "?", false) && str.concat("?").equals(str2)) {
            return true;
        }
        StringBuilder sb = new StringBuilder("(");
        sb.append(str);
        sb.append(")?");
        return sb.toString().equals(str2);
    }

    public static boolean I(byte b2) {
        return b2 > -65;
    }

    public static float a(float f) {
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static float b(float f) {
        return f <= 0.0031308f ? f * 12.92f : (float) ((Math.pow(f, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static final void c(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode == 0 || mode2 == 0) {
            a66.m("A catalyst view must have an explicit width and height given to it. This should normally happen as part of the standard catalyst UI framework.");
        }
    }

    public static boolean e(b12 b12Var) {
        y05 y05Var = new y05(8);
        int i = x53.c(b12Var, y05Var).x;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        b12Var.x(y05Var.a, 0, 4);
        y05Var.N(0);
        int iM = y05Var.m();
        if (iM == 1463899717) {
            return true;
        }
        q40.l("WavHeaderReader", "Unsupported form type: " + iM);
        return false;
    }

    public static void f(g60 g60Var) {
        g60Var.g(null, false);
    }

    public static final Object g(Object obj, fb0 fb0Var) {
        vn3 vn3VarN;
        Class clsF;
        return (((fb0Var instanceof rd5) && a53.d((ds7) fb0Var)) || (vn3VarN = n(fb0Var)) == null || (clsF = F(vn3VarN)) == null) ? obj : r(clsF, fb0Var).invoke(obj, null);
    }

    public static final zn3 h(zn3 zn3Var, HashSet hashSet) {
        bq6 bq6VarG;
        zn3 zn3VarH;
        so4 so4Var = so4.J;
        eh7 eh7VarE0 = so4Var.e0(zn3Var);
        if (hashSet.add(eh7VarE0)) {
            ai7 ai7VarP = q58.P(eh7VarE0);
            if (ai7VarP != null) {
                zn3 zn3VarU = ml6.u(ai7VarP);
                zn3 zn3VarH2 = h(zn3VarU, hashSet);
                if (zn3VarH2 != null) {
                    boolean z = q58.c0(so4Var.e0(zn3VarU)) || ((zn3VarU instanceof dq6) && q58.j0((dq6) zn3VarU));
                    if ((zn3VarH2 instanceof dq6) && q58.j0((dq6) zn3VarH2) && q58.i0(zn3Var) && z) {
                        return so4Var.H0(zn3VarU);
                    }
                    return (q58.i0(zn3VarH2) || !q58.f0(zn3Var)) ? zn3VarH2 : so4Var.H0(zn3VarH2);
                }
            } else {
                if (!q58.c0(eh7VarE0)) {
                    return zn3Var;
                }
                zn3Var.getClass();
                if (zn3Var instanceof vn3) {
                    bq6VarG = a53.g((vn3) zn3Var);
                } else {
                    StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                    sb.append(zn3Var);
                    sb.append(", ");
                    p70.q(bv0.e(iz5.a, zn3Var.getClass(), sb));
                    bq6VarG = null;
                }
                if (bq6VarG != null && (zn3VarH = h(bq6VarG, hashSet)) != null) {
                    if (!q58.i0(zn3Var)) {
                        return zn3VarH;
                    }
                    if (q58.i0(zn3VarH)) {
                        return zn3Var;
                    }
                    return ((zn3VarH instanceof dq6) && q58.j0((dq6) zn3VarH)) ? zn3Var : so4Var.H0(zn3VarH);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004e */
    /* JADX WARN: Code duplicated, block: B:22:0x0058 */
    /* JADX WARN: Code duplicated, block: B:24:0x006f */
    /* JADX WARN: Code duplicated, block: B:25:0x0074 */
    /* JADX WARN: Code duplicated, block: B:28:0x0078 */
    /* JADX WARN: Code duplicated, block: B:30:0x007f */
    /* JADX WARN: Code duplicated, block: B:32:0x0089 */
    /* JADX WARN: Code duplicated, block: B:33:0x008e */
    /* JADX WARN: Code duplicated, block: B:36:0x0092 */
    /* JADX WARN: Code duplicated, block: B:38:0x0098 */
    /* JADX WARN: Code duplicated, block: B:40:0x00a2 */
    /* JADX WARN: Code duplicated, block: B:52:0x00aa */
    /* JADX WARN: Code duplicated, block: B:55:? */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a6, code lost:
    
        if ((r0 != null ? a53.e(r0) : false) != true) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final sb0 i(fb0 r3, sb0 r4, boolean r5) {
        /*
            r3.getClass()
            boolean r0 = a53.a(r3)
            if (r0 != 0) goto Laa
            java.util.List r0 = r3.a0()
            r0.getClass()
            boolean r1 = r0.isEmpty()
            r2 = 0
            if (r1 == 0) goto L18
            goto L40
        L18:
            java.util.Iterator r0 = r0.iterator()
        L1c:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L40
            java.lang.Object r1 = r0.next()
            so3 r1 = (so3) r1
            vn3 r1 = r1.getType()
            eh7 r1 = r1.L()
            li0 r1 = r1.a()
            if (r1 == 0) goto L3b
            boolean r1 = a53.e(r1)
            goto L3c
        L3b:
            r1 = r2
        L3c:
            if (r1 == 0) goto L1c
            goto Laa
        L40:
            java.util.List r0 = r3.K()
            r0.getClass()
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L4e
            goto L78
        L4e:
            java.util.Iterator r0 = r0.iterator()
        L52:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L78
            java.lang.Object r1 = r0.next()
            bs7 r1 = (bs7) r1
            vn3 r1 = r1.getType()
            r1.getClass()
            eh7 r1 = r1.L()
            li0 r1 = r1.a()
            if (r1 == 0) goto L74
            boolean r1 = a53.e(r1)
            goto L75
        L74:
            r1 = r2
        L75:
            if (r1 == 0) goto L52
            goto Laa
        L78:
            vn3 r0 = r3.getReturnType()
            r1 = 1
            if (r0 == 0) goto L92
            eh7 r0 = r0.L()
            li0 r0 = r0.a()
            if (r0 == 0) goto L8e
            boolean r0 = a53.b(r0)
            goto L8f
        L8e:
            r0 = r2
        L8f:
            if (r0 != r1) goto L92
            goto Laa
        L92:
            vn3 r0 = n(r3)
            if (r0 == 0) goto La9
            eh7 r0 = r0.L()
            li0 r0 = r0.a()
            if (r0 == 0) goto La6
            boolean r2 = a53.e(r0)
        La6:
            if (r2 != r1) goto La9
            goto Laa
        La9:
            return r4
        Laa:
            pr7 r0 = new pr7
            r0.<init>(r3, r4, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x78.i(fb0, sb0, boolean):sb0");
    }

    public static int j(float f, int i, int i2) {
        if (i == i2 || f <= 0.0f) {
            return i;
        }
        if (f >= 1.0f) {
            return i2;
        }
        float f2 = ((i >> 24) & 255) / 255.0f;
        float f3 = ((i2 >> 24) & 255) / 255.0f;
        float fA = a(((i >> 16) & 255) / 255.0f);
        float fA2 = a(((i >> 8) & 255) / 255.0f);
        float fA3 = a((i & 255) / 255.0f);
        float fA4 = a(((i2 >> 16) & 255) / 255.0f);
        float fA5 = a(((i2 >> 8) & 255) / 255.0f);
        float fA6 = a((i2 & 255) / 255.0f);
        float fA7 = dr0.a(f3, f2, f, f2);
        float fA8 = dr0.a(fA4, fA, f, fA);
        float fA9 = dr0.a(fA5, fA2, f, fA2);
        float fA10 = dr0.a(fA6, fA3, f, fA3);
        float fB = b(fA8) * 255.0f;
        float fB2 = b(fA9) * 255.0f;
        return Math.round(b(fA10) * 255.0f) | (Math.round(fB) << 16) | (Math.round(fA7 * 255.0f) << 24) | (Math.round(fB2) << 8);
    }

    public static final dz5 k(pm4 pm4Var, uh0 uh0Var, td4 td4Var) {
        uh0Var.getClass();
        td4Var.getClass();
        String strE0 = u17.e0(uh0Var.b.a.a, '.', '$');
        nf2 nf2Var = uh0Var.a;
        if (!nf2Var.a.c()) {
            strE0 = nf2Var + '.' + strE0;
        }
        no2 no2VarN = pm4Var.n(strE0);
        if (no2VarN != null) {
            return (dz5) no2VarN.x;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Serializable l(byte[] bArr, DataFormat dataFormat) {
        int i = dataFormat == null ? -1 : w70.b[dataFormat.ordinal()];
        if (i == -1 || i == 1) {
            return bArr;
        }
        if (i != 2) {
            c82.b();
            return null;
        }
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        strEncodeToString.getClass();
        return strEncodeToString;
    }

    public static e27 m(MotionEvent motionEvent) {
        double dAtan;
        double dAtan2 = 1.5707963267948966d;
        double axisValue = 1.5707963267948966d - ((double) motionEvent.getAxisValue(25));
        double pressure = motionEvent.getPressure(0);
        double orientation = (((double) motionEvent.getOrientation(0)) + 1.5707963267948966d) % 6.283185307179586d;
        if (orientation != 0.0d && Math.signum(orientation) != Math.signum(6.283185307179586d)) {
            orientation += 6.283185307179586d;
        }
        double d2 = orientation;
        if (axisValue < 1.0E-9d) {
            double d3 = (d2 < 1.0E-9d || Math.abs(d2 - 6.283185307179586d) < 1.0E-9d) ? 1.5707963267948966d : 0.0d;
            double d4 = d2 - 1.5707963267948966d;
            double d5 = Math.abs(d4) < 1.0E-9d ? 1.5707963267948966d : 0.0d;
            double d6 = d2 - 3.141592653589793d;
            dAtan = -1.5707963267948966d;
            if (Math.abs(d6) < 1.0E-9d) {
                d3 = -1.5707963267948966d;
            }
            double d7 = d2 - 4.71238898038469d;
            if (Math.abs(d7) < 1.0E-9d) {
                d5 = -1.5707963267948966d;
            }
            if (d2 > 1.0E-9d && Math.abs(d4) < 1.0E-9d) {
                d5 = 1.5707963267948966d;
                d3 = 1.5707963267948966d;
            }
            if (Math.abs(d4) > 1.0E-9d && Math.abs(d6) < 1.0E-9d) {
                d5 = 1.5707963267948966d;
                d3 = -1.5707963267948966d;
            }
            if (Math.abs(d6) > 1.0E-9d && Math.abs(d7) < 1.0E-9d) {
                d5 = -1.5707963267948966d;
                d3 = -1.5707963267948966d;
            }
            if (Math.abs(d7) <= 1.0E-9d || Math.abs(d2 - 6.283185307179586d) >= 1.0E-9d) {
                dAtan = d5;
                dAtan2 = d3;
            }
        } else {
            double dTan = Math.tan(axisValue);
            dAtan2 = Math.atan(Math.cos(d2) / dTan);
            dAtan = Math.atan(Math.sin(d2) / dTan);
        }
        return new e27(Double.valueOf(Math.rint(dAtan2 * 57.29577951308232d)).doubleValue(), Double.valueOf(Math.rint(dAtan * 57.29577951308232d)).doubleValue(), axisValue, d2, pressure);
    }

    public static final vn3 n(fb0 fb0Var) {
        so3 so3VarU = fb0Var.U();
        so3 so3VarQ = fb0Var.Q();
        if (so3VarU != null) {
            return so3VarU.getType();
        }
        if (so3VarQ != null) {
            if (fb0Var instanceof as0) {
                return so3VarQ.getType();
            }
            f51 f51VarH = fb0Var.h();
            if4 if4Var = f51VarH instanceof if4 ? (if4) f51VarH : null;
            if (if4Var != null) {
                return if4Var.Z();
            }
        }
        return null;
    }

    public static final Object o(ul2 ul2Var, wl2 wl2Var) {
        ul2Var.getClass();
        wl2Var.getClass();
        if (ul2Var.l(wl2Var)) {
            return ul2Var.k(wl2Var);
        }
        return null;
    }

    public static final Object p(ul2 ul2Var, wl2 wl2Var, int i) {
        ul2Var.getClass();
        wl2Var.getClass();
        ul2Var.o(wl2Var);
        o32 o32Var = ul2Var.x;
        vl2 vl2Var = wl2Var.d;
        o32Var.getClass();
        qr6 qr6Var = o32Var.a;
        if (!vl2Var.z) {
            p70.s("getRepeatedField() can only be called on repeated fields.");
            return null;
        }
        Object obj = qr6Var.get(vl2Var);
        if (i < (obj == null ? 0 : ((List) obj).size())) {
            ul2Var.o(wl2Var);
            if (vl2Var.z) {
                Object obj2 = qr6Var.get(vl2Var);
                if (obj2 != null) {
                    return wl2Var.a(((List) obj2).get(i));
                }
                a66.a();
                return null;
            }
            p70.s("getRepeatedField() can only be called on repeated fields.");
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0137 */
    public static ArrayList q(ArrayList arrayList, float f) {
        int i;
        int i2;
        int i3;
        rb5[] rb5VarArr;
        int i4;
        int size = arrayList.size();
        rb5[] rb5VarArr2 = new rb5[size];
        for (int i5 = 0; i5 < size; i5++) {
            rb5VarArr2[i5] = new rb5(null, null);
        }
        Float fC = C(((zl0) arrayList.get(0)).b, f);
        float f2 = 0.0f;
        float fFloatValue = fC != null ? fC.floatValue() : 0.0f;
        int size2 = arrayList.size();
        int i6 = 0;
        boolean z = false;
        while (true) {
            i = 1;
            if (i6 >= size2) {
                break;
            }
            zl0 zl0Var = (zl0) arrayList.get(i6);
            Float fC2 = C(zl0Var.b, f);
            if (fC2 == null) {
                fC2 = i6 == 0 ? Float.valueOf(0.0f) : i6 == arrayList.size() - 1 ? Float.valueOf(1.0f) : null;
            }
            if (fC2 != null) {
                fFloatValue = Math.max(fC2.floatValue(), fFloatValue);
                rb5VarArr2[i6] = new rb5(zl0Var.a, Float.valueOf(fFloatValue));
            } else {
                z = true;
            }
            i6++;
        }
        if (z) {
            int i7 = 0;
            for (int i8 = 1; i8 < size; i8++) {
                Float f3 = rb5VarArr2[i8].b;
                Float f4 = rb5VarArr2[i7].b;
                int i9 = i8 - i7;
                int i10 = i9 - 1;
                if (f3 == null || f4 == null || i10 <= 0) {
                    if (f3 != null) {
                    }
                } else {
                    float fFloatValue2 = (f3.floatValue() - f4.floatValue()) / i9;
                    if (1 <= i10) {
                        int i11 = 1;
                        while (true) {
                            int i12 = i7 + i11;
                            rb5VarArr2[i12] = new rb5(((zl0) arrayList.get(i12)).a, Float.valueOf((i11 * fFloatValue2) + f4.floatValue()));
                            if (i11 == i10) {
                                break;
                            }
                            i11++;
                        }
                    }
                }
                i7 = i8;
            }
        }
        ArrayList arrayListY0 = zk.y0(rb5VarArr2);
        int i13 = size - 1;
        int i14 = 1;
        int i15 = 0;
        while (i14 < i13) {
            if (rb5VarArr2[i14].a == null && (i4 = i14 + i15) >= i) {
                int i16 = i4 - 1;
                Float f5 = ((rb5) arrayListY0.get(i16)).b;
                int i17 = i4 + 1;
                Float f6 = ((rb5) arrayListY0.get(i17)).b;
                Float f7 = ((rb5) arrayListY0.get(i4)).b;
                if (f5 == null || f6 == null || f7 == null) {
                    i2 = i14;
                    i3 = i13;
                    rb5VarArr = rb5VarArr2;
                } else {
                    float fFloatValue3 = f7.floatValue() - f5.floatValue();
                    float fFloatValue4 = f6.floatValue() - f7.floatValue();
                    float fFloatValue5 = f6.floatValue() - f5.floatValue();
                    Integer num = ((rb5) arrayListY0.get(i16)).a;
                    Integer num2 = ((rb5) arrayListY0.get(i17)).a;
                    if (g07.n(fFloatValue3, fFloatValue4)) {
                        arrayListY0.remove(i4);
                        i15--;
                    } else if (g07.n(fFloatValue3, f2)) {
                        ((rb5) arrayListY0.get(i4)).a = num2;
                    } else if (g07.n(fFloatValue4, f2)) {
                        ((rb5) arrayListY0.get(i4)).a = num;
                    } else {
                        ArrayList arrayList2 = new ArrayList(9);
                        if (fFloatValue3 > fFloatValue4) {
                            int i18 = 0;
                            for (int i19 = 7; i18 < i19; i19 = 7) {
                                arrayList2.add(new rb5(null, Float.valueOf((((i18 + 7.0f) / 13.0f) * fFloatValue3) + f5.floatValue())));
                                i18++;
                                i14 = i14;
                                i13 = i13;
                            }
                            i2 = i14;
                            i3 = i13;
                            arrayList2.add(new rb5(null, Float.valueOf((0.33333334f * fFloatValue4) + f7.floatValue())));
                            arrayList2.add(new rb5(null, Float.valueOf((fFloatValue4 * 0.6666667f) + f7.floatValue())));
                        } else {
                            i2 = i14;
                            i3 = i13;
                            arrayList2.add(new rb5(null, Float.valueOf((0.33333334f * fFloatValue3) + f5.floatValue())));
                            arrayList2.add(new rb5(null, Float.valueOf((0.6666667f * fFloatValue3) + f5.floatValue())));
                            for (int i20 = 0; i20 < 7; i20++) {
                                arrayList2.add(new rb5(null, Float.valueOf(((i20 / 13.0f) * fFloatValue4) + f7.floatValue())));
                            }
                        }
                        double dLog = Math.log(0.5d) / ((double) ((float) Math.log(fFloatValue3 / fFloatValue5)));
                        Iterator it = arrayList2.iterator();
                        it.getClass();
                        while (it.hasNext()) {
                            Object next = it.next();
                            next.getClass();
                            rb5 rb5Var = (rb5) next;
                            Float f8 = rb5Var.b;
                            if (f8 != null) {
                                rb5[] rb5VarArr3 = rb5VarArr2;
                                float fPow = (float) Math.pow((f8.floatValue() - f5.floatValue()) / fFloatValue5, dLog);
                                if (Math.abs(fPow) <= Float.MAX_VALUE && !Float.isNaN(fPow) && num != null) {
                                    int iIntValue = num.intValue();
                                    if (num2 != null) {
                                        rb5Var.a = Integer.valueOf(dm0.b(fPow, iIntValue, num2.intValue()));
                                    }
                                }
                                rb5VarArr2 = rb5VarArr3;
                            }
                        }
                        rb5VarArr = rb5VarArr2;
                        arrayListY0.remove(i4);
                        arrayListY0.addAll(i4, arrayList2);
                        i15 += 8;
                    }
                    i2 = i14;
                    i3 = i13;
                    rb5VarArr = rb5VarArr2;
                }
            } else {
                i2 = i14;
                i3 = i13;
                rb5VarArr = rb5VarArr2;
            }
            i14 = i2 + 1;
            rb5VarArr2 = rb5VarArr;
            i13 = i3;
            f2 = 0.0f;
            i = 1;
        }
        return arrayListY0;
    }

    public static final Method r(Class cls, fb0 fb0Var) {
        fb0Var.getClass();
        try {
            Method declaredMethod = cls.getDeclaredMethod("unbox-impl", null);
            declaredMethod.getClass();
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            a66.b(cls, " (calling ", fb0Var, "No unbox method found in inline class: ");
            return null;
        }
    }

    public static final ArrayList s(bq6 bq6Var) {
        ArrayList arrayListT = t(bj2.b(bq6Var));
        if (arrayListT == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(il0.j0(arrayListT, 10));
        Iterator it = arrayListT.iterator();
        while (it.hasNext()) {
            arrayList.add("unbox-impl-" + ((String) it.next()));
        }
        li0 li0VarA = bq6Var.L().a();
        li0VarA.getClass();
        Class clsJ = uq7.j((if4) li0VarA);
        clsJ.getClass();
        ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(clsJ.getDeclaredMethod((String) it2.next(), null));
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    public static final ArrayList t(bq6 bq6Var) {
        ?? S;
        if (!a53.f(bq6Var)) {
            return null;
        }
        li0 li0VarA = bq6Var.L().a();
        li0VarA.getClass();
        int i = af1.a;
        qr7 qr7VarK0 = ((if4) li0VarA).k0();
        jh4 jh4Var = qr7VarK0 instanceof jh4 ? (jh4) qr7VarK0 : null;
        jh4Var.getClass();
        ArrayList<Pair> arrayList = jh4Var.a;
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            vi4 vi4Var = (vi4) pair.x;
            ArrayList arrayListT = t((bq6) pair.y);
            if (arrayListT != null) {
                S = new ArrayList(il0.j0(arrayListT, 10));
                Iterator it = arrayListT.iterator();
                while (it.hasNext()) {
                    S.add(vi4Var.c() + '-' + ((String) it.next()));
                }
            } else {
                S = hl0.S(vi4Var.c());
            }
            ml0.n0(arrayList2, S);
        }
        return arrayList2;
    }

    public static final li0 u(f51 f51Var) {
        f51 f51VarH = f51Var.h();
        if (f51VarH == null || (f51Var instanceof oz4)) {
            return null;
        }
        if (!(f51VarH.h() instanceof oz4)) {
            return u(f51VarH);
        }
        if (f51VarH instanceof li0) {
            return (li0) f51VarH;
        }
        return null;
    }

    public static boolean v(Reader reader) {
        s sVar = reader instanceof s ? (s) reader : new s(reader);
        try {
            if (!sVar.a("\u0089PNG") || !sVar.a("\r\n\u001a\n")) {
                throw new r();
            }
            while (sVar.available() > 0) {
                if (w(sVar) instanceof h) {
                    return true;
                }
            }
            return false;
        } catch (IOException e2) {
            if (e2 instanceof r) {
                return false;
            }
            e2.printStackTrace();
            return false;
        }
    }

    public static ng0 w(s sVar) {
        ng0 ng0Var;
        int iPosition = sVar.position();
        int iC = sVar.c();
        int iB = sVar.b();
        if (iB == h.d) {
            ng0Var = new h();
        } else if (iB == e12.k) {
            ng0Var = new e12();
        } else if (iB == f12.c) {
            ng0Var = new f12();
        } else if (iB == zv2.c) {
            ng0Var = new zv2();
        } else if (iB == aw2.c) {
            ng0Var = new aw2();
        } else if (iB == ew2.f) {
            ew2 ew2Var = new ew2();
            ew2Var.e = new byte[5];
            ng0Var = ew2Var;
        } else {
            ng0Var = new ng0();
        }
        ng0Var.b = iPosition;
        ng0Var.a = iC;
        int iAvailable = sVar.available();
        ng0Var.b(sVar);
        int iAvailable2 = iAvailable - sVar.available();
        int i = ng0Var.a;
        if (iAvailable2 > i) {
            c82.l("Out of chunk area");
            return null;
        }
        if (iAvailable2 < i) {
            sVar.skip(i - iAvailable2);
        }
        sVar.c();
        return ng0Var;
    }

    public static final String x(vi4 vi4Var) {
        vi4Var.getClass();
        String strB = vi4Var.b();
        strB.getClass();
        if (!nl3.a.contains(strB)) {
            for (int i = 0; i < strB.length(); i++) {
                char cCharAt = strB.charAt(i);
                if (Character.isLetterOrDigit(cCharAt) || cCharAt == '_') {
                }
            }
            if (strB.length() != 0 && Character.isJavaIdentifierStart(strB.codePointAt(0))) {
                String strB2 = vi4Var.b();
                strB2.getClass();
                return strB2;
            }
        }
        String strB3 = vi4Var.b();
        strB3.getClass();
        return "`".concat(strB3).concat("`");
    }

    public static final String y(List list) {
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            vi4 vi4Var = (vi4) it.next();
            if (sb.length() > 0) {
                sb.append(".");
            }
            sb.append(x(vi4Var));
        }
        return sb.toString();
    }

    public static final String z(String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str3.getClass();
        if (!u17.h0(str, str2, false) || !u17.h0(str3, str4, false)) {
            return null;
        }
        String strSubstring = str.substring(str2.length());
        String strSubstring2 = str3.substring(str4.length());
        String strConcat = str5.concat(strSubstring);
        if (strSubstring.equals(strSubstring2)) {
            return strConcat;
        }
        if (H(strSubstring, strSubstring2)) {
            return strConcat.concat("!");
        }
        return null;
    }

    public ud d(Context context, Looper looper, sa6 sa6Var, Object obj, xo2 xo2Var, yo2 yo2Var) {
        int i = this.a;
        switch (i) {
            case 0:
                sa6Var.getClass();
                Integer num = (Integer) sa6Var.D;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new fp6(context, looper, sa6Var, bundle, xo2Var, yo2Var);
            case 1:
                obj.getClass();
                throw new ClassCastException();
            case 2:
            case 4:
            default:
                d88 d88Var = (d88) xo2Var;
                d88 d88Var2 = (d88) yo2Var;
                switch (i) {
                    case 2:
                        return new f98(context, looper, sa6Var, (k87) obj, d88Var, d88Var2);
                    case 3:
                    case 5:
                    default:
                        throw new UnsupportedOperationException("buildClient must be implemented");
                    case 4:
                        return new n98(context, looper, sa6Var, d88Var, d88Var2);
                    case 6:
                        return new ya8(context, looper, 126, sa6Var, d88Var, d88Var2, 0);
                }
            case 3:
                return new s98(context, looper, sa6Var, (t98) obj, (d88) xo2Var, (d88) yo2Var);
            case 5:
                return new v98(context, looper, sa6Var, (GoogleSignInOptions) obj, (d88) xo2Var, (d88) yo2Var);
        }
    }
}
