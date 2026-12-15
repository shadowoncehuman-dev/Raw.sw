package defpackage;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j53 implements p21 {
    public final c71 a;

    public j53(c71 c71Var) {
        this.a = c71Var;
    }

    public final q21 a(Object obj) {
        return new jm4((InputStream) obj, this.a);
    }

    public final Class b() {
        return InputStream.class;
    }
}
