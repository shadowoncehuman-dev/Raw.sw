package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bh4 implements v27 {
    public final y05 x = new y05();

    @Override // defpackage.v27
    public final void f(byte[] bArr, int i, int i2, u27 u27Var, bs0 bs0Var) {
        ly0 ly0VarA;
        y05 y05Var = this.x;
        y05Var.L(bArr, i2 + i);
        y05Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (y05Var.a() > 0) {
            t78.f("Incomplete Mp4Webvtt Top Level box header found.", y05Var.a() >= 8);
            int iM = y05Var.m();
            if (y05Var.m() == 1987343459) {
                int i3 = iM - 8;
                CharSequence charSequenceF = null;
                ky0 ky0VarA = null;
                while (i3 > 0) {
                    t78.f("Incomplete vtt cue box header found.", i3 >= 8);
                    int iM2 = y05Var.m();
                    int iM3 = y05Var.m();
                    int i4 = iM2 - 8;
                    byte[] bArr2 = y05Var.a;
                    int i5 = y05Var.b;
                    String str = sq7.a;
                    String str2 = new String(bArr2, i5, i4, StandardCharsets.UTF_8);
                    y05Var.O(i4);
                    i3 = (i3 - 8) - i4;
                    if (iM3 == 1937011815) {
                        r28 r28Var = new r28();
                        s28.e(str2, r28Var);
                        ky0VarA = r28Var.a();
                    } else if (iM3 == 1885436268) {
                        charSequenceF = s28.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequenceF == null) {
                    charSequenceF = "";
                }
                if (ky0VarA != null) {
                    ky0VarA.a = charSequenceF;
                    ky0VarA.b = null;
                    ly0VarA = ky0VarA.a();
                } else {
                    Pattern pattern = s28.a;
                    r28 r28Var2 = new r28();
                    r28Var2.c = charSequenceF;
                    ly0VarA = r28Var2.a().a();
                }
                arrayList.add(ly0VarA);
            } else {
                y05Var.O(iM - 8);
            }
        }
        bs0Var.accept(new oy0(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // defpackage.v27
    public final int g() {
        return 2;
    }
}
