package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hv implements j0 {
    public final /* synthetic */ int x = 1;
    public Object y;

    public hv(qi2 qi2Var) {
        this.y = qi2Var;
    }

    public static gv e(qi2 qi2Var) {
        return new gv(ek8.D(new yr0(qi2Var)), null);
    }

    @Override // defpackage.j0
    public final InputStream a() {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                return new yr0((qi2) this.y);
            default:
                return (rc1) this.y;
        }
    }

    @Override // defpackage.y
    public final l0 b() {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                try {
                    return e((qi2) this.y);
                } catch (IOException e) {
                    p70.n("IOException converting stream to byte array: ", e.getMessage(), e);
                    return null;
                }
            default:
                try {
                    return f();
                } catch (IOException e2) {
                    p70.n("IOException converting stream to byte array: ", e2.getMessage(), e2);
                    return null;
                }
        }
    }

    public final l0 f() {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                return e((qi2) this.y);
            default:
                return new t01(((rc1) this.y).i());
        }
    }

    public /* synthetic */ hv() {
    }
}
