package defpackage;

import android.media.AudioRouting;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ds implements AudioRouting.OnRoutingChangedListener {
    public final /* synthetic */ fk6 a;

    public /* synthetic */ ds(fk6 fk6Var) {
        this.a = fk6Var;
    }

    @Override // android.media.AudioRouting.OnRoutingChangedListener
    public final void onRoutingChanged(AudioRouting audioRouting) {
        fk6 fk6Var = this.a;
        if (((ds) fk6Var.A) == null) {
            return;
        }
        vv.r().execute(new e(fk6Var, 8, audioRouting));
    }
}
