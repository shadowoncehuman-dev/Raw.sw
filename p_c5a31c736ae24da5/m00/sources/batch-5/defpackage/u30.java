package defpackage;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import com.testranker.android.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u30 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ u30(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        switch (this.x) {
            case 0:
                throw null;
            default:
                gz0 gz0Var = (gz0) this.y;
                SearchView.SearchAutoComplete searchAutoComplete = ((oh6) gz0Var).M;
                View view2 = ((oh6) gz0Var).U;
                if (view2.getWidth() > 1) {
                    Resources resources = gz0Var.getContext().getResources();
                    int paddingLeft = ((oh6) gz0Var).O.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean z = uy7.a;
                    boolean z2 = gz0Var.getLayoutDirection() == 1;
                    int dimensionPixelSize = ((oh6) gz0Var).o0 ? resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width) : 0;
                    searchAutoComplete.getDropDownBackground().getPadding(rect);
                    int i9 = rect.left;
                    searchAutoComplete.setDropDownHorizontalOffset(z2 ? -i9 : paddingLeft - (i9 + dimensionPixelSize));
                    searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
                    return;
                }
                return;
        }
    }
}
