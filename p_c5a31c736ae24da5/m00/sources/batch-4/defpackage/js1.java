package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class js1 {
    public final nq6 a;
    public final Executor b;

    public js1(nq6 nq6Var, Executor executor) {
        this.a = nq6Var;
        this.b = executor;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof js1) && this.a == ((js1) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
