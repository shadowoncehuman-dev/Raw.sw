package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.imageutils.JfifUtil;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ae2 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int x;
    public final /* synthetic */ be2 y;

    public /* synthetic */ ae2(be2 be2Var, int i) {
        this.x = i;
        this.y = be2Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        m34 m34Var;
        int i9 = this.x;
        be2 be2Var = this.y;
        switch (i9) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                view.removeOnLayoutChangeListener(this);
                be2Var.e = false;
                Drawable background = view.getBackground();
                m34Var = background instanceof m34 ? (m34) background : null;
                if (m34Var != null) {
                    be2Var.a(m34Var);
                }
                break;
            default:
                view.removeOnLayoutChangeListener(this);
                be2Var.d = false;
                Drawable background2 = view.getBackground();
                m34Var = background2 instanceof m34 ? (m34) background2 : null;
                if (m34Var != null) {
                    be2Var.b(m34Var);
                }
                break;
        }
    }
}
