package defpackage;

import android.content.Context;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface nz4 {
    default List createApplicationLifecycleListeners(Context context) {
        return Collections.EMPTY_LIST;
    }

    default List createInternalModules(Context context) {
        return Collections.EMPTY_LIST;
    }

    default List createReactActivityHandlers(Context context) {
        return Collections.EMPTY_LIST;
    }

    default List createReactActivityLifecycleListeners(Context context) {
        return Collections.EMPTY_LIST;
    }

    default List createReactNativeHostHandlers(Context context) {
        return Collections.EMPTY_LIST;
    }

    default List createSingletonModules(Context context) {
        return Collections.EMPTY_LIST;
    }
}
