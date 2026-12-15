package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f11 implements w {
    public final rc1 x;
    public int y = 0;

    public f11(rc1 rc1Var) {
        this.x = rc1Var;
    }

    @Override // defpackage.y
    public final l0 b() {
        try {
            return f();
        } catch (IOException e) {
            p70.n("IOException converting stream to byte array: ", e.getMessage(), e);
            return null;
        }
    }

    @Override // defpackage.w
    public final InputStream c() {
        String str;
        rc1 rc1Var = this.x;
        int i = rc1Var.A;
        if (i >= 1) {
            int i2 = rc1Var.read();
            this.y = i2;
            if (i2 > 0) {
                if (i < 2) {
                    str = "zero length data with non-zero pad bits";
                } else if (i2 > 7) {
                    str = "pad bits cannot be greater than 7 or less than 0";
                }
            }
            return rc1Var;
        }
        str = "content octets cannot be empty";
        a66.m(str);
        return null;
    }

    @Override // defpackage.w
    public final int d() {
        return this.y;
    }

    public final l0 f() {
        return v.o(this.x.i());
    }
}
