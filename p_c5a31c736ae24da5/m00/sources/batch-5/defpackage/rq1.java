package defpackage;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rq1 extends hj7 {
    public final qq1 h;

    public rq1(TextView textView) {
        this.h = new qq1(textView);
    }

    public final void K(boolean z) {
        if (fq1.k != null) {
            this.h.K(z);
        }
    }

    public final void L(boolean z) {
        boolean z2 = fq1.k != null;
        qq1 qq1Var = this.h;
        if (z2) {
            qq1Var.L(z);
        } else {
            qq1Var.j = z;
        }
    }

    public final TransformationMethod S(TransformationMethod transformationMethod) {
        return !(fq1.k != null) ? transformationMethod : this.h.S(transformationMethod);
    }

    public final InputFilter[] q(InputFilter[] inputFilterArr) {
        return !(fq1.k != null) ? inputFilterArr : this.h.q(inputFilterArr);
    }

    public final boolean y() {
        return this.h.j;
    }
}
