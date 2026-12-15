package defpackage;

import android.content.res.TypedArray;
import com.testranker.android.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wy0 extends z30 implements js5 {
    public final k67 C;
    public f67 D;

    public wy0(ot0 ot0Var, k67 k67Var) {
        super(ot0Var);
        zu4 zu4VarX = oc8.x(getContext(), null, vh5.d, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView, new int[0]);
        TypedArray typedArray = (TypedArray) zu4VarX.z;
        setItemHorizontalTranslationEnabled(typedArray.getBoolean(2, true));
        if (typedArray.hasValue(0)) {
            setMinimumHeight(typedArray.getDimensionPixelSize(0, 0));
        }
        zu4VarX.l();
        ml6.k(this, new so4(15));
        this.C = k67Var;
    }

    public final k67 getContainer() {
        return this.C;
    }

    public z75 getPointerEvents() {
        return getVisibility() == 0 ? z75.B : z75.y;
    }

    @Override // defpackage.xl4
    public void setSelectedItemId(int i) {
        f67 f67Var = this.D;
        f67 f67Var2 = f67.x;
        if (f67Var == null) {
            this.D = f67Var2;
        }
        f67 f67Var3 = this.D;
        if (f67Var3 == null) {
            a66.m("Required value was null.");
            return;
        }
        super.setSelectedItemId(i);
        k67 k67Var = this.C;
        k67Var.getClass();
        if (f67Var3 == f67Var2) {
            k67Var.h();
        }
        this.D = null;
    }
}
