package expo.modules.observe;

import android.R;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import defpackage.fy;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lexpo/modules/observe/ObservabilityBackgroundWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "expo-observe_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class ObservabilityBackgroundWorker extends CoroutineWorker {
    public final fy E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ObservabilityBackgroundWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        Object obj = ((jt3) this).y.b.a.get("projectId");
        fy fyVar = null;
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = ((jt3) this).y.b.a.get("baseUrl");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (str != null && str2 != null) {
            fyVar = new fy(context, new sk6(context), str, str2);
        }
        this.E = fyVar;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0073 */
    /* JADX WARN: Code duplicated, block: B:37:0x0074 */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007a, code lost:
    
        if (r8.d(r0) == r7) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(tt0 r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof av4
            if (r0 == 0) goto L13
            r0 = r9
            av4 r0 = (av4) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            av4 r0 = new av4
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.x
            int r1 = r0.z
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            java.lang.String r6 = "EasObserve"
            fy r8 = r8.E
            ov0 r7 = ov0.x
            if (r1 == 0) goto L49
            if (r1 == r5) goto L45
            if (r1 == r4) goto L41
            if (r1 == r3) goto L3d
            if (r1 != r2) goto L36
            tn2.C(r9)     // Catch: java.lang.Exception -> L34
            goto L7d
        L34:
            r8 = move-exception
            goto L8a
        L36:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            a66.m(r8)
            r8 = 0
            return r8
        L3d:
            tn2.C(r9)     // Catch: java.lang.Exception -> L34
            goto L74
        L41:
            tn2.C(r9)     // Catch: java.lang.Exception -> L34
            goto L6b
        L45:
            tn2.C(r9)     // Catch: java.lang.Exception -> L34
            goto L62
        L49:
            tn2.C(r9)
            if (r8 != 0) goto L59
            java.lang.String r8 = "ObservabilityManager is null - missing projectId or baseUrl"
            android.util.Log.e(r6, r8)     // Catch: java.lang.Exception -> L34
            ft3 r8 = new ft3     // Catch: java.lang.Exception -> L34
            r8.<init>()     // Catch: java.lang.Exception -> L34
            return r8
        L59:
            r0.z = r5     // Catch: java.lang.Exception -> L34
            java.lang.Object r9 = r8.a(r0)     // Catch: java.lang.Exception -> L34
            if (r9 != r7) goto L62
            goto L7c
        L62:
            r0.z = r4     // Catch: java.lang.Exception -> L34
            java.lang.Object r9 = r8.c(r0)     // Catch: java.lang.Exception -> L34
            if (r9 != r7) goto L6b
            goto L7c
        L6b:
            r0.z = r3     // Catch: java.lang.Exception -> L34
            java.lang.Object r9 = r8.b(r0)     // Catch: java.lang.Exception -> L34
            if (r9 != r7) goto L74
            goto L7c
        L74:
            r0.z = r2     // Catch: java.lang.Exception -> L34
            java.lang.Object r8 = r8.d(r0)     // Catch: java.lang.Exception -> L34
            if (r8 != r7) goto L7d
        L7c:
            return r7
        L7d:
            java.lang.String r8 = "Successfully dispatched unsent metrics, logs, and spans"
            android.util.Log.d(r6, r8)     // Catch: java.lang.Exception -> L34
            ht3 r8 = new ht3     // Catch: java.lang.Exception -> L34
            a21 r9 = a21.c     // Catch: java.lang.Exception -> L34
            r8.<init>(r9)     // Catch: java.lang.Exception -> L34
            return r8
        L8a:
            java.lang.String r9 = "Failed to dispatch metrics, logs, and spans"
            android.util.Log.e(r6, r9, r8)
            gt3 r8 = new gt3
            r8.<init>()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.observe.ObservabilityBackgroundWorker.f(tt0):java.lang.Object");
    }

    public final Object g() {
        int i = Build.VERSION.SDK_INT;
        Context context = ((jt3) this).x;
        if (i >= 26) {
            yx.x();
            jm.t((NotificationManager) context.getSystemService(NotificationManager.class), lo4.b());
        }
        cq4 cq4Var = new cq4(context, "expo-observe-background");
        cq4Var.w.icon = R.drawable.ic_popup_sync;
        cq4Var.e = cq4.b("Sending metrics");
        cq4Var.j = -1;
        Notification notificationA = cq4Var.a();
        notificationA.getClass();
        return new sd2(551464385, notificationA, 0);
    }
}
