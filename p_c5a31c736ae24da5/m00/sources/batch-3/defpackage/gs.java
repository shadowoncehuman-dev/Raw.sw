package defpackage;

import android.media.AudioTrack;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gs extends AudioTrack.StreamEventCallback {
    public final /* synthetic */ n21 a;

    public gs(n21 n21Var) {
        this.a = n21Var;
    }

    @Override // android.media.AudioTrack.StreamEventCallback
    public final void onDataRequest(AudioTrack audioTrack, int i) {
        ((hs) this.a.z).i.f(-1, new p70(19));
    }

    @Override // android.media.AudioTrack.StreamEventCallback
    public final void onPresentationEnded(AudioTrack audioTrack) {
        ((hs) this.a.z).i.f(-1, new p70(20));
    }

    @Override // android.media.AudioTrack.StreamEventCallback
    public final void onTearDown(AudioTrack audioTrack) {
        ((hs) this.a.z).i.f(-1, new p70(19));
    }
}
