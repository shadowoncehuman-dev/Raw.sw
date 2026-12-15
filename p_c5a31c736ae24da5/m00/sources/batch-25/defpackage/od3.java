package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class od3 {
    public static final x43 a = vv.b(g17.a, "kotlinx.serialization.json.JsonUnquotedLiteral");

    public static final me3 a(Number number) {
        return number == null ? ce3.INSTANCE : new zd3(number, false, null);
    }

    public static final me3 b(String str) {
        return str == null ? ce3.INSTANCE : new zd3(str, true, null);
    }

    public static final void c(md3 md3Var, String str) {
        throw new IllegalArgumentException("Element " + iz5.a.b(md3Var.getClass()) + " is not a " + str);
    }

    public static final ge3 d(md3 md3Var) {
        md3Var.getClass();
        ge3 ge3Var = md3Var instanceof ge3 ? (ge3) md3Var : null;
        if (ge3Var != null) {
            return ge3Var;
        }
        c(md3Var, "JsonObject");
        throw null;
    }

    public static final me3 e(md3 md3Var) {
        me3 me3Var = md3Var instanceof me3 ? (me3) md3Var : null;
        if (me3Var != null) {
            return me3Var;
        }
        c(md3Var, "JsonPrimitive");
        throw null;
    }

    public static final Long f(me3 me3Var) {
        me3Var.getClass();
        try {
            return Long.valueOf(g(me3Var));
        } catch (kd3 unused) {
            return null;
        }
    }

    public static final long g(me3 me3Var) {
        me3Var.getClass();
        String strA = me3Var.a();
        wd7 wd7Var = new wd7(strA);
        long jL = wd7Var.l();
        if (wd7Var.i() == 10) {
            return jL;
        }
        int i = wd7Var.y;
        int i2 = i - 1;
        wd7.q(wd7Var, dr0.j("Expected input to contain a single valid number, but got '", (i == strA.length() || i2 < 0) ? "EOF" : String.valueOf(strA.charAt(i2)), "' after it"), i2, 4);
        throw null;
    }
}
