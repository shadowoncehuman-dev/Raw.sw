package defpackage;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g35 {
    public static final i35 b = new i35();
    public final String a;

    public g35(File file) {
        String strT = dr0.t(file.getPath(), "/dev.expo.modules.core.logging.dev.expo.updates");
        this.a = strT;
        File file2 = new File(strT);
        if (file2.exists() || file2.createNewFile()) {
            return;
        }
        c82.l("Unable to create file at path ".concat(strT));
        throw null;
    }

    public static void a(g35 g35Var, String str) {
        w53 w53Var = new w53(23);
        g35Var.getClass();
        str.getClass();
        f35 f35Var = new f35(g35Var, str, w53Var, 1);
        b.getClass();
        i35.a.execute(new h35(0, f35Var));
    }

    public final long b() {
        Object z46Var;
        File file = new File(this.a);
        if (!file.exists()) {
            return 0L;
        }
        try {
            z46Var = Long.valueOf(file.length());
        } catch (Throwable th) {
            z46Var = new z46(th);
        }
        if (z46Var instanceof z46) {
            z46Var = 0L;
        }
        return ((Number) z46Var).longValue();
    }

    public final ArrayList c() throws IOException {
        File file = new File(this.a);
        Charset charsetDefaultCharset = Charset.defaultCharset();
        charsetDefaultCharset.getClass();
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), charsetDefaultCharset));
        try {
            for (String str : new rq0(new cl(2, bufferedReader))) {
                str.getClass();
                arrayList.add(str);
            }
            bufferedReader.close();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((String) obj).length() > 0) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                qj8.f(bufferedReader, th);
                throw th2;
            }
        }
    }
}
