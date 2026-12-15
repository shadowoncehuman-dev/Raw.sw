package io.sentry.android.core;

import io.sentry.r5;
import java.io.File;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class w1 implements Consumer {
    public final /* synthetic */ x1 a;

    public /* synthetic */ w1(x1 x1Var) {
        this.a = x1Var;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        File file = (File) obj;
        x1 x1Var = this.a;
        x1Var.getClass();
        if (file == null || file.delete()) {
            return;
        }
        x1Var.a.t(r5.WARNING, "Failed to delete late Perfetto trace file %s", file.getPath());
    }
}
