package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class i60 {
    public static final ye0 a = new ye0(-1L, null, null, 0);
    public static final int b = bj2.z(32, 12, "kotlinx.coroutines.bufferedChannel.segmentSize");
    public static final int c = bj2.z(10000, 12, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations");
    public static final ic3 d = new ic3("BUFFERED", 1);
    public static final ic3 e = new ic3("SHOULD_BUFFER", 1);
    public static final ic3 f = new ic3("S_RESUMING_BY_RCV", 1);
    public static final ic3 g = new ic3("RESUMING_BY_EB", 1);
    public static final ic3 h = new ic3("POISONED", 1);
    public static final ic3 i = new ic3("DONE_RCV", 1);
    public static final ic3 j = new ic3("INTERRUPTED_SEND", 1);
    public static final ic3 k = new ic3("INTERRUPTED_RCV", 1);
    public static final ic3 l = new ic3("CHANNEL_CLOSED", 1);
    public static final ic3 m = new ic3("SUSPEND", 1);
    public static final ic3 n = new ic3("SUSPEND_NO_WAITER", 1);
    public static final ic3 o = new ic3("FAILED", 1);
    public static final ic3 p = new ic3("NO_RECEIVE_RESULT", 1);
    public static final ic3 q = new ic3("CLOSE_HANDLER_CLOSED", 1);
    public static final ic3 r = new ic3("CLOSE_HANDLER_INVOKED", 1);
    public static final ic3 s = new ic3("NO_CLOSE_CAUSE", 1);

    public static final boolean a(vc0 vc0Var, Object obj, dk2 dk2Var) {
        ic3 ic3VarF = vc0Var.f(obj, dk2Var);
        if (ic3VarF == null) {
            return false;
        }
        vc0Var.l(ic3VarF);
        return true;
    }
}
