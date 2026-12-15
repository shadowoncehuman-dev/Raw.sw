package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.DefaultLifecycleObserver;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gq1 implements DefaultLifecycleObserver {
    public final /* synthetic */ ir3 x;

    public gq1(EmojiCompatInitializer emojiCompatInitializer, ir3 ir3Var) {
        this.x = ir3Var;
    }

    public final void onResume(gr3 gr3Var) {
        (Build.VERSION.SDK_INT >= 28 ? bp0.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new zh(1), 500L);
        this.x.f(this);
    }
}
