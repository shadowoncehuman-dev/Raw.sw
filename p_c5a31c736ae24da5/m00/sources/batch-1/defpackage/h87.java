package defpackage;

import android.content.Context;
import com.truecaller.android.sdk.legacy.ITrueCallback;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class h87 {
    public final Context a;
    public ITrueCallback b;
    public final int c;
    public final String d;
    public String e;
    public Locale f;
    public int g;

    public h87(Context context, String str, ITrueCallback iTrueCallback, int i) {
        this.a = context;
        this.d = str;
        this.c = i;
        this.b = iTrueCallback;
    }
}
