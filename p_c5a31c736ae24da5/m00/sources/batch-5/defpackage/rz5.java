package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rz5 {
    public final String a;
    public final Field b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final /* synthetic */ Method f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ rg7 h;
    public final /* synthetic */ vp2 i;
    public final /* synthetic */ li7 j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ boolean l;

    public rz5(String str, Field field, boolean z, boolean z2, Method method, boolean z3, rg7 rg7Var, vp2 vp2Var, li7 li7Var, boolean z4, boolean z5) {
        this.f = method;
        this.g = z3;
        this.h = rg7Var;
        this.i = vp2Var;
        this.j = li7Var;
        this.k = z4;
        this.l = z5;
        this.a = str;
        this.b = field;
        this.c = field.getName();
        this.d = z;
        this.e = z2;
    }

    public final void a(df3 df3Var, Object obj) throws IllegalAccessException {
        Object objInvoke;
        if (this.d) {
            Method method = this.f;
            if (method != null) {
                try {
                    objInvoke = method.invoke(obj, null);
                } catch (InvocationTargetException e) {
                    throw new wd3(dr0.j("Accessor ", nz5.d(method, false), " threw exception"), e.getCause());
                }
            } else {
                objInvoke = this.b.get(obj);
            }
            if (objInvoke == obj) {
                return;
            }
            df3Var.p(this.a);
            boolean z = this.g;
            rg7 r14Var = this.h;
            if (!z) {
                r14Var = new r14(this.i, r14Var, this.j.b);
            }
            r14Var.b(df3Var, objInvoke);
        }
    }
}
