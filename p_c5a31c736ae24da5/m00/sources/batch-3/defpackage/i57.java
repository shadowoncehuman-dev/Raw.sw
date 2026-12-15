package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i57 {
    public final h57 a;
    public final ArrayList b = new ArrayList();
    public n53 c;
    public n53 d;
    public int e;

    public i57(ViewGroup viewGroup) {
        View childAt;
        n53 n53Var = n53.e;
        this.c = n53Var;
        this.d = n53Var;
        Drawable background = viewGroup.getBackground();
        this.e = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        h57 h57Var = new h57(this, viewGroup.getContext(), viewGroup);
        this.a = h57Var;
        h57Var.setVisibility(8);
        h57Var.setWillNotDraw(true);
        oy1 oy1Var = new oy1(6, this);
        WeakHashMap weakHashMap = nw7.a;
        fw7.c(h57Var, oy1Var);
        nw7.r(h57Var, new mf6(this));
        int childCount = viewGroup.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                childAt = null;
                break;
            }
            childAt = viewGroup.getChildAt(childCount);
            if (childAt.isAttachedToWindow() != viewGroup.isAttachedToWindow()) {
                break;
            } else {
                childCount--;
            }
        }
        if (childAt == null) {
            viewGroup.addView(h57Var, 0);
        } else {
            childAt.addOnAttachStateChangeListener(new jz1(3, h57Var, viewGroup));
        }
    }
}
