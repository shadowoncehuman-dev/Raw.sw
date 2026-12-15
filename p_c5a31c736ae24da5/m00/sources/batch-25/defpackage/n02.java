package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n02 extends ko8 {
    public final db0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n02(db0 db0Var, vn3 vn3Var) {
        super(vn3Var);
        if (vn3Var == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "receiverType", "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver", "<init>"));
        }
        this.z = db0Var;
    }

    public final String toString() {
        return getType() + ": Ext {" + this.z + "}";
    }
}
