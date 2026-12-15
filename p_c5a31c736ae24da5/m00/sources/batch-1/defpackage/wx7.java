package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface wx7 {
    default tx7 a(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    default tx7 b(Class cls, ei4 ei4Var) {
        return a(cls);
    }

    default tx7 c(nh3 nh3Var, ei4 ei4Var) {
        return b(yh7.q(nh3Var), ei4Var);
    }
}
