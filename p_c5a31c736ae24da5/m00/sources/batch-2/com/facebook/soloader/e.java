package com.facebook.soloader;

import android.util.Log;
import defpackage.e57;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class e implements Closeable {
    public static void e(o42 o42Var, byte[] bArr, File file) {
        Throwable th;
        int i;
        StringBuilder sb = new StringBuilder("extracting DSO ");
        jm7 jm7Var = (jm7) o42Var.y;
        InputStream inputStream = (InputStream) o42Var.z;
        sb.append(jm7Var.x);
        String string = sb.toString();
        if (hm5.a0(4, "fb-UnpackingSoSource")) {
            Log.i("fb-UnpackingSoSource", string);
        }
        File file2 = new File(file, jm7Var.x);
        try {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
                try {
                    int iAvailable = inputStream.available();
                    try {
                        if (iAvailable > 1) {
                            SysUtil$LollipopSysdeps.fallocateIfSupported(randomAccessFile.getFD(), iAvailable);
                        }
                        int i2 = 0;
                        while (i2 < Integer.MAX_VALUE && (i = inputStream.read(bArr, 0, Math.min(bArr.length, Integer.MAX_VALUE - i2))) != -1) {
                            randomAccessFile.write(bArr, 0, i);
                            i2 += i;
                        }
                        randomAccessFile.setLength(randomAccessFile.getFilePointer());
                        if (!file2.setExecutable(true, false)) {
                            throw new IOException("cannot make file executable: " + file2);
                        }
                        randomAccessFile.close();
                        if (!file2.exists() || file2.setWritable(false)) {
                            return;
                        }
                        Log.e("SoLoader", "Error removing " + file2 + " write permission from directory " + file + " (writable: " + file.canWrite() + ")");
                    } catch (Throwable th2) {
                        th = th2;
                        Throwable th3 = th;
                        try {
                            randomAccessFile.close();
                            throw th3;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                            throw th3;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    randomAccessFile = randomAccessFile;
                }
            } catch (IOException e) {
                Log.e("fb-UnpackingSoSource", "error extracting dso  " + file2 + " due to: " + e);
                e57.b(file2);
                throw e;
            }
        } catch (Throwable th6) {
            if (file2.exists() && !file2.setWritable(false)) {
                Log.e("SoLoader", "Error removing " + file2 + " write permission from directory " + file + " (writable: " + file.canWrite() + ")");
            }
            throw th6;
        }
    }

    public abstract jm7[] i();

    public abstract void p(File file);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
