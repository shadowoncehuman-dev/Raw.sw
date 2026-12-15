package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kh5 implements df4 {
    public final Context a;
    public final df4 b;
    public final df4 c;
    public final Class d;

    public kh5(Context context, df4 df4Var, df4 df4Var2, Class cls) {
        this.a = context.getApplicationContext();
        this.b = df4Var;
        this.c = df4Var2;
        this.d = cls;
    }

    public final boolean a(Object obj) {
        return Build.VERSION.SDK_INT >= 29 && bj2.l((Uri) obj);
    }

    public final cf4 b(Object obj, int i, int i2, hy4 hy4Var) {
        Uri uri = (Uri) obj;
        return new cf4(new vu4(uri), new jh5(this.a, this.b, this.c, uri, i, i2, hy4Var, this.d));
    }
}
