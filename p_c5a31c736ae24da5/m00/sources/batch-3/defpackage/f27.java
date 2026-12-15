package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class f27 extends jb4 implements SubMenu {
    public final mb4 A;
    public final jb4 z;

    public f27(Context context, jb4 jb4Var, mb4 mb4Var) {
        super(context);
        this.z = jb4Var;
        this.A = mb4Var;
    }

    @Override // defpackage.jb4
    public final boolean d(mb4 mb4Var) {
        return this.z.d(mb4Var);
    }

    @Override // defpackage.jb4
    public final boolean e(jb4 jb4Var, MenuItem menuItem) {
        return super.e(jb4Var, menuItem) || this.z.e(jb4Var, menuItem);
    }

    @Override // defpackage.jb4
    public final boolean f(mb4 mb4Var) {
        return this.z.f(mb4Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // defpackage.jb4
    public final String j() {
        mb4 mb4Var = this.A;
        int i = mb4Var != null ? mb4Var.a : 0;
        if (i == 0) {
            return null;
        }
        return pa3.g(i, "android:menu:actionviewstates:");
    }

    @Override // defpackage.jb4
    public final jb4 k() {
        return this.z.k();
    }

    @Override // defpackage.jb4
    public final boolean m() {
        return this.z.m();
    }

    @Override // defpackage.jb4
    public final boolean n() {
        return this.z.n();
    }

    @Override // defpackage.jb4
    public final boolean o() {
        return this.z.o();
    }

    @Override // defpackage.jb4, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.z.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.A.setIcon(drawable);
        return this;
    }

    @Override // defpackage.jb4, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.z.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.A.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        u(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        u(i, null, 0, null, null);
        return this;
    }
}
