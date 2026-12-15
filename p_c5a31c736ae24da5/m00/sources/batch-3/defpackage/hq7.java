package defpackage;

import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hq7 implements df4 {
    public static final Set b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));
    public final df4 a;

    public hq7(df4 df4Var) {
        this.a = df4Var;
    }

    public final boolean a(Object obj) {
        return b.contains(((Uri) obj).getScheme());
    }

    public final cf4 b(Object obj, int i, int i2, hy4 hy4Var) {
        return this.a.b(new go2(((Uri) obj).toString()), i, i2, hy4Var);
    }
}
