package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class nm7 extends b15 {
    public final e33 z;

    public nm7(String str, g06 g06Var) {
        super(str, null, false, 1);
        this.z = e33.k(g06Var);
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        e33 e33Var = this.z;
        if (e33Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + e33Var;
    }
}
