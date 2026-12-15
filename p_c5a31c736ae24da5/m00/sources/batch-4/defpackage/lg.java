package defpackage;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lg implements AdapterView.OnItemClickListener {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ lg(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        Object item;
        int i2 = this.x;
        Object obj = this.y;
        switch (i2) {
            case 0:
                ng ngVar = (ng) obj;
                qg qgVar = ngVar.d0;
                qgVar.setSelection(i);
                if (qgVar.getOnItemClickListener() != null) {
                    qgVar.performItemClick(view, i, ngVar.a0.getItemId(i));
                }
                ngVar.dismiss();
                break;
            case 1:
                i24 i24Var = (i24) obj;
                ct3 ct3Var = i24Var.B;
                if (i < 0) {
                    item = !ct3Var.W.isShowing() ? null : ct3Var.z.getSelectedItem();
                } else {
                    item = i24Var.getAdapter().getItem(i);
                }
                i24Var.setText(i24.a(i24Var, item), false);
                AdapterView.OnItemClickListener onItemClickListener = i24Var.getOnItemClickListener();
                if (onItemClickListener != null) {
                    if (view == null || i < 0) {
                        view = !ct3Var.W.isShowing() ? null : ct3Var.z.getSelectedView();
                        i = !ct3Var.W.isShowing() ? -1 : ct3Var.z.getSelectedItemPosition();
                        j = !ct3Var.W.isShowing() ? Long.MIN_VALUE : ct3Var.z.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(ct3Var.z, view, i, j);
                }
                ct3Var.dismiss();
                break;
            default:
                ((gz0) obj).n(i);
                break;
        }
    }
}
