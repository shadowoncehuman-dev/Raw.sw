package defpackage;

import android.graphics.Bitmap;
import android.os.Build;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cr6 {
    public static final Bitmap.Config[] d;
    public static final Bitmap.Config[] e;
    public static final Bitmap.Config[] f;
    public static final Bitmap.Config[] g;
    public static final Bitmap.Config[] h;
    public final c04 a = new c04(1);
    public final s58 b = new s58(15);
    public final HashMap c = new HashMap();

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = jm.f();
        }
        d = configArr;
        e = configArr;
        f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    public static String c(int i, Bitmap.Config config) {
        return "[" + i + "](" + config + ")";
    }

    public final void a(Integer num, Bitmap bitmap) {
        NavigableMap navigableMapD = d(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapD.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapD.remove(num);
                return;
            } else {
                navigableMapD.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        StringBuilder sb = new StringBuilder("Tried to decrement empty size, size: ");
        sb.append(num);
        String strC = c(hl0.H(bitmap), bitmap.getConfig());
        sb.append(", removed: ");
        sb.append(strC);
        sb.append(", this: ");
        sb.append(this);
        throw new NullPointerException(sb.toString());
    }

    public final Bitmap b(int i, int i2, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int I = hl0.I(config) * i * i2;
        c04 c04Var = this.a;
        o85 o85VarH1 = (o85) ((ArrayDeque) ((ko8) c04Var).y).poll();
        if (o85VarH1 == null) {
            o85VarH1 = c04Var.h1();
        }
        br6 br6Var = (br6) o85VarH1;
        br6Var.b = I;
        br6Var.c = config;
        if (Build.VERSION.SDK_INT < 26 || !jm.f().equals(config)) {
            int i3 = ar6.a[config.ordinal()];
            if (i3 == 1) {
                configArr = d;
            } else if (i3 == 2) {
                configArr = f;
            } else if (i3 != 3) {
                configArr = i3 != 4 ? new Bitmap.Config[]{config} : h;
            } else {
                configArr = g;
            }
        } else {
            configArr = e;
        }
        for (Bitmap.Config config2 : configArr) {
            Integer num = (Integer) d(config2).ceilingKey(Integer.valueOf(I));
            if (num != null && num.intValue() <= I * 8) {
                if (num.intValue() == I && (config2 != null ? config2.equals(config) : config == null)) {
                    break;
                    break;
                }
                c04Var.V0(br6Var);
                int iIntValue = num.intValue();
                o85 o85VarH2 = (o85) ((ArrayDeque) ((ko8) c04Var).y).poll();
                if (o85VarH2 == null) {
                    o85VarH2 = c04Var.h1();
                }
                br6Var = (br6) o85VarH2;
                br6Var.b = iIntValue;
                br6Var.c = config2;
                break;
            }
        }
        Bitmap bitmap = (Bitmap) this.b.f(br6Var);
        if (bitmap != null) {
            a(Integer.valueOf(br6Var.b), bitmap);
            bitmap.reconfigure(i, i2, config);
        }
        return bitmap;
    }

    public final NavigableMap d(Bitmap.Config config) {
        HashMap map = this.c;
        NavigableMap navigableMap = (NavigableMap) map.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(config, treeMap);
        return treeMap;
    }

    public final void e(Bitmap bitmap) {
        int iH = hl0.H(bitmap);
        Bitmap.Config config = bitmap.getConfig();
        c04 c04Var = this.a;
        o85 o85VarH1 = (o85) ((ArrayDeque) ((ko8) c04Var).y).poll();
        if (o85VarH1 == null) {
            o85VarH1 = c04Var.h1();
        }
        br6 br6Var = (br6) o85VarH1;
        br6Var.b = iH;
        br6Var.c = config;
        this.b.s(br6Var, bitmap);
        NavigableMap navigableMapD = d(bitmap.getConfig());
        Integer num = (Integer) navigableMapD.get(Integer.valueOf(br6Var.b));
        navigableMapD.put(Integer.valueOf(br6Var.b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    public final String toString() {
        StringBuilder sbM = bv0.m("SizeConfigStrategy{groupedMap=");
        sbM.append(this.b);
        sbM.append(", sortedSizes=(");
        HashMap map = this.c;
        for (Map.Entry entry : map.entrySet()) {
            sbM.append(entry.getKey());
            sbM.append('[');
            sbM.append(entry.getValue());
            sbM.append("], ");
        }
        if (!map.isEmpty()) {
            sbM.replace(sbM.length() - 2, sbM.length(), "");
        }
        sbM.append(")}");
        return sbM.toString();
    }
}
