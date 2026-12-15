package defpackage;

import java.util.HashMap;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class oi1 implements st0 {
    public final /* synthetic */ vi1 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ ky c;
    public final /* synthetic */ xb5 d;
    public final /* synthetic */ ax e;
    public final /* synthetic */ pi1 f;

    public oi1(pi1 pi1Var, vi1 vi1Var, String str, qp6 qp6Var, ky kyVar, xb5 xb5Var, ax axVar) {
        this.f = pi1Var;
        this.a = vi1Var;
        this.b = str;
        this.c = kyVar;
        this.d = xb5Var;
        this.e = axVar;
    }

    public final void a(s77 s77Var) {
        boolean z;
        Object obj;
        pi1 pi1Var = this.f;
        ax axVar = this.e;
        xb5 xb5Var = this.d;
        ky kyVar = this.c;
        vi1 vi1Var = this.a;
        String str = this.b;
        if (str != null) {
        }
        if (str != null) {
            kyVar.h(str, "disk_cache_id");
        }
        synchronized (s77Var.a) {
            z = s77Var.c;
        }
        if (z || (s77Var.d() && (s77Var.c() instanceof CancellationException))) {
            xb5Var.d(kyVar, "DiskCacheProducer");
            axVar.a();
            return;
        }
        if (s77Var.d()) {
            xb5Var.e(kyVar, "DiskCacheProducer", s77Var.c(), null);
            ((pi1) pi1Var.d).b(axVar, kyVar);
            return;
        }
        synchronized (s77Var.a) {
            obj = s77Var.d;
        }
        or1 or1Var = (or1) obj;
        d23 d23Var = kyVar.a;
        if (or1Var == null) {
            xb5Var.g(kyVar, "DiskCacheProducer", pi1.c(xb5Var, kyVar, false, or1Var == null ? 0 : or1Var.B()));
            ((pi1) pi1Var.d).b(axVar, kyVar);
            return;
        }
        HashMap map = or1Var.I;
        d23Var.getClass();
        xb5Var.g(kyVar, "DiskCacheProducer", pi1.c(xb5Var, kyVar, true, or1Var.B()));
        xb5Var.h(kyVar, "DiskCacheProducer", true);
        kyVar.j("disk", "default");
        String str2 = (String) map.get("origin_sub");
        if (str2 != null) {
            kyVar.h(str2, "origin_sub");
        }
        kyVar.h(Integer.valueOf(or1Var.B()), "encoded_size");
        or1Var.m0();
        kyVar.h(Integer.valueOf(or1Var.B), "encoded_width");
        or1Var.m0();
        kyVar.h(Integer.valueOf(or1Var.C), "encoded_height");
        kyVar.h(map.get("smart_query"), "smart_query");
        axVar.g(1.0f);
        axVar.e(1, or1Var);
        or1Var.close();
    }
}
