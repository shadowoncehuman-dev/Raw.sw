package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zf2 implements LayoutInflater.Factory2 {
    public final kg2 x;

    public zf2(kg2 kg2Var) {
        this.x = kg2Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        ug2 ug2VarG;
        boolean zEquals = FragmentContainerView.class.getName().equals(str);
        kg2 kg2Var = this.x;
        if (zEquals) {
            return new FragmentContainerView(context, attributeSet, kg2Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ai5.a);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            String string = typedArrayObtainStyledAttributes.getString(2);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = uf2.class.isAssignableFrom(eg2.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    uf2 uf2VarC = resourceId != -1 ? kg2Var.C(resourceId) : null;
                    if (uf2VarC == null && string != null) {
                        uf2VarC = kg2Var.D(string);
                    }
                    if (uf2VarC == null && id != -1) {
                        uf2VarC = kg2Var.C(id);
                    }
                    if (uf2VarC == null) {
                        eg2 eg2VarI = kg2Var.I();
                        context.getClassLoader();
                        uf2VarC = eg2VarI.a(attributeValue);
                        uf2VarC.K = true;
                        uf2VarC.U = resourceId != 0 ? resourceId : id;
                        uf2VarC.V = id;
                        uf2VarC.W = string;
                        uf2VarC.L = true;
                        uf2VarC.Q = kg2Var;
                        wf2 wf2Var = kg2Var.w;
                        uf2VarC.R = wf2Var;
                        xf2 xf2Var = wf2Var.I;
                        uf2VarC.c0 = true;
                        if ((wf2Var == null ? null : wf2Var.H) != null) {
                            uf2VarC.c0 = true;
                        }
                        ug2VarG = kg2Var.a(uf2VarC);
                        if (kg2.L(2)) {
                            Log.v("FragmentManager", "Fragment " + uf2VarC + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (uf2VarC.L) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        uf2VarC.L = true;
                        uf2VarC.Q = kg2Var;
                        wf2 wf2Var2 = kg2Var.w;
                        uf2VarC.R = wf2Var2;
                        xf2 xf2Var2 = wf2Var2.I;
                        uf2VarC.c0 = true;
                        if ((wf2Var2 == null ? null : wf2Var2.H) != null) {
                            uf2VarC.c0 = true;
                        }
                        ug2VarG = kg2Var.g(uf2VarC);
                        if (kg2.L(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + uf2VarC + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    vg2 vg2Var = wg2.a;
                    wg2.b(new xg2(uf2VarC, viewGroup));
                    wg2.a(uf2VarC).getClass();
                    uf2VarC.d0 = viewGroup;
                    ug2VarG.k();
                    ug2VarG.j();
                    View view2 = uf2VarC.e0;
                    if (view2 == null) {
                        a66.m(dr0.j("Fragment ", attributeValue, " did not create a view."));
                        return null;
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (uf2VarC.e0.getTag() == null) {
                        uf2VarC.e0.setTag(string);
                    }
                    uf2VarC.e0.addOnAttachStateChangeListener(new jz1(this, 1, ug2VarG));
                    return uf2VarC.e0;
                }
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
