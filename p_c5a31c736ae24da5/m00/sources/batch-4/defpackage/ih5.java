package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ih5 implements ef4 {
    public final Context a;
    public final Class b;

    public ih5(Context context, Class cls) {
        this.a = context;
        this.b = cls;
    }

    public final df4 a(r57 r57Var) {
        Class cls = this.b;
        return new kh5(this.a, r57Var.h(File.class, cls), r57Var.h(Uri.class, cls), cls);
    }
}
