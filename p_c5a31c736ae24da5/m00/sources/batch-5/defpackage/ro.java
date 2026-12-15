package defpackage;

import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ro {
    public final int a;
    public final AudioManager.OnAudioFocusChangeListener b;
    public final Handler c;
    public final yn d;
    public final boolean e;
    public final Object f;

    public ro(int i, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, yn ynVar, boolean z) {
        this.a = i;
        this.c = handler;
        this.d = ynVar;
        this.e = z;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 26) {
            this.b = new qo(onAudioFocusChangeListener, handler);
        } else {
            this.b = onAudioFocusChangeListener;
        }
        if (i2 >= 26) {
            this.f = jm.k(jm.i(jm.j(jm.h(jm.g(i), ynVar.b()), z), onAudioFocusChangeListener, handler));
        } else {
            this.f = null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ro)) {
            return false;
        }
        ro roVar = (ro) obj;
        return this.a == roVar.a && this.e == roVar.e && Objects.equals(this.b, roVar.b) && Objects.equals(this.c, roVar.c) && Objects.equals(this.d, roVar.d);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), this.b, this.c, this.d, Boolean.valueOf(this.e));
    }
}
