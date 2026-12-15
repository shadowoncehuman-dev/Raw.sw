package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ew1 {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public Object g;

    public ew1(int i, PendingIntent pendingIntent, String str) {
        IconCompat iconCompatB = i == 0 ? null : IconCompat.b(null, "", i);
        Bundle bundle = new Bundle();
        this.a = true;
        this.b = true;
        this.c = iconCompatB;
        this.d = cq4.b(str);
        this.e = pendingIntent;
        this.f = bundle;
        this.g = null;
        this.a = true;
        this.b = true;
    }

    public IOException a(long j, boolean z, boolean z2, IOException iOException) {
        vu1 vu1Var = (vu1) this.d;
        qv5 qv5Var = (qv5) this.c;
        if (iOException != null) {
            g(iOException);
        }
        if (z2) {
            if (iOException != null) {
                vu1Var.getClass();
            } else {
                vu1Var.i(qv5Var, j);
            }
        }
        if (z) {
            if (iOException != null) {
                vu1Var.getClass();
            } else {
                vu1Var.m(qv5Var, j);
            }
        }
        return qv5Var.h(this, z2, z, iOException);
    }

    public yp4 b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList<d16> arrayList3 = (ArrayList) this.g;
        if (arrayList3 != null) {
            for (d16 d16Var : arrayList3) {
                d16Var.getClass();
                arrayList2.add(d16Var);
            }
        }
        if (!arrayList.isEmpty()) {
        }
        return new yp4((IconCompat) this.c, (CharSequence) this.d, (PendingIntent) this.e, (Bundle) this.f, arrayList2.isEmpty() ? null : (d16[]) arrayList2.toArray(new d16[arrayList2.size()]), this.a, this.b);
    }

    public cw1 c(sa6 sa6Var, boolean z) {
        sa6Var.getClass();
        this.a = z;
        k26 k26Var = (k26) sa6Var.B;
        k26Var.getClass();
        long jContentLength = k26Var.contentLength();
        ((vu1) this.d).j((qv5) this.c);
        return new cw1(this, ((fw1) this.f).h(sa6Var, jContentLength), jContentLength);
    }

    public tv5 d() throws SocketException {
        qv5 qv5Var = (qv5) this.c;
        if (qv5Var.H) {
            a66.m("Check failed.");
            return null;
        }
        qv5Var.H = true;
        qv5Var.C.j();
        uv5 uv5VarF = ((fw1) this.f).f();
        uv5VarF.getClass();
        Socket socket = uv5VarF.d;
        socket.getClass();
        mv5 mv5Var = uv5VarF.h;
        mv5Var.getClass();
        lv5 lv5Var = uv5VarF.i;
        lv5Var.getClass();
        socket.setSoTimeout(0);
        uv5VarF.k();
        return new tv5(mv5Var, lv5Var, this);
    }

    public wv5 e(m46 m46Var) throws IOException {
        fw1 fw1Var = (fw1) this.f;
        try {
            String strA = m46Var.C.a("Content-Type");
            if (strA == null) {
                strA = null;
            }
            long jC = fw1Var.c(m46Var);
            return new wv5(strA, jC, new mv5(new dw1(this, fw1Var.a(m46Var), jC)), 0);
        } catch (IOException e) {
            ((vu1) this.d).getClass();
            g(e);
            throw e;
        }
    }

    public k46 f(boolean z) throws IOException {
        try {
            k46 k46VarE = ((fw1) this.f).e(z);
            if (k46VarE == null) {
                return k46VarE;
            }
            k46VarE.m = this;
            return k46VarE;
        } catch (IOException e) {
            ((vu1) this.d).getClass();
            g(e);
            throw e;
        }
    }

    public void g(IOException iOException) {
        this.b = true;
        ((gw1) this.e).b(iOException);
        uv5 uv5VarF = ((fw1) this.f).f();
        qv5 qv5Var = (qv5) this.c;
        synchronized (uv5VarF) {
            try {
                if (!(iOException instanceof v07)) {
                    if (!(uv5VarF.g != null) || (iOException instanceof yp0)) {
                        uv5VarF.j = true;
                        if (uv5VarF.m == 0) {
                            uv5.d(qv5Var.x, uv5VarF.b, iOException);
                            uv5VarF.l++;
                        }
                    }
                } else if (((v07) iOException).x == 8) {
                    int i = uv5VarF.n + 1;
                    uv5VarF.n = i;
                    if (i > 1) {
                        uv5VarF.j = true;
                        uv5VarF.l++;
                    }
                } else if (((v07) iOException).x != 9 || !qv5Var.M) {
                    uv5VarF.j = true;
                    uv5VarF.l++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ew1(qv5 qv5Var, vu1 vu1Var, gw1 gw1Var, fw1 fw1Var) {
        vu1Var.getClass();
        gw1Var.getClass();
        this.c = qv5Var;
        this.d = vu1Var;
        this.e = gw1Var;
        this.f = fw1Var;
        this.g = fw1Var.f();
    }
}
