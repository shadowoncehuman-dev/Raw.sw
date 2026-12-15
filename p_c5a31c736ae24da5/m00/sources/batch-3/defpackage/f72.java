package defpackage;

import expo.modules.filesystem.FileSystemDirectory;
import expo.modules.filesystem.FileSystemPath;
import expo.modules.filesystem.RelocationOptions;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f72 extends i47 implements Function2 {
    public final /* synthetic */ FileSystemPath A;
    public final /* synthetic */ RelocationOptions B;
    public final /* synthetic */ int x;
    public int y;
    public final /* synthetic */ FileSystemPath z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f72(FileSystemPath fileSystemPath, FileSystemPath fileSystemPath2, RelocationOptions relocationOptions, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.z = fileSystemPath;
        this.A = fileSystemPath2;
        this.B = relocationOptions;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return new f72(this.z, this.A, this.B, rt0Var, 0);
            default:
                return new f72(this.z, this.A, this.B, rt0Var, 1);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                break;
        }
        return ((f72) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        RelocationOptions relocationOptions = this.B;
        FileSystemPath fileSystemPath = this.A;
        FileSystemPath fileSystemPath2 = this.z;
        ov0 ov0Var = ov0.x;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                int i2 = this.y;
                if (i2 == 0) {
                    tn2.C(obj);
                    ol7 ol7VarH0 = fileSystemPath2.H0();
                    boolean overwrite = relocationOptions.getOverwrite();
                    fileSystemPath.getClass();
                    jg1 jg1Var = new jg1(fileSystemPath.H0(), overwrite, fileSystemPath instanceof FileSystemDirectory);
                    this.y = 1;
                    tn2 tn2VarF = ol7VarH0.f();
                    ol7 ol7VarN = tn2VarF.n();
                    ol7VarN.getClass();
                    Object objV = jg1Var.a.f().w(ol7VarN, jg1Var).v(tn2VarF.n(), this);
                    if (objV != ov0Var) {
                        objV = Unit.INSTANCE;
                    }
                    if (objV != ov0Var) {
                        objV = Unit.INSTANCE;
                    }
                    if (objV == ov0Var) {
                        return ov0Var;
                    }
                } else {
                    if (i2 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
            default:
                int i3 = this.y;
                if (i3 != 0) {
                    if (i3 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                ol7 ol7VarH1 = fileSystemPath2.H0();
                boolean overwrite2 = relocationOptions.getOverwrite();
                fileSystemPath.getClass();
                jg1 jg1Var2 = new jg1(fileSystemPath.H0(), overwrite2, fileSystemPath instanceof FileSystemDirectory);
                this.y = 1;
                Object objH = ol7VarH1.h(jg1Var2, this);
                return objH == ov0Var ? ov0Var : objH;
        }
    }
}
