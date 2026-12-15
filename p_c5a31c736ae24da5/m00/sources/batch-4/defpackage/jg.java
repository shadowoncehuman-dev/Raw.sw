package defpackage;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jg implements pg, DialogInterface.OnClickListener {
    public final /* synthetic */ qg A;
    public n9 x;
    public kg y;
    public CharSequence z;

    public jg(qg qgVar) {
        this.A = qgVar;
    }

    @Override // defpackage.pg
    public final boolean a() {
        n9 n9Var = this.x;
        if (n9Var != null) {
            return n9Var.isShowing();
        }
        return false;
    }

    @Override // defpackage.pg
    public final int b() {
        return 0;
    }

    @Override // defpackage.pg
    public final void c(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.pg
    public final void dismiss() {
        n9 n9Var = this.x;
        if (n9Var != null) {
            n9Var.dismiss();
            this.x = null;
        }
    }

    @Override // defpackage.pg
    public final CharSequence e() {
        return this.z;
    }

    @Override // defpackage.pg
    public final Drawable f() {
        return null;
    }

    @Override // defpackage.pg
    public final void g(CharSequence charSequence) {
        this.z = charSequence;
    }

    @Override // defpackage.pg
    public final void h(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.pg
    public final void j(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.pg
    public final void l(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.pg
    public final void m(int i, int i2) {
        if (this.y == null) {
            return;
        }
        qg qgVar = this.A;
        m9 m9Var = new m9(qgVar.getPopupContext());
        CharSequence charSequence = this.z;
        if (charSequence != null) {
            m9Var.setTitle(charSequence);
        }
        kg kgVar = this.y;
        int selectedItemPosition = qgVar.getSelectedItemPosition();
        i9 i9Var = m9Var.a;
        i9Var.p = kgVar;
        i9Var.q = this;
        i9Var.t = selectedItemPosition;
        i9Var.s = true;
        n9 n9VarCreate = m9Var.create();
        this.x = n9VarCreate;
        AlertController.RecycleListView recycleListView = n9VarCreate.C.f;
        recycleListView.setTextDirection(i);
        recycleListView.setTextAlignment(i2);
        this.x.show();
    }

    @Override // defpackage.pg
    public final int n() {
        return 0;
    }

    @Override // defpackage.pg
    public final void o(ListAdapter listAdapter) {
        this.y = (kg) listAdapter;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        qg qgVar = this.A;
        qgVar.setSelection(i);
        if (qgVar.getOnItemClickListener() != null) {
            qgVar.performItemClick(null, i, this.y.getItemId(i));
        }
        dismiss();
    }
}
