package defpackage;

import android.os.Build;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ba implements ls6 {
    @Override // defpackage.ls6
    public final boolean a(SSLSocket sSLSocket) {
        return g5.t(sSLSocket);
    }

    @Override // defpackage.ls6
    public final boolean b() {
        j45 j45Var = j45.a;
        return ck4.j() && Build.VERSION.SDK_INT >= 29;
    }

    @Override // defpackage.ls6
    public final String c(SSLSocket sSLSocket) {
        String strP = jd2.p(sSLSocket);
        if (strP == null ? true : strP.equals("")) {
            return null;
        }
        return strP;
    }

    @Override // defpackage.ls6
    public final void d(SSLSocket sSLSocket, String str, List list) throws IOException {
        list.getClass();
        try {
            g5.p(sSLSocket);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            j45 j45Var = j45.a;
            jd2.u(sSLParameters, (String[]) ck4.e(list).toArray(new String[0]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalArgumentException e) {
            throw new IOException("Android internal error", e);
        }
    }
}
