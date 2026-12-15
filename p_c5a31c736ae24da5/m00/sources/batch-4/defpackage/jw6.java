package defpackage;

import android.R;
import android.content.Context;
import com.google.android.material.appbar.MaterialToolbar;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jw6 extends lw6 {
    public final tx6 c0;
    public final MaterialToolbar d0;
    public final cl0 e0;

    public jw6(Context context, tx6 tx6Var) {
        Pair pair;
        super(context);
        this.c0 = tx6Var;
        MaterialToolbar materialToolbar = new MaterialToolbar(context);
        materialToolbar.setElevation(0.0f);
        zk0 zk0Var = new zk0(ve2.z(context, R.attr.actionBarSize));
        zk0Var.a = 1;
        materialToolbar.setLayoutParams(zk0Var);
        this.d0 = materialToolbar;
        int iOrdinal = tx6Var.ordinal();
        if (iOrdinal == 1) {
            pair = new Pair(Integer.valueOf(com.testranker.android.R.attr.collapsingToolbarLayoutMediumStyle), Integer.valueOf(com.testranker.android.R.attr.collapsingToolbarLayoutMediumSize));
        } else {
            if (iOrdinal != 2) {
                a66.m("[RNScreens] Invalid header mode.");
                throw null;
            }
            pair = new Pair(Integer.valueOf(com.testranker.android.R.attr.collapsingToolbarLayoutLargeStyle), Integer.valueOf(com.testranker.android.R.attr.collapsingToolbarLayoutLargeSize));
        }
        int iIntValue = ((Number) pair.x).intValue();
        int iIntValue2 = ((Number) pair.y).intValue();
        cl0 cl0Var = new cl0(context, iIntValue);
        cl0Var.setLayoutParams(new me(ve2.z(context, iIntValue2)));
        cl0Var.addView(getToolbar());
        this.e0 = cl0Var;
        if (tx6Var == tx6.y || tx6Var == tx6.z) {
            addView(cl0Var);
        } else {
            p70.s("[RNScreens] Collapsing StackHeaderAppBarLayout must be MEDIUM or LARGE type.");
            throw null;
        }
    }

    public final cl0 getCollapsingToolbarLayout$react_native_screens_release() {
        return this.e0;
    }

    @Override // defpackage.lw6
    public MaterialToolbar getToolbar() {
        return this.d0;
    }

    public final tx6 getType() {
        return this.c0;
    }
}
