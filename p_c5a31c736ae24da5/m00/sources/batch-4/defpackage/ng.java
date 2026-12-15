package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import com.testranker.android.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ng extends ct3 implements pg {
    public CharSequence Z;
    public kg a0;
    public final Rect b0;
    public int c0;
    public final /* synthetic */ qg d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ng(qg qgVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle, 0);
        this.d0 = qgVar;
        this.b0 = new Rect();
        ((ct3) this).L = qgVar;
        ((ct3) this).V = true;
        ((ct3) this).W.setFocusable(true);
        ((ct3) this).M = new lg(0, this);
    }

    @Override // defpackage.pg
    public final CharSequence e() {
        return this.Z;
    }

    @Override // defpackage.pg
    public final void g(CharSequence charSequence) {
        this.Z = charSequence;
    }

    @Override // defpackage.pg
    public final void l(int i) {
        this.c0 = i;
    }

    @Override // defpackage.pg
    public final void m(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        ag agVar = ((ct3) this).W;
        boolean zIsShowing = agVar.isShowing();
        r();
        agVar.setInputMethodMode(2);
        d();
        gn1 gn1Var = ((ct3) this).z;
        gn1Var.setChoiceMode(1);
        gn1Var.setTextDirection(i);
        gn1Var.setTextAlignment(i2);
        qg qgVar = this.d0;
        int selectedItemPosition = qgVar.getSelectedItemPosition();
        gn1 gn1Var2 = ((ct3) this).z;
        if (agVar.isShowing() && gn1Var2 != null) {
            gn1Var2.setListSelectionHidden(false);
            gn1Var2.setSelection(selectedItemPosition);
            if (gn1Var2.getChoiceMode() != 0) {
                gn1Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = qgVar.getViewTreeObserver()) == null) {
            return;
        }
        hg hgVar = new hg(1, this);
        viewTreeObserver.addOnGlobalLayoutListener(hgVar);
        agVar.setOnDismissListener(new mg(this, hgVar));
    }

    @Override // defpackage.pg
    public final void o(ListAdapter listAdapter) {
        super.o(listAdapter);
        this.a0 = (kg) listAdapter;
    }

    public final void r() {
        int i;
        ag agVar = ((ct3) this).W;
        Drawable background = agVar.getBackground();
        qg qgVar = this.d0;
        Rect rect = qgVar.E;
        if (background != null) {
            background.getPadding(rect);
            boolean z = uy7.a;
            i = qgVar.getLayoutDirection() == 1 ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = qgVar.getPaddingLeft();
        int paddingRight = qgVar.getPaddingRight();
        int width = qgVar.getWidth();
        int i2 = qgVar.D;
        if (i2 == -2) {
            int iA = qgVar.a(this.a0, agVar.getBackground());
            int i3 = (qgVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (iA > i3) {
                iA = i3;
            }
            q(Math.max(iA, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            q((width - paddingLeft) - paddingRight);
        } else {
            q(i2);
        }
        boolean z2 = uy7.a;
        ((ct3) this).C = qgVar.getLayoutDirection() == 1 ? (((width - paddingRight) - ((ct3) this).B) - this.c0) + i : paddingLeft + this.c0 + i;
    }
}
