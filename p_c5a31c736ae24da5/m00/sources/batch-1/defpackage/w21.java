package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface w21 extends o21 {
    Uri b();

    void close();

    long e(f31 f31Var);

    default Map q() {
        return Collections.EMPTY_MAP;
    }

    void w(h71 h71Var);
}
