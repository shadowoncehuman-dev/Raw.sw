package expo.modules.imagemanipulator;

import defpackage.p76;
import expo.modules.kotlin.sharedobjects.SharedObject;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lexpo/modules/imagemanipulator/ImageManipulatorContext;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "expo-image-manipulator_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class ImageManipulatorContext extends SharedObject {
    public final t58 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageManipulatorContext(p76 p76Var, t58 t58Var) {
        super(p76Var);
        p76Var.getClass();
        this.z = t58Var;
    }

    public final void D0(n23 n23Var) {
        t58 t58Var = this.z;
        t58Var.getClass();
        t58Var.A = qj8.b((nv0) t58Var.y, new ii((mc1) t58Var.A, n23Var, null, 21));
    }
}
