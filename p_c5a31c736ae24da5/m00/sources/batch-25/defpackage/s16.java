package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class s16 extends u16 {
    public s16() {
        super("HTML", 1);
    }

    @Override // defpackage.u16
    public final String a(String str) {
        return u17.f0(u17.f0(str, "<", "&lt;"), ">", "&gt;");
    }
}
