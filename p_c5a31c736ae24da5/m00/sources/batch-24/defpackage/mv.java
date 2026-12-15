package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class mv implements y, w33 {
    public final int x;
    public final int y;
    public final qi2 z;

    public mv(int i, int i2, qi2 qi2Var) {
        this.x = i;
        this.y = i2;
        this.z = qi2Var;
    }

    @Override // defpackage.y
    public final l0 b() {
        try {
            return f();
        } catch (IOException e) {
            throw new k0(e.getMessage());
        }
    }

    public l0 f() {
        return this.z.N(this.x, this.y);
    }
}
