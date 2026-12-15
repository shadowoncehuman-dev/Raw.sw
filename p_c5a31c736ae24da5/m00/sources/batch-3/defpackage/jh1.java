package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import expo.modules.notifications.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class jh1 extends uf2 implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public boolean C0;
    public Dialog E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public Handler t0;
    public final c7 u0 = new c7(11, this);
    public final gh1 v0 = new gh1(this);
    public final hh1 w0 = new hh1(this);
    public int x0 = 0;
    public int y0 = 0;
    public boolean z0 = true;
    public boolean A0 = true;
    public int B0 = -1;
    public final rr5 D0 = new rr5(13, this);
    public boolean I0 = false;

    public final void B(Context context) {
        Object obj;
        super.B(context);
        gi4 gi4Var = ((uf2) this).o0;
        gi4Var.getClass();
        gi4.a("observeForever");
        rr5 rr5Var = this.D0;
        ut3 ut3Var = new ut3(gi4Var, rr5Var);
        jc6 jc6Var = gi4Var.b;
        gc6 gc6VarA = jc6Var.a(rr5Var);
        if (gc6VarA != null) {
            obj = gc6VarA.y;
        } else {
            gc6 gc6Var = new gc6(rr5Var, ut3Var);
            jc6Var.A++;
            gc6 gc6Var2 = jc6Var.y;
            if (gc6Var2 == null) {
                jc6Var.x = gc6Var;
                jc6Var.y = gc6Var;
            } else {
                gc6Var2.z = gc6Var;
                gc6Var.A = gc6Var2;
                jc6Var.y = gc6Var;
            }
            obj = null;
        }
        wt3 wt3Var = (wt3) obj;
        if (wt3Var instanceof vt3) {
            p70.s("Cannot add the same observer with different lifecycles");
            return;
        }
        if (wt3Var == null) {
            ut3Var.a(true);
        }
        if (this.H0) {
            return;
        }
        this.G0 = false;
    }

    public void C(Bundle bundle) {
        super.C(bundle);
        this.t0 = new Handler();
        this.A0 = ((uf2) this).V == 0;
        if (bundle != null) {
            this.x0 = bundle.getInt("android:style", 0);
            this.y0 = bundle.getInt("android:theme", 0);
            this.z0 = bundle.getBoolean("android:cancelable", true);
            this.A0 = bundle.getBoolean("android:showsDialog", this.A0);
            this.B0 = bundle.getInt("android:backStackId", -1);
        }
    }

    public final void H() {
        ((uf2) this).c0 = true;
        Dialog dialog = this.E0;
        if (dialog != null) {
            this.F0 = true;
            dialog.setOnDismissListener(null);
            this.E0.dismiss();
            if (!this.G0) {
                onDismiss(this.E0);
            }
            this.E0 = null;
            this.I0 = false;
        }
    }

    public final void I() {
        ((uf2) this).c0 = true;
        if (!this.H0 && !this.G0) {
            this.G0 = true;
        }
        ((uf2) this).o0.h(this.D0);
    }

    public final LayoutInflater J(Bundle bundle) {
        LayoutInflater layoutInflaterJ = super.J(bundle);
        boolean z = this.A0;
        if (z && !this.C0) {
            if (z && !this.I0) {
                try {
                    this.C0 = true;
                    Dialog dialogB0 = b0();
                    this.E0 = dialogB0;
                    if (this.A0) {
                        int i = this.x0;
                        if (i == 1 || i == 2) {
                            dialogB0.requestWindowFeature(1);
                        } else if (i == 3) {
                            Window window = dialogB0.getWindow();
                            if (window != null) {
                                window.addFlags(24);
                            }
                            dialogB0.requestWindowFeature(1);
                        }
                        Context contextQ = q();
                        if (contextQ != null) {
                            this.E0.setOwnerActivity((Activity) contextQ);
                        }
                        this.E0.setCancelable(this.z0);
                        this.E0.setOnCancelListener(this.v0);
                        this.E0.setOnDismissListener(this.w0);
                        this.I0 = true;
                    } else {
                        this.E0 = null;
                    }
                    this.C0 = false;
                } catch (Throwable th) {
                    this.C0 = false;
                    throw th;
                }
            }
            if (kg2.L(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.E0;
            if (dialog != null) {
                return layoutInflaterJ.cloneInContext(dialog.getContext());
            }
        } else if (kg2.L(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.A0) {
                Log.d("FragmentManager", "mShowsDialog = false: ".concat(str));
                return layoutInflaterJ;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: ".concat(str));
        }
        return layoutInflaterJ;
    }

    public void O(Bundle bundle) {
        Dialog dialog = this.E0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.x0;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.y0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.z0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.A0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.B0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    public void P() {
        ((uf2) this).c0 = true;
        Dialog dialog = this.E0;
        if (dialog != null) {
            this.F0 = false;
            dialog.show();
            View decorView = this.E0.getWindow().getDecorView();
            decorView.getClass();
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    public void Q() {
        ((uf2) this).c0 = true;
        Dialog dialog = this.E0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    public final void S(Bundle bundle) {
        Bundle bundle2;
        ((uf2) this).c0 = true;
        if (this.E0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.E0.onRestoreInstanceState(bundle2);
    }

    public final void T(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.T(layoutInflater, viewGroup, bundle);
        if (((uf2) this).e0 != null || this.E0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.E0.onRestoreInstanceState(bundle2);
    }

    public final void a0(boolean z, boolean z2) {
        if (this.G0) {
            return;
        }
        this.G0 = true;
        this.H0 = false;
        Dialog dialog = this.E0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.E0.dismiss();
            if (!z2) {
                if (Looper.myLooper() == this.t0.getLooper()) {
                    onDismiss(this.E0);
                } else {
                    this.t0.post(this.u0);
                }
            }
        }
        this.F0 = true;
        if (this.B0 >= 0) {
            kg2 kg2VarS = s();
            int i = this.B0;
            if (i < 0) {
                p70.s(pa3.g(i, "Bad id: "));
                return;
            } else {
                kg2VarS.x(new ig2(kg2VarS, null, i), z);
                this.B0 = -1;
                return;
            }
        }
        ov ovVar = new ov(s());
        ovVar.p = true;
        ovVar.j(this);
        if (z) {
            ovVar.e(true, true);
        } else {
            ovVar.e(false, true);
        }
    }

    public Dialog b0() {
        if (kg2.L(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new wn0(V(), this.y0);
    }

    public void c0(kg2 kg2Var, String str) {
        this.G0 = false;
        this.H0 = true;
        kg2Var.getClass();
        ov ovVar = new ov(kg2Var);
        ovVar.p = true;
        ovVar.h(0, this, str, 1);
        ovVar.e(false, true);
    }

    public final ek8 l() {
        return new ih1(this, new rf2(this));
    }

    public void onDismiss(DialogInterface dialogInterface) {
        if (this.F0) {
            return;
        }
        if (kg2.L(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        a0(true, true);
    }

    public final void z() {
        ((uf2) this).c0 = true;
    }

    public void onCancel(DialogInterface dialogInterface) {
    }
}
