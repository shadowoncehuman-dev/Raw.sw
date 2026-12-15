package defpackage;

import android.view.View;
import android.view.ViewGroup;
import expo.modules.image.ExpoImageViewWrapper;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jz1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ jz1(int i, View view, ViewGroup viewGroup) {
        this.x = i;
        this.y = viewGroup;
        this.z = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i = this.x;
        Object obj = this.z;
        Object obj2 = this.y;
        switch (i) {
            case 0:
                break;
            case 1:
                ug2 ug2Var = (ug2) obj2;
                uf2 uf2Var = ug2Var.c;
                ug2Var.k();
                ib1.i((ViewGroup) uf2Var.e0.getParent(), ((zf2) obj).x).h();
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                ((View) obj2).removeOnAttachStateChangeListener(this);
                ((xp5) obj).f.getClass();
                break;
            default:
                ((ViewGroup) obj2).addView((h57) obj, 0);
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        int i = this.x;
        Object obj = this.z;
        Object obj2 = this.y;
        switch (i) {
            case 0:
                ((View) obj2).removeOnAttachStateChangeListener(this);
                ((ExpoImageViewWrapper) obj).onViewDestroys();
                break;
            case 1:
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                break;
            default:
                ((ViewGroup) obj2).addView((h57) obj, 0);
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    public /* synthetic */ jz1(Object obj, int i, Object obj2) {
        this.x = i;
        this.z = obj;
        this.y = obj2;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }
}
