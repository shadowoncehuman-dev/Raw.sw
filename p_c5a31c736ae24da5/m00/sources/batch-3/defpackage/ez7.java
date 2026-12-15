package defpackage;

import android.graphics.Rect;
import android.widget.FrameLayout;
import java.util.Collection;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ez7 extends dz7 {
    public final LinkedHashSet f;

    public ez7(FrameLayout frameLayout) {
        super(frameLayout);
        this.f = new LinkedHashSet();
    }

    public final Collection a() {
        return this.f;
    }

    public final void d(xu5 xu5Var) {
        iz7 iz7Var;
        Rect rect;
        FrameLayout frameLayout = ((dz7) this).e;
        Rect rect2 = ((dz7) this).c;
        frameLayout.getDrawingRect(rect2);
        if (rect2.isEmpty()) {
            return;
        }
        Rect rect3 = ((dz7) this).d;
        rect3.set(rect2);
        double d = -rect3.width();
        double d2 = ((dz7) this).a;
        rect3.inset((int) (d * d2), (int) (((double) (-rect3.height())) * d2));
        for (xu5 xu5Var2 : xu5Var != null ? hl0.S(xu5Var) : gl0.e1(this.f)) {
            Rect containerRelativeRect = xu5Var2.getContainerRelativeRect();
            if (un2.N(containerRelativeRect, rect2)) {
                iz7Var = iz7.y;
                rect = rect2;
            } else if (un2.N(containerRelativeRect, rect3)) {
                iz7Var = iz7.z;
                rect = rect3;
            } else {
                iz7Var = iz7.A;
                rect = ((dz7) this).b;
            }
            xu5Var2.i(iz7Var, rect);
        }
    }
}
