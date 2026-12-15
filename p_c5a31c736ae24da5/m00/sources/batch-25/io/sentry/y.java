package io.sentry;

import defpackage.m17;
import defpackage.t17;
import defpackage.u17;
import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class y implements FilenameFilter {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return ((a0) obj).a(str);
            default:
                io.sentry.android.replay.j jVar = (io.sentry.android.replay.j) obj;
                str.getClass();
                if (u17.a0(str, ".jpg", false)) {
                    File file2 = new File(file, str);
                    String name = file2.getName();
                    name.getClass();
                    int iV0 = m17.v0(name, 0, 6, ".");
                    if (iV0 != -1) {
                        name = name.substring(0, iV0);
                    }
                    Long lZ = t17.Z(name);
                    if (lZ != null) {
                        jVar.e(file2, lZ.longValue(), null);
                    }
                }
                return false;
        }
    }
}
