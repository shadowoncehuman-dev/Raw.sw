package defpackage;

import expo.modules.filesystem.FileSystemUploadTask;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class l72 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ FileSystemUploadTask y;

    public /* synthetic */ l72(FileSystemUploadTask fileSystemUploadTask, int i) {
        this.x = i;
        this.y = fileSystemUploadTask;
    }

    public final Object invoke(Object obj, Object obj2) {
        int i = this.x;
        FileSystemUploadTask fileSystemUploadTask = this.y;
        Long l = (Long) obj;
        switch (i) {
            case 0:
                long jLongValue = l.longValue();
                long jLongValue2 = ((Long) obj2).longValue();
                yv4 yv4Var = FileSystemUploadTask.D;
                fileSystemUploadTask.D0(jLongValue, jLongValue2);
                break;
            default:
                long jLongValue3 = l.longValue();
                long jLongValue4 = ((Long) obj2).longValue();
                yv4 yv4Var2 = FileSystemUploadTask.D;
                fileSystemUploadTask.D0(jLongValue3, jLongValue4);
                break;
        }
        return Unit.INSTANCE;
    }
}
