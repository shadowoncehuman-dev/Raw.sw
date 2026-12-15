package defpackage;

import expo.modules.kotlin.exception.CodedException;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Li32;", "Lm61;", "expo-modules-core_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class i32 extends m61 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i32(String str, fk3 fk3Var, lh7 lh7Var, CodedException codedException) {
        super("Cannot cast value for field '" + str + "' ('" + fk3Var + "') in record '" + lh7Var + "'.", codedException);
        str.getClass();
        fk3Var.getClass();
        lh7Var.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i32(String str, lh7 lh7Var, Object obj, CodedException codedException) {
        super("Cannot cast value for field '" + str + "' ('" + lh7Var + "') in record '" + obj + "'.", codedException);
        str.getClass();
    }
}
