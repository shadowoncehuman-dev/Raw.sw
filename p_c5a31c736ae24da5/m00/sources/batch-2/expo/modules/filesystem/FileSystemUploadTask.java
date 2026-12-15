package expo.modules.filesystem;

import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lexpo/modules/filesystem/FileSystemUploadTask;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FileSystemUploadTask extends SharedObject {
    public static final yv4 D;
    public volatile boolean A;
    public long B;
    public final long C;
    public qv5 z;

    static {
        xv4 xv4VarC = zv4.c();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        xv4VarC.a(60L, timeUnit);
        xv4VarC.z = rq7.b(60L, timeUnit);
        xv4VarC.A = rq7.b(60L, timeUnit);
        D = new yv4(xv4VarC);
    }

    public FileSystemUploadTask() {
        super(null);
        int i = yn1.A;
        this.C = ak4.C(100, bo1.A);
    }

    public final void D0(long j, long j2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.B >= yn1.d(this.C) || j == j2) {
            this.B = jCurrentTimeMillis;
            m0(ReactProgressBarViewManager.PROP_PROGRESS, x14.U(new Pair[]{new Pair("bytesSent", Long.valueOf(j)), new Pair("totalBytes", Long.valueOf(j2))}));
        }
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    public final void x0() {
        this.A = true;
        qv5 qv5Var = this.z;
        if (qv5Var != null) {
            qv5Var.cancel();
        }
    }
}
