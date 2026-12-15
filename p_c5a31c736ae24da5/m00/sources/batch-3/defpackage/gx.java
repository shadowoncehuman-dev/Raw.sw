package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gx extends jx {
    public final char[] f;

    public gx(fx fxVar) {
        super(fxVar, (Character) null);
        this.f = new char[512];
        char[] cArr = fxVar.b;
        t78.g(cArr.length == 16);
        for (int i = 0; i < 256; i++) {
            char[] cArr2 = this.f;
            cArr2[i] = cArr[i >>> 4];
            cArr2[i | 256] = cArr[i & 15];
        }
    }

    @Override // defpackage.jx
    public final int a(byte[] bArr, CharSequence charSequence) throws ix {
        if (charSequence.length() % 2 == 1) {
            throw new ix("Invalid input length " + charSequence.length());
        }
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            char cCharAt = charSequence.charAt(i);
            fx fxVar = this.a;
            bArr[i2] = (byte) ((fxVar.a(cCharAt) << 4) | fxVar.a(charSequence.charAt(i + 1)));
            i += 2;
            i2++;
        }
        return i2;
    }

    @Override // defpackage.jx
    public final void c(StringBuilder sb, byte[] bArr, int i) {
        t78.q(0, i, bArr.length);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = bArr[i2] & 255;
            char[] cArr = this.f;
            sb.append(cArr[i3]);
            sb.append(cArr[i3 | 256]);
        }
    }
}
