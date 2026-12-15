package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class rv3 implements i21 {
    public Object A;
    public final boolean x;
    public final Uri y;
    public final ContentResolver z;

    public rv3(ContentResolver contentResolver, Uri uri, boolean z) {
        this.z = contentResolver;
        this.y = uri;
        this.x = z;
    }

    public abstract void a(Object obj);

    public final void c() {
        Object obj = this.A;
        if (obj != null) {
            try {
                a(obj);
            } catch (IOException unused) {
            }
        }
    }

    public final void d(ib5 ib5Var, h21 h21Var) {
        try {
            Object objE = e(this.z, this.y);
            this.A = objE;
            h21Var.s(objE);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e);
            }
            h21Var.e(e);
        }
    }

    public abstract Object e(ContentResolver contentResolver, Uri uri);

    public final u21 f() {
        return u21.x;
    }

    public final void cancel() {
    }
}
