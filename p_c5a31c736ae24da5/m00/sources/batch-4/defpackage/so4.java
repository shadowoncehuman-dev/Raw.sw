package defpackage;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class so4 implements cs7, bb2, x93, ev0, m45, ki0, c37, sy7, t80, ou4, li1, b36, su3 {
    public static so4 y;
    public final /* synthetic */ int x;
    public static final so4 z = new so4(1);
    public static final so4 A = new so4(2);
    public static final so4 B = new so4(3);
    public static final so4 C = new so4(4);
    public static final so4 D = new so4(5);
    public static final so4 E = new so4(6);
    public static final so4 F = new so4(7);
    public static final /* synthetic */ so4 G = new so4(8);
    public static final so4 H = new so4(9);
    public static final so4 I = new so4(10);
    public static final so4 J = new so4(11);
    public static final so4 K = new so4(12);
    public static final /* synthetic */ so4 L = new so4(13);

    public /* synthetic */ so4(int i) {
        this.x = i;
    }

    public static final void B0(wm wmVar, long j, boolean z2) {
        sw swVar = wm.h;
        if (wm.i == null) {
            wm.i = new wm();
            tm tmVar = new tm("Okio Watchdog");
            tmVar.setDaemon(true);
            tmVar.start();
        }
        long jNanoTime = System.nanoTime();
        if (j != 0 && z2) {
            wmVar.g = Math.min(j, wmVar.c() - jNanoTime) + jNanoTime;
        } else if (j != 0) {
            wmVar.g = jNanoTime + j;
        } else {
            if (!z2) {
                throw new AssertionError();
            }
            wmVar.g = wmVar.c();
        }
        sw swVar2 = wm.h;
        int i = swVar2.y + 1;
        swVar2.y = i;
        wm[] wmVarArr = (wm[]) swVar2.z;
        if (i == wmVarArr.length) {
            wm[] wmVarArr2 = new wm[i * 2];
            zk.V(0, 0, 14, wmVarArr, wmVarArr2);
            swVar2.z = wmVarArr2;
        }
        swVar2.v(i, wmVar);
        if (wmVar.f == 1) {
            wm.k.signal();
        }
    }

    public static wm C0() throws InterruptedException {
        sw swVar = wm.h;
        wm wmVar = ((wm[]) swVar.z)[1];
        if (wmVar == null) {
            long jNanoTime = System.nanoTime();
            wm.k.await(wm.l, TimeUnit.MILLISECONDS);
            if (((wm[]) swVar.z)[1] != null || System.nanoTime() - jNanoTime < wm.m) {
                return null;
            }
            return wm.i;
        }
        long jNanoTime2 = wmVar.g - System.nanoTime();
        if (jNanoTime2 > 0) {
            wm.k.await(jNanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        swVar.G(wmVar);
        wmVar.e = 2;
        return wmVar;
    }

    public static int E0(double d, double[] dArr) {
        int i = 1;
        while (i < dArr.length - 1 && dArr[i] < d) {
            i++;
        }
        return i - 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if (r23.equals("extend") != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006b, code lost:
    
        if (r24.equals("extend") != false) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static double G0(double r13, double r15, double r17, double r19, double r21, java.lang.String r23, java.lang.String r24) {
        /*
            r0 = r23
            r1 = r24
            int r2 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            r3 = 0
            java.lang.String r5 = "Invalid extrapolation type "
            java.lang.String r6 = "extend"
            java.lang.String r7 = "identity"
            java.lang.String r8 = "clamp"
            r9 = 94742715(0x5a5a8bb, float:1.5578507E-35)
            r10 = -135761730(0xfffffffff7e870be, float:-9.428903E33)
            r11 = -1289044198(0xffffffffb32abf1a, float:-3.9755015E-8)
            if (r2 >= 0) goto L47
            if (r0 == 0) goto L3d
            int r12 = r0.hashCode()
            if (r12 == r11) goto L36
            if (r12 == r10) goto L2f
            if (r12 != r9) goto L3d
            boolean r13 = r0.equals(r8)
            if (r13 == 0) goto L3d
            r13 = r15
            goto L47
        L2f:
            boolean r1 = r0.equals(r7)
            if (r1 == 0) goto L3d
            return r13
        L36:
            boolean r12 = r0.equals(r6)
            if (r12 == 0) goto L3d
            goto L47
        L3d:
            java.lang.String r13 = "for left extrapolation"
            java.lang.String r13 = dr0.j(r5, r0, r13)
            jf4.p(r13)
            return r3
        L47:
            int r0 = (r13 > r17 ? 1 : (r13 == r17 ? 0 : -1))
            if (r0 <= 0) goto L78
            if (r1 == 0) goto L6e
            int r0 = r1.hashCode()
            if (r0 == r11) goto L67
            if (r0 == r10) goto L60
            if (r0 != r9) goto L6e
            boolean r13 = r1.equals(r8)
            if (r13 == 0) goto L6e
            r13 = r17
            goto L78
        L60:
            boolean r0 = r1.equals(r7)
            if (r0 == 0) goto L6e
            return r13
        L67:
            boolean r0 = r1.equals(r6)
            if (r0 == 0) goto L6e
            goto L78
        L6e:
            java.lang.String r13 = "for right extrapolation"
            java.lang.String r13 = dr0.j(r5, r1, r13)
            jf4.p(r13)
            return r3
        L78:
            int r0 = (r19 > r21 ? 1 : (r19 == r21 ? 0 : -1))
            if (r0 != 0) goto L7d
            goto L83
        L7d:
            int r0 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r0 != 0) goto L85
            if (r2 > 0) goto L84
        L83:
            return r19
        L84:
            return r21
        L85:
            double r0 = r21 - r19
            double r13 = r13 - r15
            double r13 = r13 * r0
            double r0 = r17 - r15
            double r13 = r13 / r0
            double r13 = r13 + r19
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.so4.G0(double, double, double, double, double, java.lang.String, java.lang.String):double");
    }

    public bq6 A(vn3 vn3Var) {
        return q58.n(vn3Var);
    }

    public Object A0(se3 se3Var, float f) {
        boolean z2 = se3Var.p() == 1;
        if (z2) {
            se3Var.t0();
        }
        double dNextDouble = se3Var.nextDouble();
        double dNextDouble2 = se3Var.nextDouble();
        double dNextDouble3 = se3Var.nextDouble();
        double dNextDouble4 = se3Var.p() == 7 ? se3Var.nextDouble() : 1.0d;
        if (z2) {
            se3Var.n0();
        }
        if (dNextDouble <= 1.0d && dNextDouble2 <= 1.0d && dNextDouble3 <= 1.0d) {
            dNextDouble *= 255.0d;
            dNextDouble2 *= 255.0d;
            dNextDouble3 *= 255.0d;
            if (dNextDouble4 <= 1.0d) {
                dNextDouble4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dNextDouble4, (int) dNextDouble, (int) dNextDouble2, (int) dNextDouble3));
    }

    public boolean B(u56 u56Var) {
        u56Var.getClass();
        return q58.l(u56Var) != null;
    }

    public qi7 C(ei7 ei7Var) {
        return q58.Q(ei7Var);
    }

    public boolean D(if4 if4Var, ag1 ag1Var) {
        if4Var.getClass();
        return !ag1Var.getAnnotations().p(n45.a);
    }

    public u53 D0(ue2 ue2Var) {
        String str = ue2Var.n;
        if (str != null) {
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new ci(0);
                case "application/x-icy":
                    return new ny2();
                case "application/id3":
                    return new sy2(null);
                case "application/x-emsg":
                    return new ci(1);
                case "application/x-scte35":
                    return new cv6();
            }
        }
        p70.s(dr0.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    public boolean E(u56 u56Var) {
        return q58.d0(q58.V0(u56Var));
    }

    public kd0 F(bq6 bq6Var) {
        return q58.k(this, bq6Var);
    }

    public Signature[] F0(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public or8 G(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i = k76.h;
        return (bundle == null || !bundle.containsKey("google.messenger")) ? q23.r(bundle) : q23.r(null);
    }

    public ji0 H(u56 u56Var) {
        return q58.S0(this, u56Var);
    }

    public zn3 H0(zn3 zn3Var) {
        bq6 bq6VarY0;
        zn3Var.getClass();
        bq6 bq6VarN = q58.n(zn3Var);
        return (bq6VarN == null || (bq6VarY0 = q58.Y0(bq6VarN, true)) == null) ? zn3Var : bq6VarY0;
    }

    public Set I(u56 u56Var) {
        return q58.F0(this, u56Var);
    }

    public ch7 I0() {
        return xq7.p(false, this, null, 24);
    }

    public ln7 J(zn3 zn3Var) {
        return q58.r0(zn3Var);
    }

    public dq6 J0(u56 u56Var) {
        bq6 bq6Var;
        u56Var.getClass();
        sc1 sc1VarL = q58.l(u56Var);
        return (sc1VarL == null || (bq6Var = sc1VarL.y) == null) ? (dq6) u56Var : bq6Var;
    }

    public ln7 K(ei7 ei7Var) {
        return q58.O(this, ei7Var);
    }

    public boolean K0(ue2 ue2Var) {
        String str = ue2Var.n;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }

    public void L(u56 u56Var) {
        q58.n0(u56Var);
    }

    public int M(fh7 fh7Var) {
        return q58.D0(fh7Var);
    }

    public boolean N(ai7 ai7Var, fh7 fh7Var) {
        return q58.S(ai7Var, fh7Var);
    }

    public bq6 O(zn3 zn3Var) {
        bq6 bq6VarW0;
        zn3Var.getClass();
        ab2 ab2VarM = q58.m(zn3Var);
        if (ab2VarM != null && (bq6VarW0 = q58.W0(ab2VarM)) != null) {
            return bq6VarW0;
        }
        bq6 bq6VarN = q58.n(zn3Var);
        bq6VarN.getClass();
        return bq6VarN;
    }

    public File P(rk3 rk3Var) {
        return null;
    }

    public bq6 Q(u56 u56Var) {
        return q58.Y0(u56Var, false);
    }

    public bq6 R(u56 u56Var) {
        return q58.Y0(u56Var, true);
    }

    @Override // defpackage.x93
    public Object S(Object obj) {
        int i = 0;
        WritableArray writableArrayCreateArray = null;
        switch (this.x) {
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                boolean[] zArr = (boolean[]) obj;
                if (zArr != null) {
                    writableArrayCreateArray = Arguments.createArray();
                    int length = zArr.length;
                    while (i < length) {
                        writableArrayCreateArray.pushBoolean(zArr[i]);
                        i++;
                    }
                }
                return writableArrayCreateArray;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                int[] iArr = (int[]) obj;
                if (iArr != null) {
                    writableArrayCreateArray = Arguments.createArray();
                    int length2 = iArr.length;
                    while (i < length2) {
                        writableArrayCreateArray.pushInt(iArr[i]);
                        i++;
                    }
                }
                return writableArrayCreateArray;
            default:
                URL url = (URL) obj;
                if (url == null) {
                    return null;
                }
                String string = url.toString();
                string.getClass();
                return string;
        }
    }

    public ln7 T(ArrayList arrayList) {
        bq6 bq6Var;
        int size = arrayList.size();
        if (size == 0) {
            a66.m("Expected some types");
            return null;
        }
        if (size == 1) {
            return (ln7) gl0.Q0(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
        Iterator it = arrayList.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            ln7 ln7Var = (ln7) it.next();
            z2 = z2 || a51.n(ln7Var);
            if (ln7Var instanceof bq6) {
                bq6Var = (bq6) ln7Var;
            } else {
                if (!(ln7Var instanceof ab2)) {
                    c82.b();
                    return null;
                }
                bq6Var = ((ab2) ln7Var).y;
                z3 = true;
            }
            arrayList2.add(bq6Var);
        }
        if (z2) {
            return au1.c(zt1.U, new String[]{arrayList.toString()});
        }
        xh7 xh7Var = xh7.a;
        if (!z3) {
            return xh7Var.b(arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(il0.j0(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(f66.E((ln7) it2.next()));
        }
        return l70.k(xh7Var.b(arrayList2), xh7Var.b(arrayList3));
    }

    public xy6 U(zn3 zn3Var) {
        return q58.o(zn3Var);
    }

    public bq6 V(ab2 ab2Var) {
        return q58.W0(ab2Var);
    }

    public boolean W(u56 u56Var, u56 u56Var2) {
        return q58.T(u56Var, u56Var2);
    }

    public ai7 X(fh7 fh7Var, int i) {
        return q58.L(fh7Var, i);
    }

    public boolean Y(fh7 fh7Var, fh7 fh7Var2) {
        return q58.h(fh7Var, fh7Var2);
    }

    public boolean Z(u56 u56Var) {
        u56Var.getClass();
        bq6 bq6VarN = q58.n(u56Var);
        return (bq6VarN != null ? q58.k(this, J0(bq6VarN)) : null) != null;
    }

    @Override // defpackage.t80
    public byte[] a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    public boolean a0(zn3 zn3Var) {
        zn3Var.getClass();
        return zn3Var instanceof tp4;
    }

    public void b0(u56 u56Var) {
        q58.o0(u56Var);
    }

    public int c(zn3 zn3Var) {
        return q58.i(zn3Var);
    }

    public boolean c0(ei7 ei7Var) {
        return q58.m0(ei7Var);
    }

    public boolean d(kd0 kd0Var) {
        return kd0Var instanceof fd0;
    }

    public ab2 d0(zn3 zn3Var) {
        return q58.m(zn3Var);
    }

    public boolean e(u56 u56Var) {
        return q58.b0(u56Var);
    }

    public eh7 e0(zn3 zn3Var) {
        zn3Var.getClass();
        bq6 bq6VarN = q58.n(zn3Var);
        if (bq6VarN == null) {
            bq6VarN = s(zn3Var);
        }
        return q58.V0(bq6VarN);
    }

    public int f(yg7 yg7Var) {
        yg7Var.getClass();
        if (yg7Var instanceof u56) {
            return q58.i((zn3) yg7Var);
        }
        if (yg7Var instanceof zj) {
            return ((zj) yg7Var).size();
        }
        StringBuilder sb = new StringBuilder("unknown type argument list type: ");
        sb.append(yg7Var);
        jf4.n(sb, iz5.a.b(yg7Var.getClass()));
        return 0;
    }

    public boolean f0(fh7 fh7Var) {
        return q58.d0(fh7Var);
    }

    public void g(zn3 zn3Var) {
        zn3Var.getClass();
        q58.m(zn3Var);
    }

    public bq6 g0(u56 u56Var) {
        return q58.q(u56Var);
    }

    @Override // defpackage.x93
    public i56 getReturnType() {
        switch (this.x) {
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                return i56.M;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                return i56.K;
            default:
                return i56.B;
        }
    }

    public boolean h(fh7 fh7Var) {
        return q58.e0(fh7Var);
    }

    public fo4 i(kd0 kd0Var) {
        return q58.U0(kd0Var);
    }

    public h48 i0(View view, h48 h48Var, zt3 zt3Var) {
        zt3Var.d = h48Var.a() + zt3Var.d;
        boolean z2 = view.getLayoutDirection() == 1;
        int iB = h48Var.b();
        int iC = h48Var.c();
        int i = zt3Var.a + (z2 ? iC : iB);
        zt3Var.a = i;
        int i2 = zt3Var.c;
        if (!z2) {
            iB = iC;
        }
        int i3 = i2 + iB;
        zt3Var.c = i3;
        view.setPaddingRelative(i, zt3Var.b, i3, zt3Var.d);
        return h48Var;
    }

    public qi7 j(ai7 ai7Var) {
        ai7Var.getClass();
        fs7 fs7VarC = ai7Var.C();
        fs7VarC.getClass();
        return ej2.g(fs7VarC);
    }

    public bq6 j0(zn3 zn3Var) {
        return q58.n(zn3Var);
    }

    public ei7 k(hd0 hd0Var) {
        return q58.G0(hd0Var);
    }

    public kd0 k0(u56 u56Var) {
        u56Var.getClass();
        return q58.k(this, J0(u56Var));
    }

    public boolean l(fh7 fh7Var) {
        return q58.Y(fh7Var);
    }

    public boolean l0(fh7 fh7Var) {
        return q58.X(fh7Var);
    }

    public boolean m(u56 u56Var) {
        u56Var.getClass();
        return q58.h0(e0(u56Var)) && !q58.i0(u56Var);
    }

    public boolean m0(kd0 kd0Var) {
        return q58.k0(kd0Var);
    }

    public boolean n(u56 u56Var) {
        u56Var.getClass();
        return q58.Y(q58.V0(u56Var));
    }

    public boolean n0(fh7 fh7Var) {
        return q58.h0(fh7Var);
    }

    public boolean o(ln7 ln7Var) {
        ln7Var.getClass();
        return q58.f0(s(ln7Var)) != q58.f0(O(ln7Var));
    }

    public ei7 o0(yg7 yg7Var, int i) {
        yg7Var.getClass();
        if (yg7Var instanceof dq6) {
            return q58.I((zn3) yg7Var, i);
        }
        if (yg7Var instanceof zj) {
            Object obj = ((zj) yg7Var).get(i);
            obj.getClass();
            return (ei7) obj;
        }
        StringBuilder sb = new StringBuilder("unknown type argument list type: ");
        sb.append(yg7Var);
        jf4.n(sb, iz5.a.b(yg7Var.getClass()));
        return null;
    }

    public ei7 p(u56 u56Var, int i) {
        u56Var.getClass();
        if (i < 0 || i >= q58.i(u56Var)) {
            return null;
        }
        return q58.I(u56Var, i);
    }

    public boolean p0(fh7 fh7Var) {
        return q58.Z(fh7Var);
    }

    public bq6 q(ab2 ab2Var) {
        return q58.p0(ab2Var);
    }

    public ei7 q0(zn3 zn3Var, int i) {
        return q58.I(zn3Var, i);
    }

    public bq6 r(ab2 ab2Var) {
        return q58.W0(ab2Var);
    }

    public boolean r0(zn3 zn3Var) {
        zn3Var.getClass();
        return !t73.d(q58.V0(s(zn3Var)), q58.V0(O(zn3Var)));
    }

    public bq6 s(zn3 zn3Var) {
        bq6 bq6VarP0;
        zn3Var.getClass();
        ab2 ab2VarM = q58.m(zn3Var);
        if (ab2VarM != null && (bq6VarP0 = q58.p0(ab2VarM)) != null) {
            return bq6VarP0;
        }
        bq6 bq6VarN = q58.n(zn3Var);
        bq6VarN.getClass();
        return bq6VarN;
    }

    public boolean s0(zn3 zn3Var) {
        return q58.f0(zn3Var);
    }

    public ln7 t(kd0 kd0Var) {
        return q58.q0(kd0Var);
    }

    public Object t0() {
        return new ConcurrentHashMap();
    }

    public Collection u(fh7 fh7Var) {
        return q58.T0(fh7Var);
    }

    public boolean v(fh7 fh7Var) {
        return q58.a0(fh7Var);
    }

    public yg7 v0(u56 u56Var) {
        return q58.j(u56Var);
    }

    public bq6 w(ab2 ab2Var) {
        return q58.p0(ab2Var);
    }

    public ln7 w0(dq6 dq6Var, dq6 dq6Var2) {
        return q58.B(this, dq6Var, dq6Var2);
    }

    public eh7 x(u56 u56Var) {
        return q58.V0(u56Var);
    }

    public zn3 x0(zn3 zn3Var) {
        return q58.X0(this, zn3Var);
    }

    public ed0 y(kd0 kd0Var) {
        return q58.r(kd0Var);
    }

    public boolean z(zn3 zn3Var) {
        zn3Var.getClass();
        bq6 bq6VarN = q58.n(zn3Var);
        return (bq6VarN != null ? q58.l(bq6VarN) : null) != null;
    }

    public vn3 z0(sf5 sf5Var, String str, bq6 bq6Var, bq6 bq6Var2) {
        sf5Var.getClass();
        str.getClass();
        bq6Var.getClass();
        bq6Var2.getClass();
        throw new IllegalArgumentException("This method should not be used.");
    }

    @Override // defpackage.su3
    public void b() {
    }

    public void clear() {
    }

    public void y0(rk3 rk3Var) {
    }

    public void h0(rk3 rk3Var, t58 t58Var) {
    }

    public void u0(u56 u56Var, fh7 fh7Var) {
    }
}
