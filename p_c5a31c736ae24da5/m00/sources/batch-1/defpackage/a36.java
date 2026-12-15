package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bumptech.glide.a;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a36 implements Handler.Callback {
    public static final ph4 A = new ph4(5);
    public volatile z26 x;
    public final ni2 y;
    public final d68 z = new d68(A);

    public a36() {
        this.y = (yq2.f && yq2.e) ? new ba2() : new uo4(22);
    }

    public static Activity a(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public final z26 b(Context context) {
        if (context == null) {
            p70.s("You cannot start a load on a null Context");
            return null;
        }
        if (Looper.myLooper() == Looper.getMainLooper() && !(context instanceof Application)) {
            if (context instanceof xf2) {
                xf2 xf2Var = (xf2) context;
                if (!(Looper.myLooper() == Looper.getMainLooper())) {
                    return b(xf2Var.getApplicationContext());
                }
                if (xf2Var.isDestroyed()) {
                    p70.s("You cannot start a load for a destroyed activity");
                    return null;
                }
                this.y.a(xf2Var);
                Activity activityA = a(xf2Var);
                boolean z = activityA == null || !activityA.isFinishing();
                a aVarA = a.a(xf2Var.getApplicationContext());
                d68 d68Var = this.z;
                ir3 ir3Var = xf2Var.x;
                lg2 lg2VarO = xf2Var.o();
                d68Var.getClass();
                hl0.g();
                hl0.g();
                z26 z26Var = (z26) ((HashMap) d68Var.y).get(ir3Var);
                if (z26Var != null) {
                    return z26Var;
                }
                dr3 dr3Var = new dr3(ir3Var);
                ph4 ph4Var = (ph4) d68Var.z;
                lp1 lp1Var = new lp1(d68Var, lg2VarO);
                ph4Var.getClass();
                z26 z26Var2 = new z26(aVarA, dr3Var, lp1Var, xf2Var);
                ((HashMap) d68Var.y).put(ir3Var, z26Var2);
                dr3Var.b(new jr3(d68Var, ir3Var));
                if (z) {
                    z26Var2.l();
                }
                return z26Var2;
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return b(contextWrapper.getBaseContext());
                }
            }
        }
        if (this.x == null) {
            synchronized (this) {
                try {
                    if (this.x == null) {
                        this.x = new z26(a.a(context.getApplicationContext()), new pr2(14), new so4(23), context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.x;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        return false;
    }
}
