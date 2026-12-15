package defpackage;

import expo.modules.video.FullscreenPlayerActivity;
import expo.modules.video.enums.FullscreenOrientation;
import expo.modules.video.records.FullscreenOptions;
import java.util.LinkedHashMap;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jj2 {
    public boolean a;
    public boolean b;
    public boolean c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public jj2(FullscreenPlayerActivity fullscreenPlayerActivity, FullscreenOptions fullscreenOptions, mj2 mj2Var, mj2 mj2Var2) {
        fullscreenOptions.getClass();
        this.d = fullscreenPlayerActivity;
        this.e = fullscreenOptions;
        this.f = mj2Var;
        this.g = mj2Var2;
        boolean z = true;
        this.b = fullscreenOptions.getOrientation() == FullscreenOrientation.LANDSCAPE || fullscreenOptions.getOrientation() == FullscreenOrientation.LANDSCAPE_LEFT || fullscreenOptions.getOrientation() == FullscreenOrientation.LANDSCAPE_RIGHT;
        if (fullscreenOptions.getOrientation() != FullscreenOrientation.PORTRAIT && fullscreenOptions.getOrientation() != FullscreenOrientation.PORTRAIT_UP && fullscreenOptions.getOrientation() != FullscreenOrientation.PORTRAIT_DOWN) {
            z = false;
        }
        this.c = z;
        this.h = new z47(new jd(25, this));
    }

    public void a() {
        fd6 fd6Var = (fd6) this.d;
        if (fd6Var.j().d != vq3.y) {
            a66.m("Restarter must be created only during owner's initialization stage");
        } else {
            if (this.a) {
                a66.m("SavedStateRegistry was already attached.");
                return;
            }
            ((gf4) this.e).invoke();
            fd6Var.j().a(new nn0(2, this));
            this.a = true;
        }
    }

    public jj2(fd6 fd6Var, gf4 gf4Var) {
        this.d = fd6Var;
        this.e = gf4Var;
        this.f = new xe4(8);
        this.g = new LinkedHashMap();
        this.c = true;
    }

    public jj2(UUID uuid) {
        this();
        this.d = uuid;
    }

    public jj2() {
        this.f = l06.D;
        this.b = true;
        c33 c33Var = e33.y;
        this.g = g06.B;
    }
}
