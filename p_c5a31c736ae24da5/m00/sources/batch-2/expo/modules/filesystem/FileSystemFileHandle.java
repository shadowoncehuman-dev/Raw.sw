package expo.modules.filesystem;

import android.os.ParcelFileDescriptor;
import expo.modules.kotlin.sharedobjects.SharedRef;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004:\u0001\u0005¨\u0006\u0006"}, d2 = {"Lexpo/modules/filesystem/FileSystemFileHandle;", "Lexpo/modules/kotlin/sharedobjects/SharedRef;", "Ljava/nio/channels/FileChannel;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "tn2", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FileSystemFileHandle extends SharedRef<FileChannel> implements AutoCloseable {
    public final FileMode B;
    public final ParcelFileDescriptor C;
    public final FileChannel D;
    public final Object E;

    public FileSystemFileHandle(FileChannel fileChannel, FileMode fileMode, ParcelFileDescriptor parcelFileDescriptor) {
        super(fileChannel, null);
        this.B = fileMode;
        this.C = parcelFileDescriptor;
        this.D = (FileChannel) this.z;
        this.E = new Object();
    }

    public final byte[] E0(long j) {
        synchronized (this.E) {
            if (!this.D.isOpen()) {
                throw new gl7("file handle is closed");
            }
            this.B.ensureCanRead();
            try {
                long jMin = Math.min(j, this.D.size() - this.D.position());
                if (jMin > 2147483647L) {
                    jMin = 2147483647L;
                }
                int i = (int) jMin;
                int i2 = 0;
                if (i <= 0) {
                    return new byte[0];
                }
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
                while (i2 < i) {
                    int i3 = this.D.read(byteBufferAllocate);
                    if (i3 == -1) {
                        break;
                    }
                    i2 += i3;
                }
                byte[] bArrArray = byteBufferAllocate.array();
                bArrArray.getClass();
                return bArrArray;
            } catch (Exception e) {
                String message = e.getMessage();
                if (message == null) {
                    message = "unknown error";
                }
                throw new gl7(message);
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.E) {
            try {
                this.D.close();
                ParcelFileDescriptor parcelFileDescriptor = this.C;
                if (parcelFileDescriptor != null) {
                    parcelFileDescriptor.close();
                }
            } catch (Throwable th) {
                ParcelFileDescriptor parcelFileDescriptor2 = this.C;
                if (parcelFileDescriptor2 != null) {
                    parcelFileDescriptor2.close();
                }
                throw th;
            }
        }
    }

    public final void write(byte[] bArr) {
        bArr.getClass();
        synchronized (this.E) {
            if (!this.D.isOpen()) {
                throw new gl7("file handle is closed");
            }
            this.B.ensureCanWrite();
            try {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                while (byteBufferWrap.hasRemaining()) {
                    this.D.write(byteBufferWrap);
                }
            } catch (Exception e) {
                String message = e.getMessage();
                if (message == null) {
                    message = "unknown error";
                }
                throw new il7("Unable to write to a file handle: '" + message + "'", null);
            }
        }
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    public final void x0() {
        close();
    }
}
