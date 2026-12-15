package defpackage;

import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qo implements AudioManager.OnAudioFocusChangeListener {
    public final Handler x;
    public final AudioManager.OnAudioFocusChangeListener y;

    public qo(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
        this.y = onAudioFocusChangeListener;
        Looper looper = handler.getLooper();
        String str = sq7.a;
        this.x = new Handler(looper, null);
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        sq7.S(this.x, new po(i, 0, this));
    }
}
