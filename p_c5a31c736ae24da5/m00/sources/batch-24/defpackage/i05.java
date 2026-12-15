package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i05 extends un2 {
    public final /* synthetic */ int f;
    public final String g;
    public final v60 h;
    public final boolean i;

    public i05(String str, boolean z, int i) {
        this.f = i;
        switch (i) {
            case 1:
                v60 v60Var = v60.y;
                Objects.requireNonNull(str, "name == null");
                this.g = str;
                this.h = v60Var;
                this.i = z;
                break;
            case BinaryTag.INT /* 2 */:
                v60 v60Var2 = v60.y;
                Objects.requireNonNull(str, "name == null");
                this.g = str;
                this.h = v60Var2;
                this.i = z;
                break;
            default:
                v60 v60Var3 = v60.y;
                Objects.requireNonNull(str, "name == null");
                this.g = str;
                this.h = v60Var3;
                this.i = z;
                break;
        }
    }

    public final void c(m26 m26Var, Object obj) {
        int i = this.f;
        boolean z = this.i;
        String str = this.g;
        v60 v60Var = this.h;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                if (obj != null) {
                    v60Var.getClass();
                    String string = obj.toString();
                    if (string != null) {
                        m26Var.a(str, string, z);
                        break;
                    }
                }
                break;
            case 1:
                if (obj != null) {
                    v60Var.getClass();
                    String string2 = obj.toString();
                    if (string2 != null) {
                        m26Var.b(str, string2, z);
                        break;
                    }
                }
                break;
            default:
                if (obj != null) {
                    v60Var.getClass();
                    String string3 = obj.toString();
                    if (string3 != null) {
                        m26Var.c(str, string3, z);
                        break;
                    }
                }
                break;
        }
    }
}
