package defpackage;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u32 extends dx {
    public RandomAccessFile B;
    public Uri C;
    public long D;
    public boolean E;

    public final Uri b() {
        return this.C;
    }

    public final void close() {
        this.C = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.B;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.B = null;
                if (this.E) {
                    this.E = false;
                    c();
                }
            } catch (IOException e) {
                throw new t32(e, 2000);
            }
        } catch (Throwable th) {
            this.B = null;
            if (this.E) {
                this.E = false;
                c();
            }
            throw th;
        }
    }

    public final long e(f31 f31Var) throws t32 {
        Uri uri = f31Var.a;
        long j = f31Var.f;
        this.C = uri;
        g();
        try {
            String path = uri.getPath();
            path.getClass();
            RandomAccessFile randomAccessFile = new RandomAccessFile(path, "r");
            this.B = randomAccessFile;
            try {
                randomAccessFile.seek(j);
                long length = f31Var.g;
                if (length == -1) {
                    length = this.B.length() - j;
                }
                this.D = length;
                if (length < 0) {
                    throw new t32(null, null, 2008);
                }
                this.E = true;
                j(f31Var);
                return this.D;
            } catch (IOException e) {
                throw new t32(e, 2000);
            }
        } catch (FileNotFoundException e2) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new t32(e2, ((e2.getCause() instanceof ErrnoException) && ((ErrnoException) e2.getCause()).errno == OsConstants.EACCES) ? 2006 : 2005);
            }
            String path2 = uri.getPath();
            String query = uri.getQuery();
            String fragment = uri.getFragment();
            StringBuilder sbO = dr0.o("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=", path2, ",query=", query, ",fragment=");
            sbO.append(fragment);
            throw new t32(sbO.toString(), e2, 1004);
        } catch (SecurityException e3) {
            throw new t32(e3, 2006);
        } catch (RuntimeException e4) {
            throw new t32(e4, 2000);
        }
    }

    public final int read(byte[] bArr, int i, int i2) throws t32 {
        if (i2 == 0) {
            return 0;
        }
        long j = this.D;
        if (j == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.B;
            String str = sq7.a;
            int i3 = randomAccessFile.read(bArr, i, (int) Math.min(j, i2));
            if (i3 > 0) {
                this.D -= (long) i3;
                a(i3);
            }
            return i3;
        } catch (IOException e) {
            throw new t32(e, 2000);
        }
    }
}
