package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ja7 extends ad1 {
    public final /* synthetic */ ka7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja7(ka7 ka7Var, ax axVar) {
        super(axVar);
        this.c = ka7Var;
    }

    public final void b() {
        ((ad1) this).b.a();
        j();
    }

    public final void d(Throwable th) {
        ((ad1) this).b.c(th);
        j();
    }

    public final void f(int i, Object obj) {
        ((ad1) this).b.e(i, obj);
        if ((i & 1) == 1) {
            j();
        }
    }

    public final void j() {
        Pair pair;
        synchronized (this.c) {
            try {
                pair = (Pair) this.c.c.poll();
                if (pair == null) {
                    this.c.b--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (pair != null) {
            this.c.d.execute(new jl2(this, pair, 23, false));
        }
    }
}
