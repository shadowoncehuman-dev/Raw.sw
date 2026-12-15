package expo.modules.appmetrics;

import android.content.Context;
import defpackage.nz4;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lexpo/modules/appmetrics/AppMetricsPackage;", "Lnz4;", "expo-app-metrics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AppMetricsPackage implements nz4 {
    @Override // defpackage.nz4
    public final List createApplicationLifecycleListeners(Context context) {
        return hl0.S(new hi());
    }

    @Override // defpackage.nz4
    public final List createReactActivityHandlers(Context context) {
        return hl0.S(new xi());
    }

    @Override // defpackage.nz4
    public final List createReactActivityLifecycleListeners(Context context) {
        return hl0.S(new gi());
    }
}
