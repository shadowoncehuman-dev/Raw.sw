package defpackage;

import android.view.View;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class qi0 implements View.OnFocusChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qi0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ti0 ti0Var = (ti0) obj;
                ti0Var.s(ti0Var.t());
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                tn1 tn1Var = (tn1) obj;
                tn1Var.l = z;
                tn1Var.p();
                if (!z) {
                    tn1Var.s(false);
                    tn1Var.m = false;
                }
                break;
            default:
                ch6 ch6Var = (ch6) obj;
                int i2 = ch6Var.J;
                ch6Var.q(z ? new r20(i2, ch6Var.getId(), 23) : new r20(i2, ch6Var.getId(), 21));
                break;
        }
    }
}
