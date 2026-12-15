package defpackage;

import android.util.Base64;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l80 implements y83 {
    public final /* synthetic */ int x = 1;
    public final t05 y;
    public final Serializable z;

    public l80(String str, t05 t05Var) {
        Objects.requireNonNull(str, "value must not be null");
        if (str.length() == 0) {
            p70.s("Token can not be empty");
            throw null;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if ((i == 0 && cCharAt != '*' && !vj8.p(cCharAt)) || cCharAt <= ' ' || cCharAt >= 127 || "\"(),;<=>?@[\\]{}".indexOf(cCharAt) >= 0) {
                jf4.m("Invalid character in Token at position %d: '%c' (0x%04x)", new Object[]{Integer.valueOf(i), Character.valueOf(cCharAt), Integer.valueOf(cCharAt)});
                throw null;
            }
        }
        this.z = str;
        Objects.requireNonNull(t05Var, "params must not be null");
        this.y = t05Var;
    }

    public final t05 a() {
        switch (this.x) {
            case 0:
                break;
        }
        return this.y;
    }

    public final y83 c(t05 t05Var) {
        int i = this.x;
        Object obj = this.z;
        switch (i) {
            case 0:
                return t05Var.x.isEmpty() ? this : new l80((byte[]) obj, t05Var);
            default:
                return t05Var.x.isEmpty() ? this : new l80((String) obj, t05Var);
        }
    }

    public final Object get() {
        switch (this.x) {
            case 0:
                return ByteBuffer.wrap((byte[]) this.z);
            default:
                return (String) this.z;
        }
    }

    public final StringBuilder l(StringBuilder sb) {
        int i = this.x;
        t05 t05Var = this.y;
        Object obj = this.z;
        switch (i) {
            case 0:
                sb.append(':');
                sb.append(Base64.encodeToString((byte[]) obj, 0));
                sb.append(':');
                t05Var.a(sb);
                break;
            default:
                sb.append((String) obj);
                t05Var.a(sb);
                break;
        }
        return sb;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [byte[], java.io.Serializable] */
    public l80(byte[] bArr, t05 t05Var) {
        Objects.requireNonNull(bArr, "value must not be null");
        this.z = bArr;
        Objects.requireNonNull(t05Var, "params must not be null");
        this.y = t05Var;
    }
}
