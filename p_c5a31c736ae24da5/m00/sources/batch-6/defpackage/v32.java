package defpackage;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v32 implements i21 {
    public final /* synthetic */ int A;
    public final String x;
    public final AssetManager y;
    public Object z;

    public v32(AssetManager assetManager, String str, int i) {
        this.A = i;
        this.y = assetManager;
        this.x = str;
    }

    public final Class b() {
        switch (this.A) {
            case 0:
                return AssetFileDescriptor.class;
            default:
                return InputStream.class;
        }
    }

    public final void c() {
        Object obj = this.z;
        if (obj == null) {
            return;
        }
        try {
            switch (this.A) {
                case 0:
                    ((AssetFileDescriptor) obj).close();
                    break;
                default:
                    ((InputStream) obj).close();
                    break;
            }
        } catch (IOException unused) {
        }
    }

    public final void d(ib5 ib5Var, h21 h21Var) {
        Object objOpenFd;
        try {
            AssetManager assetManager = this.y;
            String str = this.x;
            switch (this.A) {
                case 0:
                    objOpenFd = assetManager.openFd(str);
                    break;
                default:
                    objOpenFd = assetManager.open(str);
                    break;
            }
            this.z = objOpenFd;
            h21Var.s(objOpenFd);
        } catch (IOException e) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e);
            }
            h21Var.e(e);
        }
    }

    public final u21 f() {
        return u21.x;
    }

    public final void cancel() {
    }
}
