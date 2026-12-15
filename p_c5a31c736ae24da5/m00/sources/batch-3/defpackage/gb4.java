package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gb4 extends BaseAdapter {
    public final boolean A;
    public final LayoutInflater B;
    public final int C;
    public final jb4 x;
    public int y = -1;
    public boolean z;

    public gb4(jb4 jb4Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.A = z;
        this.B = layoutInflater;
        this.x = jb4Var;
        this.C = i;
        a();
    }

    public final void a() {
        jb4 jb4Var = this.x;
        mb4 mb4Var = jb4Var.v;
        if (mb4Var != null) {
            jb4Var.i();
            ArrayList arrayList = jb4Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((mb4) arrayList.get(i)) == mb4Var) {
                    this.y = i;
                    return;
                }
            }
        }
        this.y = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final mb4 getItem(int i) {
        ArrayList arrayListL;
        boolean z = this.A;
        jb4 jb4Var = this.x;
        if (z) {
            jb4Var.i();
            arrayListL = jb4Var.j;
        } else {
            arrayListL = jb4Var.l();
        }
        int i2 = this.y;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (mb4) arrayListL.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListL;
        boolean z = this.A;
        jb4 jb4Var = this.x;
        if (z) {
            jb4Var.i();
            arrayListL = jb4Var.j;
        } else {
            arrayListL = jb4Var.l();
        }
        return this.y < 0 ? arrayListL.size() : arrayListL.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.B.inflate(this.C, viewGroup, false);
        }
        int i2 = getItem(i).b;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).b : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.x.m() && i2 != i4) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        ac4 ac4Var = (ac4) view;
        if (this.z) {
            listMenuItemView.setForceShowIcon(true);
        }
        ac4Var.c(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
