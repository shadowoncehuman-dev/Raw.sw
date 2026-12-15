package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ev implements w {
    public final qi2 x;
    public xr0 y;

    public ev(qi2 qi2Var) {
        this.x = qi2Var;
    }

    public static dv e(qi2 qi2Var) {
        xr0 xr0Var = new xr0(qi2Var);
        return new dv(ek8.D(xr0Var), xr0Var.z);
    }

    @Override // defpackage.y
    public final l0 b() {
        try {
            return e(this.x);
        } catch (IOException e) {
            p70.n("IOException converting stream to byte array: ", e.getMessage(), e);
            return null;
        }
    }

    @Override // defpackage.w
    public final InputStream c() {
        xr0 xr0Var = new xr0(this.x);
        this.y = xr0Var;
        return xr0Var;
    }

    @Override // defpackage.w
    public final int d() {
        return this.y.z;
    }

    public final l0 f() {
        return e(this.x);
    }
}
