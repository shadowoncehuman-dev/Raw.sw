package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xf7 {
    public static final String[] k = {"INSERT", "UPDATE", "DELETE"};
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public xf7(e66 e66Var, HashMap map, HashMap map2, String[] strArr, boolean z, d70 d70Var) {
        String lowerCase;
        this.b = e66Var;
        this.c = map;
        this.a = z;
        this.d = d70Var;
        this.i = new AtomicBoolean(false);
        this.j = new vm5(5);
        this.e = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            lowerCase2.getClass();
            ((LinkedHashMap) this.e).put(lowerCase2, Integer.valueOf(i));
            String str2 = (String) ((HashMap) this.c).get(strArr[i]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i] = lowerCase2;
        }
        this.f = strArr2;
        for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = str3.toLowerCase(locale2);
            lowerCase3.getClass();
            if (((LinkedHashMap) this.e).containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                lowerCase4.getClass();
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.e;
                linkedHashMap.put(lowerCase4, x14.S(linkedHashMap, lowerCase3));
            }
        }
        this.g = new hv4(((String[]) this.f).length);
        this.h = new jm4(((String[]) this.f).length);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static final Object a(xf7 xf7Var, t85 t85Var, tt0 tt0Var) {
        qf7 qf7Var;
        if (tt0Var instanceof qf7) {
            qf7Var = (qf7) tt0Var;
            int i = qf7Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                qf7Var.A = i - Integer.MIN_VALUE;
            } else {
                qf7Var = new qf7(xf7Var, tt0Var);
            }
        } else {
            qf7Var = new qf7(xf7Var, tt0Var);
        }
        Object objC = qf7Var.y;
        int i2 = qf7Var.A;
        ov0 ov0Var = ov0.x;
        if (i2 == 0) {
            tn2.C(objC);
            kj6 kj6Var = new kj6(10);
            qf7Var.x = t85Var;
            qf7Var.A = 1;
            objC = t85Var.c("SELECT * FROM room_table_modification_log WHERE invalidated = 1", kj6Var, qf7Var);
            if (objC != ov0Var) {
            }
            return ov0Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Set set = (Set) qf7Var.x;
            tn2.C(objC);
            return set;
        }
        t85Var = (t85) qf7Var.x;
        tn2.C(objC);
        Set set2 = (Set) objC;
        if (!set2.isEmpty()) {
            qf7Var.x = set2;
            qf7Var.A = 2;
            if (lq7.x(t85Var, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", qf7Var) == ov0Var) {
                return ov0Var;
            }
        }
        return set2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [e66] */
    /* JADX WARN: Type inference failed for: r0v7, types: [d74] */
    /* JADX WARN: Type inference failed for: r0v9 */
    public static final Object b(xf7 xf7Var, tt0 tt0Var) throws Throwable {
        rf7 rf7Var;
        Throwable th;
        Object objH;
        int[] iArr;
        d74 d74Var = (e66) xf7Var.b;
        if (tt0Var instanceof rf7) {
            rf7Var = (rf7) tt0Var;
            int i = rf7Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                rf7Var.A = i - Integer.MIN_VALUE;
            } else {
                rf7Var = new rf7(xf7Var, tt0Var);
            }
        } else {
            rf7Var = new rf7(xf7Var, tt0Var);
        }
        Object obj = rf7Var.y;
        int i2 = rf7Var.A;
        try {
            if (i2 == 0) {
                tn2.C(obj);
                d74 d74Var2 = ((e66) d74Var).g;
                boolean zW = d74Var2.w();
                ir1 ir1Var = ir1.x;
                if (!zW) {
                    return ir1Var;
                }
                try {
                    if (!((AtomicBoolean) xf7Var.i).compareAndSet(true, false)) {
                        d74Var2.f0();
                        return ir1Var;
                    }
                    if (!((Boolean) ((pj2) xf7Var.j).invoke()).booleanValue()) {
                        d74Var2.f0();
                        return ir1Var;
                    }
                    sf7 sf7Var = new sf7(xf7Var, null, 1);
                    rf7Var.x = d74Var2;
                    rf7Var.A = 1;
                    Object objV = d74Var.v(false, sf7Var, rf7Var);
                    ov0 ov0Var = ov0.x;
                    if (objV == ov0Var) {
                        return ov0Var;
                    }
                    d74Var = d74Var2;
                    obj = objV;
                } catch (Throwable th2) {
                    th = th2;
                    d74Var = d74Var2;
                    d74Var.f0();
                    throw th;
                }
            } else {
                if (i2 != 1) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d74 d74Var3 = rf7Var.x;
                tn2.C(obj);
                d74Var = d74Var3;
            }
            Set set = (Set) obj;
            if (!set.isEmpty()) {
                jm4 jm4Var = (jm4) xf7Var.h;
                jm4Var.getClass();
                if (!set.isEmpty()) {
                    pz6 pz6Var = (pz6) jm4Var.y;
                    do {
                        objH = pz6Var.h();
                        int[] iArr2 = (int[]) objH;
                        int length = iArr2.length;
                        iArr = new int[length];
                        for (int i3 = 0; i3 < length; i3++) {
                            iArr[i3] = set.contains(Integer.valueOf(i3)) ? iArr2[i3] + 1 : iArr2[i3];
                        }
                        ic3 ic3Var = sn2.b;
                        if (objH == null) {
                            objH = ic3Var;
                        }
                    } while (!pz6Var.i(objH, iArr));
                }
                ((d70) xf7Var.d).invoke(set);
            }
            d74Var.f0();
            return set;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008e */
    /* JADX WARN: Code duplicated, block: B:23:0x0094 */
    /* JADX WARN: Code duplicated, block: B:24:0x0097 */
    /* JADX WARN: Code duplicated, block: B:29:0x00e2 */
    /* JADX WARN: Code duplicated, block: B:7:0x001e */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0078, code lost:
    
        if (lq7.x(r1, r3, r4) == r8) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00da, code lost:
    
        if (lq7.x(r11, r3, r4) == r8) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00dc, code lost:
    
        return r8;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00da -> B:28:0x00dd). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(defpackage.xf7 r17, ce7 r18, int r19, tt0 r20) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf7.c(xf7, ce7, int, tt0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0051 */
    /* JADX WARN: Code duplicated, block: B:18:0x0085 */
    /* JADX WARN: Code duplicated, block: B:7:0x0016 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0083 -> B:19:0x0086). Please report as a decompilation issue!!! */
    /*  JADX ERROR: oOooOO00oo0 in pass: RegionMakerVisitor
        ooo0oOOo0o0Oo.oOooOO00oo0: Regions stack size limit reached
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:52)
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:9)
        */
    public static final java.lang.Object d(defpackage.xf7 r7, ce7 r8, int r9, tt0 r10) {
        /*
            r7.getClass()
            boolean r0 = r10 instanceof defpackage.uf7
            if (r0 == 0) goto L16
            r0 = r10
            uf7 r0 = (defpackage.uf7) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.E = r1
            goto L1b
        L16:
            uf7 r0 = new uf7
            r0.<init>(r7, r10)
        L1b:
            java.lang.Object r10 = r0.C
            int r1 = r0.E
            r2 = 1
            if (r1 == 0) goto L3b
            if (r1 != r2) goto L34
            int r7 = r0.B
            int r8 = r0.A
            java.lang.String[] r9 = r0.z
            java.lang.String r1 = r0.y
            t85 r3 = r0.x
            tn2.C(r10)
            r10 = r9
            r9 = r3
            goto L86
        L34:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            a66.m(r7)
            r7 = 0
            return r7
        L3b:
            tn2.C(r10)
            java.lang.Object r7 = r7.f
            java.lang.String[] r7 = (java.lang.String[]) r7
            r7 = r7[r9]
            java.lang.String[] r9 = defpackage.xf7.k
            r10 = 0
            r1 = 3
            r6 = r1
            r1 = r7
            r7 = r6
            r6 = r9
            r9 = r8
            r8 = r10
            r10 = r6
        L4f:
            if (r8 >= r7) goto L88
            r3 = r10[r8]
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "room_table_modification_trigger_"
            r4.<init>(r5)
            r4.append(r1)
            r5 = 95
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.String r4 = "DROP TRIGGER IF EXISTS `"
            r5 = 96
            java.lang.String r3 = d37.i(r5, r4, r3)
            r0.x = r9
            r0.y = r1
            r0.z = r10
            r0.A = r8
            r0.B = r7
            r0.E = r2
            java.lang.Object r3 = lq7.x(r9, r3, r0)
            ov0 r4 = ov0.x
            if (r3 != r4) goto L86
            return r4
        L86:
            int r8 = r8 + r2
            goto L4f
        L88:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf7.d(xf7, ce7, int, tt0):java.lang.Object");
    }

    public void e(co coVar) {
        if (!this.a || coVar.equals((co) this.h)) {
            return;
        }
        this.h = coVar;
        ks ksVar = (ks) ((js) this.c).y;
        ksVar.f();
        co coVar2 = ksVar.g;
        if (coVar2 == null || coVar.equals(coVar2)) {
            return;
        }
        ksVar.g = coVar;
        pt3 pt3Var = ksVar.e;
        if (pt3Var != null) {
            pt3Var.f(-1, new p70(21));
        }
    }

    public void f(pj2 pj2Var, pj2 pj2Var2) {
        pj2Var.getClass();
        pj2Var2.getClass();
        if (((AtomicBoolean) this.i).compareAndSet(false, true)) {
            pj2Var.invoke();
            nt0 nt0Var = ((e66) this.b).a;
            if (nt0Var != null) {
                qj8.q(nt0Var, new jv0("Room Invalidation Tracker Refresh"), null, new mp6(this, pj2Var2, null, 3), 2);
            } else {
                t73.J("coroutineScope");
                throw null;
            }
        }
    }

    public void g() {
        ie2 ie2Var = (ie2) this.b;
        boolean z = this.a;
        re2 re2Var = re2.x;
        if (z) {
            if (((re2) this.g) != re2Var) {
                return;
            }
            this.g = re2.A;
            me2 me2Var = (me2) this.f;
            if (me2Var != null) {
                me2Var.c();
            }
            ie2Var.setOnShowListener(new pe2(this));
            ie2Var.show();
            return;
        }
        final View view = (View) this.c;
        if (((re2) this.g) != re2.z) {
            return;
        }
        re2 re2Var2 = re2.y;
        this.g = re2Var2;
        me2 me2Var2 = (me2) this.f;
        if (me2Var2 != null) {
            me2Var2.d();
        }
        if (view == null || BottomSheetBehavior.E(view).O == 5) {
            ie2Var.dismiss();
            if (((re2) this.g) == re2Var2) {
                this.g = re2Var;
                me2 me2Var3 = (me2) this.f;
                if (me2Var3 != null) {
                    me2Var3.a();
                }
                g();
                return;
            }
            return;
        }
        AnimatorSet animatorSet = (AnimatorSet) this.i;
        final int i = 1;
        boolean z2 = animatorSet != null && animatorSet.isRunning();
        AnimatorSet animatorSet2 = (AnimatorSet) this.i;
        if (animatorSet2 != null) {
            animatorSet2.removeAllListeners();
        }
        AnimatorSet animatorSet3 = (AnimatorSet) this.i;
        if (animatorSet3 != null) {
            animatorSet3.cancel();
        }
        ((wq6) this.d).x = true;
        final k66 k66Var = (k66) this.h;
        k66Var.getClass();
        float translationY = z2 ? view.getTranslationY() : 0.0f;
        float alpha = z2 ? ((uh1) ((wq6) k66Var.x).z).getAlpha() : 0.3f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(translationY, view.getHeight());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: xd2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i2 = i;
                View view2 = view;
                switch (i2) {
                    case 0:
                        valueAnimator.getClass();
                        Object animatedValue = valueAnimator.getAnimatedValue();
                        animatedValue.getClass();
                        view2.setTranslationY(((Float) animatedValue).floatValue());
                        break;
                    default:
                        valueAnimator.getClass();
                        Object animatedValue2 = valueAnimator.getAnimatedValue();
                        animatedValue2.getClass();
                        view2.setTranslationY(((Float) animatedValue2).floatValue());
                        break;
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(alpha, 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: yd2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i2 = i;
                k66 k66Var2 = k66Var;
                switch (i2) {
                    case 0:
                        valueAnimator.getClass();
                        wq6 wq6Var = (wq6) k66Var2.x;
                        Object animatedValue = valueAnimator.getAnimatedValue();
                        animatedValue.getClass();
                        ((uh1) wq6Var.z).setAlpha(((Float) animatedValue).floatValue());
                        break;
                    default:
                        valueAnimator.getClass();
                        wq6 wq6Var2 = (wq6) k66Var2.x;
                        Object animatedValue2 = valueAnimator.getAnimatedValue();
                        animatedValue2.getClass();
                        ((uh1) wq6Var2.z).setAlpha(((Float) animatedValue2).floatValue());
                        break;
                }
            }
        });
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new qe2(this, animatorSet4, 1));
        animatorSet4.start();
        this.i = animatorSet4;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017 */
    public Object h(tt0 tt0Var) throws Throwable {
        vf7 vf7Var;
        Throwable th;
        d74 d74Var;
        e66 e66Var = (e66) this.b;
        if (tt0Var instanceof vf7) {
            vf7Var = (vf7) tt0Var;
            int i = vf7Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                vf7Var.A = i - Integer.MIN_VALUE;
            } else {
                vf7Var = new vf7(this, tt0Var);
            }
        } else {
            vf7Var = new vf7(this, tt0Var);
        }
        Object obj = vf7Var.y;
        int i2 = vf7Var.A;
        rt0 rt0Var = null;
        if (i2 == 0) {
            tn2.C(obj);
            d74 d74Var2 = e66Var.g;
            if (d74Var2.w()) {
                try {
                    xl xlVar = new xl(17, rt0Var, this);
                    vf7Var.x = d74Var2;
                    vf7Var.A = 1;
                    Object objV = e66Var.v(false, xlVar, vf7Var);
                    ov0 ov0Var = ov0.x;
                    if (objV == ov0Var) {
                        return ov0Var;
                    }
                    d74Var = d74Var2;
                    d74Var.f0();
                } catch (Throwable th2) {
                    th = th2;
                    d74Var = d74Var2;
                    d74Var.f0();
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d74Var = vf7Var.x;
            try {
                tn2.C(obj);
                d74Var.f0();
            } catch (Throwable th3) {
                th = th3;
                d74Var.f0();
                throw th;
            }
        }
        return Unit.INSTANCE;
    }

    public xf7(Context context, js jsVar, yn ynVar, AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = jsVar;
        this.j = ynVar;
        this.i = audioDeviceInfo;
        String str = sq7.a;
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper, null);
        this.d = handler;
        this.e = new eo(this);
        this.f = new mf(1, this);
        co coVar = co.c;
        String str2 = Build.MANUFACTURER;
        Uri uriFor = (str2.equals("Amazon") || str2.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.g = uriFor != null ? new fo(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    public xf7(ie2 ie2Var, FrameLayout frameLayout, wq6 wq6Var, jd jdVar) {
        this.b = ie2Var;
        this.c = frameLayout;
        this.d = wq6Var;
        this.e = jdVar;
        this.g = re2.x;
        this.h = new k66(wq6Var);
        this.j = new t58(18, ie2Var, wq6Var, new jd(23, this), false);
    }
}
