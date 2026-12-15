package defpackage;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import com.google.android.material.appbar.MaterialToolbar;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d66 implements x76, ix4, bx4, vw4, op8 {
    public final Object x;

    public d66(int i) {
        switch (i) {
            case 1:
                this.x = new xe4(7);
                break;
            case 6:
                this.x = new ArrayList();
                break;
            case 9:
                this.x = new CountDownLatch(1);
                break;
            default:
                this.x = new LinkedHashMap();
                break;
        }
    }

    public static void f(MaterialToolbar materialToolbar, Menu menu, fx6 fx6Var, Map map, Map map2) {
        Integer num;
        int i = 0;
        for (Object obj : fx6Var.b) {
            int i2 = i + 1;
            if (i < 0) {
                hl0.c0();
                throw null;
            }
            ix6 ix6Var = (ix6) obj;
            Object obj2 = map.get(ix6Var.getItem().a);
            if (obj2 == null) {
                a66.c(ix6Var.getItem(), ".", "[RNScreens] Invalid forwardIdMap received. Missing item: ");
                return;
            }
            int iIntValue = ((Number) obj2).intValue();
            String str = ix6Var.getItem().n;
            int iIntValue2 = (str == null || (num = (Integer) map2.get(str)) == null) ? 0 : num.intValue();
            if (ix6Var instanceof gx6) {
                MenuItem menuItemAdd = menu.add(iIntValue2, iIntValue, i, (CharSequence) null);
                menuItemAdd.getClass();
                ox6 ox6Var = ((gx6) ix6Var).a;
                h(materialToolbar, menuItemAdd, n(ox6Var));
                rx6 rx6Var = ox6Var.o;
                String str2 = ox6Var.a;
                String str3 = ox6Var.n;
                int iOrdinal = rx6Var.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            c82.b();
                            return;
                        } else if (str3 != null) {
                        }
                    } else if (str3 == null) {
                        p70.q(dr0.j("[RNScreens] Menu item '", str2, "' has itemType=TOGGLE but no groupId. Toggle items must belong to a group."));
                        return;
                    }
                    menuItemAdd.setCheckable(true);
                    menuItemAdd.setChecked(ox6Var.p);
                } else if (str3 != null) {
                    p70.q(dr0.j("[RNScreens] Menu item '", str2, "' has itemType=ACTION and belongs to a group. Action items cannot belong to groups."));
                    return;
                }
            } else {
                if (!(ix6Var instanceof hx6)) {
                    c82.b();
                    return;
                }
                SubMenu subMenuAddSubMenu = menu.addSubMenu(iIntValue2, iIntValue, i, (CharSequence) null);
                MenuItem item = subMenuAddSubMenu.getItem();
                item.getClass();
                hx6 hx6Var = (hx6) ix6Var;
                h(materialToolbar, item, n(hx6Var.a));
                String str4 = hx6Var.c;
                if (str4 != null) {
                    subMenuAddSubMenu.setHeaderTitle(str4);
                }
                f(materialToolbar, subMenuAddSubMenu, hx6Var.b, map, map2);
            }
            i = i2;
        }
        for (mx6 mx6Var : fx6Var.a) {
            Integer num2 = (Integer) map2.get(mx6Var.a);
            if (num2 != null) {
                menu.setGroupCheckable(num2.intValue(), true, mx6Var.b);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0149 */
    /* JADX WARN: Code duplicated, block: B:117:0x0180 */
    /* JADX WARN: Code duplicated, block: B:98:0x013f */
    public static void h(MaterialToolbar materialToolbar, MenuItem menuItem, jx6 jx6Var) {
        ColorStateList colorStateListI;
        Integer num;
        Integer numM;
        Integer numM2;
        int i;
        Integer numM3;
        ex6 ex6Var = jx6Var.a;
        ex6 ex6Var2 = jx6Var.l;
        ex6 ex6Var3 = jx6Var.k;
        ex6 ex6Var4 = jx6Var.j;
        ex6 ex6Var5 = jx6Var.i;
        ex6 ex6Var6 = jx6Var.h;
        if (ex6Var != null) {
            menuItem.setTitle((CharSequence) hj7.R(ex6Var));
        }
        ex6 ex6Var7 = jx6Var.b;
        if (ex6Var7 != null) {
            menuItem.setTitleCondensed((CharSequence) hj7.R(ex6Var7));
        }
        ex6 ex6Var8 = jx6Var.c;
        if (ex6Var8 != null) {
            CharSequence charSequence = (CharSequence) hj7.R(ex6Var8);
            if (menuItem instanceof s37) {
                ((s37) menuItem).setTooltipText(charSequence);
            } else if (Build.VERSION.SDK_INT >= 26) {
                wd.D(menuItem, charSequence);
            }
        }
        ex6 ex6Var9 = jx6Var.d;
        if (ex6Var9 != null) {
            CharSequence charSequence2 = (CharSequence) hj7.R(ex6Var9);
            if (menuItem instanceof s37) {
                ((s37) menuItem).setContentDescription(charSequence2);
            } else if (Build.VERSION.SDK_INT >= 26) {
                wd.v(menuItem, charSequence2);
            }
        }
        Boolean bool = jx6Var.e;
        int i2 = 1;
        if (bool != null) {
            menuItem.setVisible(!bool.booleanValue());
        }
        Boolean bool2 = jx6Var.f;
        if (bool2 != null) {
            menuItem.setEnabled(!bool2.booleanValue());
        }
        qx6 qx6Var = jx6Var.g;
        if (qx6Var != null) {
            int iOrdinal = qx6Var.ordinal();
            if (iOrdinal == 0) {
                i2 = 2;
            } else if (iOrdinal == 1) {
                i2 = 6;
            } else if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    i2 = 5;
                } else {
                    if (iOrdinal != 4) {
                        c82.b();
                        return;
                    }
                    i2 = 0;
                }
            }
            menuItem.setShowAsAction(i2);
        }
        cx6 cx6Var = cx6.a;
        if (ex6Var6 != null) {
            if (ex6Var6.equals(cx6Var)) {
                menuItem.setIcon((Drawable) null);
            } else {
                if (!(ex6Var6 instanceof dx6)) {
                    c82.b();
                    return;
                }
                menuItem.setIcon(g07.p(materialToolbar, (Drawable) ((dx6) ex6Var6).a));
            }
        }
        if (ex6Var5 != null || ex6Var4 != null || ex6Var3 != null || ex6Var2 != null || ex6Var6 != null) {
            boolean z = menuItem instanceof s37;
            if (z) {
                colorStateListI = ((s37) menuItem).getIconTintList();
            } else {
                colorStateListI = Build.VERSION.SDK_INT >= 26 ? wd.i(menuItem) : null;
            }
            Integer numM4 = colorStateListI != null ? m(colorStateListI, new int[]{R.attr.state_enabled}) : null;
            if (t73.d(ex6Var5, cx6Var)) {
                num = null;
            } else if (ex6Var5 instanceof dx6) {
                num = (Integer) ((dx6) ex6Var5).a;
            } else {
                if (ex6Var5 != null) {
                    c82.b();
                    return;
                }
                num = numM4;
            }
            if (t73.d(ex6Var2, cx6Var)) {
                numM = null;
            } else if (ex6Var2 instanceof dx6) {
                numM = (Integer) ((dx6) ex6Var2).a;
            } else if (ex6Var2 != null) {
                c82.b();
                return;
            } else if (colorStateListI == null || (numM = m(colorStateListI, new int[]{-16842910})) == null) {
                numM = null;
            } else {
                int iIntValue = numM.intValue();
                if (numM4 != null && iIntValue == numM4.intValue()) {
                    numM = null;
                }
            }
            if (t73.d(ex6Var4, cx6Var)) {
                i = 16842919;
                numM2 = null;
            } else if (ex6Var4 instanceof dx6) {
                numM2 = (Integer) ((dx6) ex6Var4).a;
                i = 16842919;
            } else {
                if (ex6Var4 != null) {
                    c82.b();
                    return;
                }
                if (colorStateListI == null || (numM2 = m(colorStateListI, new int[]{R.attr.state_enabled, R.attr.state_pressed})) == null) {
                    i = 16842919;
                } else {
                    int iIntValue2 = numM2.intValue();
                    i = 16842919;
                    if (numM4 != null && iIntValue2 == numM4.intValue()) {
                    }
                }
                numM2 = null;
            }
            if (t73.d(ex6Var3, cx6Var)) {
                numM3 = null;
            } else if (ex6Var3 instanceof dx6) {
                numM3 = (Integer) ((dx6) ex6Var3).a;
            } else if (ex6Var3 != null) {
                c82.b();
                return;
            } else if (colorStateListI == null || (numM3 = m(colorStateListI, new int[]{R.attr.state_enabled, R.attr.state_focused})) == null) {
                numM3 = null;
            } else {
                int iIntValue3 = numM3.intValue();
                if (numM4 != null && iIntValue3 == numM4.intValue()) {
                    numM3 = null;
                }
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (numM != null) {
                int iIntValue4 = numM.intValue();
                arrayList.add(new int[]{-16842910});
                arrayList2.add(Integer.valueOf(iIntValue4));
            }
            if (numM2 != null) {
                int iIntValue5 = numM2.intValue();
                arrayList.add(new int[]{i});
                arrayList2.add(Integer.valueOf(iIntValue5));
            }
            if (numM3 != null) {
                int iIntValue6 = numM3.intValue();
                arrayList.add(new int[]{R.attr.state_focused});
                arrayList2.add(Integer.valueOf(iIntValue6));
            }
            if (num != null) {
                int iIntValue7 = num.intValue();
                arrayList.add(new int[0]);
                arrayList2.add(Integer.valueOf(iIntValue7));
            }
            ColorStateList colorStateList = !arrayList.isEmpty() ? new ColorStateList((int[][]) arrayList.toArray(new int[0][]), gl0.a1(arrayList2)) : null;
            if (z) {
                ((s37) menuItem).setIconTintList(colorStateList);
            } else if (Build.VERSION.SDK_INT >= 26) {
                wd.x(menuItem, colorStateList);
            }
        }
        ex6 ex6Var10 = jx6Var.n;
        if (ex6Var10 != null) {
            SubMenu subMenu = menuItem.getSubMenu();
            if (subMenu == null) {
                Log.w("StackHeaderApplicator", "[RNScreens] menuTitle ignored: target is not a submenu.");
                return;
            }
            subMenu.clearHeader();
            CharSequence title = (String) hj7.R(ex6Var10);
            if (title == null) {
                title = menuItem.getTitle();
            }
            subMenu.setHeaderTitle(title);
        }
    }

    public static void i(List list, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, mw6 mw6Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ix6 ix6Var = (ix6) it.next();
            if (linkedHashMap.containsKey(ix6Var.getItem().a)) {
                p70.q(dr0.j("[RNScreens] Duplicate toolbar menu item id: '", ix6Var.getItem().a, "'. Item IDs must be unique across the entire menu."));
                return;
            }
            int iIntValue = ((Number) mw6Var.invoke()).intValue();
            linkedHashMap.put(ix6Var.getItem().a, Integer.valueOf(iIntValue));
            linkedHashMap2.put(Integer.valueOf(iIntValue), ix6Var.getItem().a);
            if (ix6Var instanceof hx6) {
                i(((hx6) ix6Var).b.b, linkedHashMap, linkedHashMap2, mw6Var);
            }
        }
    }

    public static void j(fx6 fx6Var, LinkedHashMap linkedHashMap, mw6 mw6Var) {
        for (mx6 mx6Var : fx6Var.a) {
            boolean zContainsKey = linkedHashMap.containsKey(mx6Var.a);
            String str = mx6Var.a;
            if (zContainsKey) {
                p70.q(dr0.j("[RNScreens] Duplicate toolbar menu group id: '", str, "'. Group IDs must be unique across the entire menu."));
                return;
            }
            linkedHashMap.put(str, mw6Var.invoke());
        }
        for (ix6 ix6Var : fx6Var.b) {
            if (ix6Var instanceof hx6) {
                j(((hx6) ix6Var).b, linkedHashMap, mw6Var);
            }
        }
    }

    public static void k(fx6 fx6Var, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, LinkedHashMap linkedHashMap3) {
        List<mx6> list = fx6Var.a;
        ArrayList arrayList = new ArrayList(il0.j0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((mx6) it.next()).a);
        }
        Set setF1 = gl0.f1(arrayList);
        for (mx6 mx6Var : list) {
            linkedHashMap2.put(mx6Var.a, Boolean.valueOf(mx6Var.b));
            String str = mx6Var.a;
            if (linkedHashMap3.get(str) == null) {
                linkedHashMap3.put(str, new ArrayList());
            }
        }
        for (ix6 ix6Var : fx6Var.b) {
            String str2 = ix6Var.getItem().n;
            if (str2 != null) {
                if (!setF1.contains(str2)) {
                    p70.q(dr0.k("[RNScreens] Menu item '", ix6Var.getItem().a, "' references group '", str2, "' which is not defined at the same menu level. Groups cannot span submenus."));
                    return;
                }
                linkedHashMap.put(ix6Var.getItem().a, str2);
                Object obj = linkedHashMap3.get(str2);
                obj.getClass();
                ((List) obj).add(ix6Var.getItem().a);
            }
            if (ix6Var instanceof hx6) {
                k(((hx6) ix6Var).b, linkedHashMap, linkedHashMap2, linkedHashMap3);
            }
        }
    }

    public static Integer m(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList.getColorForState(iArr, 1);
        if (colorForState == colorStateList.getColorForState(iArr, 2)) {
            return Integer.valueOf(colorForState);
        }
        return null;
    }

    public static jx6 n(ox6 ox6Var) {
        return new jx6(uo4.n(ox6Var.b), uo4.n(ox6Var.c), uo4.n(ox6Var.d), uo4.n(ox6Var.e), Boolean.valueOf(ox6Var.f), Boolean.valueOf(ox6Var.g), ox6Var.h, uo4.n(ox6Var.i), uo4.n(ox6Var.j), uo4.n(ox6Var.k), uo4.n(ox6Var.l), uo4.n(ox6Var.m), null, null);
    }

    public static void o(fx6 fx6Var) {
        fx6Var.getClass();
        List<ix6> list = fx6Var.b;
        for (mx6 mx6Var : fx6Var.a) {
            boolean z = mx6Var.b;
            String str = mx6Var.a;
            if (z) {
                int i = 0;
                for (ix6 ix6Var : list) {
                    if (t73.d(ix6Var.getItem().n, str) && ix6Var.getItem().p) {
                        i++;
                    }
                }
                if (i > 1) {
                    jf4.c(i, str, "' has ", " items with initialToggleState=true. At most 1 is allowed for single-selection groups.", "[RNScreens] Radio group '");
                    return;
                }
            }
        }
        for (ix6 ix6Var2 : list) {
            if (ix6Var2 instanceof hx6) {
                o(((hx6) ix6Var2).b);
            }
        }
    }

    public void a(Exception exc) {
        ((CountDownLatch) this.x).countDown();
    }

    @Override // defpackage.op8
    public void b(String str, String str2, Bundle bundle) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        fp8 fp8Var = (fp8) this.x;
        if (!zIsEmpty) {
            fp8Var.z().p1(new rd0(this, str, str2, bundle, 12));
            return;
        }
        ni8 ni8Var = fp8Var.I;
        if (ni8Var != null) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.D.c(str2, "AppId not known when logging event");
        }
    }

    public w76 c(String str) {
        str.getClass();
        v37 v37Var = (v37) this.x;
        String databaseName = v37Var.getDatabaseName();
        if (databaseName == null) {
            if (!str.equals(":memory:")) {
                p70.q(dr0.j("This driver is configured to open an in-memory database but a file-based named '", str, "' was requested."));
                return null;
            }
        } else if (!databaseName.equals(str) && !m17.H0(databaseName, '/').equals(m17.H0(str, '/'))) {
            p70.o("This driver is configured to open a database named '", v37Var.getDatabaseName(), "' but '", str, "' was requested.");
            return null;
        }
        return new t37(v37Var.V());
    }

    @Override // defpackage.vw4
    public void d() {
        ((CountDownLatch) this.x).countDown();
    }

    public boolean e() {
        return true;
    }

    public void g(ge4 ge4Var) {
        ge4Var.getClass();
        int i = ge4Var.a;
        int i2 = ge4Var.b;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.x;
        Integer numValueOf = Integer.valueOf(i);
        Object treeMap = linkedHashMap.get(numValueOf);
        if (treeMap == null) {
            treeMap = new TreeMap();
            linkedHashMap.put(numValueOf, treeMap);
        }
        TreeMap treeMap2 = (TreeMap) treeMap;
        if (treeMap2.containsKey(Integer.valueOf(i2))) {
            Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(i2)) + " with " + ge4Var);
        }
        treeMap2.put(Integer.valueOf(i2), ge4Var);
    }

    public synchronized ArrayList l(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (de7 de7Var : (ArrayList) this.x) {
            if ((de7Var.a.isAssignableFrom(cls) && cls2.isAssignableFrom(de7Var.b)) && !arrayList.contains(de7Var.b)) {
                arrayList.add(de7Var.b);
            }
        }
        return arrayList;
    }

    public void onSuccess(Object obj) {
        ((CountDownLatch) this.x).countDown();
    }

    public d66(v37 v37Var) {
        v37Var.getClass();
        this.x = v37Var;
    }

    public d66(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            rs6 rs6Var = new rs6(view);
            rs6Var.b = view;
            this.x = rs6Var;
            return;
        }
        this.x = new c8(view);
    }

    public d66(oq7 oq7Var) {
        this.x = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), oq7Var);
    }

    public /* synthetic */ d66(Object obj) {
        this.x = obj;
    }
}
