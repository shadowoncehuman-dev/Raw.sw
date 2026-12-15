package defpackage;

import java.io.File;
import java.util.List;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tl7 implements df4 {
    public static final tl7 b = new tl7(0);
    public final /* synthetic */ int a;

    public /* synthetic */ tl7(int i) {
        this.a = i;
    }

    public final boolean a(Object obj) {
        switch (this.a) {
            case 0:
                return true;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                String str = (String) obj;
                str.getClass();
                return u17.h0(str, "data:", false);
            case 2:
                ((b30) obj).getClass();
                return true;
            case 3:
                return true;
            case 4:
                ((a61) obj).getClass();
                return true;
            case 5:
                ho2 ho2Var = (ho2) obj;
                ho2Var.getClass();
                return ho2Var.j != null;
            case 6:
                return false;
            default:
                ((ra7) obj).getClass();
                return true;
        }
    }

    public final cf4 b(Object obj, int i, int i2, hy4 hy4Var) {
        switch (this.a) {
            case 0:
                return new cf4(new vu4(obj), new g80(2, obj));
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                String str = (String) obj;
                str.getClass();
                hy4Var.getClass();
                return new cf4(new vu4(str), new qw(str, 0));
            case 2:
                b30 b30Var = (b30) obj;
                b30Var.getClass();
                hy4Var.getClass();
                List<String> pathSegments = b30Var.a.getPathSegments();
                pathSegments.getClass();
                String str2 = (String) gl0.E0(0, pathSegments);
                return new cf4(new vu4(b30Var), new s20(str2 != null ? str2 : null, b30Var.b, b30Var.c));
            case 3:
                File file = (File) obj;
                return new cf4(new vu4(file), new g80(0, file));
            case 4:
                a61 a61Var = (a61) obj;
                a61Var.getClass();
                hy4Var.getClass();
                return new cf4(new vu4(a61Var), new g80(a61Var.a));
            case 5:
                ho2 ho2Var = (ho2) obj;
                ho2Var.getClass();
                hy4Var.getClass();
                String str3 = ho2Var.j;
                if (str3 == null) {
                    return null;
                }
                return new cf4(ho2Var, new r94(new File(str3)));
            case 6:
                return null;
            default:
                ra7 ra7Var = (ra7) obj;
                ra7Var.getClass();
                hy4Var.getClass();
                List<String> pathSegments2 = ra7Var.a.getPathSegments();
                pathSegments2.getClass();
                return new cf4(new vu4(ra7Var), new qw(u17.f0(gl0.H0(pathSegments2, "/", null, null, null, 62), "\\", "/"), 1));
        }
    }
}
