package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class td4 extends g00 {
    public static final td4 g;
    public static final td4 h;
    public final boolean f;

    static {
        td4 td4Var = new td4(new int[]{2, 2, 0}, false);
        g = td4Var;
        int i = ((g00) td4Var).c;
        int i2 = ((g00) td4Var).b;
        h = (i2 == 1 && i == 9) ? new td4(new int[]{2, 0, 0}, false) : new td4(new int[]{i2, i + 1, 0}, false);
        new td4(new int[0], false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td4(int[] iArr, boolean z) {
        super(Arrays.copyOf(iArr, iArr.length));
        iArr.getClass();
        this.f = z;
    }

    public final boolean b(td4 td4Var) {
        td4Var.getClass();
        td4 td4Var2 = this.f ? g : h;
        int i = ((g00) td4Var2).b;
        int i2 = ((g00) td4Var).b;
        if (i > i2 || (i >= i2 && ((g00) td4Var2).c > ((g00) td4Var).c)) {
            td4Var = td4Var2;
        }
        int i3 = ((g00) this).c;
        boolean z = false;
        int i4 = ((g00) this).b;
        if ((i4 == 1 && i3 == 0) || i4 == 0) {
            return false;
        }
        int i5 = ((g00) td4Var).b;
        if (i4 > i5 || (i4 >= i5 && i3 > ((g00) td4Var).c)) {
            z = true;
        }
        return !z;
    }
}
