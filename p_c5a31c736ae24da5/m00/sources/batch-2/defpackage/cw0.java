package defpackage;

import java.io.File;
import java.io.FileFilter;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class cw0 implements FileFilter {
    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        wz5 wz5Var = bw0.b;
        String name = file.getName();
        name.getClass();
        return wz5Var.b(name);
    }
}
