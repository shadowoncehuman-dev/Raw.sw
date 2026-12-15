package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class jx {
    public static final gx e;
    public final fx a;
    public final Character b;
    public volatile jx c;
    public volatile jx d;

    static {
        new hx("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new hx("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new jx("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new jx("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        e = new gx(new fx("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0017 */
    public jx(fx fxVar, Character ch) {
        boolean z;
        this.a = fxVar;
        if (ch != null) {
            char cCharValue = ch.charValue();
            byte[] bArr = fxVar.g;
            if (cCharValue >= bArr.length || bArr[cCharValue] == -1) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        t78.j(z, "Padding character %s was already in alphabet", ch);
        this.b = ch;
    }

    public int a(byte[] bArr, CharSequence charSequence) throws ix {
        CharSequence charSequenceD = d(charSequence);
        int length = charSequenceD.length();
        fx fxVar = this.a;
        boolean[] zArr = fxVar.h;
        int i = fxVar.d;
        int i2 = fxVar.e;
        if (!zArr[length % i2]) {
            throw new ix("Invalid input length " + charSequenceD.length());
        }
        int i3 = 0;
        for (int i4 = 0; i4 < charSequenceD.length(); i4 += i2) {
            long jA = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                jA <<= i;
                if (i4 + i6 < charSequenceD.length()) {
                    jA |= (long) fxVar.a(charSequenceD.charAt(i5 + i4));
                    i5++;
                }
            }
            int i7 = fxVar.f;
            int i8 = (i7 * 8) - (i5 * i);
            int i9 = (i7 - 1) * 8;
            while (i9 >= i8) {
                bArr[i3] = (byte) ((jA >>> i9) & 255);
                i9 -= 8;
                i3++;
            }
        }
        return i3;
    }

    public final void b(StringBuilder sb, byte[] bArr, int i, int i2) {
        t78.q(i, i + i2, bArr.length);
        fx fxVar = this.a;
        int i3 = fxVar.f;
        int i4 = fxVar.d;
        int i5 = 0;
        t78.g(i2 <= i3);
        long j = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            j = (j | ((long) (bArr[i + i6] & 255))) << 8;
        }
        int i7 = ((i2 + 1) * 8) - i4;
        while (i5 < i2 * 8) {
            sb.append(fxVar.b[((int) (j >>> (i7 - i5))) & fxVar.c]);
            i5 += i4;
        }
        Character ch = this.b;
        if (ch != null) {
            while (i5 < fxVar.f * 8) {
                sb.append(ch.charValue());
                i5 += i4;
            }
        }
    }

    public void c(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        t78.q(0, i, bArr.length);
        while (i2 < i) {
            fx fxVar = this.a;
            b(sb, bArr, i2, Math.min(fxVar.f, i - i2));
            i2 += fxVar.f;
        }
    }

    public final CharSequence d(CharSequence charSequence) {
        charSequence.getClass();
        Character ch = this.b;
        if (ch == null) {
            return charSequence;
        }
        char cCharValue = ch.charValue();
        int length = charSequence.length() - 1;
        while (length >= 0 && charSequence.charAt(length) == cCharValue) {
            length--;
        }
        return charSequence.subSequence(0, length + 1);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jx) {
            jx jxVar = (jx) obj;
            if (this.a.equals(jxVar.a) && Objects.equals(this.b, jxVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.b) ^ this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        fx fxVar = this.a;
        sb.append(fxVar);
        if (8 % fxVar.d != 0) {
            Character ch = this.b;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public jx(String str, String str2) {
        this(new fx(str, str2.toCharArray()), (Character) '=');
    }
}
