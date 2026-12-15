package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class xf2 extends un0 {
    public boolean S;
    public boolean T;
    public final no2 Q = new no2(new wf2(this));
    public final ir3 R = new ir3(this);
    public boolean U = true;

    public xf2() {
        ((d74) this.A.y).Z("android:support:lifecycle", new on0(this, 1));
        this.G.add(new vf2(this, 0));
        this.I.add(new vf2(this, 1));
        k(new pn0(this, 1));
    }

    public static boolean p(kg2 kg2Var) {
        boolean zP = false;
        for (uf2 uf2Var : kg2Var.c.C()) {
            if (uf2Var != null) {
                wf2 wf2Var = uf2Var.R;
                if ((wf2Var == null ? null : wf2Var.L) != null) {
                    zP |= p(uf2Var.p());
                }
                kh2 kh2Var = uf2Var.n0;
                vq3 vq3Var = vq3.z;
                vq3 vq3Var2 = vq3.A;
                if (kh2Var != null) {
                    kh2Var.c();
                    if (kh2Var.A.d.compareTo(vq3Var2) >= 0) {
                        ir3 ir3Var = uf2Var.n0.A;
                        ir3Var.c("setCurrentState");
                        ir3Var.e(vq3Var);
                        zP = true;
                    }
                }
                if (uf2Var.m0.d.compareTo(vq3Var2) >= 0) {
                    ir3 ir3Var2 = uf2Var.m0;
                    ir3Var2.c("setCurrentState");
                    ir3Var2.e(vq3Var);
                    zP = true;
                }
            }
        }
        return zP;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:28:0x0046 */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (strArr != null && strArr.length != 0) {
            String str2 = strArr[0];
            switch (str2.hashCode()) {
                case -645125871:
                    if (str2.equals("--translation") && Build.VERSION.SDK_INT >= 31) {
                    }
                    break;
                case 100470631:
                    if (str2.equals("--dump-dumpable")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                        }
                    }
                    break;
                case 472614934:
                    if (str2.equals("--list-dumpables")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                        }
                    }
                    break;
                case 1159329357:
                    if (str2.equals("--contentcapture") && Build.VERSION.SDK_INT >= 29) {
                    }
                    break;
                case 1455016274:
                    if (str2.equals("--autofill") && Build.VERSION.SDK_INT >= 26) {
                    }
                    break;
            }
            return;
        }
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str3 = str + "  ";
        printWriter.print(str3);
        printWriter.print("mCreated=");
        printWriter.print(this.S);
        printWriter.print(" mResumed=");
        printWriter.print(this.T);
        printWriter.print(" mStopped=");
        printWriter.print(this.U);
        if (getApplication() != null) {
            new d74(this, e()).P(str3, printWriter);
        }
        ((wf2) this.Q.x).K.v(str, fileDescriptor, printWriter, strArr);
    }

    public final lg2 o() {
        return ((wf2) this.Q.x).K;
    }

    @Override // defpackage.un0, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.Q.Z();
        super.onActivityResult(i, i2, intent);
    }

    @Override // defpackage.un0, defpackage.tn0, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.R.d(uq3.ON_CREATE);
        lg2 lg2Var = ((wf2) this.Q.x).K;
        ((kg2) lg2Var).H = false;
        ((kg2) lg2Var).I = false;
        ((kg2) lg2Var).O.g = false;
        lg2Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((kg2) ((wf2) this.Q.x).K).f.onCreateView(null, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((wf2) this.Q.x).K.l();
        this.R.d(uq3.ON_DESTROY);
    }

    @Override // defpackage.un0, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((wf2) this.Q.x).K.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.T = false;
        ((wf2) this.Q.x).K.u(5);
        this.R.d(uq3.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.R.d(uq3.ON_RESUME);
        lg2 lg2Var = ((wf2) this.Q.x).K;
        ((kg2) lg2Var).H = false;
        ((kg2) lg2Var).I = false;
        ((kg2) lg2Var).O.g = false;
        lg2Var.u(7);
    }

    @Override // defpackage.un0, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.Q.Z();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        no2 no2Var = this.Q;
        no2Var.Z();
        super.onResume();
        this.T = true;
        ((wf2) no2Var.x).K.z(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        no2 no2Var = this.Q;
        no2Var.Z();
        wf2 wf2Var = (wf2) no2Var.x;
        super.onStart();
        this.U = false;
        if (!this.S) {
            this.S = true;
            lg2 lg2Var = wf2Var.K;
            ((kg2) lg2Var).H = false;
            ((kg2) lg2Var).I = false;
            ((kg2) lg2Var).O.g = false;
            lg2Var.u(4);
        }
        wf2Var.K.z(true);
        this.R.d(uq3.ON_START);
        lg2 lg2Var2 = wf2Var.K;
        ((kg2) lg2Var2).H = false;
        ((kg2) lg2Var2).I = false;
        ((kg2) lg2Var2).O.g = false;
        lg2Var2.u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.Q.Z();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.U = true;
        while (p(o())) {
        }
        lg2 lg2Var = ((wf2) this.Q.x).K;
        ((kg2) lg2Var).I = true;
        ((kg2) lg2Var).O.g = true;
        lg2Var.u(4);
        this.R.d(uq3.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((kg2) ((wf2) this.Q.x).K).f.onCreateView(view, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewOnCreateView;
    }
}
