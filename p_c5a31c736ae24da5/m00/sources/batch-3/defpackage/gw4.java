package defpackage;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gw4 implements i21, jb0 {
    public o46 A;
    public h21 B;
    public volatile qv5 C;
    public final yv4 x;
    public final go2 y;
    public us0 z;

    public gw4(yv4 yv4Var, go2 go2Var) {
        this.x = yv4Var;
        this.y = go2Var;
    }

    public final Class b() {
        return InputStream.class;
    }

    public final void c() {
        try {
            us0 us0Var = this.z;
            if (us0Var != null) {
                us0Var.close();
            }
        } catch (IOException unused) {
        }
        o46 o46Var = this.A;
        if (o46Var != null) {
            o46Var.close();
        }
        this.B = null;
    }

    public final void cancel() {
        qv5 qv5Var = this.C;
        if (qv5Var != null) {
            qv5Var.cancel();
        }
    }

    public final void d(ib5 ib5Var, h21 h21Var) {
        nc1 nc1Var = new nc1(5);
        nc1Var.r(this.y.d());
        for (Map.Entry entry : this.y.b.a().entrySet()) {
            nc1Var.a((String) entry.getKey(), (String) entry.getValue());
        }
        sa6 sa6VarC = nc1Var.c();
        this.B = h21Var;
        yv4 yv4Var = this.x;
        yv4Var.getClass();
        this.C = new qv5(yv4Var, sa6VarC, false);
        this.C.d(this);
    }

    public final u21 f() {
        return u21.y;
    }

    public final void onFailure(ya0 ya0Var, IOException iOException) {
        if (Log.isLoggable("OkHttpFetcher", 3)) {
            Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
        }
        this.B.e(iOException);
    }

    public final void onResponse(ya0 ya0Var, m46 m46Var) {
        this.A = m46Var.D;
        if (!m46Var.i()) {
            this.B.e(new cv2(m46Var.A, null, m46Var.z));
        } else {
            o46 o46Var = this.A;
            xq7.j(o46Var, "Argument must not be null");
            us0 us0Var = new us0(this.A.e(), o46Var.q());
            this.z = us0Var;
            this.B.s(us0Var);
        }
    }
}
