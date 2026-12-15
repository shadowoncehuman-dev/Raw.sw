package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ia5 extends yl2 {
    private static final ia5 DEFAULT_INSTANCE;
    private static volatile a15 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private o14 preferences_ = o14.y;

    static {
        ia5 ia5Var = new ia5();
        DEFAULT_INSTANCE = ia5Var;
        yl2.j(ia5.class, ia5Var);
    }

    public static o14 l(ia5 ia5Var) {
        o14 o14Var = ia5Var.preferences_;
        if (!o14Var.x) {
            ia5Var.preferences_ = o14Var.b();
        }
        return ia5Var.preferences_;
    }

    public static ga5 n() {
        return (ga5) ((rl2) DEFAULT_INSTANCE.c(5));
    }

    public static ia5 o(FileInputStream fileInputStream) throws k83 {
        ia5 ia5Var = DEFAULT_INSTANCE;
        qk0 qk0Var = new qk0(fileInputStream);
        r02 r02VarA = r02.a();
        yl2 yl2VarI = ia5Var.i();
        try {
            rg5 rg5Var = rg5.c;
            rg5Var.getClass();
            ud6 ud6VarA = rg5Var.a(yl2VarI.getClass());
            tk0 tk0Var = ((sk0) qk0Var).b;
            if (tk0Var == null) {
                tk0Var = new tk0(qk0Var);
            }
            ud6VarA.f(yl2VarI, tk0Var, r02VarA);
            ud6VarA.c(yl2VarI);
            if (yl2.f(yl2VarI, true)) {
                return (ia5) yl2VarI;
            }
            throw new k83(new ql7().getMessage());
        } catch (k83 e) {
            if (e.x) {
                throw new k83(e.getMessage(), e);
            }
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof k83) {
                throw ((k83) e2.getCause());
            }
            throw new k83(e2.getMessage(), e2);
        } catch (ql7 e3) {
            throw new k83(e3.getMessage());
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof k83) {
                throw ((k83) e4.getCause());
            }
            throw e4;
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
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return new wl5(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", ha5.a});
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return new ia5();
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return new ga5(DEFAULT_INSTANCE);
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                return DEFAULT_INSTANCE;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                a15 a15Var = PARSER;
                if (a15Var != null) {
                    return a15Var;
                }
                synchronized (ia5.class) {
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

    public final Map m() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
