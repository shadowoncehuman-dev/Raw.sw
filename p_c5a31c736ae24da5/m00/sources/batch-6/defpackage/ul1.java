package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.a;
import io.sentry.a2;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ul1 implements oe7 {
    public final oe7 b;
    public final boolean c;

    public ul1(oe7 oe7Var, boolean z) {
        this.b = oe7Var;
        this.c = z;
    }

    public final p36 a(Context context, p36 p36Var, int i, int i2) {
        x10 x10Var = a.a(context).y;
        Drawable drawable = (Drawable) p36Var.get();
        y10 y10VarJ = f66.j(x10Var, drawable, i, i2);
        if (y10VarJ == null) {
            if (!this.c) {
                return p36Var;
            }
            a2.k(drawable, " to a Bitmap", "Unable to convert ");
            return null;
        }
        p36 p36VarA = this.b.a(context, y10VarJ, i, i2);
        if (!p36VarA.equals(y10VarJ)) {
            return new y10(context.getResources(), p36VarA);
        }
        p36VarA.recycle();
        return p36Var;
    }

    public final void b(MessageDigest messageDigest) {
        this.b.b(messageDigest);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ul1) {
            return this.b.equals(((ul1) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
