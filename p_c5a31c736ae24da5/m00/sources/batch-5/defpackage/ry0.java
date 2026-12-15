package defpackage;

import android.database.DataSetObserver;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ry0 extends DataSetObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ry0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                f37 f37Var = (f37) obj;
                ((sy0) f37Var).x = true;
                f37Var.notifyDataSetChanged();
                break;
            default:
                ct3 ct3Var = (ct3) obj;
                if (ct3Var.W.isShowing()) {
                    ct3Var.d();
                }
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                f37 f37Var = (f37) obj;
                ((sy0) f37Var).x = false;
                f37Var.notifyDataSetInvalidated();
                break;
            default:
                ((ct3) obj).dismiss();
                break;
        }
    }
}
