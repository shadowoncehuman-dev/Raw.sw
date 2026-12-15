package defpackage;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ne3 extends nd3 {
    public final Serializable x;

    public ne3(Boolean bool) {
        Objects.requireNonNull(bool);
        this.x = bool;
    }

    public static boolean c(ne3 ne3Var) {
        Serializable serializable = ne3Var.x;
        if (!(serializable instanceof Number)) {
            return false;
        }
        Number number = (Number) serializable;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public final Number a() {
        Serializable serializable = this.x;
        if (serializable instanceof Number) {
            return (Number) serializable;
        }
        if (serializable instanceof String) {
            return new qo3((String) serializable);
        }
        c82.r("Primitive is neither a number nor a string");
        return null;
    }

    public final String b() {
        Serializable serializable = this.x;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        if (serializable instanceof Number) {
            return a().toString();
        }
        if (serializable instanceof Boolean) {
            return ((Boolean) serializable).toString();
        }
        throw new AssertionError("Unexpected value type: " + serializable.getClass());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ne3.class != obj.getClass()) {
            return false;
        }
        ne3 ne3Var = (ne3) obj;
        Serializable serializable = ne3Var.x;
        Serializable serializable2 = this.x;
        if (serializable2 == null) {
            return serializable == null;
        }
        if (c(this) && c(ne3Var)) {
            return a().longValue() == ne3Var.a().longValue();
        }
        if (!(serializable2 instanceof Number) || !(serializable instanceof Number)) {
            return serializable2.equals(serializable);
        }
        double dDoubleValue = a().doubleValue();
        double dDoubleValue2 = ne3Var.a().doubleValue();
        if (dDoubleValue != dDoubleValue2) {
            return Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2);
        }
        return true;
    }

    public final int hashCode() {
        long jDoubleToLongBits;
        Serializable serializable = this.x;
        if (serializable == null) {
            return 31;
        }
        if (c(this)) {
            jDoubleToLongBits = a().longValue();
        } else {
            if (!(serializable instanceof Number)) {
                return serializable.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(a().doubleValue());
        }
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    public ne3(Number number) {
        Objects.requireNonNull(number);
        this.x = number;
    }

    public ne3(String str) {
        Objects.requireNonNull(str);
        this.x = str;
    }
}
