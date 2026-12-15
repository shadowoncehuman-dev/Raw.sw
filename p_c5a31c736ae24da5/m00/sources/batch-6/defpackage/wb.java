package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.facebook.common.time.RealtimeSinceBootClock;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wb {
    public long a;
    public boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public wb(Context context, le8 le8Var, Long l) {
        this.b = true;
        lq7.l(context);
        Context applicationContext = context.getApplicationContext();
        lq7.l(applicationContext);
        this.c = applicationContext;
        this.f = l;
        if (le8Var != null) {
            this.e = le8Var;
            this.b = le8Var.z;
            this.a = le8Var.y;
            this.g = le8Var.B;
            Bundle bundle = le8Var.A;
            if (bundle != null) {
                this.d = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }

    public void a() {
        ((a10) this.c).a();
    }

    public int b() {
        return ((a10) this.c).c.p();
    }

    public int c(int i) {
        return ((ib) ((a10) this.c).c.y).e[i];
    }

    public int d() {
        return ((a10) this.c).c.r();
    }

    public synchronized void e() {
        if (!this.b) {
            this.b = true;
            ((qk7) this.f).schedule((c7) this.g, 1000L, TimeUnit.MILLISECONDS);
        }
    }

    public wb(a10 a10Var, a10 a10Var2, RealtimeSinceBootClock realtimeSinceBootClock, qk7 qk7Var) {
        this.c = a10Var;
        this.b = false;
        this.g = new c7(3, this);
        this.d = a10Var2;
        this.e = realtimeSinceBootClock;
        this.f = qk7Var;
    }
}
