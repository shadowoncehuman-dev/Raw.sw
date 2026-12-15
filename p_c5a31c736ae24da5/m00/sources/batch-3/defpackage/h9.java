package defpackage;

import android.view.View;
import android.widget.AdapterView;
import com.google.android.material.datepicker.MaterialCalendarGridView;
import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h9 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ h9(Object obj, int i, Object obj2) {
        this.x = i;
        this.z = obj;
        this.y = obj2;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        int i2 = this.x;
        Object obj = this.z;
        Object obj2 = this.y;
        switch (i2) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                i9 i9Var = (i9) obj;
                l9 l9Var = (l9) obj2;
                i9Var.q.onClick(l9Var.b, i);
                if (i9Var.s) {
                    return;
                }
                l9Var.b.dismiss();
                return;
            default:
                MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) obj2;
                eg4 eg4VarA = materialCalendarGridView.a();
                if (i < eg4VarA.c() || i > eg4VarA.f()) {
                    return;
                }
                if (materialCalendarGridView.a().d(i).longValue() >= ((c34) ((gg4) obj).e.y).v0.z.x) {
                    throw null;
                }
                return;
        }
    }
}
