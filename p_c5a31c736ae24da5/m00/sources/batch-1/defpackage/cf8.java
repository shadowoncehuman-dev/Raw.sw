package defpackage;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class cf8 implements Runnable {
    public final /* synthetic */ hf8 A;
    public final long x;
    public final long y;
    public final boolean z;

    public cf8(hf8 hf8Var, boolean z) {
        Objects.requireNonNull(hf8Var);
        this.A = hf8Var;
        this.x = System.currentTimeMillis();
        this.y = SystemClock.elapsedRealtime();
        this.z = z;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        hf8 hf8Var = this.A;
        if (hf8Var.d) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e) {
            hf8Var.b(e, false, this.z);
            b();
        }
    }

    public void b() {
    }
}
