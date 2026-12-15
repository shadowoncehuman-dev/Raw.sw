package expo.modules.kotlin.services;

import com.facebook.react.bridge.ReactApplicationContext;
import defpackage.hl0;
import expo.modules.notifications.service.NotificationsService;
import java.io.File;
import java.io.IOException;
import java.util.EnumSet;
import java.util.Iterator;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lexpo/modules/kotlin/services/FilePermissionService;", "Lexpo/modules/kotlin/services/Service;", "<init>", "()V", "s42", "expo-modules-core_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public class FilePermissionService implements Service {
    public static EnumSet d(ReactApplicationContext reactApplicationContext, String str) {
        EnumSet enumSetNoneOf;
        Object next;
        String str2;
        s42 s42Var = s42.y;
        s42 s42Var2 = s42.x;
        try {
            String canonicalPath = new File(str).getCanonicalPath();
            Iterator it = hl0.T(reactApplicationContext.getFilesDir().getCanonicalPath(), reactApplicationContext.getCacheDir().getCanonicalPath()).iterator();
            do {
                enumSetNoneOf = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                str2 = (String) next;
                canonicalPath.getClass();
                if (u17.h0(canonicalPath, str2 + "/", false)) {
                    break;
                }
            } while (!t73.d(str2, canonicalPath));
            if (((String) next) != null) {
                enumSetNoneOf = EnumSet.of(s42Var2, s42Var);
            }
        } catch (IOException unused) {
            enumSetNoneOf = EnumSet.noneOf(s42.class);
        }
        if (enumSetNoneOf == null) {
            File file = new File(str);
            enumSetNoneOf = EnumSet.noneOf(s42.class);
            if (file.canRead()) {
                enumSetNoneOf.add(s42Var2);
            }
            if (file.canWrite()) {
                enumSetNoneOf.add(s42Var);
            }
            enumSetNoneOf.getClass();
        }
        return enumSetNoneOf;
    }
}
