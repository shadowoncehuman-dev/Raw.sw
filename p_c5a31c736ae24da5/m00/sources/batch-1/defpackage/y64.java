package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class y64 {
    public final MediaSession a;
    public final x64 b;
    public final c74 c;
    public final Bundle e;
    public f55 g;
    public List h;
    public e64 i;
    public int j;
    public int k;
    public w64 l;
    public y74 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public y64(Context context, String str, Bundle bundle) {
        MediaSession mediaSessionA = a(context, str, bundle);
        this.a = mediaSessionA;
        x64 x64Var = new x64(this);
        this.b = x64Var;
        this.c = new c74(mediaSessionA.getSessionToken(), x64Var);
        this.e = bundle;
        mediaSessionA.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public y74 b() {
        y74 y74Var;
        synchronized (this.d) {
            y74Var = this.m;
        }
        return y74Var;
    }

    public void c(y74 y74Var) {
        synchronized (this.d) {
            this.m = y74Var;
        }
    }
}
