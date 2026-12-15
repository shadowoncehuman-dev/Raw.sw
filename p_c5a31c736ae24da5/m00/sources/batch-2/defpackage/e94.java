package defpackage;

import io.sentry.c7;
import io.sentry.d4;
import io.sentry.d7;
import io.sentry.e1;
import io.sentry.r5;
import io.sentry.r6;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class e94 implements bs0, d4 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ e94(qi2 qi2Var, au3 au3Var, b64 b64Var, IOException iOException, boolean z) {
        this.y = qi2Var;
        this.z = au3Var;
        this.A = b64Var;
        this.B = iOException;
        this.x = z;
    }

    public void accept(Object obj) {
        qi2 qi2Var = (qi2) this.y;
        ((g94) obj).x(qi2Var.y, (z84) qi2Var.z, (au3) this.z, (b64) this.A, (IOException) this.B, this.x);
    }

    public void b(d7 d7Var) {
        c7 c7Var = (c7) this.y;
        e1 e1Var = (e1) this.z;
        AtomicReference atomicReference = (AtomicReference) this.A;
        r6 r6Var = (r6) this.B;
        if (d7Var == null) {
            r6Var.getLogger().t(r5.INFO, "Session is null on updateSession", new Object[0]);
        } else if (d7Var.d(c7Var, null, this.x, null)) {
            if (d7Var.D == c7.Crashed) {
                d7Var.b();
                e1Var.clearSession();
            }
            atomicReference.set(d7Var.a());
        }
    }

    public /* synthetic */ e94(c7 c7Var, boolean z, e1 e1Var, AtomicReference atomicReference, r6 r6Var) {
        this.y = c7Var;
        this.x = z;
        this.z = e1Var;
        this.A = atomicReference;
        this.B = r6Var;
    }
}
