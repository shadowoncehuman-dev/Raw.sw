package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d17 implements df4 {
    public final /* synthetic */ int a;
    public final df4 b;

    public /* synthetic */ d17(df4 df4Var, int i) {
        this.a = i;
        this.b = df4Var;
    }

    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        switch (this.a) {
            case 0:
                break;
            default:
                break;
        }
        return true;
    }

    public final cf4 b(Object obj, int i, int i2, hy4 hy4Var) {
        Uri uriFromFile;
        int i3 = this.a;
        df4 df4Var = this.b;
        switch (i3) {
            case 0:
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    uriFromFile = null;
                } else if (str.charAt(0) == '/') {
                    uriFromFile = Uri.fromFile(new File(str));
                } else {
                    Uri uri = Uri.parse(str);
                    uriFromFile = uri.getScheme() == null ? Uri.fromFile(new File(str)) : uri;
                }
                if (uriFromFile == null || !df4Var.a(uriFromFile)) {
                    return null;
                }
                return df4Var.b(uriFromFile, i, i2, hy4Var);
            default:
                return df4Var.b(new go2((URL) obj), i, i2, hy4Var);
        }
    }
}
