package expo.modules.interfaces.taskManager;

import android.content.Context;
import defpackage.f87;
import defpackage.gl0;
import expo.modules.notifications.service.NotificationsService;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lexpo/modules/interfaces/taskManager/TaskServiceProviderHelper;", "", "Landroid/content/Context;", "context", "Lf87;", "getTaskServiceImpl", "(Landroid/content/Context;)Lf87;", "expo-modules-core_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class TaskServiceProviderHelper {
    public static final TaskServiceProviderHelper a = new TaskServiceProviderHelper();

    public final f87 getTaskServiceImpl(Context context) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        context.getClass();
        try {
            wz1 wz1Var = xz1.Companion;
            Method method = xz1.class.getMethod("getPackageList", null);
            if (method != null) {
                Object objInvoke = method.invoke(null, null);
                List list = objInvoke instanceof List ? (List) objInvoke : null;
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (obj instanceof nz4) {
                            arrayList.add(obj);
                        }
                    }
                    List listW0 = gl0.W0(arrayList, new y94(24));
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = listW0.iterator();
                    while (it.hasNext()) {
                        it.next();
                    }
                    if (gl0.D0(arrayList2) != null) {
                        q80.b();
                    }
                }
            }
        } catch (ClassNotFoundException unused) {
        }
        return null;
    }
}
