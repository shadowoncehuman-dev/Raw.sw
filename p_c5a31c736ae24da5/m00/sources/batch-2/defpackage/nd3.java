package defpackage;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class nd3 {
    public final String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            df3 df3Var = new df3(stringWriter);
            df3Var.B = true;
            tg7 tg7Var = vg7.a;
            er4.d(df3Var, this);
            return stringWriter.toString();
        } catch (IOException e) {
            p70.g(e);
            return null;
        }
    }
}
