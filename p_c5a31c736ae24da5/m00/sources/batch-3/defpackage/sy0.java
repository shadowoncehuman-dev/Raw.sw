package defpackage;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import expo.modules.notifications.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class sy0 extends BaseAdapter implements Filterable {
    public int A;
    public qy0 B;
    public ry0 C;
    public ty0 D;
    public boolean x;
    public boolean y;
    public Cursor z;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.z;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                qy0 qy0Var = this.B;
                if (qy0Var != null) {
                    cursor2.unregisterContentObserver(qy0Var);
                }
                ry0 ry0Var = this.C;
                if (ry0Var != null) {
                    cursor2.unregisterDataSetObserver(ry0Var);
                }
            }
            this.z = cursor;
            if (cursor != null) {
                qy0 qy0Var2 = this.B;
                if (qy0Var2 != null) {
                    cursor.registerContentObserver(qy0Var2);
                }
                ry0 ry0Var2 = this.C;
                if (ry0Var2 != null) {
                    cursor.registerDataSetObserver(ry0Var2);
                }
                this.A = cursor.getColumnIndexOrThrow("_id");
                this.x = true;
                notifyDataSetChanged();
            } else {
                this.A = -1;
                this.x = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String c(Cursor cursor);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.x || (cursor = this.z) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.x) {
            return null;
        }
        this.z.moveToPosition(i);
        if (view == null) {
            f37 f37Var = (f37) this;
            view = f37Var.G.inflate(f37Var.F, viewGroup, false);
        }
        a(view, this.z);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.D == null) {
            ty0 ty0Var = new ty0();
            ty0Var.a = this;
            this.D = ty0Var;
        }
        return this.D;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        Cursor cursor;
        if (!this.x || (cursor = this.z) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.z;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        Cursor cursor;
        if (this.x && (cursor = this.z) != null && cursor.moveToPosition(i)) {
            return this.z.getLong(this.A);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.x) {
            a66.m("this should only be called when the cursor is valid");
            return null;
        }
        if (!this.z.moveToPosition(i)) {
            a66.m(pa3.g(i, "couldn't move cursor to position "));
            return null;
        }
        if (view == null) {
            f37 f37Var = (f37) this;
            view = f37Var.G.inflate(f37Var.E, viewGroup, false);
            view.setTag(new e37(view));
            ((ImageView) view.findViewById(R.id.edit_query)).setImageResource(f37Var.L);
        }
        a(view, this.z);
        return view;
    }
}
