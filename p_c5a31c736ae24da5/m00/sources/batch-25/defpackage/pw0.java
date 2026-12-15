package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class pw0 {
    public static final String a(pw0 pw0Var, int i) {
        pw0Var.getClass();
        if (i == 11) {
            return "SIGSEGV";
        }
        if (i == 15) {
            return "SIGTERM";
        }
        switch (i) {
            case 4:
                return "SIGILL";
            case 5:
                return "SIGTRAP";
            case 6:
                return "SIGABRT";
            case 7:
                return "SIGBUS";
            case 8:
                return "SIGFPE";
            case 9:
                return "SIGKILL";
            default:
                return pa3.g(i, "SIG");
        }
    }

    public final ek3 serializer() {
        return fw0.a;
    }
}
