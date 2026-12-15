package defpackage;

import android.os.StrictMode;
import com.facebook.soloader.SoLoader;
import com.facebook.soloader.d;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class fi1 extends ks6 {
    public final File a;
    public int b;
    public final List c = Arrays.asList(new String[0]);

    public fi1(File file, int i) {
        this.a = file;
        this.b = i;
    }

    public String b() {
        return "DirectorySoSource";
    }

    public int c(String str, int i, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        if (SoLoader.b == null) {
            a66.m("SoLoader.init() not yet called");
            return 0;
        }
        boolean zContains = this.c.contains(str);
        File file = this.a;
        if (zContains) {
            StringBuilder sbO = pa3.o(str, " is on the denyList, skip loading from ");
            sbO.append(file.getCanonicalPath());
            hm5.I(sbO.toString());
            return 0;
        }
        File file2 = new File(file, str);
        if (!file2.exists()) {
            file2 = null;
        }
        if (file2 == null) {
            StringBuilder sbO2 = pa3.o(str, " file not found on ");
            sbO2.append(file.getCanonicalPath());
            hm5.k0("SoLoader", sbO2.toString());
            return 0;
        }
        String canonicalPath = file2.getCanonicalPath();
        hm5.I(str + " file found at " + canonicalPath);
        if ((i & 1) != 0 && (this.b & 2) != 0) {
            hm5.I(str + " loaded implicitly");
            return 2;
        }
        if ((this.b & 1) != 0) {
            up1 up1Var = new up1();
            up1Var.x = file2;
            FileInputStream fileInputStream = new FileInputStream(file2);
            up1Var.y = fileInputStream;
            up1Var.z = fileInputStream.getChannel();
            try {
                d.b(str, up1Var, i, threadPolicy);
                up1Var.close();
            } catch (Throwable th) {
                try {
                    up1Var.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } else {
            hm5.I("Not resolving dependencies for " + str);
        }
        try {
            SoLoader.b.n(i, canonicalPath);
            return 1;
        } catch (UnsatisfiedLinkError e) {
            throw v05.G(str, e);
        }
    }

    public String toString() {
        String name;
        File file = this.a;
        try {
            name = String.valueOf(file.getCanonicalPath());
        } catch (IOException unused) {
            name = file.getName();
        }
        return b() + "[root = " + name + " flags = " + this.b + ']';
    }
}
