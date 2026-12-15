package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ma5 extends yl2 {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final ma5 DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile a15 PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    static {
        ma5 ma5Var = new ma5();
        DEFAULT_INSTANCE = ma5Var;
        yl2.j(ma5.class, ma5Var);
    }

    public static la5 D() {
        return (la5) ((rl2) DEFAULT_INSTANCE.c(5));
    }

    public static void l(ma5 ma5Var, long j) {
        ma5Var.valueCase_ = 4;
        ma5Var.value_ = Long.valueOf(j);
    }

    public static void m(ma5 ma5Var, String str) {
        ma5Var.getClass();
        ma5Var.valueCase_ = 5;
        ma5Var.value_ = str;
    }

    public static void n(ma5 ma5Var, ka5 ka5Var) {
        ma5Var.getClass();
        ma5Var.value_ = ka5Var;
        ma5Var.valueCase_ = 6;
    }

    public static void o(ma5 ma5Var, double d) {
        ma5Var.valueCase_ = 7;
        ma5Var.value_ = Double.valueOf(d);
    }

    public static void p(ma5 ma5Var, u80 u80Var) {
        ma5Var.getClass();
        ma5Var.valueCase_ = 8;
        ma5Var.value_ = u80Var;
    }

    public static void q(ma5 ma5Var, boolean z) {
        ma5Var.valueCase_ = 1;
        ma5Var.value_ = Boolean.valueOf(z);
    }

    public static void r(ma5 ma5Var, float f) {
        ma5Var.valueCase_ = 2;
        ma5Var.value_ = Float.valueOf(f);
    }

    public static void s(ma5 ma5Var, int i) {
        ma5Var.valueCase_ = 3;
        ma5Var.value_ = Integer.valueOf(i);
    }

    public static ma5 v() {
        return DEFAULT_INSTANCE;
    }

    public final String A() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    public final ka5 B() {
        return this.valueCase_ == 6 ? (ka5) this.value_ : ka5.m();
    }

    public final int C() {
        switch (this.valueCase_) {
            case 0:
                return 9;
            case 1:
                return 1;
            case FLOAT_FIELD_NUMBER /* 2 */:
                return 2;
            case INTEGER_FIELD_NUMBER /* 3 */:
                return 3;
            case LONG_FIELD_NUMBER /* 4 */:
                return 4;
            case STRING_FIELD_NUMBER /* 5 */:
                return 5;
            case STRING_SET_FIELD_NUMBER /* 6 */:
                return 6;
            case DOUBLE_FIELD_NUMBER /* 7 */:
                return 7;
            case BYTES_FIELD_NUMBER /* 8 */:
                return 8;
            default:
                return 0;
        }
    }

    @Override // defpackage.yl2
    public final Object c(int i) {
        a15 sl2Var;
        switch (bv0.y(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case FLOAT_FIELD_NUMBER /* 2 */:
                return new wl5(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", ka5.class});
            case INTEGER_FIELD_NUMBER /* 3 */:
                return new ma5();
            case LONG_FIELD_NUMBER /* 4 */:
                return new la5(DEFAULT_INSTANCE);
            case STRING_FIELD_NUMBER /* 5 */:
                return DEFAULT_INSTANCE;
            case STRING_SET_FIELD_NUMBER /* 6 */:
                a15 a15Var = PARSER;
                if (a15Var != null) {
                    return a15Var;
                }
                synchronized (ma5.class) {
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

    public final boolean t() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    public final u80 u() {
        return this.valueCase_ == 8 ? (u80) this.value_ : u80.z;
    }

    public final double w() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    public final float x() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    public final int y() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    public final long z() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }
}
