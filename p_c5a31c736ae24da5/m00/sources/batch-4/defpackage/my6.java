package defpackage;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class my6 extends lr7 implements hb4 {
    public Context A;
    public ActionBarContextView B;
    public d74 C;
    public WeakReference D;
    public boolean E;
    public jb4 F;

    public final void b() {
        if (this.E) {
            return;
        }
        this.E = true;
        this.C.V(this);
    }

    public final View c() {
        WeakReference weakReference = this.D;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    public final jb4 e() {
        return this.F;
    }

    public final MenuInflater f() {
        return new r37(this.B.getContext());
    }

    public final boolean g(jb4 jb4Var, MenuItem menuItem) {
        return ((fk6) this.C.y).L(this, menuItem);
    }

    public final CharSequence h() {
        return this.B.getSubtitle();
    }

    public final CharSequence i() {
        return this.B.getTitle();
    }

    public final void j() {
        this.C.W(this, this.F);
    }

    public final boolean k() {
        return this.B.P;
    }

    public final void m(View view) {
        this.B.setCustomView(view);
        this.D = view != null ? new WeakReference(view) : null;
    }

    public final void n(int i) {
        p(this.A.getString(i));
    }

    public final void o(jb4 jb4Var) {
        j();
        v6 v6Var = this.B.A;
        if (v6Var != null) {
            v6Var.n();
        }
    }

    public final void p(CharSequence charSequence) {
        this.B.setSubtitle(charSequence);
    }

    public final void q(int i) {
        r(this.A.getString(i));
    }

    public final void r(CharSequence charSequence) {
        this.B.setTitle(charSequence);
    }

    public final void s(boolean z) {
        ((lr7) this).z = z;
        this.B.setTitleOptional(z);
    }
}
