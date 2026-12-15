package defpackage;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gh2 implements ye7 {
    public final /* synthetic */ View a;
    public final /* synthetic */ ArrayList b;

    public gh2(View view, ArrayList arrayList) {
        this.a = view;
        this.b = arrayList;
    }

    public final void a(ze7 ze7Var) {
        ze7Var.C(this);
        ze7Var.a(this);
    }

    public final void c(ze7 ze7Var) {
        ze7Var.C(this);
        this.a.setVisibility(8);
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((View) arrayList.get(i)).setVisibility(0);
        }
    }

    public final void b() {
    }

    public final void f() {
    }

    public final void g(ze7 ze7Var) {
    }
}
