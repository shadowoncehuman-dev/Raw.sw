package defpackage;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class br7 {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static br7 c;
    public final dk4 a;

    public br7(dk4 dk4Var) {
        this.a = dk4Var;
    }

    public final boolean a(ju juVar) {
        if (TextUtils.isEmpty(juVar.c)) {
            return true;
        }
        long j = juVar.f + juVar.e;
        this.a.getClass();
        return j < (System.currentTimeMillis() / 1000) + 3600;
    }
}
