package defpackage;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class qa extends j45 {
    public static final boolean e;
    public final ArrayList c;
    public final yj0 d;

    static {
        boolean z = false;
        if (ck4.j() && Build.VERSION.SDK_INT < 30) {
            z = true;
        }
        e = z;
    }

    public qa() throws NoSuchMethodException {
        qy6 qy6Var;
        Method method;
        Method method2;
        Method method3 = null;
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketImpl"));
            Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketFactoryImpl"));
            Class.forName("com.android.org.conscrypt".concat(".SSLParametersImpl"));
            qy6Var = new qy6(cls);
        } catch (Exception e2) {
            j45.a.getClass();
            j45.i("unable to load android socket classes", 5, e2);
            qy6Var = null;
        }
        ArrayList arrayListC0 = zk.c0(new ls6[]{qy6Var, new pc1(sa.f), new pc1(lq0.a), new pc1(n40.a)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListC0) {
            if (((ls6) obj).b()) {
                arrayList.add(obj);
            }
        }
        this.c = arrayList;
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls2.getMethod("get", null);
            method2 = cls2.getMethod("open", String.class);
            method = cls2.getMethod("warnIfOpen", null);
            method3 = method4;
        } catch (Exception unused) {
            method = null;
            method2 = null;
        }
        yj0 yj0Var = new yj0();
        yj0Var.a = method3;
        yj0Var.b = method2;
        yj0Var.c = method;
        this.d = yj0Var;
    }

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

    public final eg7 c(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new pa(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.c(x509TrustManager);
        }
    }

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

    public final void e(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        inetSocketAddress.getClass();
        try {
            socket.connect(inetSocketAddress, i);
        } catch (ClassCastException e2) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e2;
            }
            throw new IOException("Exception in connect", e2);
        }
    }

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

    public final Object g() {
        yj0 yj0Var = this.d;
        yj0Var.getClass();
        Method method = yj0Var.a;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(null, null);
                Method method2 = yj0Var.b;
                method2.getClass();
                method2.invoke(objInvoke, "response.body().close()");
                return objInvoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final boolean h(String str) {
        str.getClass();
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    public final void j(Object obj, String str) {
        yj0 yj0Var = this.d;
        yj0Var.getClass();
        if (obj != null) {
            try {
                Method method = yj0Var.c;
                method.getClass();
                method.invoke(obj, null);
                return;
            } catch (Exception unused) {
            }
        }
        j45.i(str, 5, null);
    }
}
