package defpackage;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yi0 {
    public final String a;
    public final HashMap b = new HashMap();

    public yi0(String str) {
        this.a = str;
    }

    public final File a(Uri uri) {
        String encodedPath = uri.getEncodedPath();
        encodedPath.getClass();
        int iP0 = m17.p0(encodedPath, '/', 1, 4);
        String strDecode = Uri.decode(encodedPath.substring(1, iP0));
        String strDecode2 = Uri.decode(encodedPath.substring(iP0 + 1));
        strDecode2.getClass();
        File file = (File) this.b.get(strDecode);
        if (file == null) {
            p70.s(d37.j(uri, "Unable to find configured root for "));
            return null;
        }
        File file2 = new File(file, strDecode2);
        try {
            File canonicalFile = file2.getCanonicalFile();
            canonicalFile.getClass();
            r42 r42VarY = ak4.y(canonicalFile);
            List list = r42VarY.b;
            r42 r42VarY2 = ak4.y(file);
            List list2 = r42VarY2.b;
            boolean zEquals = r42VarY.a.equals(r42VarY2.a);
            boolean zEquals2 = false;
            if (zEquals && list.size() >= list2.size()) {
                zEquals2 = list.subList(0, list2.size()).equals(list2);
            }
            if (zEquals2) {
                return canonicalFile;
            }
            throw new SecurityException("Resolved path jumped beyond configured root");
        } catch (IOException unused) {
            p70.s(dr0.h(file2, "Failed to resolve canonical path for "));
            return null;
        }
    }
}
