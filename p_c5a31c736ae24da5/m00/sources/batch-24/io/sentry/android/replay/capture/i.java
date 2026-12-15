package io.sentry.android.replay.capture;

import io.sentry.b4;
import io.sentry.g1;
import io.sentry.l0;
import io.sentry.t6;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i extends k {
    public final t6 a;
    public final b4 b;

    public i(t6 t6Var, b4 b4Var) {
        this.a = t6Var;
        this.b = b4Var;
    }

    public static void a(i iVar, g1 g1Var) {
        l0 l0Var = new l0();
        if (g1Var == null) {
            iVar.getClass();
            return;
        }
        t6 t6Var = iVar.a;
        l0Var.h = iVar.b;
        g1Var.p(t6Var, l0Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.a.equals(iVar.a) && this.b.equals(iVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Created(replay=" + this.a + ", recording=" + this.b + ')';
    }
}
