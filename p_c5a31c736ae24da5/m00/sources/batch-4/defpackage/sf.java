package defpackage;

import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.testranker.android.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class sf extends wn0 implements ve {
    public qf A;
    public final rf B;

    public sf(ContextThemeWrapper contextThemeWrapper, int i) {
        int i2;
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = i;
        }
        super(contextThemeWrapper, i2);
        this.B = new rf(this);
        cf cfVarD = d();
        if (i == 0) {
            TypedValue typedValue2 = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i = typedValue2.resourceId;
        }
        ((qf) cfVarD).q0 = i;
        cfVarD.d();
    }

    @Override // defpackage.wn0, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        qf qfVar = (qf) d();
        qfVar.x();
        ((ViewGroup) qfVar.X.findViewById(android.R.id.content)).addView(view, layoutParams);
        qfVar.J.a(qfVar.I.getCallback());
    }

    public final cf d() {
        if (this.A == null) {
            tj6 tj6Var = cf.x;
            this.A = new qf(getContext(), getWindow(), this, this);
        }
        return this.A;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        d().e();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return hl0.E(this.B, getWindow().getDecorView(), this, keyEvent);
    }

    public final boolean e(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        qf qfVar = (qf) d();
        qfVar.x();
        return qfVar.I.findViewById(i);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        d().b();
    }

    @Override // defpackage.wn0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        d().a();
        super.onCreate(bundle);
        d().d();
    }

    @Override // defpackage.wn0, android.app.Dialog
    public final void onStop() {
        super.onStop();
        qf qfVar = (qf) d();
        qfVar.B();
        q58 q58Var = qfVar.K;
        if (q58Var != null) {
            q58Var.O0(false);
        }
    }

    @Override // defpackage.wn0, android.app.Dialog
    public void setContentView(int i) {
        c();
        d().i(i);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i) {
        super.setTitle(i);
        d().m(getContext().getString(i));
    }

    @Override // defpackage.wn0, android.app.Dialog
    public void setContentView(View view) {
        c();
        d().j(view);
    }

    @Override // defpackage.wn0, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        d().k(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        d().m(charSequence);
    }
}
