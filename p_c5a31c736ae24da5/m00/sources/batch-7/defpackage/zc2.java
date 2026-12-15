package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zc2 implements eq1 {
    public final Object A = new Object();
    public Handler B;
    public ThreadPoolExecutor C;
    public ThreadPoolExecutor D;
    public g07 E;
    public final Context x;
    public final yc2 y;
    public final pr2 z;

    public zc2(Context context, yc2 yc2Var) {
        qj8.e(context, "Context cannot be null");
        this.x = context.getApplicationContext();
        this.y = yc2Var;
        this.z = ad2.d;
    }

    public final void a(g07 g07Var) {
        synchronized (this.A) {
            this.E = g07Var;
        }
        synchronized (this.A) {
            try {
                if (this.E == null) {
                    return;
                }
                if (this.C == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ap0("emojiCompat", 0));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.D = threadPoolExecutor;
                    this.C = threadPoolExecutor;
                }
                this.C.execute(new lt1(7, this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.A) {
            try {
                this.E = null;
                Handler handler = this.B;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.B = null;
                ThreadPoolExecutor threadPoolExecutor = this.D;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.C = null;
                this.D = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final qd2 c() {
        try {
            pr2 pr2Var = this.z;
            Context context = this.x;
            yc2 yc2Var = this.y;
            pr2Var.getClass();
            ArrayList arrayList = new ArrayList(1);
            Object obj = new Object[]{yc2Var}[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            dc1 dc1VarA = xc2.a(context, Collections.unmodifiableList(arrayList));
            int i = dc1VarA.a;
            if (i != 0) {
                of7.n(bv0.g("fetchFonts failed (", i, ")"));
                return null;
            }
            qd2[] qd2VarArr = (qd2[]) dc1VarA.b.get(0);
            if (qd2VarArr != null && qd2VarArr.length != 0) {
                return qd2VarArr[0];
            }
            of7.n("fetchFonts failed (empty result)");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            a66.h("provider not found", e);
            return null;
        }
    }
}
