package defpackage;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p34<S> extends p35 {
    public int u0;
    public wa0 v0;

    public final void C(Bundle bundle) {
        super.C(bundle);
        if (bundle == null) {
            bundle = ((uf2) this).C;
        }
        this.u0 = bundle.getInt("THEME_RES_ID_KEY");
        if (bundle.getParcelable("DATE_SELECTOR_KEY") == null) {
            this.v0 = (wa0) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        } else {
            q80.b();
        }
    }

    public final View F(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.cloneInContext(new ContextThemeWrapper(q(), this.u0));
        throw null;
    }

    public final void O(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.u0);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.v0);
    }
}
