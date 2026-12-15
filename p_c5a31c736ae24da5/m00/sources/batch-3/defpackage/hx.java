package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hx extends jx {
    /* JADX WARN: Illegal instructions before constructor call */
    public hx(String str, String str2) {
        char[] charArray = str2.toCharArray();
        super(new fx(str, charArray), (Character) '=');
        t78.g(charArray.length == 64);
    }

    @Override // defpackage.jx
    public final int a(byte[] bArr, CharSequence charSequence) throws ix {
        CharSequence charSequenceD = d(charSequence);
        int length = charSequenceD.length();
        fx fxVar = this.a;
        if (!fxVar.h[length % fxVar.e]) {
            throw new ix("Invalid input length " + charSequenceD.length());
        }
        int i = 0;
        int i2 = 0;
        while (i < charSequenceD.length()) {
            int i3 = i + 2;
            int iA = (fxVar.a(charSequenceD.charAt(i + 1)) << 12) | (fxVar.a(charSequenceD.charAt(i)) << 18);
            int i4 = i2 + 1;
            bArr[i2] = (byte) (iA >>> 16);
            if (i3 < charSequenceD.length()) {
                int i5 = i + 3;
                int iA2 = iA | (fxVar.a(charSequenceD.charAt(i3)) << 6);
                int i6 = i2 + 2;
                bArr[i4] = (byte) ((iA2 >>> 8) & 255);
                if (i5 < charSequenceD.length()) {
                    i += 4;
                    i2 += 3;
                    bArr[i6] = (byte) ((iA2 | fxVar.a(charSequenceD.charAt(i5))) & 255);
                } else {
                    i2 = i6;
                    i = i5;
                }
            } else {
                i2 = i4;
                i = i3;
            }
        }
        return i2;
    }

    @Override // defpackage.jx
    public final void c(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        t78.q(0, i, bArr.length);
        for (int i3 = i; i3 >= 3; i3 -= 3) {
            int i4 = i2 + 2;
            int i5 = ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2] & 255) << 16);
            i2 += 3;
            int i6 = i5 | (bArr[i4] & 255);
            fx fxVar = this.a;
            char[] cArr = fxVar.b;
            char[] cArr2 = fxVar.b;
            sb.append(cArr[i6 >>> 18]);
            sb.append(cArr2[(i6 >>> 12) & 63]);
            sb.append(cArr2[(i6 >>> 6) & 63]);
            sb.append(cArr2[i6 & 63]);
        }
        if (i2 < i) {
            b(sb, bArr, i2, i - i2);
        }
    }
}
