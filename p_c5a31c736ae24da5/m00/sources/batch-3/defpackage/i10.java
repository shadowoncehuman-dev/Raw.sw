package defpackage;

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i10 extends up6 {
    public final Context n;
    public final int o;

    public i10(Context context) {
        super(new i61[1], new g10[1]);
        this.n = context;
        this.o = -1;
    }

    @Override // defpackage.up6
    public final i61 g() {
        return new i61(1);
    }

    @Override // defpackage.up6
    public final j61 h() {
        return new g10(this);
    }

    @Override // defpackage.up6
    public final g61 i(Throwable th) {
        return new jz2("Unexpected decode error", th);
    }

    @Override // defpackage.up6
    public final g61 j(i61 i61Var, j61 j61Var, boolean z) {
        g10 g10Var = (g10) j61Var;
        ByteBuffer byteBuffer = i61Var.B;
        byteBuffer.getClass();
        t78.s(byteBuffer.hasArray());
        t78.g(byteBuffer.arrayOffset() == 0);
        try {
            int iMax = this.o;
            if (iMax == -1) {
                Context context = this.n;
                if (context != null) {
                    Point pointW = sq7.w(context);
                    int i = pointW.x;
                    int i2 = pointW.y;
                    ue2 ue2Var = i61Var.z;
                    if (ue2Var != null) {
                        int i3 = ue2Var.M;
                        if (i3 != -1) {
                            i *= i3;
                        }
                        int i4 = ue2Var.N;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                    }
                    iMax = (Math.max(i, i2) * 2) - 1;
                } else {
                    iMax = 4096;
                }
            }
            g10Var.B = pb6.j(byteBuffer.array(), byteBuffer.remaining(), iMax);
            ((j61) g10Var).z = i61Var.D;
            return null;
        } catch (b15 e) {
            return new jz2("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new jz2(e2);
        }
    }
}
