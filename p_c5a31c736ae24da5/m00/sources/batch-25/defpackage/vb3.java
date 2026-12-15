package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class vb3 extends j45 {
    public static final boolean c;

    static {
        String property = System.getProperty("java.specification.version");
        Integer numY = property != null ? t17.Y(property) : null;
        boolean z = false;
        if (numY == null) {
            try {
                SSLSocket.class.getMethod("getApplicationProtocol", null);
                z = true;
            } catch (NoSuchMethodException unused) {
            }
        } else if (numY.intValue() >= 9) {
            z = true;
        }
        c = z;
    }

    public final void d(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((vg5) obj) != vg5.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((vg5) it.next()).x);
        }
        jd2.u(sSLParameters, (String[]) arrayList2.toArray(new String[0]));
        sSLSocket.setSSLParameters(sSLParameters);
    }

    public final String f(SSLSocket sSLSocket) {
        try {
            String strP = jd2.p(sSLSocket);
            if (strP == null ? true : strP.equals("")) {
                return null;
            }
            return strP;
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }
}
