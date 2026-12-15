package defpackage;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class rx7 {
    public final String a;
    public final String b;
    public final Method c;
    public final Integer d;

    public rx7(ls5 ls5Var, String str, Method method) {
        ls5Var.getClass();
        method.getClass();
        this.a = ls5Var.name();
        this.b = "__default_type__".equals(ls5Var.customType()) ? str : ls5Var.customType();
        this.c = method;
        this.d = null;
    }

    public abstract Object a(Object obj, Context context);

    public rx7(ms5 ms5Var, String str, Method method, int i) {
        this.a = ms5Var.names()[i];
        this.b = "__default_type__".equals(ms5Var.customType()) ? str : ms5Var.customType();
        this.c = method;
        this.d = Integer.valueOf(i);
    }
}
