package defpackage;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w34 implements fd4 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public w34(String str, byte[] bArr, int i, int i2) {
        byte b;
        str.getClass();
        boolean z = false;
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                t78.g(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                t78.g(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                t78.g(z);
                break;
            case "auxiliary.tracks.map":
                t78.g(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    public final ArrayList d() {
        t78.r("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i++) {
            arrayList.add(Integer.valueOf(bArr[i + 2]));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w34.class == obj.getClass()) {
            w34 w34Var = (w34) obj;
            if (this.a.equals(w34Var.a) && Arrays.equals(this.b, w34Var.b) && this.c == w34Var.c && this.d == w34Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + dr0.c(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b0 */
    /* JADX WARN: Code duplicated, block: B:32:0x00ba */
    /* JADX WARN: Code duplicated, block: B:34:0x00c2 */
    /* JADX WARN: Code duplicated, block: B:38:0x00ce */
    /* JADX WARN: Code duplicated, block: B:48:0x00eb */
    /* JADX WARN: Code duplicated, block: B:50:0x00f3 */
    /* JADX WARN: Code duplicated, block: B:54:0x0111 */
    /* JADX WARN: Code duplicated, block: B:55:0x0116 */
    /* JADX WARN: Code duplicated, block: B:56:0x0118 */
    /* JADX WARN: Code duplicated, block: B:59:0x011f */
    /* JADX WARN: Code duplicated, block: B:60:0x0121 */
    /* JADX WARN: Code duplicated, block: B:73:0x00ca */
    /* JADX WARN: Code duplicated, block: B:74:0x00dd */
    /* JADX WARN: Code duplicated, block: B:80:0x00f6 */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x00ba, please report this as an issue */
    public final String toString() {
        String string;
        byte[] bArr;
        gx gxVar;
        jx gxVar2;
        int length;
        StringBuilder sb;
        fx fxVarB;
        char[] cArr;
        int i;
        int length2;
        int i2;
        boolean z;
        char[] cArr2;
        int i3;
        fx fxVar;
        char c;
        char c2;
        int i4 = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                string = sq7.q(this.b);
            } else if (i4 == 23) {
                byte[] bArr2 = this.b;
                t78.d("array too small: %s < %s", bArr2.length, 4, bArr2.length >= 4);
                string = String.valueOf(Float.intBitsToFloat(ml6.p(bArr2[0], bArr2[1], bArr2[2], bArr2[3])));
            } else if (i4 == 67) {
                byte[] bArr3 = this.b;
                t78.d("array too small: %s < %s", bArr3.length, 4, bArr3.length >= 4);
                string = String.valueOf(ml6.p(bArr3[0], bArr3[1], bArr3[2], bArr3[3]));
            } else if (i4 == 75) {
                string = String.valueOf(this.b[0] & 255);
            } else if (i4 != 78) {
                bArr = this.b;
                String str = sq7.a;
                gxVar = jx.e;
                gxVar2 = ((jx) gxVar).c;
                if (gxVar2 == null) {
                    fxVarB = ((jx) gxVar).a;
                    cArr = fxVarB.b;
                    for (char c3 : cArr) {
                        if (ml6.C(c3)) {
                            length2 = cArr.length;
                            i2 = 0;
                            while (true) {
                                if (i2 >= length2) {
                                    z = false;
                                    break;
                                }
                                c2 = cArr[i2];
                                if (c2 < 'a' && c2 <= 'z') {
                                    z = true;
                                    break;
                                }
                                i2++;
                            }
                            t78.r("Cannot call lowerCase() on a mixed-case alphabet", true ^ z);
                            cArr2 = new char[cArr.length];
                            for (i3 = 0; i3 < cArr.length; i3++) {
                                c = cArr[i3];
                                if (ml6.C(c)) {
                                    c = (char) (c ^ ' ');
                                }
                                cArr2[i3] = c;
                            }
                            fxVar = new fx(bv0.j(new StringBuilder(), fxVarB.a, ".lowerCase()"), cArr2);
                            if (fxVarB.i) {
                                fxVarB = fxVar;
                                break;
                            }
                            fxVarB = fxVar.b();
                            break;
                        }
                    }
                    if (fxVarB == ((jx) gxVar).a) {
                        gxVar2 = gxVar;
                    } else {
                        gxVar2 = new gx(fxVarB);
                    }
                    ((jx) gxVar).c = gxVar2;
                }
                length = bArr.length;
                t78.q(0, length, bArr.length);
                fx fxVar2 = gxVar2.a;
                int i5 = fxVar2.e;
                int i6 = fxVar2.f;
                RoundingMode roundingMode = RoundingMode.CEILING;
                sb = new StringBuilder(ua1.h(length, i6) * i5);
                try {
                    gxVar2.c(sb, bArr, length);
                    string = sb.toString();
                } catch (IOException e) {
                    p70.g(e);
                    return null;
                }
            } else {
                string = String.valueOf(new y05(this.b).G());
            }
        } else if (this.a.equals("auxiliary.tracks.map")) {
            ArrayList arrayListD = d();
            StringBuilder sbM = bv0.m("track types = ");
            new ic3(String.valueOf(','), 0).a(sbM, arrayListD.iterator());
            string = sbM.toString();
        } else {
            bArr = this.b;
            String str2 = sq7.a;
            gxVar = jx.e;
            gxVar2 = ((jx) gxVar).c;
            if (gxVar2 == null) {
                fxVarB = ((jx) gxVar).a;
                cArr = fxVarB.b;
                while (i < r6) {
                    if (ml6.C(c3)) {
                        length2 = cArr.length;
                        i2 = 0;
                        while (true) {
                            if (i2 >= length2) {
                                z = false;
                                break;
                            }
                            c2 = cArr[i2];
                            if (c2 < 'a') {
                            }
                            i2++;
                        }
                        t78.r("Cannot call lowerCase() on a mixed-case alphabet", true ^ z);
                        cArr2 = new char[cArr.length];
                        while (i3 < cArr.length) {
                            c = cArr[i3];
                            if (ml6.C(c)) {
                                c = (char) (c ^ ' ');
                            }
                            cArr2[i3] = c;
                        }
                        fxVar = new fx(bv0.j(new StringBuilder(), fxVarB.a, ".lowerCase()"), cArr2);
                        if (fxVarB.i) {
                            fxVarB = fxVar;
                            break;
                        }
                        fxVarB = fxVar.b();
                        break;
                    }
                }
                if (fxVarB == ((jx) gxVar).a) {
                    gxVar2 = gxVar;
                } else {
                    gxVar2 = new gx(fxVarB);
                }
                ((jx) gxVar).c = gxVar2;
            }
            length = bArr.length;
            t78.q(0, length, bArr.length);
            fx fxVar3 = gxVar2.a;
            int i7 = fxVar3.e;
            int i8 = fxVar3.f;
            RoundingMode roundingMode2 = RoundingMode.CEILING;
            sb = new StringBuilder(ua1.h(length, i8) * i7);
            try {
                gxVar2.c(sb, bArr, length);
                string = sb.toString();
            } catch (IOException e2) {
                p70.g(e2);
                return null;
            }
        }
        return pa3.n(new StringBuilder("mdta: key="), this.a, ", value=", string);
    }
}
