package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.media3.ui.PlayerView;
import com.google.android.material.carousel.CarouselLayoutManager;
import expo.modules.video.FullscreenPlayerActivity;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class md0 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ md0(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        iw iwVar;
        int height;
        int height2;
        int i9 = this.x;
        boolean z = false;
        boolean z2 = true;
        Object obj = this.y;
        switch (i9) {
            case 0:
                CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) obj;
                if (i3 - i == i7 - i5 && i4 - i2 == i8 - i6) {
                    return;
                }
                view.post(new ta(6, carouselLayoutManager));
                return;
            case 1:
                FullscreenPlayerActivity fullscreenPlayerActivity = (FullscreenPlayerActivity) obj;
                PlayerView playerView = fullscreenPlayerActivity.A;
                if (playerView != null) {
                    zj4.e(fullscreenPlayerActivity, zj4.i(playerView));
                    return;
                } else {
                    t73.J("playerView");
                    throw null;
                }
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                v30 v30Var = (v30) obj;
                View view2 = v30Var.O;
                ImageView imageView = v30Var.Q;
                if (imageView.getVisibility() == 0 && (iwVar = v30Var.x0) != null) {
                    Rect rect = new Rect();
                    imageView.getDrawingRect(rect);
                    iwVar.setBounds(rect);
                    iwVar.k(imageView, null);
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) v30Var.N.getLayoutParams();
                int i10 = (i3 - i) + layoutParams.rightMargin + layoutParams.leftMargin;
                int i11 = (i4 - i2) + layoutParams.topMargin + layoutParams.bottomMargin;
                if (v30Var.y0 == 1 && v30Var.s0 == -2) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view2.getLayoutParams();
                    if (v30Var.s0 == -2 && view2.getMeasuredWidth() != i10) {
                        layoutParams2.width = Math.max(i10, Math.min(v30Var.q0, v30Var.getMeasuredWidth() - (v30Var.v0 * 2)));
                        z = true;
                    }
                    if (view2.getMeasuredHeight() < i11) {
                        layoutParams2.height = i11;
                    } else {
                        z2 = z;
                    }
                    if (z2) {
                        view2.setLayoutParams(layoutParams2);
                        return;
                    }
                    return;
                }
                return;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                e65 e65Var = (e65) obj;
                int i12 = e65Var.P;
                PopupWindow popupWindow = e65Var.O;
                int i13 = i4 - i2;
                int i14 = i8 - i6;
                if (!(i3 - i == i7 - i5 && i13 == i14) && popupWindow.isShowing()) {
                    e65Var.u();
                    popupWindow.update(view, (e65Var.getWidth() - popupWindow.getWidth()) - i12, (-popupWindow.getHeight()) - i12, -1, -1);
                    return;
                }
                return;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                j65 j65Var = (j65) obj;
                e65 e65Var2 = j65Var.a;
                int width = (e65Var2.getWidth() - e65Var2.getPaddingLeft()) - e65Var2.getPaddingRight();
                int height3 = (e65Var2.getHeight() - e65Var2.getPaddingBottom()) - e65Var2.getPaddingTop();
                ViewGroup viewGroup = j65Var.d;
                int iC = j65.c(viewGroup) - (viewGroup != null ? viewGroup.getPaddingRight() + viewGroup.getPaddingLeft() : 0);
                if (viewGroup == null) {
                    height = 0;
                } else {
                    height = viewGroup.getHeight();
                    ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
                    if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                        height += marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                    }
                }
                int paddingBottom = height - (viewGroup != null ? viewGroup.getPaddingBottom() + viewGroup.getPaddingTop() : 0);
                int iMax = Math.max(iC, j65.c(j65Var.l) + j65.c(j65Var.j));
                ViewGroup viewGroup2 = j65Var.e;
                if (viewGroup2 == null) {
                    height2 = 0;
                } else {
                    height2 = viewGroup2.getHeight();
                    ViewGroup.LayoutParams layoutParams4 = viewGroup2.getLayoutParams();
                    if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4;
                        height2 += marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                    }
                }
                boolean z3 = width <= iMax || height3 <= (height2 * 2) + paddingBottom;
                if (j65Var.B != z3) {
                    j65Var.B = z3;
                    view.post(new f65(j65Var, 1));
                }
                z = i3 - i != i7 - i5;
                if (j65Var.B || !z) {
                    return;
                }
                view.post(new f65(j65Var, 2));
                return;
            default:
                ((ww6) obj).B();
                return;
        }
    }
}
