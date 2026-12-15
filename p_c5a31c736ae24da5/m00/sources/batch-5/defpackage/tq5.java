package defpackage;

import com.facebook.react.bridge.ReactApplicationContext;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tq5 extends o46 {
    public final ReactApplicationContext B;
    public final FileOutputStream C;
    public final String y;
    public final o46 z;
    public long A = 0L;
    public boolean D = false;

    public tq5(ReactApplicationContext reactApplicationContext, String str, o46 o46Var, String str2, boolean z) throws IOException {
        this.B = reactApplicationContext;
        this.y = str;
        this.z = o46Var;
        if (str2 != null) {
            boolean z2 = !z;
            String strReplace = str2.replace("?append=true", "");
            File canonicalFile = new File(strReplace).getCanonicalFile();
            File parentFile = canonicalFile.getParentFile();
            if (parentFile == null) {
                c82.l(dr0.i("Invalid output path: ", strReplace));
                throw null;
            }
            if (!parentFile.exists() && !parentFile.mkdirs() && !parentFile.exists()) {
                c82.l(dr0.h(parentFile, "Couldn't create dir: "));
                throw null;
            }
            if (canonicalFile.exists() && canonicalFile.isDirectory()) {
                c82.l(dr0.h(canonicalFile, "Output path is a directory: "));
                throw null;
            }
            if (canonicalFile.exists() || canonicalFile.createNewFile() || canonicalFile.exists()) {
                this.C = new FileOutputStream(canonicalFile, z2);
            } else {
                c82.l(dr0.h(canonicalFile, "Couldn't create file: "));
                throw null;
            }
        }
    }

    public final q60 B() {
        return new mv5(new sq5(this));
    }

    public final long q() {
        return this.z.q();
    }

    public final t94 w() {
        return this.z.w();
    }
}
