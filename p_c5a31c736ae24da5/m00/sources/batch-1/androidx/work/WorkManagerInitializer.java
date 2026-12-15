package androidx.work;

import android.content.Context;
import defpackage.w43;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class WorkManagerInitializer implements w43 {
    public static final String a = fa2.r("WrkMgrInitializer");

    @Override // defpackage.w43
    public final Object create(Context context) {
        fa2.m().a(a, "Initializing WorkManager with default configuration.");
        o58.b(context, new hp0(new vo4(17)));
        return o58.a(context);
    }

    @Override // defpackage.w43
    public final List dependencies() {
        return Collections.EMPTY_LIST;
    }
}
