package defpackage;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class aa extends j45 {
    public static final boolean d;
    public final ArrayList c;

    static {
        d = ck4.j() && Build.VERSION.SDK_INT >= 29;
    }

    public aa() {
        ArrayList arrayListC0 = zk.c0(new ls6[]{(!ck4.j() || Build.VERSION.SDK_INT < 29) ? null : new ba(), new pc1(sa.f), new pc1(lq0.a), new pc1(n40.a)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListC0) {
            if (((ls6) obj).b()) {
                arrayList.add(obj);
            }
        }
        this.c = arrayList;
    }

    @Override // defpackage.j45
    public final ak4 b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        ea eaVar = x509TrustManagerExtensions != null ? new ea(x509TrustManager, x509TrustManagerExtensions) : null;
        return eaVar != null ? eaVar : new ez(c(x509TrustManager));
    }

    @Override // defpackage.j45
    public final void d(SSLSocket sSLSocket, String str, List list) {
        Object next;
        list.getClass();
        Iterator it = this.c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((ls6) next).a(sSLSocket));
        ls6 ls6Var = (ls6) next;
        if (ls6Var != null) {
            ls6Var.d(sSLSocket, str, list);
        }
    }

    @Override // defpackage.j45
    public final String f(SSLSocket sSLSocket) {
        Object next;
        Iterator it = this.c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((ls6) next).a(sSLSocket));
        ls6 ls6Var = (ls6) next;
        if (ls6Var != null) {
            return ls6Var.c(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.j45
    public final boolean h(String str) {
        str.getClass();
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }
}
