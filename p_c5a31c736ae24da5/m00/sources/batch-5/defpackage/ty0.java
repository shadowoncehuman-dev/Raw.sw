package defpackage;

import android.database.Cursor;
import android.util.Log;
import android.widget.Filter;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ty0 extends Filter {
    public sy0 a;

    @Override // android.widget.Filter
    public final CharSequence convertResultToString(Object obj) {
        return this.a.c((Cursor) obj);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0031 */
    @Override // android.widget.Filter
    public final Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor cursorF;
        f37 f37Var = (f37) this.a;
        oh6 oh6Var = f37Var.H;
        String string = charSequence == null ? "" : charSequence.toString();
        if (oh6Var.getVisibility() == 0 && oh6Var.getWindowVisibility() == 0) {
            try {
                cursorF = f37Var.f(f37Var.I, string);
                if (cursorF != null) {
                    cursorF.getCount();
                } else {
                    cursorF = null;
                }
            } catch (RuntimeException e) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e);
            }
        } else {
            cursorF = null;
        }
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorF != null) {
            filterResults.count = cursorF.getCount();
            filterResults.values = cursorF;
        } else {
            filterResults.count = 0;
            filterResults.values = null;
        }
        return filterResults;
    }

    @Override // android.widget.Filter
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        sy0 sy0Var = this.a;
        Cursor cursor = sy0Var.z;
        Object obj = filterResults.values;
        if (obj == null || obj == cursor) {
            return;
        }
        sy0Var.b((Cursor) obj);
    }
}
