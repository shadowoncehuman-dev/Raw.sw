package io.sentry.android.replay;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f implements Comparator {
    public final /* synthetic */ int x;

    public /* synthetic */ f(int i) {
        this.x = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                return a51.c(Long.valueOf(((k) obj).b), Long.valueOf(((k) obj2).b));
            default:
                return a51.c(Long.valueOf(((io.sentry.rrweb.b) obj).y), Long.valueOf(((io.sentry.rrweb.b) obj2).y));
        }
    }
}
