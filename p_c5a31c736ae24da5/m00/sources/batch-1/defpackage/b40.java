package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.File;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b40 implements sy7, u72, jv4, yb4 {
    public final /* synthetic */ int x;
    public boolean y;
    public Object z;

    public b40(int i) {
        this.x = i;
        switch (i) {
            case 4:
                this.z = new SparseBooleanArray();
                break;
            case 8:
                this.z = new HashMap();
                this.y = true;
                break;
            case 9:
                this.z = new Handler(Looper.getMainLooper(), new wy(1));
                break;
        }
    }

    @Override // defpackage.yb4
    public boolean Q(jb4 jb4Var) {
        ((ic7) this.z).f.onMenuOpened(108, jb4Var);
        return true;
    }

    @Override // defpackage.jv4
    public void T(Object obj) {
        this.y = true;
        SignInHubActivity signInHubActivity = (SignInHubActivity) ((u77) this.z).x;
        signInHubActivity.setResult(signInHubActivity.Y, signInHubActivity.Z);
        signInHubActivity.finish();
    }

    public void a(int i) {
        t78.s(!this.y);
        ((SparseBooleanArray) this.z).append(i, true);
    }

    @Override // defpackage.yb4
    public void b(jb4 jb4Var, boolean z) {
        v6 v6Var;
        ic7 ic7Var = (ic7) this.z;
        if (this.y) {
            return;
        }
        this.y = true;
        ActionMenuView actionMenuView = ic7Var.e.a.x;
        if (actionMenuView != null && (v6Var = actionMenuView.Q) != null) {
            v6Var.d();
            r6 r6Var = v6Var.R;
            if (r6Var != null && r6Var.b()) {
                ((tb4) r6Var).j.dismiss();
            }
        }
        ic7Var.f.onPanelClosed(108, jb4Var);
        this.y = false;
    }

    public void c(ua2 ua2Var) {
        for (int i = 0; i < ua2Var.a.size(); i++) {
            a(ua2Var.b(i));
        }
    }

    public void d(File file) {
        hb hbVar;
        be1 be1VarO;
        if (this.y && (be1VarO = hb.o((hbVar = (hb) this.z), file)) != null) {
            String str = (String) be1VarO.y;
            if (str != ".tmp") {
                q58.w(str == ".cnt");
                return;
            }
            long jLastModified = file.lastModified();
            ((s9) hbVar.B).getClass();
            if (jLastModified > System.currentTimeMillis() - 1800000) {
                return;
            }
        }
        file.delete();
    }

    public void e(File file) {
        if (this.y || !t73.d(file, (File) ((hb) this.z).z)) {
            return;
        }
        this.y = true;
    }

    public void f(File file) {
        hb hbVar = (hb) this.z;
        if (!((File) hbVar.y).equals(file) && !this.y) {
            file.getClass();
            file.delete();
        }
        if (this.y && t73.d(file, (File) hbVar.z)) {
            this.y = false;
        }
    }

    public ua2 g() {
        t78.s(!this.y);
        this.y = true;
        return new ua2((SparseBooleanArray) this.z);
    }

    public boolean h() {
        return this.y;
    }

    public void i() {
        this.y = true;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008a */
    public h48 i0(View view, h48 h48Var, zt3 zt3Var) {
        boolean z;
        e48 e48Var = h48Var.a;
        n53 n53VarH = e48Var.h(519);
        n53 n53VarH2 = e48Var.h(32);
        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.z;
        boolean z2 = bottomSheetBehavior.p;
        int i = n53VarH.b;
        int i2 = n53VarH.c;
        int i3 = n53VarH.a;
        bottomSheetBehavior.x = i;
        boolean z3 = true;
        boolean z4 = view.getLayoutDirection() == 1;
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        if (z2) {
            int iA = h48Var.a();
            bottomSheetBehavior.w = iA;
            paddingBottom = iA + zt3Var.d;
        }
        if (bottomSheetBehavior.q) {
            paddingLeft = (z4 ? zt3Var.c : zt3Var.a) + i3;
        }
        if (bottomSheetBehavior.r) {
            paddingRight = (z4 ? zt3Var.a : zt3Var.c) + i2;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (!bottomSheetBehavior.t || marginLayoutParams.leftMargin == i3) {
            z = false;
        } else {
            marginLayoutParams.leftMargin = i3;
            z = true;
        }
        if (bottomSheetBehavior.u && marginLayoutParams.rightMargin != i2) {
            marginLayoutParams.rightMargin = i2;
            z = true;
        }
        if (bottomSheetBehavior.v) {
            int i4 = marginLayoutParams.topMargin;
            int i5 = n53VarH.b;
            if (i4 != i5) {
                marginLayoutParams.topMargin = i5;
            } else {
                z3 = z;
            }
        } else {
            z3 = z;
        }
        if (z3) {
            view.setLayoutParams(marginLayoutParams);
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        boolean z5 = this.y;
        if (z5) {
            bottomSheetBehavior.n = n53VarH2.d;
        }
        if (!z2 && !z5) {
            return h48Var;
        }
        bottomSheetBehavior.a0();
        return h48Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0036 */
    public boolean j(int i, CharSequence charSequence) {
        char c = 0;
        if (charSequence == null || i < 0 || charSequence.length() - i < 0) {
            a66.i();
            return false;
        }
        if (((v60) this.z) == null) {
            return h();
        }
        c = 2;
        for (int i2 = 0; i2 < i && c == 2; i2++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i2));
            b40 b40Var = u87.a;
            if (directionality == 0) {
                c = 1;
                continue;
            } else if (directionality != 1 && directionality != 2) {
                switch (directionality) {
                    case 14:
                    case 15:
                        c = 1;
                        continue;
                    case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                    case 17:
                        break;
                    default:
                        c = 2;
                        continue;
                }
            }
        }
        if (c == 0) {
            return true;
        }
        if (c != 1) {
            return h();
        }
        return false;
    }

    public void k() {
        this.y = false;
    }

    public void l() {
        this.y = false;
    }

    public void m(byte b) {
        ((sw) this.z).N(String.valueOf(b));
    }

    public void n(char c) {
        sw swVar = (sw) this.z;
        swVar.r(swVar.y, 1);
        char[] cArr = (char[]) swVar.z;
        int i = swVar.y;
        swVar.y = i + 1;
        cArr[i] = c;
    }

    public void o(int i) {
        ((sw) this.z).N(String.valueOf(i));
    }

    public void p(long j) {
        ((sw) this.z).N(String.valueOf(j));
    }

    public void q(short s) {
        ((sw) this.z).N(String.valueOf(s));
    }

    public void r(String str) {
        byte b;
        str.getClass();
        sw swVar = (sw) this.z;
        swVar.r(swVar.y, str.length() + 2);
        char[] cArr = (char[]) swVar.z;
        int i = swVar.y;
        int i2 = i + 1;
        cArr[i] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i2);
        int i3 = length + i2;
        int i4 = i2;
        while (i4 < i3) {
            char c = cArr[i4];
            byte[] bArr = e17.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i5 = i4 - i2; i5 < length2; i5++) {
                    swVar.r(i4, 2);
                    char cCharAt = str.charAt(i5);
                    byte[] bArr2 = e17.b;
                    if (cCharAt >= bArr2.length || (b = bArr2[cCharAt]) == 0) {
                        int i6 = i4 + 1;
                        ((char[]) swVar.z)[i4] = cCharAt;
                        i4 = i6;
                    } else if (b == 1) {
                        String str2 = e17.a[cCharAt];
                        str2.getClass();
                        swVar.r(i4, str2.length());
                        str2.getChars(0, str2.length(), (char[]) swVar.z, i4);
                        int length3 = str2.length() + i4;
                        swVar.y = length3;
                        i4 = length3;
                    } else {
                        char[] cArr2 = (char[]) swVar.z;
                        cArr2[i4] = '\\';
                        cArr2[i4 + 1] = (char) b;
                        i4 += 2;
                        swVar.y = i4;
                    }
                }
                swVar.r(i4, 1);
                ((char[]) swVar.z)[i4] = '\"';
                swVar.y = i4 + 1;
                return;
            }
            i4++;
        }
        cArr[i3] = '\"';
        swVar.y = i3 + 1;
    }

    public void s(String str, Serializable serializable) {
        if (this.y) {
            ((HashMap) this.z).put(str, serializable);
        } else {
            a66.m("Underlying map has already been built");
        }
    }

    public synchronized void t(p36 p36Var, boolean z) {
        try {
            if (this.y || z) {
                ((Handler) this.z).obtainMessage(1, p36Var).sendToTarget();
            } else {
                this.y = true;
                p36Var.recycle();
                this.y = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public String toString() {
        switch (this.x) {
            case 6:
                return ((u77) this.z).toString();
            case 7:
                return this.y ? "FALL_THROUGH" : String.valueOf(this.z);
            default:
                return super.toString();
        }
    }

    public nk8 w(long j, String str) {
        Long lValueOf = Long.valueOf(j);
        Object obj = nk8.g;
        return new nk8(this, str, lValueOf, 0);
    }

    public nk8 x(String str, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Object obj = nk8.g;
        return new nk8(this, str, boolValueOf, 1);
    }

    public nk8 y(String str, String str2) {
        Object obj = nk8.g;
        return new nk8(this, str, str2, 3);
    }

    public void u() {
    }

    public void v() {
    }

    public b40(Uri uri, boolean z, boolean z2) {
        this.x = 12;
        this.z = uri;
        this.y = z;
    }

    public /* synthetic */ b40(Object obj, boolean z, int i) {
        this.x = i;
        this.z = obj;
        this.y = z;
    }

    public /* synthetic */ b40(int i, Object obj) {
        this.x = i;
        this.z = obj;
    }

    public b40(sw swVar) {
        this.x = 2;
        this.z = swVar;
        this.y = true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b40(v60 v60Var, boolean z) {
        this(10, v60Var);
        this.x = 10;
        this.y = z;
    }

    public b40(q98 q98Var, u77 u77Var) {
        this.x = 6;
        this.y = false;
        this.z = u77Var;
    }
}
