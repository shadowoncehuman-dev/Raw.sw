package defpackage;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c38 extends lr7 implements hb4 {
    public final Context A;
    public final jb4 B;
    public d74 C;
    public WeakReference D;
    public final /* synthetic */ d38 E;

    public c38(d38 d38Var, Context context, d74 d74Var) {
        this.E = d38Var;
        this.A = context;
        this.C = d74Var;
        jb4 jb4Var = new jb4(context);
        jb4Var.l = 1;
        this.B = jb4Var;
        jb4Var.e = this;
    }

    @Override // defpackage.lr7
    public final void b() {
        d38 d38Var = this.E;
        if (d38Var.m != this) {
            return;
        }
        if (d38Var.t) {
            d38Var.n = this;
            d38Var.o = this.C;
        } else {
            this.C.V(this);
        }
        this.C = null;
        d38Var.j1(false);
        ActionBarContextView actionBarContextView = d38Var.j;
        if (actionBarContextView.H == null) {
            actionBarContextView.e();
        }
        d38Var.g.setHideOnContentScrollEnabled(d38Var.y);
        d38Var.m = null;
    }

    @Override // defpackage.lr7
    public final View c() {
        WeakReference weakReference = this.D;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // defpackage.lr7
    public final jb4 e() {
        return this.B;
    }

    @Override // defpackage.lr7
    public final MenuInflater f() {
        return new r37(this.A);
    }

    @Override // defpackage.hb4
    public final boolean g(jb4 jb4Var, MenuItem menuItem) {
        d74 d74Var = this.C;
        if (d74Var != null) {
            return ((fk6) d74Var.y).L(this, menuItem);
        }
        return false;
    }

    @Override // defpackage.lr7
    public final CharSequence h() {
        return this.E.j.getSubtitle();
    }

    @Override // defpackage.lr7
    public final CharSequence i() {
        return this.E.j.getTitle();
    }

    @Override // defpackage.lr7
    public final void j() {
        if (this.E.m != this) {
            return;
        }
        jb4 jb4Var = this.B;
        jb4Var.w();
        try {
            this.C.W(this, jb4Var);
        } finally {
            jb4Var.v();
        }
    }

    @Override // defpackage.lr7
    public final boolean k() {
        return this.E.j.P;
    }

    @Override // defpackage.lr7
    public final void m(View view) {
        this.E.j.setCustomView(view);
        this.D = new WeakReference(view);
    }

    @Override // defpackage.lr7
    public final void n(int i) {
        p(this.E.e.getResources().getString(i));
    }

    @Override // defpackage.hb4
    public final void o(jb4 jb4Var) {
        if (this.C == null) {
            return;
        }
        j();
        v6 v6Var = this.E.j.A;
        if (v6Var != null) {
            v6Var.n();
        }
    }

    @Override // defpackage.lr7
    public final void p(CharSequence charSequence) {
        this.E.j.setSubtitle(charSequence);
    }

    @Override // defpackage.lr7
    public final void q(int i) {
        r(this.E.e.getResources().getString(i));
    }

    @Override // defpackage.lr7
    public final void r(CharSequence charSequence) {
        this.E.j.setTitle(charSequence);
    }

    @Override // defpackage.lr7
    public final void s(boolean z) {
        this.z = z;
        this.E.j.setTitleOptional(z);
    }
}
