package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.AdapterView;
import com.razorpay.OpinionatedSoln;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class yx4 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ Activity x;

    public /* synthetic */ yx4(Activity activity) {
        this.x = activity;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        OpinionatedSoln.a(this.x, adapterView, view, i, j);
    }
}
