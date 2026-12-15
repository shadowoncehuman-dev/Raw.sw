package defpackage;

import java.lang.ref.SoftReference;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ir4 extends p50 {
    public LinkedList d;

    @Override // defpackage.p50
    public final void a(Object obj) {
        hr4 hr4Var = (hr4) this.d.poll();
        if (hr4Var == null) {
            hr4Var = new hr4();
            hr4Var.a = null;
            hr4Var.b = null;
            hr4Var.c = null;
        }
        hr4Var.a = new SoftReference(obj);
        hr4Var.b = new SoftReference(obj);
        hr4Var.c = new SoftReference(obj);
        this.b.add(hr4Var);
    }

    @Override // defpackage.p50
    public final Object b() {
        hr4 hr4Var = (hr4) this.b.poll();
        hr4Var.getClass();
        SoftReference softReference = hr4Var.a;
        Object obj = softReference == null ? null : softReference.get();
        SoftReference softReference2 = hr4Var.a;
        if (softReference2 != null) {
            softReference2.clear();
            hr4Var.a = null;
        }
        SoftReference softReference3 = hr4Var.b;
        if (softReference3 != null) {
            softReference3.clear();
            hr4Var.b = null;
        }
        SoftReference softReference4 = hr4Var.c;
        if (softReference4 != null) {
            softReference4.clear();
            hr4Var.c = null;
        }
        this.d.add(hr4Var);
        return obj;
    }
}
