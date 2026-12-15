package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.testranker.android.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ts3 extends BaseAdapter {
    public int x = -1;
    public final /* synthetic */ us3 y;

    public ts3(us3 us3Var) {
        this.y = us3Var;
        a();
    }

    public final void a() {
        jb4 jb4Var = this.y.z;
        mb4 mb4Var = jb4Var.v;
        if (mb4Var != null) {
            jb4Var.i();
            ArrayList arrayList = jb4Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((mb4) arrayList.get(i)) == mb4Var) {
                    this.x = i;
                    return;
                }
            }
        }
        this.x = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final mb4 getItem(int i) {
        us3 us3Var = this.y;
        jb4 jb4Var = us3Var.z;
        jb4Var.i();
        ArrayList arrayList = jb4Var.j;
        us3Var.getClass();
        int i2 = this.x;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (mb4) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        us3 us3Var = this.y;
        jb4 jb4Var = us3Var.z;
        jb4Var.i();
        int size = jb4Var.j.size();
        us3Var.getClass();
        return this.x < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.y.y.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((ac4) view).c(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
