package expo.modules.image.enums;

import expo.modules.kotlin.types.Enumerable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lexpo/modules/image/enums/ImageTransitionCacheSkip;", "Lexpo/modules/kotlin/types/Enumerable;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lgz2;", "cacheType", "", "skips", "(Lgz2;)Z", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "None", "Memory", "All", "expo-image_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum ImageTransitionCacheSkip implements Enumerable {
    None("none"),
    Memory("memory"),
    All("all");

    private static final /* synthetic */ EnumEntries $ENTRIES = lq7.u(values());
    private final String value;

    ImageTransitionCacheSkip(String str) {
        this.value = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public final boolean skips(gz2 cacheType) {
        cacheType.getClass();
        int i = p23.a[ordinal()];
        if (i != 1) {
            gz2 gz2Var = gz2.B;
            if (i != 2) {
                if (i == 3) {
                    return cacheType == gz2Var || cacheType == gz2.A;
                }
                c82.b();
                return false;
            }
            if (cacheType == gz2Var) {
                return true;
            }
        }
        return false;
    }
}
