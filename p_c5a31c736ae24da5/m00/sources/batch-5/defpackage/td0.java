package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.testranker.android.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class td0 extends rb4 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public final int A;
    public final int B;
    public final boolean C;
    public final Handler D;
    public View L;
    public View M;
    public int N;
    public boolean O;
    public boolean P;
    public int Q;
    public int R;
    public boolean T;
    public yb4 U;
    public ViewTreeObserver V;
    public PopupWindow.OnDismissListener W;
    public boolean X;
    public final Context y;
    public final int z;
    public final ArrayList E = new ArrayList();
    public final ArrayList F = new ArrayList();
    public final hg G = new hg(2, this);
    public final qd0 H = new qd0(0, this);
    public final rr5 I = new rr5(6, this);
    public int J = 0;
    public int K = 0;
    public boolean S = false;

    public td0(Context context, View view, int i, int i2, boolean z) {
        this.y = context;
        this.L = view;
        this.A = i;
        this.B = i2;
        this.C = z;
        this.N = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.z = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.D = new Handler();
    }

    public final boolean a() {
        ArrayList arrayList = this.F;
        return arrayList.size() > 0 && ((ct3) ((sd0) arrayList.get(0)).a).W.isShowing();
    }

    public final void b(jb4 jb4Var, boolean z) {
        ArrayList arrayList = this.F;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (jb4Var == ((sd0) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ((sd0) arrayList.get(i2)).b.c(false);
        }
        sd0 sd0Var = (sd0) arrayList.remove(i);
        jb4 jb4Var2 = sd0Var.b;
        xb4 xb4Var = sd0Var.a;
        ag agVar = ((ct3) xb4Var).W;
        jb4Var2.r(this);
        if (this.X) {
            ub4.b(agVar, null);
            agVar.setAnimationStyle(0);
        }
        xb4Var.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.N = ((sd0) arrayList.get(size2 - 1)).c;
        } else {
            this.N = this.L.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z) {
                ((sd0) arrayList.get(0)).b.c(false);
                return;
            }
            return;
        }
        dismiss();
        yb4 yb4Var = this.U;
        if (yb4Var != null) {
            yb4Var.b(jb4Var, true);
        }
        ViewTreeObserver viewTreeObserver = this.V;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.V.removeGlobalOnLayoutListener(this.G);
            }
            this.V = null;
        }
        this.M.removeOnAttachStateChangeListener(this.H);
        this.W.onDismiss();
    }

    public final void c(boolean z) {
        Iterator it = this.F.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((ct3) ((sd0) it.next()).a).z.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((gb4) adapter).notifyDataSetChanged();
        }
    }

    public final void d() {
        if (a()) {
            return;
        }
        ArrayList arrayList = this.E;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            w((jb4) it.next());
        }
        arrayList.clear();
        View view = this.L;
        this.M = view;
        if (view != null) {
            boolean z = this.V == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.V = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.G);
            }
            this.M.addOnAttachStateChangeListener(this.H);
        }
    }

    public final void dismiss() {
        ArrayList arrayList = this.F;
        int size = arrayList.size();
        if (size > 0) {
            sd0[] sd0VarArr = (sd0[]) arrayList.toArray(new sd0[size]);
            for (int i = size - 1; i >= 0; i--) {
                sd0 sd0Var = sd0VarArr[i];
                if (((ct3) sd0Var.a).W.isShowing()) {
                    sd0Var.a.dismiss();
                }
            }
        }
    }

    public final boolean e(f27 f27Var) {
        for (sd0 sd0Var : this.F) {
            if (f27Var == sd0Var.b) {
                ((ct3) sd0Var.a).z.requestFocus();
                return true;
            }
        }
        if (!f27Var.hasVisibleItems()) {
            return false;
        }
        n(f27Var);
        yb4 yb4Var = this.U;
        if (yb4Var != null) {
            yb4Var.Q(f27Var);
        }
        return true;
    }

    public final boolean f() {
        return false;
    }

    public final void i(yb4 yb4Var) {
        this.U = yb4Var;
    }

    public final gn1 k() {
        ArrayList arrayList = this.F;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((ct3) ((sd0) bv0.d(1, arrayList)).a).z;
    }

    public final Parcelable m() {
        return null;
    }

    @Override // defpackage.rb4
    public final void n(jb4 jb4Var) {
        jb4Var.b(this, this.y);
        if (a()) {
            w(jb4Var);
        } else {
            this.E.add(jb4Var);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        sd0 sd0Var;
        ArrayList arrayList = this.F;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                sd0Var = null;
                break;
            }
            sd0Var = (sd0) arrayList.get(i);
            if (!((ct3) sd0Var.a).W.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (sd0Var != null) {
            sd0Var.b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.rb4
    public final void p(View view) {
        if (this.L != view) {
            this.L = view;
            this.K = Gravity.getAbsoluteGravity(this.J, view.getLayoutDirection());
        }
    }

    @Override // defpackage.rb4
    public final void q(boolean z) {
        this.S = z;
    }

    @Override // defpackage.rb4
    public final void r(int i) {
        if (this.J != i) {
            this.J = i;
            this.K = Gravity.getAbsoluteGravity(i, this.L.getLayoutDirection());
        }
    }

    @Override // defpackage.rb4
    public final void s(int i) {
        this.O = true;
        this.Q = i;
    }

    @Override // defpackage.rb4
    public final void t(PopupWindow.OnDismissListener onDismissListener) {
        this.W = onDismissListener;
    }

    @Override // defpackage.rb4
    public final void u(boolean z) {
        this.T = z;
    }

    @Override // defpackage.rb4
    public final void v(int i) {
        this.P = true;
        this.R = i;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0164 */
    /* JADX WARN: Multi-variable type inference failed */
    public final void w(jb4 jb4Var) {
        boolean z;
        char c;
        View childAt;
        sd0 sd0Var;
        int i;
        int i2;
        int i3;
        int width;
        MenuItem item;
        gb4 gb4Var;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.y;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        gb4 gb4Var2 = new gb4(jb4Var, layoutInflaterFrom, this.C, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.S) {
            gb4Var2.z = true;
        } else if (a()) {
            int size = jb4Var.f.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    z = false;
                    break;
                }
                MenuItem item2 = jb4Var.getItem(i4);
                if (item2.isVisible() && item2.getIcon() != null) {
                    z = true;
                    break;
                }
                i4++;
            }
            gb4Var2.z = z;
        }
        int iO = rb4.o(gb4Var2, context, this.z);
        xb4 xb4Var = new xb4(context, null, this.A, this.B);
        xb4Var.Z = this.I;
        ((ct3) xb4Var).M = this;
        ag agVar = ((ct3) xb4Var).W;
        agVar.setOnDismissListener(this);
        ((ct3) xb4Var).L = this.L;
        ((ct3) xb4Var).I = this.K;
        ((ct3) xb4Var).V = true;
        agVar.setFocusable(true);
        agVar.setInputMethodMode(2);
        xb4Var.o(gb4Var2);
        xb4Var.q(iO);
        ((ct3) xb4Var).I = this.K;
        ArrayList arrayList = this.F;
        if (arrayList.size() > 0) {
            sd0Var = (sd0) bv0.d(1, arrayList);
            jb4 jb4Var2 = sd0Var.b;
            int size2 = jb4Var2.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size2) {
                    item = null;
                    break;
                }
                item = jb4Var2.getItem(i5);
                if (item.hasSubMenu() && jb4Var == item.getSubMenu()) {
                    break;
                } else {
                    i5++;
                }
            }
            if (item == null) {
                childAt = null;
                c = 0;
            } else {
                gn1 gn1Var = ((ct3) sd0Var.a).z;
                ListAdapter adapter = gn1Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    gb4Var = (gb4) headerViewListAdapter.getWrappedAdapter();
                } else {
                    gb4Var = (gb4) adapter;
                    headersCount = 0;
                }
                int count = gb4Var.getCount();
                int i6 = 0;
                c = 0;
                while (true) {
                    if (i6 >= count) {
                        i6 = -1;
                        break;
                    } else if (item == gb4Var.b(i6)) {
                        break;
                    } else {
                        i6++;
                    }
                }
                childAt = (i6 != -1 && (firstVisiblePosition = (i6 + headersCount) - gn1Var.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < gn1Var.getChildCount()) ? gn1Var.getChildAt(firstVisiblePosition) : null;
            }
        } else {
            c = 0;
            childAt = null;
            sd0Var = null;
        }
        if (childAt != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = xb4.a0;
                if (method != null) {
                    try {
                        Object[] objArr = new Object[1];
                        objArr[c] = Boolean.FALSE;
                        method.invoke(agVar, objArr);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                vb4.a(agVar, c);
            }
            ub4.a(agVar, null);
            gn1 gn1Var2 = ((ct3) ((sd0) arrayList.get(arrayList.size() - 1)).a).z;
            int[] iArr = new int[2];
            gn1Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.M.getWindowVisibleDisplayFrame(rect);
            if (this.N == 1) {
                if (gn1Var2.getWidth() + iArr[0] + iO > rect.right) {
                    i = 0;
                } else {
                    i = 1;
                }
            } else if (iArr[0] - iO < 0) {
                i = 1;
            } else {
                i = 0;
            }
            boolean z2 = i == 1;
            this.N = i;
            if (Build.VERSION.SDK_INT >= 26) {
                ((ct3) xb4Var).L = childAt;
                i2 = 0;
                i3 = 0;
            } else {
                int[] iArr2 = new int[2];
                this.L.getLocationOnScreen(iArr2);
                int[] iArr3 = new int[2];
                childAt.getLocationOnScreen(iArr3);
                if ((this.K & 7) == 5) {
                    iArr2[0] = this.L.getWidth() + iArr2[0];
                    iArr3[0] = childAt.getWidth() + iArr3[0];
                }
                int i7 = iArr3[0] - iArr2[0];
                i2 = iArr3[1] - iArr2[1];
                i3 = i7;
            }
            if ((this.K & 5) == 5) {
                if (z2) {
                    width = i3 + iO;
                } else {
                    iO = childAt.getWidth();
                    width = i3 - iO;
                }
            } else if (z2) {
                width = i3 + childAt.getWidth();
            } else {
                width = i3 - iO;
            }
            ((ct3) xb4Var).C = width;
            ((ct3) xb4Var).H = true;
            ((ct3) xb4Var).G = true;
            xb4Var.j(i2);
        } else {
            if (this.O) {
                ((ct3) xb4Var).C = this.Q;
            }
            if (this.P) {
                xb4Var.j(this.R);
            }
            Rect rect2 = this.x;
            ((ct3) xb4Var).U = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new sd0(xb4Var, jb4Var, this.N));
        xb4Var.d();
        gn1 gn1Var3 = ((ct3) xb4Var).z;
        gn1Var3.setOnKeyListener(this);
        if (sd0Var == null && this.T && jb4Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) gn1Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(jb4Var.m);
            gn1Var3.addHeaderView(frameLayout, null, false);
            xb4Var.d();
        }
    }

    public final void h(Parcelable parcelable) {
    }
}
