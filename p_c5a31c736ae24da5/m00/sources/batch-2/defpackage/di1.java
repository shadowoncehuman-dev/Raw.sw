package defpackage;

import android.os.StrictMode;
import com.facebook.soloader.SoLoader;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class di1 extends ks6 {
    public be1 a;
    public HashSet b;

    @Override // defpackage.ks6
    public final String b() {
        return "DirectSplitSoSource";
    }

    @Override // defpackage.ks6
    public final int c(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        String strN;
        HashSet hashSet = this.b;
        if (hashSet == null) {
            a66.m("prepare not called");
            return 0;
        }
        if (hashSet.contains(str)) {
            HashSet hashSet2 = this.b;
            if (hashSet2 != null && this.a != null) {
                if (hashSet2.contains(str)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(SoLoader.d.getApplicationInfo().sourceDir);
                    sb.append("!/lib/");
                    strN = pa3.n(sb, (String) this.a.y, "/", str);
                } else {
                    strN = null;
                }
                strN.getClass();
                System.load(strN);
                return 1;
            }
            a66.m("prepare not called");
        }
        return 0;
    }

    @Override // defpackage.ks6
    public final void d(int i) throws IOException {
        InputStream inputStreamOpen = SoLoader.d.getAssets().open("base.soloader-manifest");
        try {
            this.a = be1.t(inputStreamOpen);
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            this.b = new HashSet((List) this.a.z);
        } catch (Throwable th) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
