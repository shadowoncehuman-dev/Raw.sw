package defpackage;

import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a20 {
    public int a;
    public boolean b;
    public boolean c;
    public final Object d;

    public /* synthetic */ a20(int i, Object obj, boolean z, boolean z2) {
        this.d = obj;
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public aq0 a(SSLSocket sSLSocket) throws UnknownServiceException {
        aq0 aq0Var;
        int i;
        boolean z;
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        int i2 = this.a;
        List list = (List) this.d;
        int size = list.size();
        while (true) {
            if (i2 >= size) {
                aq0Var = null;
                break;
            }
            aq0Var = (aq0) list.get(i2);
            if (aq0Var.b(sSLSocket)) {
                this.a = i2 + 1;
                break;
            }
            i2++;
        }
        if (aq0Var == null) {
            StringBuilder sb = new StringBuilder("Unable to find acceptable protocols. isFallback=");
            sb.append(this.c);
            sb.append(", modes=");
            sb.append(list);
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            enabledProtocols2.getClass();
            String string = Arrays.toString(enabledProtocols2);
            string.getClass();
            sb.append(", supported protocols=");
            sb.append(string);
            throw new UnknownServiceException(sb.toString());
        }
        int i3 = this.a;
        int size2 = list.size();
        while (true) {
            i = 0;
            if (i3 >= size2) {
                z = false;
                break;
            }
            if (((aq0) list.get(i3)).b(sSLSocket)) {
                z = true;
                break;
            }
            i3++;
        }
        this.b = z;
        boolean z2 = this.c;
        String[] strArr = aq0Var.d;
        String[] strArr2 = aq0Var.c;
        if (strArr2 != null) {
            String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
            enabledCipherSuites2.getClass();
            enabledCipherSuites = rq7.o(enabledCipherSuites2, strArr2, ug0.c);
        } else {
            enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        }
        if (strArr != null) {
            String[] enabledProtocols3 = sSLSocket.getEnabledProtocols();
            enabledProtocols3.getClass();
            enabledProtocols = rq7.o(enabledProtocols3, strArr, gl4.y);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        supportedCipherSuites.getClass();
        y94 y94Var = ug0.c;
        byte[] bArr = rq7.a;
        int length = supportedCipherSuites.length;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            if (y94Var.compare(supportedCipherSuites[i], "TLS_FALLBACK_SCSV") == 0) {
                break;
            }
            i++;
        }
        if (z2 && i != -1) {
            enabledCipherSuites.getClass();
            String str = supportedCipherSuites[i];
            str.getClass();
            enabledCipherSuites = (String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length + 1);
            enabledCipherSuites[enabledCipherSuites.length - 1] = str;
        }
        zp0 zp0Var = new zp0();
        zp0Var.x = aq0Var.a;
        zp0Var.z = strArr2;
        zp0Var.A = strArr;
        zp0Var.y = aq0Var.b;
        enabledCipherSuites.getClass();
        zp0Var.c((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
        enabledProtocols.getClass();
        zp0Var.f((String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length));
        aq0 aq0VarA = zp0Var.a();
        if (aq0VarA.c() != null) {
            sSLSocket.setEnabledProtocols(aq0VarA.d);
        }
        if (aq0VarA.a() != null) {
            sSLSocket.setEnabledCipherSuites(aq0VarA.c);
        }
        return aq0Var;
    }

    public void b(String str) {
        ((yg8) this.d).p1(this.a, this.b, this.c, str, null, null, null);
    }

    public void c(Object obj, String str) {
        ((yg8) this.d).p1(this.a, this.b, this.c, str, obj, null, null);
    }

    public void d(Object obj, Object obj2, String str) {
        ((yg8) this.d).p1(this.a, this.b, this.c, str, obj, obj2, null);
    }

    public void e(Object obj, Object obj2, Object obj3, String str) {
        ((yg8) this.d).p1(this.a, this.b, this.c, str, obj, obj2, obj3);
    }

    public a20(List list) {
        list.getClass();
        this.d = list;
    }
}
