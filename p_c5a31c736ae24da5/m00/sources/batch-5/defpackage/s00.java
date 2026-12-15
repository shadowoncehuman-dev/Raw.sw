package defpackage;

import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s00 {
    public final Context a;

    public s00(Context context) {
        lq7.l(context);
        Context applicationContext = context.getApplicationContext();
        lq7.l(applicationContext);
        this.a = applicationContext;
    }

    public s00(ContextWrapper contextWrapper) {
        this.a = contextWrapper.getApplicationContext();
    }
}
