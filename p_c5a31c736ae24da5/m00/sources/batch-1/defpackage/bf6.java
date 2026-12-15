package defpackage;

import com.facebook.imageutils.JfifUtil;
import expo.modules.screenorientation.enums.OrientationAttr;
import expo.modules.screenorientation.enums.OrientationLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bf6 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ ef6 y;

    public /* synthetic */ bf6(ef6 ef6Var, int i) {
        this.x = i;
        this.y = ef6Var;
    }

    public final Object invoke(Object obj, Object obj2) throws i83 {
        int i = this.x;
        ef6 ef6Var = this.y;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                Object obj3 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj3.getClass();
                OrientationLock orientationLock = (OrientationLock) obj3;
                try {
                    ef6Var.a().setRequestedOrientation(orientationLock.toPlatformInt$expo_screen_orientation_release());
                    return Unit.INSTANCE;
                } catch (a83 e) {
                    throw new i83(orientationLock.getValue(), e);
                }
            default:
                Object obj4 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj4.getClass();
                ef6Var.a().setRequestedOrientation(((OrientationAttr) obj4).getValue());
                return Unit.INSTANCE;
        }
    }
}
