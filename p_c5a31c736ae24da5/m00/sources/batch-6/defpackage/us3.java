package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class us3 implements zb4, AdapterView.OnItemClickListener {
    public ExpandedMenuView A;
    public yb4 B;
    public ts3 C;
    public Context x;
    public LayoutInflater y;
    public jb4 z;

    public us3(Context context) {
        this.x = context;
        this.y = LayoutInflater.from(context);
    }

    public final void b(jb4 jb4Var, boolean z) {
        yb4 yb4Var = this.B;
        if (yb4Var != null) {
            yb4Var.b(jb4Var, z);
        }
    }

    public final void c(boolean z) {
        ts3 ts3Var = this.C;
        if (ts3Var != null) {
            ts3Var.notifyDataSetChanged();
        }
    }

    public final boolean e(f27 f27Var) {
        boolean zHasVisibleItems = f27Var.hasVisibleItems();
        Context context = ((jb4) f27Var).a;
        if (!zHasVisibleItems) {
            return false;
        }
        kb4 kb4Var = new kb4();
        kb4Var.x = f27Var;
        m9 m9Var = new m9(context);
        us3 us3Var = new us3(m9Var.getContext());
        kb4Var.z = us3Var;
        us3Var.B = kb4Var;
        f27Var.b(us3Var, context);
        us3 us3Var2 = kb4Var.z;
        if (us3Var2.C == null) {
            us3Var2.C = new ts3(us3Var2);
        }
        ts3 ts3Var = us3Var2.C;
        i9 i9Var = m9Var.a;
        i9Var.p = ts3Var;
        i9Var.q = kb4Var;
        View view = ((jb4) f27Var).o;
        if (view != null) {
            i9Var.e = view;
        } else {
            i9Var.c = ((jb4) f27Var).n;
            m9Var.setTitle(((jb4) f27Var).m);
        }
        i9Var.n = kb4Var;
        n9 n9VarCreate = m9Var.create();
        kb4Var.y = n9VarCreate;
        n9VarCreate.setOnDismissListener(kb4Var);
        WindowManager.LayoutParams attributes = kb4Var.y.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        kb4Var.y.show();
        yb4 yb4Var = this.B;
        if (yb4Var == null) {
            return true;
        }
        yb4Var.Q(f27Var);
        return true;
    }

    public final boolean f() {
        return false;
    }

    public final boolean g(mb4 mb4Var) {
        return false;
    }

    public final int getId() {
        return 0;
    }

    public final void h(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.A.restoreHierarchyState(sparseParcelableArray);
        }
    }

    public final void i(yb4 yb4Var) {
        throw null;
    }

    public final boolean j(mb4 mb4Var) {
        return false;
    }

    public final void l(Context context, jb4 jb4Var) {
        if (this.x != null) {
            this.x = context;
            if (this.y == null) {
                this.y = LayoutInflater.from(context);
            }
        }
        this.z = jb4Var;
        ts3 ts3Var = this.C;
        if (ts3Var != null) {
            ts3Var.notifyDataSetChanged();
        }
    }

    public final Parcelable m() {
        if (this.A == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.A;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.z.q(this.C.b(i), this, 0);
    }
}
