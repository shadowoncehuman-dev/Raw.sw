package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g68 {
    public static final String a = fa2.r("WorkerFactory");

    public static jt3 a(Context context, String str, WorkerParameters workerParameters) {
        Class clsAsSubclass;
        jt3 jt3Var;
        String str2 = a;
        try {
            clsAsSubclass = Class.forName(str).asSubclass(jt3.class);
        } catch (Throwable th) {
            fa2.m().l(str2, "Invalid class: " + str, th);
            clsAsSubclass = null;
        }
        if (clsAsSubclass != null) {
            try {
                jt3Var = (jt3) clsAsSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
            } catch (Throwable th2) {
                fa2.m().l(str2, "Could not instantiate " + str, th2);
                jt3Var = null;
            }
        } else {
            jt3Var = null;
        }
        if (jt3Var == null || !jt3Var.A) {
            return jt3Var;
        }
        a66.m(dr0.k("WorkerFactory (", g68.class.getName(), ") returned an instance of a ListenableWorker (", str, ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker."));
        return null;
    }
}
