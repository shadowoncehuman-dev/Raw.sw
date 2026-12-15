package defpackage;

import com.facebook.imageutils.JfifUtil;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class az0 extends gs1 {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ az0(fs1 fs1Var, int i) {
        super(fs1Var);
        this.e = i;
    }

    @Override // defpackage.gs1
    public void q() {
        switch (this.e) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                fs1 fs1Var = this.b;
                fs1Var.L = null;
                CheckableImageButton checkableImageButton = fs1Var.D;
                checkableImageButton.setOnLongClickListener(null);
                eo7.P(checkableImageButton, null);
                break;
        }
    }
}
