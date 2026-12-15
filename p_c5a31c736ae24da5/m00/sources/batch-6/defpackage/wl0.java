package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wl0 implements xl0 {
    public static final /* synthetic */ wj3[] E = {iz5.a.d(new ji4(wl0.class, "colorScheme", "getColorScheme$react_native_screens_release()Lcom/swmansion/rnscreens/gamma/common/colorscheme/ColorScheme;", 0))};
    public Integer A;
    public boolean C;
    public ow6 D;
    public xl0 y;
    public final p30 x = new p30(this);
    public int z = 16;
    public final ArrayList B = new ArrayList();

    public final void a() {
        int resolvedUiNightMode = getResolvedUiNightMode();
        Integer num = this.A;
        if (num != null && resolvedUiNightMode == num.intValue()) {
            return;
        }
        this.A = Integer.valueOf(resolvedUiNightMode);
        ow6 ow6Var = this.D;
        if (ow6Var != null) {
            ow6Var.invoke(Integer.valueOf(resolvedUiNightMode));
        }
        for (wl0 wl0Var : this.B) {
            if (wl0Var.d() == vl0.x) {
                wl0Var.a();
            }
        }
    }

    public final void b(wl0 wl0Var) {
        wl0Var.getClass();
        this.B.remove(wl0Var);
    }

    public final void c(wl0 wl0Var) {
        wl0Var.getClass();
        this.B.add(wl0Var);
    }

    public final vl0 d() {
        wj3 wj3Var = E[0];
        p30 p30Var = this.x;
        p30Var.getClass();
        wj3Var.getClass();
        return (vl0) ((bv4) p30Var).a;
    }

    public final int getResolvedUiNightMode() {
        int iOrdinal = d().ordinal();
        if (iOrdinal == 0) {
            xl0 xl0Var = this.y;
            return xl0Var != null ? xl0Var.getResolvedUiNightMode() : this.z;
        }
        if (iOrdinal == 1) {
            return 16;
        }
        if (iOrdinal == 2) {
            return 32;
        }
        c82.b();
        return 0;
    }
}
