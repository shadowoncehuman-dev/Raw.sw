package defpackage;

import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pf8 {
    public static final pf8 b = new pf8(0);
    public static final pf8 c = new pf8(1);
    public static final pf8 d = new pf8(2);
    public static final pf8 e = new pf8(3);
    public static final pf8 f = new pf8(4);
    public static final pf8 g = new pf8(5);
    public static final pf8 h = new pf8(6);
    public static final pf8 i = new pf8(7);
    public static final pf8 j = new pf8(8);
    public static final pf8 k = new pf8(9);
    public static final pf8 l = new pf8(10);
    public static final pf8 m = new pf8(11);
    public static final pf8 n = new pf8(12);
    public static final pf8 o = new pf8(13);
    public final /* synthetic */ int a;

    public /* synthetic */ pf8(int i2) {
        this.a = i2;
    }

    public final boolean a(int i2) {
        switch (this.a) {
            case 0:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                switch (i2) {
                    case 0:
                    case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return true;
                    default:
                        return false;
                }
            case 2:
                return i2 == 0 || i2 == 1 || i2 == 2;
            case 3:
                return t78.P(i2) != 0;
            case 4:
                return i2 == 0 || i2 == 1 || i2 == 2;
            case 5:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5;
            case 6:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
            case 7:
                return i2 == 0 || i2 == 1 || i2 == 2;
            case 8:
                return i2 == 0 || i2 == 1;
            case 9:
                return i2 == 1 || i2 == 2;
            case 10:
                return d37.b(i2) != 0;
            case 11:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5;
            case 12:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
            default:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
        }
    }
}
