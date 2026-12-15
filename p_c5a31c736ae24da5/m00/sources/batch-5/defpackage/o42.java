package defpackage;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileLock;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o42 implements Closeable {
    public final /* synthetic */ int x;
    public final Object y;
    public final AutoCloseable z;

    public o42(File file) throws IOException {
        this.x = 0;
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        this.y = fileOutputStream;
        try {
            FileLock fileLockLock = fileOutputStream.getChannel().lock();
            if (fileLockLock == null) {
                fileOutputStream.close();
            }
            this.z = fileLockLock;
        } catch (Throwable th) {
            ((FileOutputStream) this.y).close();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i = this.x;
        AutoCloseable autoCloseable = this.z;
        switch (i) {
            case 0:
                FileOutputStream fileOutputStream = (FileOutputStream) this.y;
                try {
                    FileLock fileLock = (FileLock) autoCloseable;
                    if (fileLock != null) {
                        fileLock.release();
                        break;
                    }
                    return;
                } finally {
                    fileOutputStream.close();
                }
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                ((mv5) autoCloseable).close();
                return;
            default:
                ((InputStream) autoCloseable).close();
                return;
        }
    }

    public /* synthetic */ o42(Object obj, Closeable closeable, int i) {
        this.x = i;
        this.y = obj;
        this.z = closeable;
    }
}
