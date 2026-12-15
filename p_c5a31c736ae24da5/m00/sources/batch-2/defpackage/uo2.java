package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.gms.common.api.GoogleApiActivity;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class uo2 {
    public final Context a;
    public final String b;
    public final s58 c;
    public final td d;
    public final de e;
    public final Looper f;
    public final int g;
    public final f88 h;
    public final o71 i;
    public final zo2 j;

    public uo2(Context context, Activity activity, s58 s58Var, td tdVar, to2 to2Var) {
        lq7.m(context, "Null context is not permitted.");
        lq7.m(s58Var, "Api must not be null.");
        lq7.m(to2Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        lq7.m(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        String strM = Build.VERSION.SDK_INT >= 30 ? m5.m(context) : null;
        this.b = strM;
        this.c = s58Var;
        this.d = tdVar;
        this.f = to2Var.b;
        de deVar = new de(s58Var, tdVar, strM);
        this.e = deVar;
        this.h = new f88(this);
        zo2 zo2VarF = zo2.f(applicationContext);
        this.j = zo2VarF;
        this.g = zo2VarF.E.getAndIncrement();
        this.i = to2Var.a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            cr3 cr3VarB = h98.b(activity);
            a88 a88Var = (a88) cr3VarB.f("ConnectionlessLifecycleHelper", a88.class);
            if (a88Var == null) {
                int i = vo2.c;
                a88Var = new a88(cr3VarB, zo2VarF);
            }
            a88Var.C.add(deVar);
            zo2VarF.a(a88Var);
        }
        nm5 nm5Var = zo2VarF.K;
        nm5Var.sendMessage(nm5Var.obtainMessage(7, this));
    }

    public final n21 a() {
        n21 n21Var = new n21();
        Set set = Collections.EMPTY_SET;
        if (((tk) n21Var.x) == null) {
            n21Var.x = new tk(0);
        }
        ((tk) n21Var.x).addAll(set);
        Context context = this.a;
        n21Var.z = context.getClass().getName();
        n21Var.y = context.getPackageName();
        return n21Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0059 */
    public final or8 b(int i, f40 f40Var) {
        k88 k88Var;
        t77 t77Var = new t77();
        or8 or8Var = t77Var.a;
        o71 o71Var = this.i;
        zo2 zo2Var = this.j;
        nm5 nm5Var = zo2Var.K;
        int i2 = f40Var.b;
        if (i2 != 0) {
            de deVar = this.e;
            if (zo2Var.b()) {
                l66 l66Var = (l66) k66.r().x;
                boolean z = true;
                if (l66Var != null) {
                    if (l66Var.y) {
                        boolean z2 = l66Var.z;
                        d88 d88Var = (d88) zo2Var.G.get(deVar);
                        if (d88Var != null) {
                            Object obj = d88Var.h;
                            if (obj instanceof ox) {
                                ox oxVar = (ox) obj;
                                if (oxVar.S == null || oxVar.c()) {
                                    z = z2;
                                } else {
                                    cq0 cq0VarA = k88.a(d88Var, oxVar, i2);
                                    if (cq0VarA != null) {
                                        d88Var.r++;
                                        z = cq0VarA.z;
                                    }
                                }
                            }
                        } else {
                            z = z2;
                        }
                    }
                    k88Var = null;
                }
                k88Var = new k88(zo2Var, i2, deVar, z ? System.currentTimeMillis() : 0L, z ? SystemClock.elapsedRealtime() : 0L);
            } else {
                k88Var = null;
            }
            if (k88Var != null) {
                nm5Var.getClass();
                or8Var.a(new na(nm5Var, 5), k88Var);
            }
        }
        nm5Var.sendMessage(nm5Var.obtainMessage(4, new m88(new u88(i, f40Var, t77Var, o71Var), zo2Var.F.get(), this)));
        return or8Var;
    }
}
