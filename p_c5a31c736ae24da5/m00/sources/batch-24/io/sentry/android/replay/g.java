package io.sentry.android.replay;

import defpackage.go3;
import defpackage.pj2;
import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.r5;
import io.sentry.r6;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g extends go3 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ j y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(j jVar, int i) {
        super(0);
        this.x = i;
        this.y = jVar;
    }

    @Override // defpackage.pj2
    public final Object invoke() throws IOException {
        int i = this.x;
        File file = null;
        j jVar = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                if (jVar.p() != null) {
                    file = new File(jVar.p(), ".ongoing_segment");
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                }
                return file;
            default:
                r6 r6Var = jVar.x;
                io.sentry.protocol.w wVar = jVar.y;
                r6Var.getClass();
                wVar.getClass();
                String cacheDirPath = r6Var.getCacheDirPath();
                if (cacheDirPath == null || cacheDirPath.length() == 0) {
                    r6Var.getLogger().t(r5.WARNING, "SentryOptions.cacheDirPath is not set, session replay is no-op", new Object[0]);
                    return null;
                }
                String cacheDirPath2 = r6Var.getCacheDirPath();
                cacheDirPath2.getClass();
                File file2 = new File(cacheDirPath2, "replay_" + wVar);
                file2.mkdirs();
                return file2;
        }
    }
}
