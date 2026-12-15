package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface p26 {
    boolean canNotifyCleared(h26 h26Var);

    boolean canNotifyStatusChanged(h26 h26Var);

    boolean canSetImage(h26 h26Var);

    p26 getRoot();

    boolean isAnyResourceSet();

    void onRequestFailed(h26 h26Var);

    void onRequestSuccess(h26 h26Var);
}
