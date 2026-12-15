package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import com.testranker.android.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class wn0 extends Dialog implements gr3, uw4, fd6 {
    public ir3 x;
    public final ba5 y;
    public final tw4 z;

    public wn0(Context context, int i) {
        super(context, i);
        this.y = new ba5(new jj2(this, new gf4(8, this)));
        this.z = new tw4(new ta(10, this));
    }

    public static void b(wn0 wn0Var) {
        super.onBackPressed();
    }

    public final tw4 a() {
        return this.z;
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        c();
        super.addContentView(view, layoutParams);
    }

    public final void c() {
        Window window = getWindow();
        window.getClass();
        View decorView = window.getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        Window window2 = getWindow();
        window2.getClass();
        View decorView2 = window2.getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        window3.getClass();
        View decorView3 = window3.getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
    }

    public final d74 h() {
        return (d74) this.y.y;
    }

    public final ir3 j() {
        ir3 ir3Var = this.x;
        if (ir3Var != null) {
            return ir3Var;
        }
        ir3 ir3Var2 = new ir3(this);
        this.x = ir3Var2;
        return ir3Var2;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.z.d();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherL = o5.l(this);
            onBackInvokedDispatcherL.getClass();
            tw4 tw4Var = this.z;
            tw4Var.e = onBackInvokedDispatcherL;
            tw4Var.e(tw4Var.g);
        }
        this.y.T0(bundle);
        ir3 ir3Var = this.x;
        if (ir3Var == null) {
            ir3Var = new ir3(this);
            this.x = ir3Var;
        }
        ir3Var.d(uq3.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        bundleOnSaveInstanceState.getClass();
        this.y.U0(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        ir3 ir3Var = this.x;
        if (ir3Var == null) {
            ir3Var = new ir3(this);
            this.x = ir3Var;
        }
        ir3Var.d(uq3.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        ir3 ir3Var = this.x;
        if (ir3Var == null) {
            ir3Var = new ir3(this);
            this.x = ir3Var;
        }
        ir3Var.d(uq3.ON_DESTROY);
        this.x = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        view.getClass();
        c();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        c();
        super.setContentView(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        c();
        super.setContentView(view, layoutParams);
    }
}
