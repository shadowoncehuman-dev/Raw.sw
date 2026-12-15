package defpackage;

import android.graphics.Typeface;
import com.google.android.material.chip.Chip;
import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gg0 extends u53 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ gg0(int i, Object obj) {
        this.p = i;
        this.q = obj;
    }

    public final void A(int i) {
        switch (this.p) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                break;
            default:
                w87 w87Var = (w87) this.q;
                w87Var.e = true;
                v87 v87Var = (v87) w87Var.f.get();
                if (v87Var != null) {
                    v87Var.a();
                }
                break;
        }
    }

    public final void B(Typeface typeface, boolean z) {
        int i = this.p;
        Object obj = this.q;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                Chip chip = (Chip) obj;
                kg0 kg0Var = chip.B;
                chip.setText(kg0Var.j1 ? kg0Var.l0 : chip.getText());
                chip.requestLayout();
                chip.invalidate();
                break;
            default:
                if (!z) {
                    w87 w87Var = (w87) obj;
                    w87Var.e = true;
                    v87 v87Var = (v87) w87Var.f.get();
                    if (v87Var != null) {
                        v87Var.a();
                    }
                    break;
                }
                break;
        }
    }

    private final void J(int i) {
    }
}
