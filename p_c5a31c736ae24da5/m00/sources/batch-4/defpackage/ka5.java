package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ka5 extends yl2 {
    private static final ka5 DEFAULT_INSTANCE;
    private static volatile a15 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private y63 strings_ = sg5.A;

    static {
        ka5 ka5Var = new ka5();
        DEFAULT_INSTANCE = ka5Var;
        yl2.j(ka5.class, ka5Var);
    }

    public static void l(ka5 ka5Var, Set set) {
        y63 y63Var = ka5Var.strings_;
        if (!((sg5) y63Var).x) {
            sg5 sg5Var = (sg5) y63Var;
            int i = sg5Var.z;
            ka5Var.strings_ = sg5Var.c(i == 0 ? 10 : i * 2);
        }
        RandomAccess randomAccess = ka5Var.strings_;
        Charset charset = a73.a;
        if (randomAccess instanceof ArrayList) {
            ((ArrayList) randomAccess).ensureCapacity(set.size() + ((sg5) randomAccess).z);
        }
        sg5 sg5Var2 = (sg5) randomAccess;
        int i2 = sg5Var2.z;
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (sg5Var2.z - i2) + " is null.";
                for (int i3 = sg5Var2.z - 1; i3 >= i2; i3--) {
                    sg5Var2.remove(i3);
                }
                of7.p(str);
                return;
            }
            sg5Var2.add(obj);
        }
    }

    public static ka5 m() {
        return DEFAULT_INSTANCE;
    }

    public static ja5 o() {
        return (ja5) ((rl2) DEFAULT_INSTANCE.c(5));
    }

    @Override // defpackage.yl2
    public final Object c(int i) {
        a15 sl2Var;
        switch (bv0.y(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return new wl5(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return new ka5();
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return new ja5(DEFAULT_INSTANCE);
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                return DEFAULT_INSTANCE;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                a15 a15Var = PARSER;
                if (a15Var != null) {
                    return a15Var;
                }
                synchronized (ka5.class) {
                    try {
                        sl2Var = PARSER;
                        if (sl2Var == null) {
                            sl2Var = new sl2();
                            PARSER = sl2Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return sl2Var;
            default:
                p70.b();
                return null;
        }
    }

    public final y63 n() {
        return this.strings_;
    }
}
