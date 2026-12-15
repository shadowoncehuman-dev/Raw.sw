package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.a;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dn2 implements oe7 {
    public final oe7 b;

    public dn2(oe7 oe7Var) {
        xq7.j(oe7Var, "Argument must not be null");
        this.b = oe7Var;
    }

    @Override // defpackage.oe7
    public final p36 a(Context context, p36 p36Var, int i, int i2) {
        bn2 bn2Var = (bn2) p36Var.get();
        y10 y10Var = new y10(a.a(context).y, ((hn2) bn2Var.x.b).l);
        oe7 oe7Var = this.b;
        p36 p36VarA = oe7Var.a(context, y10Var, i, i2);
        if (y10Var != p36VarA) {
            y10Var.recycle();
        }
        ((hn2) bn2Var.x.b).c(oe7Var, (Bitmap) p36VarA.get());
        return p36Var;
    }

    @Override // defpackage.rk3
    public final void b(MessageDigest messageDigest) {
        this.b.b(messageDigest);
    }

    @Override // defpackage.rk3
    public final boolean equals(Object obj) {
        if (obj instanceof dn2) {
            return this.b.equals(((dn2) obj).b);
        }
        return false;
    }

    @Override // defpackage.rk3
    public final int hashCode() {
        return this.b.hashCode();
    }
}
