package defpackage;

import android.content.Context;
import android.os.StrictMode;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tj extends ks6 implements iw5 {
    public final int a;
    public fi1 b;

    public tj(Context context, int i) {
        this.a = i;
        this.b = new fi1(new File(context.getApplicationInfo().nativeLibraryDir), i);
    }

    public final ks6 a(Context context) {
        this.b = new fi1(new File(context.getApplicationInfo().nativeLibraryDir), this.a | 1);
        return this;
    }

    public final String b() {
        return "ApplicationSoSource";
    }

    public final int c(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        return this.b.c(str, i, threadPolicy);
    }

    public final void d(int i) {
        this.b.getClass();
    }

    public final String toString() {
        return "ApplicationSoSource[" + this.b.toString() + "]";
    }
}
