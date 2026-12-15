package defpackage;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import com.google.android.material.chip.Chip;
import com.testranker.android.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ig0 extends ly1 {
    public final /* synthetic */ Chip q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ig0(Chip chip, Chip chip2) {
        super(chip2);
        this.q = chip;
    }

    public final int n(float f, float f2) {
        Rect rect = Chip.T;
        Chip chip = this.q;
        return (chip.d() && Chip.a(chip).contains(f, f2)) ? 1 : 0;
    }

    public final void o(ArrayList arrayList) {
        kg0 kg0Var;
        arrayList.add(0);
        Rect rect = Chip.T;
        Chip chip = this.q;
        if (!chip.d() || (kg0Var = chip.B) == null || !kg0Var.r0 || chip.E == null) {
            return;
        }
        arrayList.add(1);
    }

    public final boolean s(int i, int i2) {
        boolean z = false;
        if (i2 == 16) {
            Chip chip = this.q;
            if (i == 0) {
                return chip.performClick();
            }
            if (i == 1) {
                chip.playSoundEffect(0);
                View.OnClickListener onClickListener = chip.E;
                if (onClickListener != null) {
                    onClickListener.onClick(chip);
                    z = true;
                }
                if (chip.P) {
                    chip.O.x(1, 1);
                }
            }
        }
        return z;
    }

    public final void t(v5 v5Var) {
        Chip chip = this.q;
        kg0 kg0Var = chip.B;
        v5Var.a.setCheckable(kg0Var != null && kg0Var.x0);
        v5Var.k(chip.isClickable());
        v5Var.j(chip.getAccessibilityClassName());
        v5Var.q(chip.getText());
    }

    public final void u(int i, v5 v5Var) {
        if (i != 1) {
            v5Var.l("");
            v5Var.i(Chip.T);
            return;
        }
        Chip chip = this.q;
        CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
        if (closeIconContentDescription != null) {
            v5Var.l(closeIconContentDescription);
        } else {
            CharSequence text = chip.getText();
            v5Var.l(chip.getContext().getString(R.string.mtrl_chip_close_icon_content_description, TextUtils.isEmpty(text) ? "" : text).trim());
        }
        v5Var.i(Chip.b(chip));
        v5Var.b(p5.g);
        v5Var.a.setEnabled(chip.isEnabled());
        v5Var.j(Button.class.getName());
    }

    public final void v(int i, boolean z) {
        Chip chip = this.q;
        if (i == 1) {
            chip.J = z;
        }
        kg0 kg0Var = chip.B;
        boolean z2 = chip.J;
        boolean zU = false;
        if (kg0Var.s0 != null) {
            zU = kg0Var.U(z2 ? new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled} : kg0.m1);
        }
        if (zU) {
            chip.refreshDrawableState();
        }
    }
}
