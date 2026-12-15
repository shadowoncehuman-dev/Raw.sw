package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class pc1 implements ls6 {
    public final oc1 a;
    public ls6 b;

    public pc1(oc1 oc1Var) {
        this.a = oc1Var;
    }

    public final boolean a(SSLSocket sSLSocket) {
        return this.a.a(sSLSocket);
    }

    public final boolean b() {
        return true;
    }

    public final String c(SSLSocket sSLSocket) {
        ls6 ls6VarE = e(sSLSocket);
        if (ls6VarE != null) {
            return ls6VarE.c(sSLSocket);
        }
        return null;
    }

    public final void d(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
        ls6 ls6VarE = e(sSLSocket);
        if (ls6VarE != null) {
            ls6VarE.d(sSLSocket, str, list);
        }
    }

    public final synchronized ls6 e(SSLSocket sSLSocket) {
        try {
            if (this.b == null && this.a.a(sSLSocket)) {
                this.b = this.a.f(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }
}
