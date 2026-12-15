package defpackage;

import expo.modules.filesystem.FileSystemDownloadTask;
import expo.modules.kotlin.exception.CodedException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y52 extends i47 implements Function2 {
    public final /* synthetic */ ol7 A;
    public final /* synthetic */ boolean B;
    public final /* synthetic */ long C;
    public int x;
    public final /* synthetic */ sa6 y;
    public final /* synthetic */ FileSystemDownloadTask z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y52(sa6 sa6Var, FileSystemDownloadTask fileSystemDownloadTask, ol7 ol7Var, boolean z, long j, rt0 rt0Var) {
        super(2, rt0Var);
        this.y = sa6Var;
        this.z = fileSystemDownloadTask;
        this.A = ol7Var;
        this.B = z;
        this.C = j;
    }

    public static final void e(AtomicBoolean atomicBoolean, xc0 xc0Var, CodedException codedException) {
        if (atomicBoolean.compareAndSet(false, true)) {
            xc0Var.resumeWith(new z46(codedException));
        }
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        return new y52(this.y, this.z, this.A, this.B, this.C, rt0Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((y52) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        ov0 ov0Var = ov0.x;
        int i = this.x;
        if (i != 0) {
            if (i == 1) {
                tn2.C(obj);
                return obj;
            }
            a66.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        tn2.C(obj);
        sa6 sa6Var = this.y;
        FileSystemDownloadTask fileSystemDownloadTask = this.z;
        ol7 ol7Var = this.A;
        boolean z = this.B;
        long j = this.C;
        this.x = 1;
        xc0 xc0Var = new xc0(1, ej2.u(this));
        xc0Var.u();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        yv4 yv4Var = FileSystemDownloadTask.G;
        yv4Var.getClass();
        qv5 qv5Var = new qv5(yv4Var, sa6Var, false);
        fileSystemDownloadTask.z = qv5Var;
        if (fileSystemDownloadTask.B) {
            qv5Var.cancel();
        }
        qv5Var.d(new x52(fileSystemDownloadTask, atomicBoolean, xc0Var, ol7Var, z, j));
        xc0Var.w(new c1(16, fileSystemDownloadTask));
        Object objS = xc0Var.s();
        return objS == ov0Var ? ov0Var : objS;
    }
}
