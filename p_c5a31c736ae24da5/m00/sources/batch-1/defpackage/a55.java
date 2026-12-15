package defpackage;

import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import com.facebook.imageutils.JfifUtil;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"La55;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "playback-interruption_release"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public final class a55 extends hf4 {
    public AudioManager b;
    public boolean c;
    public boolean e;
    public w45 f;
    public final Handler a = new Handler(Looper.getMainLooper());
    public boolean d = true;
    public final x45 g = new x45(this, 5);

    public static final void a(a55 a55Var) {
        w45 w45Var;
        AudioManager audioManager;
        a55Var.c = false;
        a55Var.a.removeCallbacks(a55Var.g);
        if (Build.VERSION.SDK_INT >= 31 && (w45Var = a55Var.f) != null && (audioManager = a55Var.b) != null) {
            h64.p(audioManager, w45Var);
        }
        a55Var.f = null;
    }

    public final void b() {
        AudioManager audioManager = this.b;
        boolean z = (audioManager != null ? audioManager.getMode() : 0) != 0;
        if (z == this.e) {
            return;
        }
        this.e = z;
        sendEvent("change", y14.R(new Pair("interrupted", Boolean.valueOf(z))));
    }

    @Override // defpackage.hf4
    public final mf4 definition() {
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", a55.class);
        try {
            lf4 lf4Var = new lf4(this, false);
            ArrayList arrayList = ((ru4) lf4Var).j;
            LinkedHashMap linkedHashMap = lf4Var.n;
            lf4Var.l = "PlaybackInterruption";
            lf4Var.b(new String[]{"change"});
            fv1 fv1Var = fv1.x;
            linkedHashMap.put(fv1Var, new fz(fv1Var, new y45(this, 4)));
            y45 y45Var = new y45(this, 0);
            iv1 iv1Var = iv1.y;
            gv1 gv1Var = gv1.H;
            arrayList.add(new jv1(iv1Var, gv1Var, y45Var));
            arrayList.add(new jv1(iv1.z, gv1Var, new y45(this, 1)));
            fv1 fv1Var2 = fv1.y;
            linkedHashMap.put(fv1Var2, new fz(fv1Var2, new y45(this, 5)));
            fv1 fv1Var3 = fv1.A;
            linkedHashMap.put(fv1Var3, new fz(fv1Var3, new y45(this, 2)));
            fv1 fv1Var4 = fv1.z;
            linkedHashMap.put(fv1Var4, new fz(fv1Var4, new y45(this, 3)));
            im imVar = new im("getState", new kd[0], new z45(0, this), 1);
            ((ru4) lf4Var).f.put("getState", imVar);
            ((tw) imVar).g = rh5.x;
            return lf4Var.m();
        } finally {
            Trace.endSection();
        }
    }
}
