package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xv0 extends k26 {
    public final /* synthetic */ int a;
    public final z47 b;
    public final Object c;
    public final Object d;

    public xv0(k26 k26Var, Function2 function2) {
        this.a = 0;
        this.c = k26Var;
        this.d = function2;
        this.b = new z47(new jd(13, this));
    }

    public final long contentLength() {
        switch (this.a) {
            case 0:
                break;
        }
        return ((Number) this.b.getValue()).longValue();
    }

    public final t94 contentType() {
        switch (this.a) {
            case 0:
                return ((k26) this.c).contentType();
            default:
                String str = (String) this.d;
                if (str == null) {
                    return null;
                }
                Pattern pattern = t94.d;
                try {
                    return ej2.m(str);
                } catch (IllegalArgumentException unused) {
                    return null;
                }
        }
    }

    public final void writeTo(p60 p60Var) throws IOException {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                lv5 lv5Var = new lv5(new zv0(p60Var, ((Number) this.b.getValue()).longValue(), (Function2) this.d));
                ((k26) obj).writeTo(lv5Var);
                lv5Var.flush();
                return;
            default:
                InputStream inputStreamN = ((ol7) obj).n();
                try {
                    p60Var.D(q40.E(inputStreamN));
                    inputStreamN.close();
                    return;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        qj8.f(inputStreamN, th);
                        throw th2;
                    }
                }
        }
    }

    public xv0(ol7 ol7Var, String str) {
        this.a = 1;
        this.c = ol7Var;
        this.d = str;
        this.b = new z47(new jd(21, ol7Var));
    }
}
