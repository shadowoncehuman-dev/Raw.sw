package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import defpackage.bc4;
import defpackage.ib4;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ExpandedMenuView extends ListView implements ib4, bc4, AdapterView.OnItemClickListener {
    public static final int[] y = {R.attr.background, R.attr.divider};
    public jb4 x;

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        zu4 zu4VarK = zu4.k(i, 0, context, attributeSet, y);
        TypedArray typedArray = (TypedArray) zu4VarK.z;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(zu4VarK.e(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(zu4VarK.e(1));
        }
        zu4VarK.l();
    }

    @Override // defpackage.ib4
    public final boolean a(mb4 mb4Var) {
        return this.x.q(mb4Var, null, 0);
    }

    @Override // defpackage.bc4
    public final void b(jb4 jb4Var) {
        this.x = jb4Var;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        a((mb4) getAdapter().getItem(i));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }
}
