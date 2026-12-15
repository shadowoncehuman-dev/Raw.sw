package androidx.core.view.insets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.testranker.android.R;
import defpackage.ae5;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ProtectionLayout extends FrameLayout {
    public static final Object z = new Object();
    public final ArrayList x;
    public ae5 y;

    public ProtectionLayout(Context context, List list) {
        super(context);
        this.x = new ArrayList();
        setProtections(list);
    }

    private i57 getOrInstallSystemBarStateMonitor() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(R.id.tag_system_bar_state_monitor);
        if (tag instanceof i57) {
            return (i57) tag;
        }
        i57 i57Var = new i57(viewGroup);
        viewGroup.setTag(R.id.tag_system_bar_state_monitor, i57Var);
        return i57Var;
    }

    public final void a() {
        ArrayList arrayList = this.x;
        if (arrayList.isEmpty()) {
            b();
            return;
        }
        i57 orInstallSystemBarStateMonitor = getOrInstallSystemBarStateMonitor();
        b();
        this.y = new ae5(orInstallSystemBarStateMonitor, arrayList);
        getChildCount();
        if (this.y.a.size() <= 0) {
            return;
        }
        if (this.y.a.get(0) != null) {
            q80.b();
        } else {
            getContext();
            throw null;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view != null && view.getTag() != z) {
            ae5 ae5Var = this.y;
            int childCount = getChildCount() - (ae5Var != null ? ae5Var.a.size() : 0);
            if (i > childCount || i < 0) {
                i = childCount;
            }
        }
        super.addView(view, i, layoutParams);
    }

    public final void b() {
        if (this.y != null) {
            removeViews(getChildCount() - this.y.a.size(), this.y.a.size());
            int size = this.y.a.size();
            ae5 ae5Var = this.y;
            if (size > 0) {
                throw d37.h(0, ae5Var.a);
            }
            ArrayList arrayList = ae5Var.a;
            if (!ae5Var.d) {
                ae5Var.d = true;
                ae5Var.b.b.remove(ae5Var);
                int size2 = arrayList.size() - 1;
                if (size2 >= 0) {
                    throw d37.h(size2, arrayList);
                }
                arrayList.clear();
            }
            this.y = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(R.id.tag_system_bar_state_monitor);
        if (tag instanceof i57) {
            i57 i57Var = (i57) tag;
            if (i57Var.b.isEmpty()) {
                i57Var.a.post(new h35(23, i57Var));
                viewGroup.setTag(R.id.tag_system_bar_state_monitor, null);
            }
        }
    }

    public void setProtections(List<Object> list) {
        ArrayList arrayList = this.x;
        arrayList.clear();
        arrayList.addAll(list);
        if (isAttachedToWindow()) {
            a();
            requestApplyInsets();
        }
    }

    public ProtectionLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ProtectionLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public ProtectionLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.x = new ArrayList();
    }

    public ProtectionLayout(Context context) {
        super(context);
        this.x = new ArrayList();
    }
}
