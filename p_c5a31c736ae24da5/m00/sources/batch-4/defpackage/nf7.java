package defpackage;

import java.io.IOException;
import java.net.ConnectException;
import java.net.UnknownHostException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nf7 extends wo4 {
    @Override // defpackage.wo4
    public final x53 p(zt3 zt3Var, sw swVar) {
        Throwable cause = (IOException) swVar.z;
        for (int i = 0; cause != null && i < 8; i++) {
            if ((cause instanceof UnknownHostException) || (cause instanceof ConnectException)) {
                if (!zt3Var.a(2)) {
                    break;
                }
                return new x53(2, 30000L);
            }
            cause = cause.getCause();
        }
        return super.p(zt3Var, swVar);
    }
}
