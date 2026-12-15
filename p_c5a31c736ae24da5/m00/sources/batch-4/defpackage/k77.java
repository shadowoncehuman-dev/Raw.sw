package defpackage;

import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class k77 implements pt0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k77(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final Object a(o77 o77Var) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                pt0 pt0Var = (pt0) obj;
                o77 o77Var2 = o77.g;
                if (!o77Var.e()) {
                    return o77Var.f() ? ra4.w(o77Var.c()) : o77Var.a(pt0Var, xq7.b);
                }
                o77 o77Var3 = o77.j;
                o77Var3.getClass();
                return o77Var3;
            case 1:
                pt0 pt0Var2 = (pt0) obj;
                o77 o77Var4 = o77.g;
                if (!o77Var.e()) {
                    return o77Var.f() ? ra4.w(o77Var.c()) : o77Var.b(pt0Var2, xq7.b);
                }
                o77 o77Var5 = o77.j;
                o77Var5.getClass();
                return o77Var5;
            default:
                AtomicInteger atomicInteger = ReactHostImpl.y;
                o77 o77Var6 = o77.g;
                return ra4.w((Exception) obj);
        }
    }
}
