package defpackage;

import com.facebook.imageutils.JfifUtil;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ci extends u53 {
    public final /* synthetic */ int p;

    public /* synthetic */ ci(int i) {
        this.p = i;
    }

    public static ev1 J(y05 y05Var) {
        String strV = y05Var.v();
        strV.getClass();
        String strV2 = y05Var.v();
        strV2.getClass();
        return new ev1(strV, strV2, y05Var.u(), y05Var.u(), Arrays.copyOfRange(y05Var.a, y05Var.b, y05Var.c));
    }

    @Override // defpackage.u53
    public final jd4 m(od4 od4Var, ByteBuffer byteBuffer) {
        switch (this.p) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                be0 be0Var = new be0(byteBuffer.array(), byteBuffer.limit());
                be0Var.t(12);
                int iF = (be0Var.f() + be0Var.i(12)) - 4;
                be0Var.t(44);
                be0Var.u(be0Var.i(12));
                be0Var.t(16);
                ArrayList arrayList = new ArrayList();
                while (be0Var.f() < iF) {
                    be0Var.t(48);
                    int i = be0Var.i(8);
                    be0Var.t(4);
                    int iF2 = be0Var.f() + be0Var.i(12);
                    String str = null;
                    String str2 = null;
                    while (be0Var.f() < iF2) {
                        int i2 = be0Var.i(8);
                        int i3 = be0Var.i(8);
                        int iF3 = be0Var.f() + i3;
                        if (i2 == 2) {
                            int i4 = be0Var.i(16);
                            be0Var.t(8);
                            if (i4 == 3) {
                                while (be0Var.f() < iF3) {
                                    int i5 = be0Var.i(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[i5];
                                    be0Var.l(bArr, i5);
                                    String str3 = new String(bArr, charset);
                                    int i6 = be0Var.i(8);
                                    for (int i7 = 0; i7 < i6; i7++) {
                                        be0Var.u(be0Var.i(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (i2 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[i3];
                            be0Var.l(bArr2, i3);
                            str2 = new String(bArr2, charset2);
                        }
                        be0Var.q(iF3 * 8);
                    }
                    be0Var.q(iF2 * 8);
                    if (str != null && str2 != null) {
                        arrayList.add(new bi(i, str.concat(str2)));
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new jd4(arrayList);
            default:
                return new jd4(new fd4[]{J(new y05(byteBuffer.array(), byteBuffer.limit()))});
        }
    }
}
