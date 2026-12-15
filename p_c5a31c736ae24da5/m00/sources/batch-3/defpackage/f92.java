package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import expo.modules.notifications.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class f92 extends jh1 {
    public final Handler J0 = new Handler(Looper.getMainLooper());
    public final c7 K0 = new c7(15, this);
    public x00 L0;
    public int M0;
    public int N0;
    public ImageView O0;
    public TextView P0;

    @Override // defpackage.jh1
    public final void C(Bundle bundle) {
        super.C(bundle);
        xf2 xf2VarO = o();
        if (xf2VarO != null) {
            yx7 yx7VarE = xf2VarO.e();
            wx7 wx7VarL = xf2VarO.l();
            ei4 ei4VarD = xf2VarO.d();
            wx7VarL.getClass();
            fk6 fk6Var = new fk6(yx7VarE, wx7VarL, ei4VarD);
            nh3 nh3VarB = iz5.a.b(x00.class);
            String strE = nh3VarB.e();
            if (strE == null) {
                p70.s("Local and anonymous classes can not be ViewModels");
                return;
            }
            x00 x00Var = (x00) fk6Var.E(nh3VarB, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strE));
            this.L0 = x00Var;
            if (x00Var.x == null) {
                x00Var.x = new gi4();
            }
            x00Var.x.d(this, new pm4(14, this));
            x00 x00Var2 = this.L0;
            if (x00Var2.y == null) {
                x00Var2.y = new gi4();
            }
            x00Var2.y.d(this, new rr5(16, this));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.M0 = d0(e92.a());
        } else {
            Context contextQ = q();
            this.M0 = contextQ != null ? contextQ.getColor(R.color.biometric_error_color) : 0;
        }
        this.N0 = d0(android.R.attr.textColorSecondary);
    }

    public final void K() {
        ((uf2) this).c0 = true;
        this.J0.removeCallbacksAndMessages(null);
    }

    public final void N() {
        ((uf2) this).c0 = true;
        x00 x00Var = this.L0;
        x00Var.w = 0;
        x00Var.f(1);
        this.L0.e(t(R.string.fingerprint_dialog_touch_sensor));
    }

    @Override // defpackage.jh1
    public final Dialog b0() {
        m9 m9Var = new m9(V());
        dk8 dk8Var = this.L0.d;
        CharSequence charSequenceT = null;
        m9Var.setTitle(dk8Var != null ? (CharSequence) dk8Var.z : null);
        View viewInflate = LayoutInflater.from(m9Var.getContext()).inflate(R.layout.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.fingerprint_subtitle);
        if (textView != null) {
            this.L0.getClass();
            if (TextUtils.isEmpty(null)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText((CharSequence) null);
            }
        }
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.fingerprint_description);
        if (textView2 != null) {
            this.L0.getClass();
            if (TextUtils.isEmpty(null)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText((CharSequence) null);
            }
        }
        this.O0 = (ImageView) viewInflate.findViewById(R.id.fingerprint_icon);
        this.P0 = (TextView) viewInflate.findViewById(R.id.fingerprint_error);
        if (t73.u(this.L0.c())) {
            charSequenceT = t(R.string.confirm_device_credential_password);
        } else {
            x00 x00Var = this.L0;
            String str = x00Var.i;
            if (str != null) {
                charSequenceT = str;
            } else {
                dk8 dk8Var2 = x00Var.d;
                if (dk8Var2 != null && (charSequenceT = (CharSequence) dk8Var2.A) == null) {
                    charSequenceT = "";
                }
            }
        }
        w00 w00Var = new w00(this);
        i9 i9Var = m9Var.a;
        i9Var.i = charSequenceT;
        i9Var.j = w00Var;
        m9Var.setView(viewInflate);
        n9 n9VarCreate = m9Var.create();
        n9VarCreate.setCanceledOnTouchOutside(false);
        return n9VarCreate;
    }

    public final int d0(int i) {
        Context contextQ = q();
        xf2 xf2VarO = o();
        if (contextQ == null || xf2VarO == null) {
            Log.w("FingerprintFragment", "Unable to get themed color. Context or activity is null.");
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        contextQ.getTheme().resolveAttribute(i, typedValue, true);
        TypedArray typedArrayObtainStyledAttributes = xf2VarO.obtainStyledAttributes(typedValue.data, new int[]{i});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    @Override // defpackage.jh1, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        x00 x00Var = this.L0;
        if (x00Var.v == null) {
            x00Var.v = new gi4();
        }
        x00.h(x00Var.v, Boolean.TRUE);
    }
}
