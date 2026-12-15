package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pl extends dx {
    public final AssetManager B;
    public Uri C;
    public InputStream D;
    public long E;
    public boolean F;

    public pl(Context context) {
        super(false);
        this.B = context.getAssets();
    }

    public final Uri b() {
        return this.C;
    }

    public final void close() {
        this.C = null;
        try {
            try {
                InputStream inputStream = this.D;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.D = null;
                if (this.F) {
                    this.F = false;
                    c();
                }
            } catch (IOException e) {
                throw new ol(e, 2000);
            }
        } catch (Throwable th) {
            this.D = null;
            if (this.F) {
                this.F = false;
                c();
            }
            throw th;
        }
    }

    public final long e(f31 f31Var) throws ol {
        try {
            Uri uri = f31Var.a;
            long j = f31Var.f;
            this.C = uri;
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            g();
            InputStream inputStreamOpen = this.B.open(path, 1);
            this.D = inputStreamOpen;
            if (inputStreamOpen.skip(j) < j) {
                throw new ol(null, 2008);
            }
            long j2 = f31Var.g;
            if (j2 != -1) {
                this.E = j2;
            } else {
                long jAvailable = this.D.available();
                this.E = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.E = -1L;
                }
            }
            this.F = true;
            j(f31Var);
            return this.E;
        } catch (ol e) {
            throw e;
        } catch (IOException e2) {
            throw new ol(e2, e2 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    public final int read(byte[] bArr, int i, int i2) throws ol {
        if (i2 == 0) {
            return 0;
        }
        long j = this.E;
        if (j != 0) {
            try {
                if (j != -1) {
                    i2 = (int) Math.min(j, i2);
                }
                InputStream inputStream = this.D;
                String str = sq7.a;
                int i3 = inputStream.read(bArr, i, i2);
                if (i3 != -1) {
                    long j2 = this.E;
                    if (j2 != -1) {
                        this.E = j2 - ((long) i3);
                    }
                    a(i3);
                    return i3;
                }
            } catch (IOException e) {
                throw new ol(e, 2000);
            }
        }
        return -1;
    }
}
