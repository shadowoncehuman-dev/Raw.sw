package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class pd2 {
    public static final int[] a = {65536, 1330926671};
    public static final l63 b = new l63(1, 1000, 1);

    public static Integer a(ByteBuffer byteBuffer) {
        int i = byteBuffer.getInt(0);
        int i2 = 0;
        while (true) {
            if (i2 >= 2) {
                i2 = -1;
                break;
            }
            if (i == a[i2]) {
                break;
            }
            i2++;
        }
        if (i2 < 0) {
            return null;
        }
        int i3 = byteBuffer.getShort(4) & 65535;
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i4 * 16;
            if (byteBuffer.getInt(i5 + 12) == 1719034226) {
                return Integer.valueOf(byteBuffer.getInt(i5 + 20));
            }
        }
        return null;
    }

    public static l63 b(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferOrder = byteBuffer.duplicate().order(ByteOrder.BIG_ENDIAN);
        try {
            byteBufferOrder.getClass();
            Integer numA = a(byteBufferOrder);
            if (numA == null) {
                return null;
            }
            int iIntValue = numA.intValue();
            int i = byteBufferOrder.getShort(iIntValue + 4) & 65535;
            int i2 = byteBufferOrder.getShort(iIntValue + 8) & 65535;
            int i3 = 65535 & byteBufferOrder.getShort(iIntValue + 10);
            if (i3 < 20) {
                return null;
            }
            for (int i4 = 0; i4 < i2; i4++) {
                int i5 = (i4 * i3) + iIntValue + i;
                if (byteBufferOrder.getInt(i5) == 2003265652) {
                    int iRound = Math.round(byteBufferOrder.getInt(i5 + 4) / 65536.0f);
                    int iRound2 = Math.round(byteBufferOrder.getInt(i5 + 12) / 65536.0f);
                    l63 l63Var = new l63(iRound, iRound2, 1);
                    l63 l63Var2 = b;
                    int i6 = ((j63) l63Var2).x;
                    int i7 = ((j63) l63Var2).y;
                    if (iRound > i7 || i6 > iRound || iRound2 > i7 || i6 > iRound2 || iRound > iRound2) {
                        return null;
                    }
                    return l63Var;
                }
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static List c(l63 l63Var) {
        j63 j63VarW = j93.W(100, new l63(100, 900, 1));
        ArrayList arrayList = new ArrayList(il0.j0(j63VarW, 10));
        Iterator it = j63VarW.iterator();
        while (true) {
            k63 k63Var = (k63) it;
            if (!k63Var.z) {
                return gl0.b1(gl0.e1(arrayList));
            }
            arrayList.add(Integer.valueOf(j93.i(k63Var.nextInt(), l63Var)));
        }
    }
}
