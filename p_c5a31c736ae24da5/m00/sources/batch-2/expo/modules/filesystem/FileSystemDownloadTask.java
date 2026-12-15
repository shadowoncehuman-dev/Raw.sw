package expo.modules.filesystem;

import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import defpackage.el7;
import defpackage.ol7;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lexpo/modules/filesystem/FileSystemDownloadTask;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FileSystemDownloadTask extends SharedObject {
    public static final yv4 G;
    public volatile boolean A;
    public volatile boolean B;
    public ol7 C;
    public volatile long D;
    public long E;
    public final long F;
    public volatile qv5 z;

    static {
        xv4 xv4VarC = zv4.c();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        xv4VarC.a(60L, timeUnit);
        xv4VarC.z = rq7.b(60L, timeUnit);
        xv4VarC.A = rq7.b(60L, timeUnit);
        c71 c71Var = new c71();
        c71Var.o(16);
        xv4VarC.a = c71Var;
        G = new yv4(xv4VarC);
    }

    public FileSystemDownloadTask() {
        super(null);
        int i = yn1.A;
        this.F = ak4.C(100, bo1.A);
    }

    public static final void D0(FileSystemDownloadTask fileSystemDownloadTask, long j, long j2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - fileSystemDownloadTask.E >= yn1.d(fileSystemDownloadTask.F) || j == j2) {
            fileSystemDownloadTask.E = jCurrentTimeMillis;
            fileSystemDownloadTask.m0(ReactProgressBarViewManager.PROP_PROGRESS, x14.U(new Pair[]{new Pair("bytesWritten", Long.valueOf(j)), new Pair("totalBytes", Long.valueOf(j2))}));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void E0(FileSystemDownloadTask fileSystemDownloadTask, ol7 ol7Var, boolean z, long j) throws el7, IOException {
        if (!(ol7Var instanceof ma3)) {
            if (z && ol7Var.length() != j) {
                throw new el7("Cannot resume download: destination length does not match resume data");
            }
            if (z) {
                return;
            }
            qj8.f(ol7Var.d(false), null);
            return;
        }
        ol7 ol7VarM = ((ma3) ol7Var).m();
        if (ol7VarM != null) {
            ((ma3) ol7VarM).mkdirs();
        }
        if (!z) {
            new FileOutputStream((File) ol7Var, false).close();
            return;
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile((File) ol7Var, "rw");
        try {
            randomAccessFile.setLength(j);
            randomAccessFile.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                qj8.f(randomAccessFile, th);
                throw th2;
            }
        }
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    public final void x0() {
        qv5 qv5Var = this.z;
        if (qv5Var != null) {
            qv5Var.cancel();
        }
    }
}
