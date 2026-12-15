package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.icu.util.ULocale;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function2;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class qx4 {
    public static final ug1 a = new ug1();
    public static final zr0 b = new zr0("ResolutionAnchorProvider", 1);

    public static float A(Float f, Float f2) {
        float fFloatValue = (f != null ? f.floatValue() : 0.0f) - (f2 != null ? f2.floatValue() : 0.0f);
        if (fFloatValue < 0.0f) {
            return 0.0f;
        }
        return fFloatValue;
    }

    public static int B() {
        try {
            int iZ = z("/sys/devices/system/cpu/possible");
            if (iZ == -1) {
                iZ = z("/sys/devices/system/cpu/present");
            }
            return iZ == -1 ? new File("/sys/devices/system/cpu/").listFiles(a).length : iZ;
        } catch (NullPointerException | SecurityException unused) {
            return -1;
        }
    }

    public static void C(uu5 uu5Var, Rect rect) {
        k66 k66Var;
        Drawable background = uu5Var.getBackground();
        RectF rectFU = null;
        go0 go0Var = background instanceof go0 ? (go0) background : null;
        if (go0Var != null && (k66Var = go0Var.G) != null) {
            int layoutDirection = go0Var.getLayoutDirection();
            Context context = uu5Var.getContext();
            context.getClass();
            rectFU = k66Var.u(context, layoutDirection);
        }
        if (rectFU == null) {
            rect.set(0, 0, uu5Var.getWidth(), uu5Var.getHeight());
        } else {
            rect.set((int) ak4.E(rectFU.left), (int) ak4.E(rectFU.top), (int) (uu5Var.getWidth() - ak4.E(rectFU.right)), (int) (uu5Var.getHeight() - ak4.E(rectFU.bottom)));
        }
    }

    public static final la4 D(if5 if5Var, wi4 wi4Var, ki7 ki7Var, boolean z, boolean z2, boolean z3) {
        if5Var.getClass();
        wi4Var.getClass();
        wl2 wl2Var = ah3.d;
        wl2Var.getClass();
        ug3 ug3Var = (ug3) x78.o(if5Var, wl2Var);
        if (ug3Var != null) {
            if (z) {
                q02 q02Var = bh3.a;
                dg3 dg3VarB = bh3.b(if5Var, wi4Var, ki7Var, z3);
                if (dg3VarB != null) {
                    return tn2.m(dg3VarB);
                }
            } else if (z2 && (ug3Var.y & 2) == 2) {
                sg3 sg3Var = ug3Var.A;
                sg3Var.getClass();
                return new la4(wi4Var.getString(sg3Var.z).concat(wi4Var.getString(sg3Var.A)));
            }
        }
        return null;
    }

    public static final ck1 G(wb3 wb3Var, boolean z, ac3 ac3Var) {
        return wb3Var instanceof hc3 ? ((hc3) wb3Var).K(z, ac3Var) : wb3Var.G(ac3Var.r(), z, new d70(1, ac3Var, ac3.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 7));
    }

    public static int I(int i, int i2, int i3) {
        if ((i2 & 8) != 0) {
            i--;
        }
        if (i3 <= i) {
            return i - i3;
        }
        c82.l(bv0.f("PROTOCOL_ERROR padding ", i3, i, " > remaining length "));
        return 0;
    }

    public static final void L(View view, Integer num) {
        view.getClass();
        if ((num == null || num.intValue() == 0) && !(view.getBackground() instanceof go0)) {
            return;
        }
        uv uvVarM = m(view);
        int iIntValue = num != null ? num.intValue() : 0;
        if (uvVarM.h != iIntValue) {
            uvVarM.h = iIntValue;
            uvVarM.k.setColor(iIntValue);
            uvVarM.invalidateSelf();
        }
    }

    public static final void M(View view, zx3 zx3Var, Integer num) {
        view.getClass();
        zx3Var.getClass();
        q30 q30VarO = o(view);
        Integer[] numArr = q30VarO.f;
        if (numArr == null) {
            numArr = new Integer[zx3.values().length];
        }
        q30VarO.f = numArr;
        numArr[zx3Var.ordinal()] = num;
        q30VarO.m = true;
        q30VarO.invalidateSelf();
    }

    public static final void N(View view, r30 r30Var, pq3 pq3Var) {
        view.getClass();
        r30Var.getClass();
        go0 go0VarP = p(view);
        q30 q30Var = go0VarP.C;
        wv wvVar = go0VarP.B;
        s30 s30Var = go0VarP.H;
        if (s30Var == null) {
            s30Var = new s30();
            s30Var.a = null;
            s30Var.b = null;
            s30Var.c = null;
            s30Var.d = null;
            s30Var.e = null;
            s30Var.f = null;
            s30Var.g = null;
            s30Var.h = null;
            s30Var.i = null;
            s30Var.j = null;
            s30Var.k = null;
            s30Var.l = null;
            s30Var.m = null;
        }
        go0VarP.H = s30Var;
        switch (r30Var.ordinal()) {
            case 0:
                s30Var.a = pq3Var;
                break;
            case 1:
                s30Var.b = pq3Var;
                break;
            case 2:
                s30Var.c = pq3Var;
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                s30Var.e = pq3Var;
                break;
            case 4:
                s30Var.d = pq3Var;
                break;
            case 5:
                s30Var.f = pq3Var;
                break;
            case 6:
                s30Var.g = pq3Var;
                break;
            case 7:
                s30Var.h = pq3Var;
                break;
            case 8:
                s30Var.i = pq3Var;
                break;
            case 9:
                s30Var.m = pq3Var;
                break;
            case 10:
                s30Var.l = pq3Var;
                break;
            case 11:
                s30Var.k = pq3Var;
                break;
            case 12:
                s30Var.j = pq3Var;
                break;
            default:
                c82.b();
                return;
        }
        if (view instanceof ImageView) {
            m(view);
        }
        uv uvVar = go0VarP.A;
        if (uvVar != null) {
            uvVar.b = go0VarP.H;
        }
        if (wvVar != null) {
            wvVar.b = go0VarP.H;
        }
        if (q30Var != null) {
            q30Var.c = go0VarP.H;
        }
        if (uvVar != null) {
            uvVar.invalidateSelf();
        }
        if (wvVar != null) {
            wvVar.invalidateSelf();
        }
        if (q30Var != null) {
            q30Var.invalidateSelf();
        }
        if (Build.VERSION.SDK_INT >= 28) {
            List list = go0VarP.z;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof ty4) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((ty4) it.next()).f = go0VarP.H;
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            List list2 = go0VarP.E;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (obj2 instanceof k53) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ((k53) it2.next()).h = go0VarP.H;
            }
        }
        ry4 ry4Var = go0VarP.F;
        if (ry4Var != null) {
            ry4Var.b = go0VarP.H;
        }
        go0VarP.invalidateSelf();
    }

    public static final void O(View view, t30 t30Var) {
        view.getClass();
        o(view).e.c(q30.z[0], t30Var);
    }

    public static final void P(View view, zx3 zx3Var, Float f) {
        view.getClass();
        zx3Var.getClass();
        go0 go0VarP = p(view);
        q30 q30Var = go0VarP.C;
        wv wvVar = go0VarP.B;
        k66 k66Var = go0VarP.G;
        if (k66Var == null) {
            k66Var = new k66(6);
        }
        go0VarP.G = k66Var;
        Float f2 = null;
        ((Float[]) k66Var.x)[zx3Var.ordinal()] = (f == null || Float.isNaN(f.floatValue())) ? null : f;
        q30 q30VarO = o(view);
        int iA = zx3Var.a();
        float fE = f != null ? ak4.E(f.floatValue()) : Float.NaN;
        z zVar = q30VarO.b;
        Float fValueOf = zVar != null ? Float.valueOf(((float[]) zVar.c)[iA]) : null;
        if (!(fValueOf == null ? false : g07.n(fValueOf.floatValue(), fE))) {
            if (zVar != null) {
                int[] iArr = z.e;
                float[] fArr = (float[]) zVar.c;
                if (!g07.n(fArr[iA], fE)) {
                    fArr[iA] = fE;
                    boolean zC = yh7.C(fE);
                    int i = zVar.a;
                    int i2 = zC ? (~iArr[iA]) & i : iArr[iA] | i;
                    zVar.a = i2;
                    zVar.b = ((iArr[8] & i2) == 0 && (iArr[7] & i2) == 0 && (iArr[6] & i2) == 0 && (i2 & iArr[9]) == 0) ? false : true;
                }
            }
            if (iA == 0 || iA == 1 || iA == 2 || iA == 3 || iA == 4 || iA == 5 || iA == 8) {
                q30VarO.m = true;
            }
            q30VarO.invalidateSelf();
        }
        uv uvVar = go0VarP.A;
        if (uvVar != null) {
            uvVar.c = go0VarP.G;
        }
        if (wvVar != null) {
            wvVar.c = go0VarP.G;
        }
        if (q30Var != null) {
            q30Var.d = go0VarP.G;
        }
        if (uvVar != null) {
            uvVar.invalidateSelf();
        }
        if (wvVar != null) {
            wvVar.invalidateSelf();
        }
        if (q30Var != null) {
            q30Var.invalidateSelf();
        }
        k66 k66Var2 = go0VarP.G;
        if (k66Var2 == null) {
            k66Var2 = new k66(6);
        }
        go0VarP.G = k66Var2;
        Float[] fArr2 = (Float[]) k66Var2.x;
        int iOrdinal = zx3Var.ordinal();
        if (f != null && !Float.isNaN(f.floatValue())) {
            f2 = f;
        }
        fArr2[iOrdinal] = f2;
        if (Build.VERSION.SDK_INT >= 29) {
            List list = go0VarP.E;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof k53) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((k53) it.next()).g = go0VarP.G;
            }
        }
    }

    public static final void Q(View view, List list) {
        s30 s30Var;
        k66 k66Var;
        view.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        go0 go0VarP = p(view);
        k66 k66Var2 = go0VarP.G;
        s30 s30Var2 = go0VarP.H;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            d50 d50Var = (d50) it.next();
            float f = d50Var.a;
            float f2 = d50Var.b;
            Integer num = d50Var.c;
            int iIntValue = num != null ? num.intValue() : -16777216;
            Float f3 = d50Var.d;
            float fFloatValue = f3 != null ? f3.floatValue() : 0.0f;
            Float f4 = d50Var.e;
            float fFloatValue2 = f4 != null ? f4.floatValue() : 0.0f;
            Boolean bool = d50Var.f;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            if (!zBooleanValue || Build.VERSION.SDK_INT < 29) {
                s30Var = s30Var2;
                k66Var = k66Var2;
                if (!zBooleanValue && Build.VERSION.SDK_INT >= 28) {
                    Context context = view.getContext();
                    context.getClass();
                    arrayList2.add(new ty4(context, iIntValue, f, f2, fFloatValue, fFloatValue2, s30Var));
                }
            } else {
                Context context2 = view.getContext();
                context2.getClass();
                s30 s30Var3 = s30Var2;
                k66 k66Var3 = k66Var2;
                k53 k53Var = new k53(context2, iIntValue, f, f2, fFloatValue, fFloatValue2, k66Var3, s30Var3);
                k66Var = k66Var3;
                s30Var = s30Var3;
                arrayList.add(k53Var);
            }
            k66Var2 = k66Var;
            s30Var2 = s30Var;
        }
        go0 go0VarP2 = p(view);
        view.setBackground(new go0(go0VarP2.x, go0VarP2.y, arrayList2, go0VarP2.A, go0VarP2.B, go0VarP2.C, go0VarP2.D, arrayList, go0VarP2.F, go0VarP2.G, go0VarP2.H));
    }

    public static final void R(uu5 uu5Var, Drawable drawable) {
        go0 go0VarP = p(uu5Var);
        uu5Var.setBackground(new go0(go0VarP.x, go0VarP.y, go0VarP.z, go0VarP.A, go0VarP.B, go0VarP.C, drawable, go0VarP.E, go0VarP.F, go0VarP.G, go0VarP.H));
    }

    public static final Object U(yd6 yd6Var, boolean z, yd6 yd6Var2, Function2 function2) {
        Object fn0Var;
        Object objO;
        try {
            yh7.h(2, function2);
            fn0Var = function2.invoke(yd6Var2, yd6Var);
        } catch (kj1 e) {
            Throwable th = e.x;
            yd6Var.N(new fn0(th, false));
            throw th;
        } catch (Throwable th2) {
            fn0Var = new fn0(th2, false);
        }
        ov0 ov0Var = ov0.x;
        if (fn0Var == ov0Var || (objO = yd6Var.O(fn0Var)) == to.d) {
            return ov0Var;
        }
        yd6Var.i0();
        if (!(objO instanceof fn0)) {
            return to.G(objO);
        }
        if (!z) {
            Throwable th3 = ((fn0) objO).a;
            if ((th3 instanceof ob7) && ((ob7) th3).x == yd6Var) {
                if (fn0Var instanceof fn0) {
                    throw ((fn0) fn0Var).a;
                }
                return fn0Var;
            }
        }
        throw ((fn0) objO).a;
    }

    public static yb3 a() {
        return new yb3(null);
    }

    /* JADX WARN: Code duplicated, block: B:189:0x028c */
    /* JADX WARN: Code duplicated, block: B:206:0x02d5 */
    /* JADX WARN: Code duplicated, block: B:208:0x02d8 */
    /* JADX WARN: Code duplicated, block: B:210:0x02de */
    /* JADX WARN: Code duplicated, block: B:233:0x0370 */
    /* JADX WARN: Code duplicated, block: B:235:0x038c */
    /* JADX WARN: Code duplicated, block: B:237:0x0391 */
    /* JADX WARN: Code duplicated, block: B:241:0x03bb */
    /* JADX WARN: Code duplicated, block: B:251:0x0422 */
    /* JADX WARN: Code duplicated, block: B:409:0x0698 */
    /* JADX WARN: Code duplicated, block: B:412:0x06a3 */
    /* JADX WARN: Code duplicated, block: B:413:0x06a6 */
    /* JADX WARN: Code duplicated, block: B:416:0x06ac */
    /* JADX WARN: Code duplicated, block: B:417:0x06af */
    /* JADX WARN: Code duplicated, block: B:419:0x06b3 */
    /* JADX WARN: Code duplicated, block: B:421:0x06bb */
    /* JADX WARN: Code duplicated, block: B:424:0x06c3 */
    /* JADX WARN: Code duplicated, block: B:426:0x06c7 */
    /* JADX WARN: Code duplicated, block: B:436:0x06e3 */
    /* JADX WARN: Code duplicated, block: B:66:0x00f3 */
    /* JADX WARN: Code duplicated, block: B:75:0x0114 */
    public static void b(pr0 pr0Var, as3 as3Var, ArrayList arrayList, int i) {
        int i2;
        ie0[] ie0VarArr;
        int i3;
        int i4;
        boolean z;
        boolean z2;
        boolean z3;
        int i5;
        or0 or0Var;
        as3 as3Var2;
        or0 or0Var2;
        ts6 ts6Var;
        sq0 sq0Var;
        ts6 ts6Var2;
        int i6;
        sq0[] sq0VarArr;
        sq0 sq0Var2;
        ts6 ts6Var3;
        int i7;
        sq0[] sq0VarArr2;
        int i8;
        sq0 sq0Var3;
        sq0 sq0Var4;
        ts6 ts6Var4;
        sq0 sq0Var5;
        ts6 ts6Var5;
        int size;
        ArrayList arrayList2;
        int i9;
        int i10;
        float f;
        int i11;
        ts6 ts6Var6;
        ts6 ts6Var7;
        ts6 ts6Var8;
        ts6 ts6Var9;
        sk skVarL;
        float f2;
        sq0 sq0Var6;
        or0 or0Var3;
        int i12;
        int i13;
        or0 or0Var4;
        pr0 pr0Var2 = pr0Var;
        if (i == 0) {
            i2 = pr0Var2.z0;
            ie0VarArr = pr0Var2.C0;
            i3 = 0;
        } else {
            i2 = pr0Var2.A0;
            ie0VarArr = pr0Var2.B0;
            i3 = 2;
        }
        int i14 = i2;
        ie0[] ie0VarArr2 = ie0VarArr;
        int i15 = 0;
        while (i15 < i14) {
            ie0 ie0Var = ie0VarArr2[i15];
            boolean z4 = ie0Var.q;
            or0 or0Var5 = ie0Var.a;
            sq0[] sq0VarArr3 = or0Var5.Q;
            int i16 = 3;
            int i17 = 8;
            float f3 = 0.0f;
            if (z4) {
                i4 = i15;
            } else {
                int i18 = ie0Var.l;
                int i19 = i18 * 2;
                or0 or0Var6 = or0Var5;
                or0 or0Var7 = or0Var6;
                boolean z5 = false;
                while (!z5) {
                    ie0Var.i++;
                    or0[] or0VarArr = or0Var6.m0;
                    sq0[] sq0VarArr4 = or0Var6.Q;
                    or0VarArr[i18] = null;
                    or0Var6.l0[i18] = null;
                    if (or0Var6.g0 != i17) {
                        or0Var6.j(i18);
                        sq0VarArr4[i19].e();
                        int i20 = i19 + 1;
                        sq0VarArr4[i20].e();
                        sq0VarArr4[i19].e();
                        sq0VarArr4[i20].e();
                        if (ie0Var.b == null) {
                            ie0Var.b = or0Var6;
                        }
                        ie0Var.d = or0Var6;
                        int i21 = or0Var6.p0[i18];
                        if (i21 == i16) {
                            int i22 = or0Var6.t[i18];
                            if (i22 == 0 || i22 == i16 || i22 == 2) {
                                ie0Var.j++;
                                float f4 = or0Var6.k0[i18];
                                if (f4 > 0.0f) {
                                    ie0Var.k += f4;
                                }
                                i13 = i18;
                                if (or0Var6.g0 != 8 && i21 == 3 && (i22 == 0 || i22 == 3)) {
                                    if (f4 < 0.0f) {
                                        ie0Var.n = true;
                                    } else {
                                        ie0Var.o = true;
                                    }
                                    if (ie0Var.h == null) {
                                        ie0Var.h = new ArrayList();
                                    }
                                    ie0Var.h.add(or0Var6);
                                }
                                if (ie0Var.f == null) {
                                    ie0Var.f = or0Var6;
                                }
                                or0 or0Var8 = ie0Var.g;
                                if (or0Var8 != null) {
                                    or0Var8.l0[i13] = or0Var6;
                                }
                                ie0Var.g = or0Var6;
                            } else {
                                i15 = i15;
                                i13 = i18;
                            }
                            if (i13 == 0) {
                                if (or0Var6.r == 0 && or0Var6.u == 0) {
                                    int i23 = or0Var6.v;
                                }
                            } else if (or0Var6.s == 0 && or0Var6.x == 0) {
                                int i24 = or0Var6.y;
                            }
                        } else {
                            i15 = i15;
                            i13 = i18;
                        }
                    } else {
                        i15 = i15;
                        i13 = i18;
                    }
                    or0 or0Var9 = or0Var7;
                    if (or0Var9 != or0Var6) {
                        or0Var9.m0[i13] = or0Var6;
                    }
                    sq0 sq0Var7 = sq0VarArr4[i19 + 1].f;
                    if (sq0Var7 != null) {
                        or0Var4 = sq0Var7.d;
                        sq0 sq0Var8 = or0Var4.Q[i19].f;
                        if (sq0Var8 == null || sq0Var8.d != or0Var6) {
                            or0Var4 = null;
                        }
                    } else {
                        or0Var4 = null;
                    }
                    if (or0Var4 == null) {
                        or0Var4 = or0Var6;
                        z5 = true;
                    }
                    or0Var7 = or0Var6;
                    i18 = i13;
                    i16 = 3;
                    i17 = 8;
                    or0Var6 = or0Var4;
                    i15 = i15;
                }
                i4 = i15;
                int i25 = i18;
                or0 or0Var10 = ie0Var.b;
                if (or0Var10 != null) {
                    or0Var10.Q[i19].e();
                }
                or0 or0Var11 = ie0Var.d;
                if (or0Var11 != null) {
                    or0Var11.Q[i19 + 1].e();
                }
                ie0Var.c = or0Var6;
                if (i25 == 0 && ie0Var.m) {
                    ie0Var.e = or0Var6;
                } else {
                    ie0Var.e = or0Var5;
                }
                ie0Var.p = ie0Var.o && ie0Var.n;
            }
            ie0Var.q = true;
            if (arrayList == null || arrayList.contains(or0Var5)) {
                or0 or0Var12 = ie0Var.c;
                or0 or0Var13 = ie0Var.b;
                or0 or0Var14 = ie0Var.d;
                or0 or0Var15 = ie0Var.e;
                float f5 = ie0Var.k;
                int[] iArr = ((or0) pr0Var2).p0;
                sq0[] sq0VarArr5 = ((or0) pr0Var2).Q;
                boolean z6 = iArr[i] == 2;
                if (i == 0) {
                    int i26 = or0Var15.i0;
                    boolean z7 = i26 == 0;
                    boolean z8 = i26 == 1;
                    z = i26 == 2;
                    z3 = z8;
                    z2 = z7;
                } else {
                    int i27 = or0Var15.j0;
                    boolean z9 = i27 == 0;
                    boolean z10 = i27 == 1;
                    z = i27 == 2;
                    z2 = z9;
                    z3 = z10;
                }
                boolean z11 = false;
                while (!z11) {
                    sq0[] sq0VarArr6 = or0Var5.Q;
                    int[] iArr2 = or0Var5.p0;
                    sq0 sq0Var9 = sq0VarArr6[i3];
                    int i28 = z ? 1 : 4;
                    int iE = sq0Var9.e();
                    boolean z12 = z6;
                    boolean z13 = z;
                    boolean z14 = iArr2[i] == 3 && or0Var5.t[i] == 0;
                    sq0 sq0Var10 = sq0Var9.f;
                    if (sq0Var10 != null && or0Var5 != or0Var5) {
                        iE = sq0Var10.e() + iE;
                    }
                    int i29 = iE;
                    if (z13 && or0Var5 != or0Var5 && or0Var5 != or0Var13) {
                        i28 = 8;
                    }
                    or0 or0Var16 = or0Var5;
                    sq0 sq0Var11 = sq0Var9.f;
                    if (sq0Var11 != null) {
                        boolean z15 = z14;
                        ts6 ts6Var10 = sq0Var9.i;
                        ts6 ts6Var11 = sq0Var11.i;
                        if (or0Var5 == or0Var13) {
                            as3Var.f(ts6Var10, ts6Var11, i29, 6);
                        } else {
                            as3Var.f(ts6Var10, ts6Var11, i29, 8);
                        }
                        if (z15 && !z13) {
                            i28 = 5;
                        }
                        as3Var.e(sq0Var9.i, sq0Var9.f.i, i29, (or0Var5 == or0Var13 && z13 && or0Var5.S[i]) ? 5 : i28);
                    }
                    if (z12) {
                        if (or0Var5.g0 == 8 || iArr2[i] != 3) {
                            i12 = 0;
                        } else {
                            i12 = 0;
                            as3Var.f(sq0VarArr6[i3 + 1].i, sq0VarArr6[i3].i, 0, 5);
                        }
                        as3Var.f(sq0VarArr6[i3].i, sq0VarArr5[i3].i, i12, 8);
                    }
                    sq0 sq0Var12 = sq0VarArr6[i3 + 1].f;
                    if (sq0Var12 != null) {
                        or0Var3 = sq0Var12.d;
                        sq0 sq0Var13 = or0Var3.Q[i3].f;
                        if (sq0Var13 == null || sq0Var13.d != or0Var5) {
                            or0Var3 = null;
                        }
                    } else {
                        or0Var3 = null;
                    }
                    if (or0Var3 != null) {
                        or0Var5 = or0Var3;
                    } else {
                        z11 = true;
                    }
                    or0Var5 = or0Var16;
                    z6 = z12;
                    z = z13;
                }
                boolean z16 = z6;
                boolean z17 = z;
                if (or0Var14 != null) {
                    int i30 = i3 + 1;
                    if (or0Var12.Q[i30].f != null) {
                        sq0 sq0Var14 = or0Var14.Q[i30];
                        if (or0Var14.p0[i] == 3 && or0Var14.t[i] == 0 && !z17) {
                            sq0 sq0Var15 = sq0Var14.f;
                            if (sq0Var15.d == pr0Var2) {
                                as3Var.e(sq0Var14.i, sq0Var15.i, -sq0Var14.e(), 5);
                            } else if (z17) {
                                sq0Var6 = sq0Var14.f;
                                if (sq0Var6.d == pr0Var2) {
                                    as3Var.e(sq0Var14.i, sq0Var6.i, -sq0Var14.e(), 4);
                                }
                            }
                        } else if (z17) {
                            sq0Var6 = sq0Var14.f;
                            if (sq0Var6.d == pr0Var2) {
                                as3Var.e(sq0Var14.i, sq0Var6.i, -sq0Var14.e(), 4);
                            }
                        }
                        as3Var.g(sq0Var14.i, or0Var12.Q[i30].f.i, -sq0Var14.e(), 6);
                    }
                }
                if (z16) {
                    int i31 = i3 + 1;
                    ts6 ts6Var12 = sq0VarArr5[i31].i;
                    sq0 sq0Var16 = or0Var12.Q[i31];
                    as3Var.f(ts6Var12, sq0Var16.i, sq0Var16.e(), 8);
                }
                ArrayList arrayList3 = ie0Var.h;
                if (arrayList3 != null && (size = arrayList3.size()) > 1) {
                    if (ie0Var.n && !ie0Var.p) {
                        f5 = ie0Var.j;
                    }
                    or0 or0Var17 = null;
                    float f6 = 0.0f;
                    int i32 = 0;
                    while (i32 < size) {
                        or0 or0Var18 = (or0) arrayList3.get(i32);
                        float[] fArr = or0Var18.k0;
                        sq0[] sq0VarArr7 = or0Var18.Q;
                        float f7 = fArr[i];
                        if (f7 >= f3) {
                            arrayList2 = arrayList3;
                            i9 = size;
                            if (f7 == f3) {
                                as3Var.e(sq0VarArr7[i3 + 1].i, sq0VarArr7[i3].i, 0, 8);
                                i10 = i14;
                                f = f3;
                                f6 = f6;
                                i11 = i32;
                            } else {
                                float f8 = f6;
                                if (or0Var17 != null) {
                                    sq0[] sq0VarArr8 = or0Var17.Q;
                                    ts6Var6 = sq0VarArr8[i3].i;
                                    int i33 = i3 + 1;
                                    ts6Var7 = sq0VarArr8[i33].i;
                                    ts6Var8 = sq0VarArr7[i3].i;
                                    ts6Var9 = sq0VarArr7[i33].i;
                                    skVarL = as3Var.l();
                                    f2 = f3;
                                    skVarL.b = f2;
                                    f = f2;
                                    if (f5 != f2 || f8 == f7) {
                                        i11 = i32;
                                        i10 = i14;
                                        skVarL.d.g(ts6Var6, 1.0f);
                                        skVarL.d.g(ts6Var7, -1.0f);
                                        skVarL.d.g(ts6Var9, 1.0f);
                                        skVarL.d.g(ts6Var8, -1.0f);
                                    } else {
                                        fk fkVar = skVarL.d;
                                        if (f8 == f) {
                                            i11 = i32;
                                            fkVar.g(ts6Var6, 1.0f);
                                            skVarL.d.g(ts6Var7, -1.0f);
                                            i10 = i14;
                                        } else {
                                            i11 = i32;
                                            i10 = i14;
                                            if (f7 == f3) {
                                                fkVar.g(ts6Var8, 1.0f);
                                                skVarL.d.g(ts6Var9, -1.0f);
                                            } else {
                                                float f9 = (f8 / f5) / (f7 / f5);
                                                fkVar.g(ts6Var6, 1.0f);
                                                skVarL.d.g(ts6Var7, -1.0f);
                                                skVarL.d.g(ts6Var9, f9);
                                                skVarL.d.g(ts6Var8, -f9);
                                            }
                                        }
                                    }
                                    as3Var.c(skVarL);
                                } else {
                                    i10 = i14;
                                    f = f3;
                                    i11 = i32;
                                }
                                f6 = f7;
                                or0Var17 = or0Var18;
                            }
                        } else {
                            if (ie0Var.p) {
                                arrayList2 = arrayList3;
                                i9 = size;
                                as3Var.e(sq0VarArr7[i3 + 1].i, sq0VarArr7[i3].i, 0, 4);
                            } else {
                                f7 = 1.0f;
                                arrayList2 = arrayList3;
                                i9 = size;
                                if (f7 == f3) {
                                    as3Var.e(sq0VarArr7[i3 + 1].i, sq0VarArr7[i3].i, 0, 8);
                                } else {
                                    float f10 = f6;
                                    if (or0Var17 != null) {
                                        sq0[] sq0VarArr9 = or0Var17.Q;
                                        ts6Var6 = sq0VarArr9[i3].i;
                                        int i34 = i3 + 1;
                                        ts6Var7 = sq0VarArr9[i34].i;
                                        ts6Var8 = sq0VarArr7[i3].i;
                                        ts6Var9 = sq0VarArr7[i34].i;
                                        skVarL = as3Var.l();
                                        f2 = f3;
                                        skVarL.b = f2;
                                        f = f2;
                                        if (f5 != f2) {
                                            i11 = i32;
                                            i10 = i14;
                                            skVarL.d.g(ts6Var6, 1.0f);
                                            skVarL.d.g(ts6Var7, -1.0f);
                                            skVarL.d.g(ts6Var9, 1.0f);
                                            skVarL.d.g(ts6Var8, -1.0f);
                                        } else {
                                            i11 = i32;
                                            i10 = i14;
                                            skVarL.d.g(ts6Var6, 1.0f);
                                            skVarL.d.g(ts6Var7, -1.0f);
                                            skVarL.d.g(ts6Var9, 1.0f);
                                            skVarL.d.g(ts6Var8, -1.0f);
                                        }
                                        as3Var.c(skVarL);
                                    } else {
                                        i10 = i14;
                                        f = f3;
                                        i11 = i32;
                                    }
                                    f6 = f7;
                                    or0Var17 = or0Var18;
                                }
                            }
                            i10 = i14;
                            f = f3;
                            f6 = f6;
                            i11 = i32;
                        }
                        i32 = i11 + 1;
                        i14 = i10;
                        arrayList3 = arrayList2;
                        size = i9;
                        f3 = f;
                    }
                }
                i5 = i14;
                if (or0Var13 == null || !(or0Var13 == or0Var14 || z17)) {
                    or0Var = or0Var14;
                    if (z2 && or0Var13 != null) {
                        int i35 = ie0Var.j;
                        boolean z18 = i35 > 0 && ie0Var.i == i35;
                        or0 or0Var19 = or0Var13;
                        or0 or0Var20 = or0Var19;
                        while (true) {
                            sq0[] sq0VarArr10 = or0Var20.Q;
                            if (or0Var19 == null) {
                                break;
                            }
                            sq0[] sq0VarArr11 = or0Var19.Q;
                            or0 or0Var21 = or0Var19.m0[i];
                            while (true) {
                                if (or0Var21 == null) {
                                    i6 = 8;
                                    break;
                                }
                                i6 = 8;
                                if (or0Var21.g0 != 8) {
                                    break;
                                } else {
                                    or0Var21 = or0Var21.m0[i];
                                }
                            }
                            if (or0Var21 != null || or0Var19 == or0Var) {
                                sq0 sq0Var17 = sq0VarArr11[i3];
                                ts6 ts6Var13 = sq0Var17.i;
                                sq0 sq0Var18 = sq0Var17.f;
                                ts6 ts6Var14 = sq0Var18 != null ? sq0Var18.i : null;
                                if (or0Var20 != or0Var19) {
                                    ts6Var14 = sq0VarArr10[i3 + 1].i;
                                } else if (or0Var19 == or0Var13) {
                                    sq0 sq0Var19 = sq0VarArr3[i3].f;
                                    ts6Var14 = sq0Var19 != null ? sq0Var19.i : null;
                                }
                                int iE2 = sq0Var17.e();
                                int i36 = i3 + 1;
                                int iE3 = sq0VarArr11[i36].e();
                                if (or0Var21 != null) {
                                    sq0Var2 = or0Var21.Q[i3];
                                    sq0VarArr = sq0VarArr10;
                                    ts6Var3 = sq0Var2.i;
                                } else {
                                    sq0VarArr = sq0VarArr10;
                                    sq0Var2 = or0Var12.Q[i36].f;
                                    ts6Var3 = sq0Var2 != null ? sq0Var2.i : null;
                                }
                                ts6 ts6Var15 = sq0VarArr11[i36].i;
                                if (sq0Var2 != null) {
                                    iE3 += sq0Var2.e();
                                }
                                int iE4 = sq0VarArr[i36].e() + iE2;
                                if (ts6Var13 == null || ts6Var14 == null || ts6Var3 == null || ts6Var15 == null) {
                                    i7 = 8;
                                } else {
                                    if (or0Var19 == or0Var13) {
                                        iE4 = or0Var13.Q[i3].e();
                                    }
                                    int i37 = iE4;
                                    if (or0Var19 == or0Var) {
                                        iE3 = or0Var.Q[i36].e();
                                    }
                                    i7 = 8;
                                    as3Var.b(ts6Var13, ts6Var14, i37, 0.5f, ts6Var3, ts6Var15, iE3, z18 ? 8 : 5);
                                }
                            } else {
                                i7 = i6;
                            }
                            if (or0Var19.g0 != i7) {
                                or0Var20 = or0Var19;
                            }
                            or0Var19 = or0Var21;
                            or0Var20 = or0Var20;
                        }
                    } else {
                        int i38 = 8;
                        if (z3 && or0Var13 != null) {
                            int i39 = ie0Var.j;
                            boolean z19 = i39 > 0 && ie0Var.i == i39;
                            or0 or0Var22 = or0Var13;
                            or0 or0Var23 = or0Var22;
                            while (true) {
                                sq0[] sq0VarArr12 = or0Var22.Q;
                                if (or0Var23 == null) {
                                    break;
                                }
                                sq0[] sq0VarArr13 = or0Var23.Q;
                                or0 or0Var24 = or0Var23.m0[i];
                                while (or0Var24 != null && or0Var24.g0 == i38) {
                                    or0Var24 = or0Var24.m0[i];
                                }
                                if (or0Var23 == or0Var13 || or0Var23 == or0Var || or0Var24 == null) {
                                    or0Var2 = or0Var22;
                                } else {
                                    if (or0Var24 == or0Var) {
                                        or0Var24 = null;
                                    }
                                    sq0 sq0Var20 = sq0VarArr13[i3];
                                    ts6 ts6Var16 = sq0Var20.i;
                                    int i40 = i3 + 1;
                                    ts6 ts6Var17 = sq0VarArr12[i40].i;
                                    int iE5 = sq0Var20.e();
                                    int iE6 = sq0VarArr13[i40].e();
                                    if (or0Var24 != null) {
                                        sq0Var = or0Var24.Q[i3];
                                        ts6Var = sq0Var.i;
                                        or0Var2 = or0Var22;
                                        sq0 sq0Var21 = sq0Var.f;
                                        ts6Var2 = sq0Var21 != null ? sq0Var21.i : null;
                                    } else {
                                        or0Var2 = or0Var22;
                                        sq0 sq0Var22 = or0Var.Q[i3];
                                        ts6Var = sq0Var22 != null ? sq0Var22.i : null;
                                        ts6 ts6Var18 = sq0VarArr13[i40].i;
                                        sq0Var = sq0Var22;
                                        ts6Var2 = ts6Var18;
                                    }
                                    if (sq0Var != null) {
                                        iE6 += sq0Var.e();
                                    }
                                    int iE7 = sq0VarArr12[i40].e() + iE5;
                                    int i41 = iE6;
                                    int i42 = z19 ? 8 : 4;
                                    if (ts6Var16 != null && ts6Var17 != null && ts6Var != null && ts6Var2 != null) {
                                        as3Var.b(ts6Var16, ts6Var17, iE7, 0.5f, ts6Var, ts6Var2, i41, i42);
                                    }
                                    or0Var24 = or0Var24;
                                }
                                if (or0Var23.g0 != 8) {
                                    or0Var2 = or0Var23;
                                }
                                or0Var23 = or0Var24;
                                i38 = 8;
                                or0Var22 = or0Var2;
                            }
                            as3Var2 = as3Var;
                            sq0 sq0Var23 = or0Var13.Q[i3];
                            sq0 sq0Var24 = sq0VarArr3[i3].f;
                            int i43 = i3 + 1;
                            sq0 sq0Var25 = or0Var.Q[i43];
                            sq0 sq0Var26 = or0Var12.Q[i43].f;
                            if (sq0Var24 != null) {
                                if (or0Var13 != or0Var) {
                                    as3Var2.e(sq0Var23.i, sq0Var24.i, sq0Var23.e(), 5);
                                } else if (sq0Var26 != null) {
                                    as3Var2.b(sq0Var23.i, sq0Var24.i, sq0Var23.e(), 0.5f, sq0Var25.i, sq0Var26.i, sq0Var25.e(), 5);
                                }
                            }
                            if (sq0Var26 != null && or0Var13 != or0Var) {
                                as3Var2.e(sq0Var25.i, sq0Var26.i, -sq0Var25.e(), 5);
                            }
                        }
                        if ((z2 || z3) && or0Var13 != null && or0Var13 != or0Var) {
                            sq0VarArr2 = or0Var13.Q;
                            sq0 sq0Var27 = sq0VarArr2[i3];
                            if (or0Var == null) {
                                or0Var = or0Var13;
                            }
                            sq0[] sq0VarArr14 = or0Var.Q;
                            i8 = i3 + 1;
                            sq0Var3 = sq0VarArr14[i8];
                            sq0Var4 = sq0Var27.f;
                            if (sq0Var4 != null) {
                                ts6Var4 = sq0Var4.i;
                            } else {
                                ts6Var4 = null;
                            }
                            sq0Var5 = sq0Var3.f;
                            if (sq0Var5 != null) {
                                ts6Var5 = sq0Var5.i;
                            } else {
                                ts6Var5 = null;
                            }
                            if (or0Var12 != or0Var) {
                                sq0 sq0Var28 = or0Var12.Q[i8].f;
                                ts6Var5 = sq0Var28 != null ? sq0Var28.i : null;
                            }
                            if (or0Var13 == or0Var) {
                                sq0Var3 = sq0VarArr2[i8];
                            }
                            if (ts6Var4 == null && ts6Var5 != null) {
                                as3Var2.b(sq0Var27.i, ts6Var4, sq0Var27.e(), 0.5f, ts6Var5, sq0Var3.i, sq0VarArr14[i8].e(), 5);
                            }
                        }
                    }
                } else {
                    sq0 sq0Var29 = sq0VarArr3[i3];
                    int i44 = i3 + 1;
                    sq0 sq0Var30 = or0Var12.Q[i44];
                    sq0 sq0Var31 = sq0Var29.f;
                    ts6 ts6Var19 = sq0Var31 != null ? sq0Var31.i : null;
                    sq0 sq0Var32 = sq0Var30.f;
                    ts6 ts6Var20 = sq0Var32 != null ? sq0Var32.i : null;
                    sq0 sq0Var33 = or0Var13.Q[i3];
                    if (or0Var14 != null) {
                        sq0Var30 = or0Var14.Q[i44];
                    }
                    if (ts6Var19 == null || ts6Var20 == null) {
                        or0Var = or0Var14;
                    } else {
                        float f11 = i == 0 ? or0Var15.d0 : or0Var15.e0;
                        int iE8 = sq0Var33.e();
                        int iE9 = sq0Var30.e();
                        ts6 ts6Var21 = sq0Var33.i;
                        ts6 ts6Var22 = sq0Var30.i;
                        ts6 ts6Var23 = ts6Var19;
                        or0Var = or0Var14;
                        as3Var.b(ts6Var21, ts6Var23, iE8, f11, ts6Var20, ts6Var22, iE9, 7);
                    }
                }
                as3Var2 = as3Var;
                if (z2) {
                    sq0VarArr2 = or0Var13.Q;
                    sq0 sq0Var210 = sq0VarArr2[i3];
                    if (or0Var == null) {
                        or0Var = or0Var13;
                    }
                    sq0[] sq0VarArr15 = or0Var.Q;
                    i8 = i3 + 1;
                    sq0Var3 = sq0VarArr15[i8];
                    sq0Var4 = sq0Var210.f;
                    if (sq0Var4 != null) {
                        ts6Var4 = sq0Var4.i;
                    } else {
                        ts6Var4 = null;
                    }
                    sq0Var5 = sq0Var3.f;
                    if (sq0Var5 != null) {
                        ts6Var5 = sq0Var5.i;
                    } else {
                        ts6Var5 = null;
                    }
                    if (or0Var12 != or0Var) {
                        sq0 sq0Var211 = or0Var12.Q[i8].f;
                        ts6Var5 = sq0Var211 != null ? sq0Var211.i : null;
                    }
                    if (or0Var13 == or0Var) {
                        sq0Var3 = sq0VarArr2[i8];
                    }
                    if (ts6Var4 == null) {
                    }
                } else {
                    sq0VarArr2 = or0Var13.Q;
                    sq0 sq0Var212 = sq0VarArr2[i3];
                    if (or0Var == null) {
                        or0Var = or0Var13;
                    }
                    sq0[] sq0VarArr16 = or0Var.Q;
                    i8 = i3 + 1;
                    sq0Var3 = sq0VarArr16[i8];
                    sq0Var4 = sq0Var212.f;
                    if (sq0Var4 != null) {
                        ts6Var4 = sq0Var4.i;
                    } else {
                        ts6Var4 = null;
                    }
                    sq0Var5 = sq0Var3.f;
                    if (sq0Var5 != null) {
                        ts6Var5 = sq0Var5.i;
                    } else {
                        ts6Var5 = null;
                    }
                    if (or0Var12 != or0Var) {
                        sq0 sq0Var213 = or0Var12.Q[i8].f;
                        ts6Var5 = sq0Var213 != null ? sq0Var213.i : null;
                    }
                    if (or0Var13 == or0Var) {
                        sq0Var3 = sq0VarArr2[i8];
                    }
                    if (ts6Var4 == null) {
                    }
                }
            } else {
                i5 = i14;
            }
            i15 = i4 + 1;
            pr0Var2 = pr0Var;
            i14 = i5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x009e */
    /* JADX WARN: Code duplicated, block: B:36:0x00a3 */
    /* JADX WARN: Code duplicated, block: B:37:0x00a5 */
    /* JADX WARN: Code duplicated, block: B:46:0x00d5 */
    /* JADX WARN: Code duplicated, block: B:48:0x00e7 */
    /* JADX WARN: Code duplicated, block: B:49:0x00e9 */
    /* JADX WARN: Code duplicated, block: B:50:0x00eb */
    /* JADX WARN: Code duplicated, block: B:54:0x0105 */
    /* JADX WARN: Code duplicated, block: B:56:0x0139 */
    /* JADX WARN: Code duplicated, block: B:57:0x013a */
    /* JADX WARN: Code duplicated, block: B:59:0x013e */
    /* JADX WARN: Code duplicated, block: B:60:0x013f */
    /* JADX WARN: Code duplicated, block: B:62:0x0168 */
    /* JADX WARN: Code duplicated, block: B:63:0x0169 */
    /* JADX WARN: Code duplicated, block: B:65:0x016d */
    /* JADX WARN: Code duplicated, block: B:66:0x016e */
    /* JADX WARN: Code duplicated, block: B:7:0x001d */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0170, code lost:
    
        if (r0 == r14) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(sk6 r16, java.lang.String r17, java.lang.String r18, ew0 r19, qw0 r20, dw0 r21, tt0 r22) {
        /*
            Method dump skipped, instruction units count: 397
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qx4.c(sk6, java.lang.String, java.lang.String, ew0, qw0, dw0, tt0):java.lang.Object");
    }

    public static final void d(fv0 fv0Var, CancellationException cancellationException) {
        wb3 wb3Var = (wb3) fv0Var.get(so4.G);
        if (wb3Var != null) {
            wb3Var.i(cancellationException);
        }
    }

    public static final void e(View view, Canvas canvas, kh khVar) {
        RectF rectFU;
        xo0 xo0VarC;
        canvas.getClass();
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        Drawable background = view.getBackground();
        go0 go0Var = background instanceof go0 ? (go0) background : null;
        if (go0Var == null) {
            canvas.clipRect(rect);
            if (khVar != null) {
                khVar.invoke();
                return;
            }
            return;
        }
        RectF rectF = new RectF();
        k66 k66Var = go0Var.G;
        if (k66Var != null) {
            int layoutDirection = go0Var.getLayoutDirection();
            Context context = view.getContext();
            context.getClass();
            rectFU = k66Var.u(context, layoutDirection);
        } else {
            rectFU = null;
        }
        rectF.left = go0Var.getBounds().left + (rectFU != null ? ak4.E(rectFU.left) : 0.0f);
        rectF.top = go0Var.getBounds().top + (rectFU != null ? ak4.E(rectFU.top) : 0.0f);
        rectF.right = go0Var.getBounds().right - (rectFU != null ? ak4.E(rectFU.right) : 0.0f);
        rectF.bottom = go0Var.getBounds().bottom - (rectFU != null ? ak4.E(rectFU.bottom) : 0.0f);
        s30 s30Var = go0Var.H;
        if (s30Var == null || !s30Var.b()) {
            rectF.offset(rect.left, rect.top);
            canvas.clipRect(rectF);
            if (khVar != null) {
                khVar.invoke();
                return;
            }
            return;
        }
        s30 s30Var2 = go0Var.H;
        if (s30Var2 != null) {
            int layoutDirection2 = go0Var.getLayoutDirection();
            Context context2 = view.getContext();
            context2.getClass();
            xo0VarC = s30Var2.c(layoutDirection2, context2, ak4.A(go0Var.getBounds().width()), ak4.A(go0Var.getBounds().height()));
        } else {
            xo0VarC = null;
        }
        Path path = new Path();
        path.addRoundRect(rectF, new float[]{A(xo0VarC != null ? Float.valueOf(ak4.E(xo0VarC.a.a)) : null, rectFU != null ? Float.valueOf(ak4.E(rectFU.left)) : null), A(xo0VarC != null ? Float.valueOf(ak4.E(xo0VarC.a.b)) : null, rectFU != null ? Float.valueOf(ak4.E(rectFU.top)) : null), A(xo0VarC != null ? Float.valueOf(ak4.E(xo0VarC.b.a)) : null, rectFU != null ? Float.valueOf(ak4.E(rectFU.right)) : null), A(xo0VarC != null ? Float.valueOf(ak4.E(xo0VarC.b.b)) : null, rectFU != null ? Float.valueOf(ak4.E(rectFU.top)) : null), A(xo0VarC != null ? Float.valueOf(ak4.E(xo0VarC.d.a)) : null, rectFU != null ? Float.valueOf(ak4.E(rectFU.right)) : null), A(xo0VarC != null ? Float.valueOf(ak4.E(xo0VarC.d.b)) : null, rectFU != null ? Float.valueOf(ak4.E(rectFU.bottom)) : null), A(xo0VarC != null ? Float.valueOf(ak4.E(xo0VarC.c.a)) : null, rectFU != null ? Float.valueOf(ak4.E(rectFU.left)) : null), A(xo0VarC != null ? Float.valueOf(ak4.E(xo0VarC.c.b)) : null, rectFU != null ? Float.valueOf(ak4.E(rectFU.bottom)) : null)}, Path.Direction.CW);
        path.offset(rect.left, rect.top);
        int i = Build.VERSION.SDK_INT;
        if (i > 28 || view.getWidth() <= 0 || view.getHeight() <= 0 || khVar == null) {
            canvas.clipPath(path);
            if (khVar != null) {
                khVar.invoke();
                return;
            }
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, view.getWidth(), view.getHeight(), null);
        canvas.clipRect(0, 0, view.getWidth(), view.getHeight());
        khVar.invoke();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        if (i >= 28) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            paint.setColor(0);
            path.setFillType(Path.FillType.INVERSE_WINDING);
            canvas.drawPath(path, paint);
        } else {
            Paint paint2 = new Paint();
            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            int iSaveLayer2 = canvas.saveLayer(0.0f, 0.0f, view.getWidth(), view.getHeight(), paint2);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            paint.setXfermode(null);
            paint.setColor(-16777216);
            canvas.drawPath(path, paint);
            canvas.restoreToCount(iSaveLayer2);
        }
        canvas.restoreToCount(iSaveLayer);
    }

    public static final double f(double d, bo1 bo1Var, bo1 bo1Var2) {
        TimeUnit timeUnit = bo1Var2.x;
        TimeUnit timeUnit2 = bo1Var.x;
        long jConvert = timeUnit.convert(1L, timeUnit2);
        return jConvert > 0 ? d * jConvert : d / timeUnit2.convert(1L, timeUnit);
    }

    public static as6 g() {
        return new as6(0);
    }

    public static uv3 h(String str) throws t93 {
        uv3 uv3Var = new uv3();
        uv3Var.a = null;
        uv3Var.b = null;
        uv3Var.c = false;
        ULocale.Builder builder = new ULocale.Builder();
        uv3Var.b = builder;
        try {
            builder.setLanguageTag(str);
            uv3Var.c = true;
            return uv3Var;
        } catch (RuntimeException e) {
            throw new t93(e.getMessage());
        }
    }

    public static final c95 i(l85 l85Var) {
        l85Var.getClass();
        int i = ((j85) l85Var.a).c.d;
        d95 d95Var = new d95(i);
        for (int i2 = 0; i2 < i; i2++) {
            r41 r41Var = n51.x;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16384);
            byteBufferAllocate.getClass();
            d95Var.c(byteBufferAllocate);
        }
        return d95Var;
    }

    public static final long j() {
        return Thread.currentThread().getId();
    }

    public static final boolean k(ko8 ko8Var) {
        if (ko8Var.P0()) {
            ko8[] ko8VarArrU0 = ko8Var.U0();
            ko8VarArrU0.getClass();
            for (ko8 ko8Var2 : ko8VarArrU0) {
                ko8Var2.getClass();
                k(ko8Var2);
            }
        }
        return ko8Var.E0();
    }

    public static final void l(fv0 fv0Var) {
        wb3 wb3Var = (wb3) fv0Var.get(so4.G);
        if (wb3Var != null && !wb3Var.e()) {
            throw wb3Var.B();
        }
    }

    public static uv m(View view) {
        go0 go0VarP = p(view);
        uv uvVar = go0VarP.A;
        if (uvVar != null) {
            return uvVar;
        }
        Context context = view.getContext();
        context.getClass();
        uv uvVar2 = new uv(context, go0VarP.H, go0VarP.G);
        view.setBackground(new go0(go0VarP.x, go0VarP.y, go0VarP.z, uvVar2, go0VarP.B, go0VarP.C, go0VarP.D, go0VarP.E, go0VarP.F, go0VarP.G, go0VarP.H));
        return uvVar2;
    }

    public static wv n(View view) {
        go0 go0VarP = p(view);
        wv wvVar = go0VarP.B;
        if (wvVar != null) {
            return wvVar;
        }
        Context context = view.getContext();
        context.getClass();
        wv wvVar2 = new wv(context, go0VarP.H, go0VarP.G);
        view.setBackground(new go0(go0VarP.x, go0VarP.y, go0VarP.z, go0VarP.A, wvVar2, go0VarP.C, go0VarP.D, go0VarP.E, go0VarP.F, go0VarP.G, go0VarP.H));
        return wvVar2;
    }

    public static q30 o(View view) {
        go0 go0VarP = p(view);
        q30 q30Var = go0VarP.C;
        if (q30Var != null) {
            return q30Var;
        }
        Context context = view.getContext();
        context.getClass();
        q30 q30Var2 = new q30(context, new z(1, false), go0VarP.H, go0VarP.G);
        view.setBackground(new go0(go0VarP.x, go0VarP.y, go0VarP.z, go0VarP.A, go0VarP.B, q30Var2, go0VarP.D, go0VarP.E, go0VarP.F, go0VarP.G, go0VarP.H));
        return q30Var2;
    }

    public static go0 p(View view) {
        if (view.getBackground() instanceof go0) {
            Drawable background = view.getBackground();
            background.getClass();
            return (go0) background;
        }
        Context context = view.getContext();
        context.getClass();
        Drawable background2 = view.getBackground();
        dr1 dr1Var = dr1.x;
        go0 go0Var = new go0(context, background2, dr1Var, null, null, null, null, dr1Var, null, null, null);
        view.setBackground(go0Var);
        return go0Var;
    }

    public static ry4 q(View view) {
        go0 go0VarP = p(view);
        ry4 ry4Var = go0VarP.F;
        if (ry4Var != null) {
            return ry4Var;
        }
        s30 s30Var = go0VarP.H;
        Context context = view.getContext();
        context.getClass();
        ry4 ry4Var2 = new ry4(context, s30Var);
        view.setBackground(new go0(go0VarP.x, go0VarP.y, go0VarP.z, go0VarP.A, go0VarP.B, go0VarP.C, go0VarP.D, go0VarP.E, ry4Var2, go0VarP.G, go0VarP.H));
        return ry4Var2;
    }

    public static int r(byte[] bArr, int i) {
        byte b2;
        while (i < bArr.length && (b2 = bArr[i]) != 10) {
            if (Character.isDigit(b2)) {
                int i2 = i + 1;
                while (i2 < bArr.length && Character.isDigit(bArr[i2])) {
                    i2++;
                }
                return Integer.parseInt(new String(bArr, 0, i, i2 - i));
            }
            i++;
        }
        return -1;
    }

    public static final if4 s(nf4 nf4Var, uh0 uh0Var) {
        nf4Var.getClass();
        uh0Var.getClass();
        li0 li0VarT = t(nf4Var, uh0Var);
        if (li0VarT instanceof if4) {
            return (if4) li0VarT;
        }
        return null;
    }

    public static final li0 t(nf4 nf4Var, uh0 uh0Var) {
        nf4Var.getClass();
        uh0Var.getClass();
        if (nf4Var.n0(b) != null) {
            q80.b();
            return null;
        }
        yp3 yp3VarE0 = nf4Var.e0(uh0Var.a);
        of2 of2Var = uh0Var.b.a;
        of2Var.getClass();
        List listE = of2.e(of2Var);
        zp3 zp3Var = yp3VarE0.E;
        vi4 vi4Var = (vi4) gl0.B0(listE);
        qo4 qo4Var = qo4.D;
        li0 li0VarE = zp3Var.e(vi4Var, qo4Var);
        if (li0VarE != null) {
            for (vi4 vi4Var2 : listE.subList(1, listE.size())) {
                if (li0VarE instanceof if4) {
                    li0 li0VarE2 = ((if4) li0VarE).S().e(vi4Var2, qo4Var);
                    li0VarE = li0VarE2 instanceof if4 ? (if4) li0VarE2 : null;
                    if (li0VarE != null) {
                    }
                }
            }
            return li0VarE;
        }
        return null;
    }

    public static HorizontalScrollView u(View view, MotionEvent motionEvent, boolean z) {
        if (view == null) {
            return null;
        }
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        if (!rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            return null;
        }
        if (!z && (view instanceof HorizontalScrollView)) {
            WeakHashMap weakHashMap = nw7.a;
            if (view.isNestedScrollingEnabled() && (view instanceof po5) && ((po5) view).getScrollEnabled()) {
                return (HorizontalScrollView) view;
            }
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            HorizontalScrollView horizontalScrollViewU = u(viewGroup.getChildAt(i), motionEvent, false);
            if (horizontalScrollViewU != null) {
                return horizontalScrollViewU;
            }
        }
        return null;
    }

    public static final if4 v(nf4 nf4Var, uh0 uh0Var, r57 r57Var) {
        nf4Var.getClass();
        uh0Var.getClass();
        r57Var.getClass();
        if4 if4VarS = s(nf4Var, uh0Var);
        return if4VarS != null ? if4VarS : r57Var.s(uh0Var, ij6.W(new se7(ij6.T(uh0Var, c92.y), qc.U)));
    }

    public static final Integer w(View view) {
        Drawable background = view.getBackground();
        go0 go0Var = background instanceof go0 ? (go0) background : null;
        uv uvVar = go0Var != null ? go0Var.A : null;
        if (uvVar != null) {
            return Integer.valueOf(uvVar.h);
        }
        return null;
    }

    public static int x() {
        int iR;
        int i = 0;
        int i2 = -1;
        for (int i3 = 0; i3 < B(); i3++) {
            try {
                File file = new File("/sys/devices/system/cpu/cpu" + i3 + "/cpufreq/cpuinfo_max_freq");
                if (file.exists() && file.canRead()) {
                    byte[] bArr = new byte[128];
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        fileInputStream.read(bArr);
                        int i4 = 0;
                        while (Character.isDigit(bArr[i4]) && i4 < 128) {
                            i4++;
                        }
                        int i5 = Integer.parseInt(new String(bArr, 0, i4));
                        if (i5 > i2) {
                            i2 = i5;
                        }
                    } catch (NumberFormatException unused) {
                    } catch (Throwable th) {
                        fileInputStream.close();
                        throw th;
                    }
                    fileInputStream.close();
                }
            } catch (IOException unused2) {
                return -1;
            }
        }
        if (i2 == -1) {
            FileInputStream fileInputStream2 = new FileInputStream("/proc/cpuinfo");
            try {
                byte[] bArr2 = new byte[1024];
                try {
                    int i6 = fileInputStream2.read(bArr2);
                    loop2: while (true) {
                        if (i >= i6) {
                            iR = -1;
                            break;
                        }
                        byte b2 = bArr2[i];
                        if (b2 == 10 || i == 0) {
                            if (b2 == 10) {
                                i++;
                            }
                            for (int i7 = i; i7 < i6; i7++) {
                                int i8 = i7 - i;
                                if (bArr2[i7] != "cpu MHz".charAt(i8)) {
                                    break;
                                }
                                if (i8 == 6) {
                                    iR = r(bArr2, i7);
                                    break loop2;
                                }
                                iR = -1;
                                break;
                            }
                        }
                        i++;
                    }
                } catch (IOException | NumberFormatException unused3) {
                }
                int i9 = iR * 1000;
                if (i9 > i2) {
                    i2 = i9;
                }
            } finally {
                fileInputStream2.close();
            }
        }
        return i2;
    }

    public static String y(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        boolean z = false;
        String str = null;
        while (it.hasNext()) {
            String str2 = ((qd7) it.next()).a.g.n;
            if (je4.o(str2)) {
                return "video/mp4";
            }
            if (je4.k(str2)) {
                z = true;
            } else if (je4.m(str2)) {
                if (Objects.equals(str2, "image/heic")) {
                    str = "image/heif";
                } else if (Objects.equals(str2, "image/avif")) {
                    str = "image/avif";
                }
            }
        }
        if (z) {
            return "audio/mp4";
        }
        return str != null ? str : "application/mp4";
    }

    public static int z(String str) throws Throwable {
        Throwable th;
        int iIntValue = -1;
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream2));
                String line = bufferedReader.readLine();
                bufferedReader.close();
                if (line != null && line.matches("0-[\\d]+$")) {
                    iIntValue = Integer.valueOf(line.substring(2)).intValue() + 1;
                }
                try {
                    fileInputStream2.close();
                } catch (IOException unused) {
                }
                return iIntValue;
            } catch (IOException unused2) {
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                return -1;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public abstract void F(int i);

    public abstract boolean H();

    public abstract void K(boolean z);

    public abstract void S();

    public abstract void T(int i);

    public void J(boolean z) {
    }
}
