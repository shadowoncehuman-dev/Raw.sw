package defpackage;

import io.github.expo.modules.v2.types.CppType;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class gu2 {
    public static final x80 a;
    public static final String[] b;
    public static final String[] c;
    public static final String[] d;

    static {
        x80 x80Var = x80.A;
        a = pr2.j("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
        b = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        c = new String[64];
        String[] strArr = new String[CppType.NULLABLE];
        for (int i = 0; i < 256; i++) {
            String binaryString = Integer.toBinaryString(i);
            binaryString.getClass();
            String strReplace = rq7.h("%8s", new Object[]{binaryString}).replace(' ', '0');
            strReplace.getClass();
            strArr[i] = strReplace;
        }
        d = strArr;
        String[] strArr2 = c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i2 = iArr[0];
        strArr2[i2 | 8] = bv0.j(new StringBuilder(), strArr2[i2], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i3 = 0; i3 < 3; i3++) {
            int i4 = iArr2[i3];
            int i5 = iArr[0];
            String[] strArr3 = c;
            int i6 = i5 | i4;
            strArr3[i6] = strArr3[i5] + '|' + strArr3[i4];
            StringBuilder sb = new StringBuilder();
            sb.append(strArr3[i5]);
            sb.append('|');
            strArr3[i6 | 8] = bv0.j(sb, strArr3[i4], "|PADDED");
        }
        int length = c.length;
        for (int i7 = 0; i7 < length; i7++) {
            String[] strArr4 = c;
            if (strArr4[i7] == null) {
                strArr4[i7] = d[i7];
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0067 */
    public static String a(boolean z, int i, int i2, int i3, int i4) {
        String strF0;
        String str;
        String[] strArr = b;
        String strH = i3 < strArr.length ? strArr[i3] : rq7.h("0x%02x", new Object[]{Integer.valueOf(i3)});
        if (i4 == 0) {
            strF0 = "";
        } else {
            String[] strArr2 = d;
            if (i3 == 2 || i3 == 3) {
                strF0 = strArr2[i4];
            } else if (i3 == 4 || i3 == 6) {
                strF0 = i4 == 1 ? "ACK" : strArr2[i4];
            } else if (i3 == 7 || i3 == 8) {
                strF0 = strArr2[i4];
            } else {
                String[] strArr3 = c;
                if (i4 < strArr3.length) {
                    str = strArr3[i4];
                    str.getClass();
                } else {
                    str = strArr2[i4];
                }
                if (i3 != 5 || (i4 & 4) == 0) {
                    strF0 = (i3 != 0 || (i4 & 32) == 0) ? str : u17.f0(str, "PRIORITY", "COMPRESSED");
                } else {
                    strF0 = u17.f0(str, "HEADERS", "PUSH_PROMISE");
                }
            }
        }
        return rq7.h("%s 0x%08x %5d %-13s %s", new Object[]{z ? "<<" : ">>", Integer.valueOf(i), Integer.valueOf(i2), strH, strF0});
    }
}
