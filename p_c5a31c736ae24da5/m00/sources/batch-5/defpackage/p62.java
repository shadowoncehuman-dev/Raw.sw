package defpackage;

import expo.modules.filesystem.FileSystemFile;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p62 extends i47 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ FileSystemFile y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p62(FileSystemFile fileSystemFile, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.y = fileSystemFile;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        switch (this.x) {
            case 0:
                return new p62(this.y, rt0Var, 0);
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return new p62(this.y, rt0Var, 1);
            default:
                return new p62(this.y, rt0Var, 2);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case 0:
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                break;
        }
        return ((p62) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        FileSystemFile fileSystemFile = this.y;
        switch (i) {
            case 0:
                tn2.C(obj);
                return fileSystemFile.Q0();
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                tn2.C(obj);
                return fileSystemFile.W0();
            default:
                tn2.C(obj);
                return fileSystemFile.P0();
        }
    }
}
