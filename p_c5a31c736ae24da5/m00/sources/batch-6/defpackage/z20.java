package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class z20 {
    public static final HashMap a = new HashMap();
    public static final HashMap b = new HashMap();
    public static final Map c;

    static {
        List listT = hl0.T(new Character[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '#', '$', '%', '*', '+', ',', '-', '.', ':', ';', '=', '?', '@', '[', ']', '^', '_', '{', '|', '}', '~'});
        ArrayList arrayList = new ArrayList(il0.j0(listT, 10));
        int i = 0;
        for (Object obj : listT) {
            int i2 = i + 1;
            if (i < 0) {
                hl0.c0();
                throw null;
            }
            Character ch = (Character) obj;
            ch.getClass();
            arrayList.add(new Pair(ch, Integer.valueOf(i)));
            i = i2;
        }
        c = x14.a0(arrayList);
    }

    public static int a(int i, int i2, String str) {
        int i3 = 0;
        while (i < i2) {
            Integer num = (Integer) c.get(Character.valueOf(str.charAt(i)));
            int iIntValue = num != null ? num.intValue() : -1;
            if (iIntValue != -1) {
                i3 = (i3 * 83) + iIntValue;
            }
            i++;
        }
        return i3;
    }

    public static double b(double[] dArr, boolean z, int i, int i2, int i3, int i4) {
        if (z) {
            dArr[(i2 * i3) + i] = Math.cos(((((double) i3) * 3.141592653589793d) * ((double) i)) / ((double) i4));
        }
        return dArr[(i2 * i3) + i];
    }

    public static int c(float f) {
        float fG = j93.g(f, 0.0f, 1.0f);
        return (int) (((fG <= 0.0031308f ? fG * 12.92f : (((float) Math.pow(fG, 0.4166666567325592d)) * 1.055f) - 0.055f) * 255.0f) + 0.5f);
    }
}
