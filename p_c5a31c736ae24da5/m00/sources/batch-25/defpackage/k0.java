package defpackage;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class k0 extends IllegalStateException {
    public final Exception x;

    public k0(String str, Exception exc) {
        super(str);
        this.x = exc;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.x;
    }
}
