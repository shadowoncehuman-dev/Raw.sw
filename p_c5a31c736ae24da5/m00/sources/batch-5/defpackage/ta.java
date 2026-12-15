package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import android.view.Choreographer;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.debug.DevMenuModule;
import com.facebook.react.modules.debug.DevSettingsModule;
import com.facebook.react.modules.devloading.DevLoadingModule;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.swmansion.reanimated.css.CSSPlatformTransitionsManager;
import com.swmansion.worklets.AndroidUIScheduler;
import expo.modules.webview.DomWebView;
import io.github.expo.kolibri.Cleaner;
import java.util.ArrayList;
import java.util.Iterator;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ta implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ ta(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    /* JADX WARN: Code duplicated, block: B:151:0x02e7 */
    /* JADX WARN: Code duplicated, block: B:161:0x030b */
    /* JADX WARN: Code duplicated, block: B:162:0x0313 */
    /* JADX WARN: Code duplicated, block: B:164:0x0322 */
    /* JADX WARN: Code duplicated, block: B:166:0x0328 */
    /* JADX WARN: Code duplicated, block: B:169:0x0335 */
    /* JADX WARN: Code duplicated, block: B:171:0x0339 */
    /* JADX WARN: Code duplicated, block: B:172:0x0343 */
    /* JADX WARN: Code duplicated, block: B:174:0x0353 */
    /* JADX WARN: Code duplicated, block: B:176:0x035f */
    /* JADX WARN: Code duplicated, block: B:177:0x0393 */
    /* JADX WARN: Code duplicated, block: B:183:0x03e5 */
    /* JADX WARN: Code duplicated, block: B:186:0x03fd */
    /* JADX WARN: Code duplicated, block: B:188:0x0413 */
    /* JADX WARN: Code duplicated, block: B:192:0x0428 */
    /* JADX WARN: Code duplicated, block: B:194:0x042e */
    /* JADX WARN: Code duplicated, block: B:196:0x0442 */
    /* JADX WARN: Code duplicated, block: B:198:0x0462 */
    /* JADX WARN: Code duplicated, block: B:201:0x046c */
    /* JADX WARN: Code duplicated, block: B:202:0x0471 */
    /* JADX WARN: Code duplicated, block: B:203:0x047b */
    /* JADX WARN: Code duplicated, block: B:204:0x047f */
    /* JADX WARN: Code duplicated, block: B:208:0x0495 */
    /* JADX WARN: Code duplicated, block: B:210:0x049b */
    /* JADX WARN: Code duplicated, block: B:212:0x04a1 */
    /* JADX WARN: Code duplicated, block: B:250:0x049e */
    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        int i;
        long j;
        long j2;
        float f;
        long j3;
        long j4;
        boolean z;
        float f2;
        ov6 ov6Var;
        float f3;
        float f4;
        float f5;
        ov6 ov6Var2;
        boolean z2;
        ArrayList arrayList2;
        fc fcVarB;
        ArrayList arrayList3;
        int iIndexOf;
        int i2;
        long j5;
        int size;
        long j6;
        long j7;
        float f6;
        xe7 xe7Var;
        a66 a66Var;
        ff7 ff7Var;
        ze7 ze7Var;
        Runnable runnable;
        int i3 = this.x;
        long j8 = 0;
        boolean z3 = true;
        boolean z4 = false;
        Object obj = this.y;
        switch (i3) {
            case 0:
                AndroidUIScheduler.a((AndroidUIScheduler) obj);
                return;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                fc fcVar = (fc) ((fc) obj).c.x;
                long jUptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList4 = fcVar.b;
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                int i4 = 0;
                while (i4 < arrayList4.size()) {
                    nv6 nv6Var = (nv6) arrayList4.get(i4);
                    if (nv6Var == null) {
                        arrayList4 = arrayList4;
                        j5 = jUptimeMillis2;
                    } else {
                        np6 np6Var = fcVar.a;
                        Long l = (Long) np6Var.get(nv6Var);
                        if (l != null) {
                            if (l.longValue() < jUptimeMillis2) {
                                np6Var.remove(nv6Var);
                                j = nv6Var.i;
                                if (j == j8) {
                                    nv6Var.i = jUptimeMillis;
                                    nv6Var.c(nv6Var.b);
                                    arrayList4 = arrayList4;
                                } else {
                                    j2 = jUptimeMillis - j;
                                    nv6Var.i = jUptimeMillis;
                                    f = nv6.b().g;
                                    if (f == 0.0f) {
                                        j3 = 2147483647L;
                                    } else {
                                        j3 = (long) (j2 / f);
                                    }
                                    j4 = j3;
                                    z = nv6Var.o;
                                    f2 = nv6Var.n;
                                    if (z) {
                                        if (f2 != Float.MAX_VALUE) {
                                            nv6Var.m.i = f2;
                                            nv6Var.n = Float.MAX_VALUE;
                                        }
                                        nv6Var.b = (float) nv6Var.m.i;
                                        nv6Var.a = 0.0f;
                                        nv6Var.o = z4;
                                        z2 = z3;
                                    } else {
                                        arrayList4 = arrayList4;
                                        ov6Var = nv6Var.m;
                                        f3 = nv6Var.b;
                                        f4 = nv6Var.a;
                                        if (f2 != Float.MAX_VALUE) {
                                            long j9 = j4 / 2;
                                            mo1 mo1VarC = ov6Var.c(f3, f4, j9);
                                            ov6 ov6Var3 = nv6Var.m;
                                            ov6Var3.i = nv6Var.n;
                                            nv6Var.n = Float.MAX_VALUE;
                                            mo1 mo1VarC2 = ov6Var3.c(mo1VarC.a, mo1VarC.b, j9);
                                            nv6Var.b = mo1VarC2.a;
                                            nv6Var.a = mo1VarC2.b;
                                        } else {
                                            mo1 mo1VarC3 = ov6Var.c(f3, f4, j4);
                                            nv6Var.b = mo1VarC3.a;
                                            nv6Var.a = mo1VarC3.b;
                                        }
                                        float fMax = Math.max(nv6Var.b, nv6Var.h);
                                        nv6Var.b = fMax;
                                        float fMin = Math.min(fMax, nv6Var.g);
                                        nv6Var.b = fMin;
                                        f5 = nv6Var.a;
                                        ov6Var2 = nv6Var.m;
                                        ov6Var2.getClass();
                                        if (Math.abs(f5) < ov6Var2.e || Math.abs(fMin - ((float) ov6Var2.i)) >= ov6Var2.d) {
                                            z2 = false;
                                        } else {
                                            nv6Var.b = (float) nv6Var.m.i;
                                            nv6Var.a = 0.0f;
                                            z2 = true;
                                        }
                                    }
                                    float fMin2 = Math.min(nv6Var.b, nv6Var.g);
                                    nv6Var.b = fMin2;
                                    float fMax2 = Math.max(fMin2, nv6Var.h);
                                    nv6Var.b = fMax2;
                                    nv6Var.c(fMax2);
                                    if (z2) {
                                        arrayList2 = nv6Var.k;
                                        nv6Var.f = false;
                                        fcVarB = nv6.b();
                                        fcVarB.a.remove(nv6Var);
                                        arrayList3 = fcVarB.b;
                                        iIndexOf = arrayList3.indexOf(nv6Var);
                                        if (iIndexOf >= 0) {
                                            arrayList3.set(iIndexOf, null);
                                            fcVarB.f = true;
                                        }
                                        nv6Var.i = 0L;
                                        nv6Var.c = false;
                                        i2 = 0;
                                        while (i2 < arrayList2.size()) {
                                            if (arrayList2.get(i2) != null) {
                                                we7 we7Var = (we7) arrayList2.get(i2);
                                                f6 = nv6Var.b;
                                                xe7Var = we7Var.a;
                                                a66Var = a66.z;
                                                ff7Var = xe7Var.h;
                                                if (f6 < 1.0f) {
                                                    long j10 = ((ze7) ff7Var).V;
                                                    ze7 ze7VarR = ff7Var.R(0);
                                                    ze7Var = ze7VarR.Q;
                                                    j6 = jUptimeMillis;
                                                    ze7VarR.Q = null;
                                                    j7 = jUptimeMillis2;
                                                    ff7Var.H(-1L, xe7Var.a);
                                                    ff7Var.H(j10, -1L);
                                                    xe7Var.a = j10;
                                                    runnable = xe7Var.g;
                                                    if (runnable != null) {
                                                        runnable.run();
                                                    }
                                                    ((ze7) ff7Var).S.clear();
                                                    if (ze7Var != null) {
                                                        ze7Var.z(ze7Var, a66Var, true);
                                                    }
                                                } else {
                                                    j6 = jUptimeMillis;
                                                    j7 = jUptimeMillis2;
                                                    ff7Var.z(ff7Var, a66Var, false);
                                                }
                                            } else {
                                                j6 = jUptimeMillis;
                                                j7 = jUptimeMillis2;
                                            }
                                            i2++;
                                            jUptimeMillis = j6;
                                            jUptimeMillis2 = j7;
                                        }
                                        jUptimeMillis = jUptimeMillis;
                                        j5 = jUptimeMillis2;
                                        for (size = arrayList2.size() - 1; size >= 0; size--) {
                                            if (arrayList2.get(size) == null) {
                                                arrayList2.remove(size);
                                            }
                                        }
                                    }
                                }
                            } else {
                                arrayList4 = arrayList4;
                            }
                            j5 = jUptimeMillis2;
                        } else {
                            j = nv6Var.i;
                            if (j == j8) {
                                nv6Var.i = jUptimeMillis;
                                nv6Var.c(nv6Var.b);
                                arrayList4 = arrayList4;
                                j5 = jUptimeMillis2;
                            } else {
                                j2 = jUptimeMillis - j;
                                nv6Var.i = jUptimeMillis;
                                f = nv6.b().g;
                                if (f == 0.0f) {
                                    j3 = 2147483647L;
                                } else {
                                    j3 = (long) (j2 / f);
                                }
                                j4 = j3;
                                z = nv6Var.o;
                                f2 = nv6Var.n;
                                if (z) {
                                    if (f2 != Float.MAX_VALUE) {
                                        nv6Var.m.i = f2;
                                        nv6Var.n = Float.MAX_VALUE;
                                    }
                                    nv6Var.b = (float) nv6Var.m.i;
                                    nv6Var.a = 0.0f;
                                    nv6Var.o = z4;
                                    z2 = z3;
                                } else {
                                    arrayList4 = arrayList4;
                                    ov6Var = nv6Var.m;
                                    f3 = nv6Var.b;
                                    f4 = nv6Var.a;
                                    if (f2 != Float.MAX_VALUE) {
                                        long j11 = j4 / 2;
                                        mo1 mo1VarC4 = ov6Var.c(f3, f4, j11);
                                        ov6 ov6Var4 = nv6Var.m;
                                        ov6Var4.i = nv6Var.n;
                                        nv6Var.n = Float.MAX_VALUE;
                                        mo1 mo1VarC5 = ov6Var4.c(mo1VarC4.a, mo1VarC4.b, j11);
                                        nv6Var.b = mo1VarC5.a;
                                        nv6Var.a = mo1VarC5.b;
                                    } else {
                                        mo1 mo1VarC6 = ov6Var.c(f3, f4, j4);
                                        nv6Var.b = mo1VarC6.a;
                                        nv6Var.a = mo1VarC6.b;
                                    }
                                    float fMax3 = Math.max(nv6Var.b, nv6Var.h);
                                    nv6Var.b = fMax3;
                                    float fMin3 = Math.min(fMax3, nv6Var.g);
                                    nv6Var.b = fMin3;
                                    f5 = nv6Var.a;
                                    ov6Var2 = nv6Var.m;
                                    ov6Var2.getClass();
                                    if (Math.abs(f5) < ov6Var2.e) {
                                        z2 = false;
                                    } else {
                                        z2 = false;
                                    }
                                }
                                float fMin4 = Math.min(nv6Var.b, nv6Var.g);
                                nv6Var.b = fMin4;
                                float fMax4 = Math.max(fMin4, nv6Var.h);
                                nv6Var.b = fMax4;
                                nv6Var.c(fMax4);
                                if (z2) {
                                    arrayList2 = nv6Var.k;
                                    nv6Var.f = false;
                                    fcVarB = nv6.b();
                                    fcVarB.a.remove(nv6Var);
                                    arrayList3 = fcVarB.b;
                                    iIndexOf = arrayList3.indexOf(nv6Var);
                                    if (iIndexOf >= 0) {
                                        arrayList3.set(iIndexOf, null);
                                        fcVarB.f = true;
                                    }
                                    nv6Var.i = 0L;
                                    nv6Var.c = false;
                                    i2 = 0;
                                    while (i2 < arrayList2.size()) {
                                        if (arrayList2.get(i2) != null) {
                                            we7 we7Var2 = (we7) arrayList2.get(i2);
                                            f6 = nv6Var.b;
                                            xe7Var = we7Var2.a;
                                            a66Var = a66.z;
                                            ff7Var = xe7Var.h;
                                            if (f6 < 1.0f) {
                                                long j12 = ((ze7) ff7Var).V;
                                                ze7 ze7VarR2 = ff7Var.R(0);
                                                ze7Var = ze7VarR2.Q;
                                                j6 = jUptimeMillis;
                                                ze7VarR2.Q = null;
                                                j7 = jUptimeMillis2;
                                                ff7Var.H(-1L, xe7Var.a);
                                                ff7Var.H(j12, -1L);
                                                xe7Var.a = j12;
                                                runnable = xe7Var.g;
                                                if (runnable != null) {
                                                    runnable.run();
                                                }
                                                ((ze7) ff7Var).S.clear();
                                                if (ze7Var != null) {
                                                    ze7Var.z(ze7Var, a66Var, true);
                                                }
                                            } else {
                                                j6 = jUptimeMillis;
                                                j7 = jUptimeMillis2;
                                                ff7Var.z(ff7Var, a66Var, false);
                                            }
                                        } else {
                                            j6 = jUptimeMillis;
                                            j7 = jUptimeMillis2;
                                        }
                                        i2++;
                                        jUptimeMillis = j6;
                                        jUptimeMillis2 = j7;
                                    }
                                    jUptimeMillis = jUptimeMillis;
                                    j5 = jUptimeMillis2;
                                    while (size >= 0) {
                                        if (arrayList2.get(size) == null) {
                                            arrayList2.remove(size);
                                        }
                                    }
                                } else {
                                    j5 = jUptimeMillis2;
                                }
                            }
                        }
                    }
                    i4++;
                    jUptimeMillis = jUptimeMillis;
                    jUptimeMillis2 = j5;
                    j8 = 0;
                    z3 = true;
                    arrayList4 = arrayList4;
                    z4 = false;
                }
                ArrayList arrayList5 = arrayList4;
                if (fcVar.f) {
                    int size2 = arrayList5.size() - 1;
                    while (size2 >= 0) {
                        ArrayList arrayList6 = arrayList5;
                        if (arrayList6.get(size2) == null) {
                            arrayList6.remove(size2);
                        }
                        size2--;
                        arrayList5 = arrayList6;
                    }
                    arrayList = arrayList5;
                    if (arrayList.size() == 0 && Build.VERSION.SDK_INT >= 33) {
                        d68 d68Var = fcVar.h;
                        ValueAnimator.unregisterDurationScaleChangeListener((dc) d68Var.y);
                        d68Var.y = null;
                    }
                    i = 0;
                    fcVar.f = false;
                } else {
                    arrayList = arrayList5;
                    i = 0;
                }
                if (arrayList.size() > 0) {
                    ((Choreographer) fcVar.e.y).postFrameCallback(new ec(i, fcVar.d));
                    return;
                }
                return;
            case 2:
                en enVar = (en) obj;
                synchronized (enVar.a) {
                    try {
                        if (enVar.m) {
                            return;
                        }
                        long j13 = enVar.l - 1;
                        enVar.l = j13;
                        if (j13 > 0) {
                            return;
                        }
                        if (j13 >= 0) {
                            enVar.a();
                            return;
                        }
                        IllegalStateException illegalStateException = new IllegalStateException();
                        synchronized (enVar.a) {
                            enVar.n = illegalStateException;
                            break;
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 3:
                ao aoVar = (ao) obj;
                if (aoVar.c.y) {
                    aoVar.a.x.w1(3, false);
                    return;
                }
                return;
            case 4:
                ((pt3) obj).f(-1, new p70(18));
                return;
            case 5:
                CSSPlatformTransitionsManager.a((CSSPlatformTransitionsManager) obj);
                return;
            case 6:
                ((CarouselLayoutManager) obj).n0();
                return;
            case 7:
                Cleaner.a((Cleaner) obj);
                return;
            case 8:
                ((ti0) obj).s(true);
                return;
            case 9:
                rn0 rn0Var = (rn0) obj;
                Runnable runnable2 = rn0Var.y;
                if (runnable2 != null) {
                    runnable2.run();
                    rn0Var.y = null;
                    return;
                }
                return;
            case 10:
                wn0.b((wn0) obj);
                return;
            case 11:
                ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) obj;
                if (constraintTrackingWorker.E.x instanceof w1) {
                    return;
                }
                Object obj2 = ((jt3) constraintTrackingWorker).y.b.a.get("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
                String str = obj2 instanceof String ? (String) obj2 : null;
                fa2 fa2VarM = fa2.m();
                fa2VarM.getClass();
                if (str == null || str.length() == 0) {
                    fa2VarM.k(nr0.a, "No worker to delegate to.");
                    ol6 ol6Var = constraintTrackingWorker.E;
                    ol6Var.getClass();
                    ol6Var.i(new ft3());
                    return;
                }
                g68 g68Var = ((jt3) constraintTrackingWorker).y.e;
                Context context = ((jt3) constraintTrackingWorker).x;
                WorkerParameters workerParameters = constraintTrackingWorker.B;
                g68Var.getClass();
                jt3 jt3VarA = g68.a(context, str, workerParameters);
                constraintTrackingWorker.F = jt3VarA;
                if (jt3VarA == null) {
                    fa2VarM.a(nr0.a, "No worker to delegate to.");
                    ol6 ol6Var2 = constraintTrackingWorker.E;
                    ol6Var2.getClass();
                    ol6Var2.i(new ft3());
                    return;
                }
                o58 o58VarA = o58.a(((jt3) constraintTrackingWorker).x);
                o58VarA.getClass();
                b68 b68VarB = o58VarA.c.B();
                String string = ((jt3) constraintTrackingWorker).y.a.toString();
                string.getClass();
                y58 y58VarH = b68VarB.h(string);
                if (y58VarH == null) {
                    ol6 ol6Var3 = constraintTrackingWorker.E;
                    ol6Var3.getClass();
                    String str2 = nr0.a;
                    ol6Var3.i(new ft3());
                    return;
                }
                r57 r57Var = o58VarA.j;
                r57Var.getClass();
                ki7 ki7Var = new ki7(r57Var);
                hv0 hv0Var = (hv0) o58VarA.d.y;
                hv0Var.getClass();
                constraintTrackingWorker.E.h(new ta(12, h58.a(ki7Var, y58VarH, hv0Var, constraintTrackingWorker)), new af8(9));
                if (!ki7Var.a(y58VarH)) {
                    fa2VarM.a(nr0.a, "Constraints not met for delegate " + str + ". Requesting retry.");
                    ol6 ol6Var4 = constraintTrackingWorker.E;
                    ol6Var4.getClass();
                    ol6Var4.i(new gt3());
                    return;
                }
                fa2VarM.a(nr0.a, "Constraints met for delegate ".concat(str));
                try {
                    jt3 jt3Var = constraintTrackingWorker.F;
                    jt3Var.getClass();
                    ol6 ol6VarD = jt3Var.d();
                    ol6VarD.getClass();
                    ol6VarD.h(new e(constraintTrackingWorker, 15, ol6VarD), ((jt3) constraintTrackingWorker).y.c);
                    return;
                } catch (Throwable th2) {
                    String str3 = nr0.a;
                    String strJ = dr0.j("Delegated worker ", str, " threw exception in startWork.");
                    if (fa2VarM.x <= 3) {
                        Log.d(str3, strJ, th2);
                    }
                    synchronized (constraintTrackingWorker.C) {
                        try {
                            if (!constraintTrackingWorker.D) {
                                ol6 ol6Var5 = constraintTrackingWorker.E;
                                ol6Var5.getClass();
                                ol6Var5.i(new ft3());
                                return;
                            } else {
                                fa2VarM.a(str3, "Constraints were unmet, Retrying.");
                                ol6 ol6Var6 = constraintTrackingWorker.E;
                                ol6Var6.getClass();
                                ol6Var6.i(new gt3());
                                return;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            case 12:
                ((yb3) obj).i(null);
                return;
            case 13:
                CoroutineWorker coroutineWorker = (CoroutineWorker) obj;
                if (coroutineWorker.C.x instanceof w1) {
                    coroutineWorker.B.i(null);
                    return;
                }
                return;
            case 14:
                y61 y61Var = (y61) obj;
                y61Var.W(y61Var.R(), 1028, new u61(7));
                y61Var.C.d();
                return;
            case 15:
                f71 f71Var = (f71) obj;
                if (f71Var.a0 >= 300000) {
                    ((i44) f71Var.n.y).q1 = true;
                    f71Var.a0 = 0L;
                    return;
                }
                return;
            case 16:
                j81 j81Var = (j81) obj;
                if (j81Var.z) {
                    return;
                }
                tm1 tm1Var = j81Var.y;
                if (tm1Var != null) {
                    tm1Var.c(j81Var.x);
                }
                j81Var.A.n.remove(j81Var);
                j81Var.z = true;
                return;
            case 17:
                ((h81) obj).c(null);
                return;
            case 18:
                pj2 pj2Var = (pj2) ((yx5) obj).x;
                if (pj2Var != null) {
                    pj2Var.invoke();
                    return;
                }
                return;
            case 19:
                zg2.a(4, (ArrayList) obj);
                return;
            case 20:
                gb1 gb1Var = (gb1) obj;
                if (kg2.L(2)) {
                    Log.v("FragmentManager", "Transition for all operations has completed");
                }
                Iterator it = gb1Var.c.iterator();
                while (it.hasNext()) {
                    ((ut6) ((ko8) ((hb1) it.next())).y).c(gb1Var);
                }
                return;
            case 21:
                ((ob1) obj).d(false);
                return;
            case 22:
                ((kc1) obj).h.d();
                return;
            case 23:
                DevLoadingModule.b((DevLoadingModule) obj);
                return;
            case 24:
                DevMenuModule.a((DevMenuModule) obj);
                return;
            case 25:
                DevSettingsModule.a((DevSettingsModule) obj);
                return;
            case 26:
                DeviceEventManagerModule.a((u81) obj);
                return;
            case 27:
                DomWebView.a((DomWebView) obj);
                return;
            case 28:
                ((f21) obj).y = false;
                return;
            default:
                tn1 tn1Var = (tn1) obj;
                boolean zIsPopupShowing = tn1Var.h.isPopupShowing();
                tn1Var.s(zIsPopupShowing);
                tn1Var.m = zIsPopupShowing;
                return;
        }
    }
}
