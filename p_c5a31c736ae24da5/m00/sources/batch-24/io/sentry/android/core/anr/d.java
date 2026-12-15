package io.sentry.android.core.anr;

import io.sentry.ILogger;
import io.sentry.cache.tape.j;
import io.sentry.r5;
import io.sentry.r6;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d implements AutoCloseable {
    public final io.sentry.cache.tape.g x;

    public d(r6 r6Var, File file) {
        j jVar;
        ILogger logger = r6Var.getLogger();
        try {
            RandomAccessFile randomAccessFileI = j.i(file, true);
            try {
                jVar = new j(file, randomAccessFileI, 120, true);
            } catch (Throwable th) {
                randomAccessFileI.close();
                throw th;
            }
        } catch (IOException unused) {
            try {
                if (!file.delete()) {
                    throw new IOException("Could not delete file");
                }
                RandomAccessFile randomAccessFileI2 = j.i(file, true);
                try {
                    jVar = new j(file, randomAccessFileI2, 120, true);
                } catch (Throwable th2) {
                    randomAccessFileI2.close();
                    throw th2;
                }
            } catch (IOException e) {
                logger.m(r5.ERROR, "Failed to create stacktrace queue", e);
                jVar = null;
            }
        }
        if (jVar == null) {
            this.x = new io.sentry.cache.tape.b();
        } else {
            this.x = new io.sentry.cache.tape.e(jVar, new io.sentry.hints.j());
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.x.close();
    }
}
