package defpackage;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class jb4 implements Menu {
    public static final int[] y = {1, 4, 5, 3, 2, 0};
    public final Context a;
    public final Resources b;
    public boolean c;
    public final boolean d;
    public hb4 e;
    public final ArrayList f;
    public final ArrayList g;
    public boolean h;
    public final ArrayList i;
    public final ArrayList j;
    public boolean k;
    public CharSequence m;
    public Drawable n;
    public View o;
    public mb4 v;
    public boolean x;
    public int l = 0;
    public boolean p = false;
    public boolean q = false;
    public boolean r = false;
    public boolean s = false;
    public final ArrayList t = new ArrayList();
    public final CopyOnWriteArrayList u = new CopyOnWriteArrayList();
    public boolean w = false;

    public jb4(Context context) {
        boolean zU;
        boolean z = false;
        this.a = context;
        Resources resources = context.getResources();
        this.b = resources;
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = true;
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = ow7.a;
            if (Build.VERSION.SDK_INT >= 28) {
                zU = lt0.u(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                zU = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (zU) {
                z = true;
            }
        }
        this.d = z;
    }

    public mb4 a(int i, int i2, int i3, CharSequence charSequence) {
        int i4;
        int i5 = ((-65536) & i3) >> 16;
        if (i5 < 0 || i5 >= 6) {
            p70.s("order does not contain a valid category.");
            return null;
        }
        int i6 = (y[i5] << 16) | (65535 & i3);
        mb4 mb4Var = new mb4(this, i, i2, i3, i6, charSequence, this.l);
        ArrayList arrayList = this.f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((mb4) arrayList.get(size)).d <= i6) {
                i4 = size + 1;
                arrayList.add(i4, mb4Var);
                p(true);
                return mb4Var;
            }
        }
        i4 = 0;
        arrayList.add(i4, mb4Var);
        p(true);
        return mb4Var;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return a(0, 0, 0, this.b.getString(i));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < size; i6++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i6);
            int i7 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i7 < 0 ? intent : intentArr[i7]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            mb4 mb4VarA = a(i, i2, i3, resolveInfo.loadLabel(packageManager));
            mb4VarA.setIcon(resolveInfo.loadIcon(packageManager));
            mb4VarA.g = intent2;
            if (menuItemArr != null && (i5 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i5] = mb4VarA;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        mb4 mb4VarA = a(i, i2, i3, charSequence);
        f27 f27Var = new f27(this.a, this, mb4VarA);
        mb4VarA.o = f27Var;
        f27Var.setHeaderTitle(mb4VarA.e);
        return f27Var;
    }

    public final void b(zb4 zb4Var, Context context) {
        this.u.add(new WeakReference(zb4Var));
        zb4Var.l(context, this);
        this.k = true;
    }

    public final void c(boolean z) {
        if (this.s) {
            return;
        }
        this.s = true;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            zb4 zb4Var = (zb4) weakReference.get();
            if (zb4Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                zb4Var.b(this, z);
            }
        }
        this.s = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        mb4 mb4Var = this.v;
        if (mb4Var != null) {
            d(mb4Var);
        }
        this.f.clear();
        p(true);
    }

    public final void clearHeader() {
        this.n = null;
        this.m = null;
        this.o = null;
        p(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(mb4 mb4Var) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        boolean zG = false;
        if (!copyOnWriteArrayList.isEmpty() && this.v == mb4Var) {
            w();
            for (WeakReference weakReference : copyOnWriteArrayList) {
                zb4 zb4Var = (zb4) weakReference.get();
                if (zb4Var != null) {
                    zG = zb4Var.g(mb4Var);
                    if (zG) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            v();
            if (zG) {
                this.v = null;
            }
        }
        return zG;
    }

    public boolean e(jb4 jb4Var, MenuItem menuItem) {
        hb4 hb4Var = this.e;
        return hb4Var != null && hb4Var.g(jb4Var, menuItem);
    }

    public boolean f(mb4 mb4Var) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        boolean zJ = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        w();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            zb4 zb4Var = (zb4) weakReference.get();
            if (zb4Var != null) {
                zJ = zb4Var.j(mb4Var);
                if (zJ) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        v();
        if (zJ) {
            this.v = mb4Var;
        }
        return zJ;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            mb4 mb4Var = (mb4) arrayList.get(i2);
            if (mb4Var.a == i) {
                return mb4Var;
            }
            if (mb4Var.hasSubMenu() && (menuItemFindItem = mb4Var.o.findItem(i)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public final mb4 g(int i, KeyEvent keyEvent) {
        ArrayList arrayList = this.t;
        arrayList.clear();
        h(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (mb4) arrayList.get(0);
        }
        boolean zN = n();
        for (int i2 = 0; i2 < size; i2++) {
            mb4 mb4Var = (mb4) arrayList.get(i2);
            char c = zN ? mb4Var.j : mb4Var.h;
            char[] cArr = keyData.meta;
            if ((c == cArr[0] && (metaState & 2) == 0) || ((c == cArr[2] && (metaState & 2) != 0) || (zN && c == '\b' && i == 67))) {
                return mb4Var;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return (MenuItem) this.f.get(i);
    }

    public final void h(List list, int i, KeyEvent keyEvent) {
        boolean zN = n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            ArrayList arrayList = this.f;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                mb4 mb4Var = (mb4) arrayList.get(i2);
                if (mb4Var.hasSubMenu()) {
                    mb4Var.o.h(list, i, keyEvent);
                }
                char c = zN ? mb4Var.j : mb4Var.h;
                if ((modifiers & 69647) == ((zN ? mb4Var.k : mb4Var.i) & 69647) && c != 0) {
                    char[] cArr = keyData.meta;
                    if ((c == cArr[0] || c == cArr[2] || (zN && c == '\b' && i == 67)) && mb4Var.isEnabled()) {
                        list.add(mb4Var);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.x) {
            return true;
        }
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((mb4) arrayList.get(i)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i() {
        ArrayList arrayListL = l();
        if (this.k) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
            boolean zF = false;
            for (WeakReference weakReference : copyOnWriteArrayList) {
                zb4 zb4Var = (zb4) weakReference.get();
                if (zb4Var == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zF |= zb4Var.f();
                }
            }
            ArrayList arrayList = this.i;
            ArrayList arrayList2 = this.j;
            if (zF) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListL.size();
                for (int i = 0; i < size; i++) {
                    mb4 mb4Var = (mb4) arrayListL.get(i);
                    if ((mb4Var.x & 32) == 32) {
                        arrayList.add(mb4Var);
                    } else {
                        arrayList2.add(mb4Var);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(l());
            }
            this.k = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return g(i, keyEvent) != null;
    }

    public String j() {
        return "android:menu:actionviewstates";
    }

    public final ArrayList l() {
        boolean z = this.h;
        ArrayList arrayList = this.g;
        if (!z) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            mb4 mb4Var = (mb4) arrayList2.get(i);
            if (mb4Var.isVisible()) {
                arrayList.add(mb4Var);
            }
        }
        this.h = false;
        this.k = true;
        return arrayList;
    }

    public boolean m() {
        return this.w;
    }

    public boolean n() {
        return this.c;
    }

    public boolean o() {
        return this.d;
    }

    public void p(boolean z) {
        if (this.p) {
            this.q = true;
            if (z) {
                this.r = true;
                return;
            }
            return;
        }
        if (z) {
            this.h = true;
            this.k = true;
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        w();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            zb4 zb4Var = (zb4) weakReference.get();
            if (zb4Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                zb4Var.c(z);
            }
        }
        v();
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i2) {
        return q(findItem(i), null, i2);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        mb4 mb4VarG = g(i, keyEvent);
        boolean zQ = mb4VarG != null ? q(mb4VarG, null, i2) : false;
        if ((i2 & 2) != 0) {
            c(true);
        }
        return zQ;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a */
    /* JADX WARN: Code duplicated, block: B:26:0x0042 */
    /* JADX WARN: Code duplicated, block: B:32:0x0051 */
    /* JADX WARN: Code duplicated, block: B:35:0x0058 */
    /* JADX WARN: Code duplicated, block: B:37:0x005f */
    /* JADX WARN: Code duplicated, block: B:38:0x0064 */
    /* JADX WARN: Code duplicated, block: B:45:0x0075 */
    /* JADX WARN: Code duplicated, block: B:47:0x0079 */
    /* JADX WARN: Code duplicated, block: B:50:0x0082 */
    /* JADX WARN: Code duplicated, block: B:53:0x0094 */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2 */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4 */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2 */
    /* JADX WARN: Code duplicated, block: B:69:0x00ce */
    /* JADX WARN: Code duplicated, block: B:75:0x00c4 */
    /* JADX WARN: Code duplicated, block: B:76:0x00c6 */
    /* JADX WARN: Code duplicated, block: B:77:0x00c0 */
    /* JADX WARN: Code duplicated, block: B:79:0x00ac */
    public final boolean q(MenuItem menuItem, zb4 zb4Var, int i) {
        nb4 nb4Var;
        boolean zExpandActionView;
        nb4 nb4Var2;
        boolean z;
        f27 f27Var;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList;
        zb4 zb4Var2;
        mb4 mb4Var = (mb4) menuItem;
        boolean zE = false;
        if (mb4Var == null || !mb4Var.isEnabled()) {
            return false;
        }
        jb4 jb4Var = mb4Var.n;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = mb4Var.p;
        if ((onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(mb4Var)) && !jb4Var.e(jb4Var, mb4Var)) {
            Intent intent = mb4Var.g;
            if (intent != null) {
                try {
                    jb4Var.a.startActivity(intent);
                } catch (ActivityNotFoundException e) {
                    Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e);
                    nb4Var = mb4Var.A;
                    if (nb4Var == null) {
                        zExpandActionView = false;
                    } else {
                        zExpandActionView = false;
                    }
                    nb4Var2 = mb4Var.A;
                    if (nb4Var2 == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (mb4Var.e()) {
                        zExpandActionView |= mb4Var.expandActionView();
                        if (zExpandActionView) {
                            c(true);
                        }
                    } else if (mb4Var.hasSubMenu()) {
                        if ((i & 4) == 0) {
                            c(false);
                        }
                        if (!mb4Var.hasSubMenu()) {
                            f27 f27Var2 = new f27(this.a, this, mb4Var);
                            mb4Var.o = f27Var2;
                            f27Var2.setHeaderTitle(mb4Var.e);
                        }
                        f27Var = mb4Var.o;
                        if (z) {
                            nb4Var2.b.onPrepareSubMenu(f27Var);
                        }
                        copyOnWriteArrayList = this.u;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            if (zb4Var != null) {
                            }
                            for (WeakReference weakReference : copyOnWriteArrayList) {
                                zb4Var2 = (zb4) weakReference.get();
                                if (zb4Var2 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!zE) {
                                    zE = zb4Var2.e(f27Var);
                                }
                            }
                        }
                        zExpandActionView |= zE;
                        if (!zExpandActionView) {
                            c(true);
                        }
                    } else {
                        if ((i & 4) == 0) {
                            c(false);
                        }
                        if (!mb4Var.hasSubMenu()) {
                            f27 f27Var3 = new f27(this.a, this, mb4Var);
                            mb4Var.o = f27Var3;
                            f27Var3.setHeaderTitle(mb4Var.e);
                        }
                        f27Var = mb4Var.o;
                        if (z) {
                            nb4Var2.b.onPrepareSubMenu(f27Var);
                        }
                        copyOnWriteArrayList = this.u;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            zE = zb4Var != null ? zb4Var.e(f27Var) : false;
                            while (r8.hasNext()) {
                                zb4Var2 = (zb4) weakReference.get();
                                if (zb4Var2 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!zE) {
                                    zE = zb4Var2.e(f27Var);
                                }
                            }
                        }
                        zExpandActionView |= zE;
                        if (!zExpandActionView) {
                            c(true);
                        }
                    }
                    return zExpandActionView;
                }
                zExpandActionView = true;
            } else {
                nb4Var = mb4Var.A;
                if (nb4Var == null && nb4Var.b.onPerformDefaultAction()) {
                    zExpandActionView = true;
                } else {
                    zExpandActionView = false;
                }
            }
        } else {
            zExpandActionView = true;
        }
        nb4Var2 = mb4Var.A;
        if (nb4Var2 == null && nb4Var2.b.hasSubMenu()) {
            z = true;
        } else {
            z = false;
        }
        if (mb4Var.e()) {
            zExpandActionView |= mb4Var.expandActionView();
            if (zExpandActionView) {
                c(true);
            }
        } else if (mb4Var.hasSubMenu() || z) {
            if ((i & 4) == 0) {
                c(false);
            }
            if (!mb4Var.hasSubMenu()) {
                f27 f27Var4 = new f27(this.a, this, mb4Var);
                mb4Var.o = f27Var4;
                f27Var4.setHeaderTitle(mb4Var.e);
            }
            f27Var = mb4Var.o;
            if (z) {
                nb4Var2.b.onPrepareSubMenu(f27Var);
            }
            copyOnWriteArrayList = this.u;
            if (!copyOnWriteArrayList.isEmpty()) {
                if (zb4Var != null) {
                }
                while (r8.hasNext()) {
                    zb4Var2 = (zb4) weakReference.get();
                    if (zb4Var2 == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else if (!zE) {
                        zE = zb4Var2.e(f27Var);
                    }
                }
            }
            zExpandActionView |= zE;
            if (!zExpandActionView) {
                c(true);
            }
        } else if ((i & 1) == 0) {
            c(true);
        }
        return zExpandActionView;
    }

    public final void r(zb4 zb4Var) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            zb4 zb4Var2 = (zb4) weakReference.get();
            if (zb4Var2 == null || zb4Var2 == zb4Var) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (((mb4) arrayList.get(i3)).b == i) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 >= 0) {
            int size2 = arrayList.size() - i3;
            while (true) {
                int i4 = i2 + 1;
                if (i2 >= size2 || ((mb4) arrayList.get(i3)).b != i) {
                    break;
                }
                if (i3 >= 0 && i3 < arrayList.size()) {
                    arrayList.remove(i3);
                }
                i2 = i4;
            }
            p(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (((mb4) arrayList.get(i2)).a == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        arrayList.remove(i2);
        p(true);
    }

    public final void s(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(j());
        int size = this.f.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((f27) item.getSubMenu()).s(bundle);
            }
        }
        int i2 = bundle.getInt("android:menu:expandedactionview");
        if (i2 <= 0 || (menuItemFindItem = findItem(i2)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            mb4 mb4Var = (mb4) arrayList.get(i2);
            if (mb4Var.b == i) {
                mb4Var.x = (mb4Var.x & (-5)) | (z2 ? 4 : 0);
                mb4Var.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.w = z;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            mb4 mb4Var = (mb4) arrayList.get(i2);
            if (mb4Var.b == i) {
                mb4Var.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            mb4 mb4Var = (mb4) arrayList.get(i2);
            if (mb4Var.b == i) {
                int i3 = mb4Var.x;
                int i4 = (i3 & (-9)) | (z ? 0 : 8);
                mb4Var.x = i4;
                if (i3 != i4) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            p(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.c = z;
        p(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f.size();
    }

    public final void t(Bundle bundle) {
        int size = this.f.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((f27) item.getSubMenu()).t(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(j(), sparseArray);
        }
    }

    public final void u(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        if (view != null) {
            this.o = view;
            this.m = null;
            this.n = null;
        } else {
            if (i > 0) {
                this.m = this.b.getText(i);
            } else if (charSequence != null) {
                this.m = charSequence;
            }
            if (i2 > 0) {
                this.n = this.a.getDrawable(i2);
            } else if (drawable != null) {
                this.n = drawable;
            }
            this.o = null;
        }
        p(false);
    }

    public final void v() {
        this.p = false;
        if (this.q) {
            this.q = false;
            p(this.r);
        }
    }

    public final void w() {
        if (this.p) {
            return;
        }
        this.p = true;
        this.q = false;
        this.r = false;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, int i4) {
        return a(i, i2, i3, this.b.getString(i4));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.b.getString(i));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public jb4 k() {
        return this;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.b.getString(i4));
    }
}
