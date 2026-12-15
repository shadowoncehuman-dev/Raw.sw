package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class wa2 extends xa2 {
    public final x63[] c;

    /* JADX WARN: Illegal instructions before constructor call */
    public wa2(int i, x63[] x63VarArr) {
        if (x63VarArr == null) {
            p70.s("Argument for @NotNull parameter 'enumEntries' of kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField.bitWidth must not be null");
            throw null;
        }
        int i2 = 1;
        int length = x63VarArr.length - 1;
        if (length != 0) {
            for (int i3 = 31; i3 >= 0; i3--) {
                if (((1 << i3) & length) != 0) {
                    i2 = 1 + i3;
                }
            }
            a66.e(x63VarArr.getClass(), "Empty enum: ");
            throw null;
        }
        super(i, i2);
        this.c = x63VarArr;
    }

    @Override // defpackage.xa2
    public final Object c(int i) {
        int i2 = (1 << this.b) - 1;
        int i3 = this.a;
        int i4 = (i & (i2 << i3)) >> i3;
        for (x63 x63Var : this.c) {
            if (x63Var.a() == i4) {
                return x63Var;
            }
        }
        return null;
    }
}
