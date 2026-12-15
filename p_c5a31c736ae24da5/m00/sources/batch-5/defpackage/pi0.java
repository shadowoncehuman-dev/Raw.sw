package defpackage;

import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.react.views.view.ReactViewManager;
import com.swmansion.rnscreens.ScreenStackFragment;
import com.testranker.android.R;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class pi0 implements View.OnClickListener {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ pi0(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        RecyclerView recyclerView;
        uw5 adapter;
        int iG;
        int i = this.x;
        boolean z = false;
        Object obj = this.y;
        switch (i) {
            case 0:
                ti0 ti0Var = (ti0) obj;
                EditText editText = ti0Var.i;
                if (editText == null) {
                    return;
                }
                Editable text = editText.getText();
                if (text != null) {
                    text.clear();
                }
                ti0Var.p();
                return;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                gz0 gz0Var = (gz0) obj;
                View.OnClickListener onClickListener = gz0Var.I0;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
                gz0Var.J0.d();
                return;
            case 2:
                fe6 fe6Var = (fe6) obj;
                if (fe6Var.getSheetClosesOnTouchOutside()) {
                    uf2 fragment = fe6Var.getFragment();
                    fragment.getClass();
                    ((ScreenStackFragment) fragment).j0();
                    return;
                }
                return;
            case 3:
                ((tn1) obj).t();
                return;
            case 4:
                ((jd) ((t58) obj).A).invoke();
                return;
            case 5:
                ((i34) obj).d0();
                throw null;
            case 6:
                n15 n15Var = (n15) obj;
                EditText editText2 = n15Var.f;
                if (editText2 == null) {
                    return;
                }
                int selectionEnd = editText2.getSelectionEnd();
                EditText editText3 = n15Var.f;
                if (editText3 != null && (editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                    z = true;
                }
                EditText editText4 = n15Var.f;
                if (z) {
                    editText4.setTransformationMethod(null);
                } else {
                    editText4.setTransformationMethod(PasswordTransformationMethod.getInstance());
                }
                if (selectionEnd >= 0) {
                    n15Var.f.setSelection(selectionEnd);
                }
                n15Var.p();
                return;
            case 7:
                e65 e65Var = (e65) obj;
                e65Var.o(!e65Var.P0);
                return;
            case 8:
                e65 e65Var2 = ((s55) obj).g;
                q55 q55Var = e65Var2.N0;
                if (q55Var == null || !q55Var.m0(29)) {
                    return;
                }
                vd7 vd7VarG0 = e65Var2.N0.G0();
                q55 q55Var2 = e65Var2.N0;
                String str = sq7.a;
                q55Var2.J(vd7VarG0.a().d(1).m(1, false).b());
                e65Var2.J.e[1] = e65Var2.getResources().getString(R.string.exo_track_selection_auto);
                e65Var2.O.dismiss();
                return;
            case 9:
                y55 y55Var = (y55) obj;
                e65 e65Var3 = y55Var.x;
                int i2 = -1;
                if (((rx5) y55Var).s != null && (recyclerView = ((rx5) y55Var).r) != null && (adapter = recyclerView.getAdapter()) != null && (iG = ((rx5) y55Var).r.G(y55Var)) != -1 && ((rx5) y55Var).s == adapter) {
                    i2 = iG;
                }
                View view2 = e65Var3.g0;
                if (i2 == 0) {
                    w55 w55Var = e65Var3.K;
                    view2.getClass();
                    e65Var3.e(w55Var, view2);
                    return;
                } else {
                    if (i2 != 1) {
                        e65Var3.O.dismiss();
                        return;
                    }
                    s55 s55Var = e65Var3.M;
                    view2.getClass();
                    e65Var3.e(s55Var, view2);
                    return;
                }
            case 10:
                e65 e65Var4 = ((s55) obj).g;
                q55 q55Var3 = e65Var4.N0;
                if (q55Var3 == null || !q55Var3.m0(29)) {
                    return;
                }
                e65Var4.N0.J(e65Var4.N0.G0().a().d(3).g().j().l().b());
                e65Var4.O.dismiss();
                return;
            case 11:
                j65 j65Var = (j65) obj;
                j65Var.g();
                if (view.getId() == R.id.exo_overflow_show) {
                    j65Var.r.start();
                    return;
                } else {
                    if (view.getId() == R.id.exo_overflow_hide) {
                        j65Var.s.start();
                        return;
                    }
                    return;
                }
            case 12:
                ReactViewManager.a((uu5) obj, view);
                return;
            case 13:
                of6.a((of6) obj);
                return;
            case 14:
                ch6.k((ch6) obj);
                return;
            default:
                ((pj2) obj).invoke();
                return;
        }
    }
}
