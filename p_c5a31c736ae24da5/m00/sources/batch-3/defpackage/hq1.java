package defpackage;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hq1 extends g07 {
    public final /* synthetic */ g07 e;
    public final /* synthetic */ ThreadPoolExecutor f;

    public hq1(g07 g07Var, ThreadPoolExecutor threadPoolExecutor) {
        this.e = g07Var;
        this.f = threadPoolExecutor;
    }

    public final void v(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f;
        try {
            this.e.v(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    public final void w(r57 r57Var) {
        ThreadPoolExecutor threadPoolExecutor = this.f;
        try {
            this.e.w(r57Var);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
