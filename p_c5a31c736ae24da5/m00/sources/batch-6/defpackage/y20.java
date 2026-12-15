package defpackage;

import expo.modules.kotlin.exception.CodedException;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Ly20;", "Lexpo/modules/kotlin/exception/CodedException;", "expo-blur_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class y20 extends CodedException {
    public final String x;

    public y20(String str) {
        super("Failed to create a blur target: ".concat(str), null);
        this.x = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.x;
    }
}
