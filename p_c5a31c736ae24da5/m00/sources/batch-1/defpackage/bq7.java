package defpackage;

import android.net.Uri;
import com.facebook.imageutils.JfifUtil;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bq7 implements df4 {
    public static final Set b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "content", "android.resource")));
    public final aq7 a;

    public bq7(aq7 aq7Var) {
        this.a = aq7Var;
    }

    @Override // defpackage.df4
    public final boolean a(Object obj) {
        return b.contains(((Uri) obj).getScheme());
    }

    @Override // defpackage.df4
    public final cf4 b(Object obj, int i, int i2, hy4 hy4Var) {
        i21 tlVar;
        Uri uri = (Uri) obj;
        vu4 vu4Var = new vu4(uri);
        aq7 aq7Var = this.a;
        switch (aq7Var.a) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                tlVar = new tl(aq7Var.b, uri, aq7Var.c, 0);
                break;
            case 1:
                tlVar = new tl(aq7Var.b, uri, aq7Var.c, 1);
                break;
            default:
                tlVar = new s07(aq7Var.b, uri, aq7Var.c);
                break;
        }
        return new cf4(vu4Var, tlVar);
    }
}
