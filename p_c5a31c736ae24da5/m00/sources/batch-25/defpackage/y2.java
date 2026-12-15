package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class y2 extends hm5 {
    public final /* synthetic */ pe3 e;
    public final /* synthetic */ String f;

    public y2(pe3 pe3Var, String str) {
        this.e = pe3Var;
        this.f = str;
        pe3Var.b.getClass();
    }

    @Override // defpackage.sr1
    public final void h(short s) {
        o0(String.valueOf(s & 65535));
    }

    @Override // defpackage.sr1
    public final void j(byte b) {
        o0(String.valueOf(b & 255));
    }

    public final void o0(String str) {
        str.getClass();
        this.e.L(new zd3(str, false, null), this.f);
    }

    @Override // defpackage.sr1
    public final void x(int i) {
        o0(Long.toString(((long) i) & 4294967295L, 10));
    }

    @Override // defpackage.sr1
    public final void z(long j) {
        String str;
        if (j == 0) {
            str = "0";
        } else if (j > 0) {
            str = Long.toString(j, 10);
        } else {
            char[] cArr = new char[64];
            long j2 = (j >>> 1) / 5;
            int i = 63;
            cArr[63] = Character.forDigit((int) (j - (j2 * 10)), 10);
            while (j2 > 0) {
                i--;
                cArr[i] = Character.forDigit((int) (j2 % 10), 10);
                j2 /= 10;
            }
            str = new String(cArr, i, 64 - i);
        }
        o0(str);
    }
}
