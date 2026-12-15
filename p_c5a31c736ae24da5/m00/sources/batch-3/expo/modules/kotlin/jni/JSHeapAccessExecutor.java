package expo.modules.kotlin.jni;

import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H'J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\t\u001a\u00020\bH'¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lexpo/modules/kotlin/jni/JSHeapAccessExecutor;", "", "runOnQueue", "", "runnable", "Ljava/lang/Runnable;", "onCancellation", "runOnQueueSync", "", "invalidate", "expo-modules-core_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public interface JSHeapAccessExecutor {
    void invalidate();

    boolean runOnQueue(Runnable runnable, Runnable onCancellation);

    void runOnQueueSync(Runnable runnable);
}
