package defpackage;

import android.content.Context;
import com.truecaller.android.sdk.oAuth.TcOAuthCallback;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class yw {
    public final Context a;
    public final TcOAuthCallback b;
    public final int c;
    public final String d;
    public Locale e;
    public int f = 0;
    public String[] g;
    public String h;
    public String i;

    public yw(Context context, String str, TcOAuthCallback tcOAuthCallback, int i) {
        this.a = context;
        this.d = str;
        this.c = i;
        this.b = tcOAuthCallback;
    }
}
