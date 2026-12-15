package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fo extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final /* synthetic */ xf7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo(xf7 xf7Var, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = xf7Var;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        xf7 xf7Var = this.c;
        xf7Var.e(co.b((Context) xf7Var.b, (yn) xf7Var.j, (AudioDeviceInfo) xf7Var.i));
    }
}
