package defpackage;

import expo.modules.filesystem.FileSystemDirectory;
import expo.modules.filesystem.FileSystemPath;
import expo.modules.filesystem.RelocationOptions;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r62 extends i47 implements Function2 {
    public final /* synthetic */ FileSystemPath A;
    public final /* synthetic */ RelocationOptions B;
    public final /* synthetic */ int x;
    public int y;
    public final /* synthetic */ FileSystemDirectory z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r62(FileSystemDirectory fileSystemDirectory, FileSystemPath fileSystemPath, RelocationOptions relocationOptions, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.z = fileSystemDirectory;
        this.A = fileSystemPath;
        this.B = relocationOptions;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        switch (this.x) {
            case 0:
                return new r62(this.z, this.A, this.B, rt0Var, 0);
            default:
                return new r62(this.z, this.A, this.B, rt0Var, 1);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case 0:
                break;
        }
        return ((r62) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        RelocationOptions relocationOptions = this.B;
        FileSystemPath fileSystemPath = this.A;
        FileSystemDirectory fileSystemDirectory = this.z;
        ov0 ov0Var = ov0.x;
        switch (i) {
            case 0:
                int i2 = this.y;
                if (i2 == 0) {
                    tn2.C(obj);
                    if (relocationOptions == null) {
                        relocationOptions = new RelocationOptions(false, 1, null);
                    }
                    this.y = 1;
                    if (fileSystemDirectory.F0(fileSystemPath, relocationOptions, this) == ov0Var) {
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
                if (i3 == 0) {
                    tn2.C(obj);
                    if (relocationOptions == null) {
                        relocationOptions = new RelocationOptions(false, 1, null);
                    }
                    this.y = 1;
                    if (fileSystemDirectory.K0(fileSystemPath, relocationOptions, this) == ov0Var) {
                        return ov0Var;
                    }
                } else {
                    if (i3 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
        }
    }
}
