package defpackage;

import android.graphics.drawable.Drawable;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sh2 extends sl1 {
    public final /* synthetic */ int y;
    public final /* synthetic */ ph2 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sh2(ph2 ph2Var, ph2 ph2Var2, int i) {
        super(ph2Var);
        this.y = i;
        this.z = ph2Var2;
    }

    public final Class a() {
        switch (this.y) {
        }
        return Drawable.class;
    }

    public final int e() {
        int i = this.y;
        ph2 ph2Var = this.z;
        switch (i) {
            case 0:
                return ((p) ph2Var).a();
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return ((l18) ph2Var).a();
            case 2:
                return ((an2) ph2Var).a();
            default:
                return ((r0) ph2Var).a();
        }
    }

    public final void recycle() {
        int i = this.y;
        ph2 ph2Var = this.z;
        switch (i) {
            case 0:
                ((p) ph2Var).c();
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                ((l18) ph2Var).c();
                break;
            case 2:
                ((an2) ph2Var).c();
                break;
            default:
                ((r0) ph2Var).c();
                break;
        }
    }
}
