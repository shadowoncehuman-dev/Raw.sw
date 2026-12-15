package defpackage;

import java.util.List;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sm8 extends jb8 {
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sm8(String str, int i) {
        super(str);
        this.z = i;
    }

    public final vb8 e(fk6 fk6Var, List list) {
        int i = this.z;
        bc8 bc8Var = vb8.p;
        switch (i) {
            case 0:
                return bc8Var;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
            case 2:
                return this;
            case 3:
                return new gb8(Double.valueOf(0.0d));
            default:
                return bc8Var;
        }
    }
}
