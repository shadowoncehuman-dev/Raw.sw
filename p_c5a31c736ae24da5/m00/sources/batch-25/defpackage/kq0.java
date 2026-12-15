package defpackage;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class kq0 implements oc1 {
    @Override // defpackage.oc1
    public final boolean a(SSLSocket sSLSocket) {
        return jq0.d && Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.oc1
    public final ls6 f(SSLSocket sSLSocket) {
        return new lq0();
    }
}
