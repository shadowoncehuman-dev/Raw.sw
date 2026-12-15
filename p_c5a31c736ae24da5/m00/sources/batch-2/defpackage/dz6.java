package defpackage;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import com.testranker.android.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dz6 implements c16, tc8 {
    public Object x;
    public Object y;

    public dz6(int i) {
        switch (i) {
            case 3:
                this.x = new np6(0);
                this.y = new ky3();
                break;
            case 4:
                List list = Collections.EMPTY_LIST;
                this.x = list;
                this.y = list;
                break;
            default:
                this.x = new Object();
                this.y = new LinkedHashMap();
                break;
        }
    }

    public static Drawable m(Drawable drawable, float f, float f2) {
        int iMax;
        if (drawable != null && f < f2 && (iMax = Math.max(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight())) > 0) {
            int i = (int) (((f2 - f) * iMax) / (f * 2.0f));
            if (i > 0) {
                return new InsetDrawable(drawable, i);
            }
        }
        return drawable;
    }

    public void a(rx5 rx5Var, jl jlVar) {
        np6 np6Var = (np6) this.x;
        ww7 ww7VarA = (ww7) np6Var.get(rx5Var);
        if (ww7VarA == null) {
            ww7VarA = ww7.a();
            np6Var.put(rx5Var, ww7VarA);
        }
        ww7VarA.c = jlVar;
        ww7VarA.a |= 8;
    }

    public void accept(Object obj, Object obj2) {
        m98 m98Var = (m98) this.x;
        vm2 vm2Var = (vm2) this.y;
        l98 l98Var = new l98(m98Var, (t77) obj2);
        ba8 ba8Var = (ba8) ((n98) obj).s();
        hn0 hn0Var = new hn0(-1, -1, 0, true);
        Parcelable.Creator<ee> creator = ee.CREATOR;
        ee eeVar = new ee(hn0Var, false);
        eeVar.z = false;
        String str = m98Var.k;
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(((w78) ba8Var).i);
        int i = r98.a;
        parcelObtain.writeStrongBinder(l98Var);
        r98.b(parcelObtain, vm2Var);
        parcelObtain.writeString(str);
        r98.b(parcelObtain, eeVar);
        ba8Var.a(parcelObtain, 4);
    }

    public boolean b(m58 m58Var) {
        boolean zContainsKey;
        synchronized (this.x) {
            zContainsKey = ((LinkedHashMap) this.y).containsKey(m58Var);
        }
        return zContainsKey;
    }

    public float c(v67 v67Var) {
        Float f;
        v67Var.getClass();
        g67 appearance$react_native_screens_release = v67Var.getAppearance$react_native_screens_release();
        if (appearance$react_native_screens_release != null && (f = appearance$react_native_screens_release.h) != null) {
            if (f.floatValue() <= 0.0f) {
                f = null;
            }
            if (f != null) {
                return f.floatValue();
            }
        }
        return e();
    }

    public float d(v67 v67Var) {
        Float f;
        v67Var.getClass();
        g67 appearance$react_native_screens_release = v67Var.getAppearance$react_native_screens_release();
        if (appearance$react_native_screens_release != null && (f = appearance$react_native_screens_release.l) != null) {
            if (f.floatValue() <= 0.0f) {
                f = null;
            }
            if (f != null) {
                return f.floatValue();
            }
        }
        float fC = c(v67Var);
        wy0 wy0Var = (wy0) this.x;
        return (ve2.u(wy0Var, wy0Var.getResources().getDimensionPixelSize(R.dimen.m3_bottom_nav_item_active_indicator_height)) - e()) + fC;
    }

    public float e() {
        wy0 wy0Var = (wy0) this.x;
        return ve2.u(wy0Var, wy0Var.getResources().getDimension(R.dimen.mtrl_navigation_bar_item_default_icon_size));
    }

    public ln7 f(ib3 ib3Var) {
        ln7 ln7VarJ;
        bq6 bq6Var = ib3Var.f;
        return (bq6Var == null || (ln7VarJ = ml6.J(bq6Var)) == null) ? (xt1) ((z47) this.x).getValue() : ln7VarJ;
    }

    public vn3 g(ai7 ai7Var, ib3 ib3Var) {
        ai7Var.getClass();
        ib3Var.getClass();
        return (vn3) ((dw3) this.y).invoke(new di7(ai7Var, ib3Var));
    }

    public jl h(rx5 rx5Var, int i) {
        ww7 ww7Var;
        jl jlVar;
        np6 np6Var = (np6) this.x;
        int iD = np6Var.d(rx5Var);
        if (iD >= 0 && (ww7Var = (ww7) np6Var.j(iD)) != null) {
            int i2 = ww7Var.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                ww7Var.a = i3;
                if (i == 4) {
                    jlVar = ww7Var.b;
                } else if (i == 8) {
                    jlVar = ww7Var.c;
                } else {
                    p70.s("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    np6Var.h(iD);
                    ww7Var.a = 0;
                    ww7Var.b = null;
                    ww7Var.c = null;
                    ww7.d.c(ww7Var);
                }
                return jlVar;
            }
        }
        return null;
    }

    public cz6 i(m58 m58Var) {
        cz6 cz6Var;
        synchronized (this.x) {
            cz6Var = (cz6) ((LinkedHashMap) this.y).remove(m58Var);
        }
        return cz6Var;
    }

    public List j(String str) {
        List listB1;
        str.getClass();
        synchronized (this.x) {
            try {
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.y;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (t73.d(((m58) entry.getKey()).a, str)) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it = linkedHashMap2.keySet().iterator();
                while (it.hasNext()) {
                    ((LinkedHashMap) this.y).remove((m58) it.next());
                }
                listB1 = gl0.b1(linkedHashMap2.values());
            } catch (Throwable th) {
                throw th;
            }
        }
        return listB1;
    }

    public void k(rx5 rx5Var) {
        ww7 ww7Var = (ww7) ((np6) this.x).get(rx5Var);
        if (ww7Var == null) {
            return;
        }
        ww7Var.a &= -2;
    }

    public void l(rx5 rx5Var) {
        ky3 ky3Var = (ky3) this.y;
        for (int iF = ky3Var.f() - 1; iF >= 0; iF--) {
            if (rx5Var == ky3Var.g(iF)) {
                Object[] objArr = ky3Var.z;
                Object obj = objArr[iF];
                Object obj2 = l70.b;
                if (obj == obj2) {
                    break;
                }
                objArr[iF] = obj2;
                ky3Var.x = true;
                break;
            }
        }
        ww7 ww7Var = (ww7) ((np6) this.x).remove(rx5Var);
        if (ww7Var != null) {
            ww7Var.a = 0;
            ww7Var.b = null;
            ww7Var.c = null;
            ww7.d.c(ww7Var);
        }
    }

    public fk6 n(vb8 vb8Var) {
        fk6 fk6Var = (fk6) this.x;
        fk6Var.a0((String) this.y, vb8Var);
        return fk6Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a3 */
    /* JADX WARN: Code duplicated, block: B:47:0x0119 */
    /* JADX WARN: Code duplicated, block: B:71:0x019a */
    public fl6 o(ji7 ji7Var, List list, ib3 ib3Var) {
        ln7 ln7VarU;
        hi7 hi7Var = ji7Var.a;
        fl6 fl6Var = new fl6();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            vn3 vn3Var = (vn3) it.next();
            li0 li0VarA = vn3Var.L().a();
            if (li0VarA instanceof if4) {
                Set set = ib3Var.e;
                ln7 ln7VarD0 = vn3Var.d0();
                if (ln7VarD0 instanceof ab2) {
                    ab2 ab2Var = (ab2) ln7VarD0;
                    bq6 bq6VarU = ab2Var.y;
                    if (!bq6VarU.L().getParameters().isEmpty() && bq6VarU.L().a() != null) {
                        List<ai7> parameters = bq6VarU.L().getParameters();
                        parameters.getClass();
                        ArrayList arrayList = new ArrayList(il0.j0(parameters, 10));
                        for (ai7 ai7Var : parameters) {
                            ei7 xy6Var = (ei7) gl0.E0(ai7Var.getIndex(), vn3Var.z());
                            boolean z = set != null && set.contains(ai7Var);
                            if (xy6Var == null || z) {
                                xy6Var = new xy6(ai7Var);
                            } else {
                                vn3 vn3VarB = xy6Var.b();
                                vn3VarB.getClass();
                                if (hi7Var.d(vn3VarB) == null) {
                                    xy6Var = new xy6(ai7Var);
                                }
                            }
                            arrayList.add(xy6Var);
                        }
                        bq6VarU = bj2.u(bq6VarU, arrayList, null, 2);
                    }
                    bq6 bq6VarU2 = ab2Var.z;
                    if (!bq6VarU2.L().getParameters().isEmpty() && bq6VarU2.L().a() != null) {
                        List<ai7> parameters2 = bq6VarU2.L().getParameters();
                        parameters2.getClass();
                        ArrayList arrayList2 = new ArrayList(il0.j0(parameters2, 10));
                        for (ai7 ai7Var2 : parameters2) {
                            ei7 xy6Var2 = (ei7) gl0.E0(ai7Var2.getIndex(), vn3Var.z());
                            boolean z2 = set != null && set.contains(ai7Var2);
                            if (xy6Var2 == null || z2) {
                                xy6Var2 = new xy6(ai7Var2);
                            } else {
                                vn3 vn3VarB2 = xy6Var2.b();
                                vn3VarB2.getClass();
                                if (hi7Var.d(vn3VarB2) == null) {
                                    xy6Var2 = new xy6(ai7Var2);
                                }
                            }
                            arrayList2.add(xy6Var2);
                        }
                        bq6VarU2 = bj2.u(bq6VarU2, arrayList2, null, 2);
                    }
                    ln7VarU = l70.k(bq6VarU, bq6VarU2);
                } else {
                    if (!(ln7VarD0 instanceof bq6)) {
                        c82.b();
                        return null;
                    }
                    bq6 bq6Var = (bq6) ln7VarD0;
                    if (bq6Var.L().getParameters().isEmpty() || bq6Var.L().a() == null) {
                        ln7VarU = bq6Var;
                    } else {
                        List<ai7> parameters3 = bq6Var.L().getParameters();
                        parameters3.getClass();
                        ArrayList arrayList3 = new ArrayList(il0.j0(parameters3, 10));
                        for (ai7 ai7Var3 : parameters3) {
                            ei7 xy6Var3 = (ei7) gl0.E0(ai7Var3.getIndex(), vn3Var.z());
                            boolean z3 = set != null && set.contains(ai7Var3);
                            if (xy6Var3 == null || z3) {
                                xy6Var3 = new xy6(ai7Var3);
                            } else {
                                vn3 vn3VarB3 = xy6Var3.b();
                                vn3VarB3.getClass();
                                if (hi7Var.d(vn3VarB3) == null) {
                                    xy6Var3 = new xy6(ai7Var3);
                                }
                            }
                            arrayList3.add(xy6Var3);
                        }
                        ln7VarU = bj2.u(bq6Var, arrayList3, null, 2);
                    }
                }
                fl6Var.add(ji7Var.f(sn2.r(ln7VarU, ln7VarD0), fs7.B));
            } else if (li0VarA instanceof ai7) {
                Set set2 = ib3Var.e;
                if (set2 == null || !set2.contains(li0VarA)) {
                    List upperBounds = ((ai7) li0VarA).getUpperBounds();
                    upperBounds.getClass();
                    fl6Var.addAll(o(ji7Var, upperBounds, ib3Var));
                } else {
                    fl6Var.add(f(ib3Var));
                }
            }
        }
        return ml6.b(fl6Var);
    }

    public cz6 p(m58 m58Var) {
        cz6 cz6Var;
        synchronized (this.x) {
            try {
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.y;
                Object cz6Var2 = linkedHashMap.get(m58Var);
                if (cz6Var2 == null) {
                    cz6Var2 = new cz6(m58Var);
                    linkedHashMap.put(m58Var, cz6Var2);
                }
                cz6Var = (cz6) cz6Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cz6Var;
    }

    public dz6(ta4 ta4Var) {
        iw3 iw3Var = new iw3("Type parameter upper bound erasure results");
        this.x = new z47(new th6(5, this));
        this.y = iw3Var.b(new z45(4, this));
    }

    public /* synthetic */ dz6(Object obj, Object obj2) {
        this.x = obj;
        this.y = obj2;
    }
}
