package defpackage;

import io.sentry.util.b;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class av extends ac3 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater H = AtomicReferenceFieldUpdater.newUpdater(av.class, Object.class, "_disposer$volatile");
    public static final /* synthetic */ long I = b.a.objectFieldOffset(av.class.getDeclaredField("_disposer$volatile"));
    public final xc0 E;
    public ck1 F;
    public final /* synthetic */ cv G;
    private volatile /* synthetic */ Object _disposer$volatile;

    public av(cv cvVar, xc0 xc0Var) {
        this.G = cvVar;
        this.E = xc0Var;
    }

    @Override // defpackage.ac3
    public final boolean r() {
        return false;
    }

    @Override // defpackage.ac3
    public final void s(Throwable th) {
        xc0 xc0Var = this.E;
        if (th != null) {
            ic3 ic3VarG = xc0Var.G(new fn0(th, false), null);
            if (ic3VarG != null) {
                xc0Var.l(ic3VarG);
                bv bvVarT = t();
                if (bvVarT != null) {
                    bvVarT.a();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = cv.b;
        cv cvVar = this.G;
        if (atomicIntegerFieldUpdater.decrementAndGet(cvVar) == 0) {
            lc1[] lc1VarArr = cvVar.a;
            ArrayList arrayList = new ArrayList(lc1VarArr.length);
            for (lc1 lc1Var : lc1VarArr) {
                arrayList.add(lc1Var.q());
            }
            xc0Var.resumeWith(arrayList);
        }
    }

    public final bv t() {
        H.getClass();
        return (bv) b.a.getObjectVolatile(this, I);
    }

    public final void u(bv bvVar) {
        H.getClass();
        b.a.putObjectVolatile(this, I, bvVar);
    }
}
