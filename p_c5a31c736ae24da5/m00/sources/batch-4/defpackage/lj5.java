package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.swmansion.gesturehandler.react.RNGestureHandlerModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lj5 extends uu5 {
    public LinkedHashSet A;
    public LinkedHashSet B;
    public LinkedHashMap C;
    public int D;
    public List x;
    public List y;
    public LinkedHashSet z;

    private final z97 getReactContext() {
        Context context = getContext();
        context.getClass();
        return (z97) context;
    }

    public static /* synthetic */ void j(lj5 lj5Var, List list) throws Exception {
        lj5Var.i(list, lj5Var.getId(), 5, lj5Var.A);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) throws Exception {
        view.getClass();
        super.addView(view, i, layoutParams);
        if (!this.z.isEmpty()) {
            getChildCount();
        }
        o(view);
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, jj5] */
    public final void i(List list, final int i, final int i2, Set set) throws Exception {
        mm2 mm2Var;
        RNGestureHandlerModule.Companion.getClass();
        tj5 tj5Var = (tj5) RNGestureHandlerModule.access$getRegistries$cp().get(Integer.valueOf(this.D));
        if (tj5Var == null) {
            throw new Exception("Tried to access a non-existent registry");
        }
        Set setE1 = gl0.e1(set);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            setE1.remove(Integer.valueOf(iIntValue));
            if (!set.contains(Integer.valueOf(iIntValue))) {
                ?? r3 = new Function1() { // from class: jj5
                    public final Object invoke(Object obj) {
                        mm2 mm2Var2 = (mm2) obj;
                        mm2Var2.getClass();
                        RNGestureHandlerModule.Companion.getClass();
                        Map mapAccess$getRegistries$cp = RNGestureHandlerModule.access$getRegistries$cp();
                        lj5 lj5Var = this.x;
                        tj5 tj5Var2 = (tj5) mapAccess$getRegistries$cp.get(Integer.valueOf(lj5Var.D));
                        if (tj5Var2 == null) {
                            throw new Exception("Tried to access a non-existent registry");
                        }
                        boolean z = mm2Var2 instanceof fl4;
                        int i3 = i2;
                        if (z && i3 == 5) {
                            lj5Var.getChildCount();
                            lj5Var.z.add(Integer.valueOf(mm2Var2.d));
                            if (lj5Var.getChildCount() != 0) {
                                View childAt = lj5Var.getChildAt(0);
                                childAt.getClass();
                                lj5Var.o(childAt);
                            }
                        } else {
                            tj5Var2.a(mm2Var2.d, i, i3, lj5Var);
                            if (i3 == 6) {
                                mm2Var2.g = lj5Var;
                            }
                            lj5Var.B.add(Integer.valueOf(mm2Var2.d));
                        }
                        return Unit.INSTANCE;
                    }
                };
                synchronized (tj5Var) {
                    try {
                        LinkedHashMap linkedHashMap = tj5Var.d;
                        Integer numValueOf = Integer.valueOf(iIntValue);
                        Object linkedHashMap2 = linkedHashMap.get(numValueOf);
                        if (linkedHashMap2 == null) {
                            linkedHashMap2 = new LinkedHashMap();
                            linkedHashMap.put(numValueOf, linkedHashMap2);
                        }
                        ((Map) linkedHashMap2).put(this, r3);
                        mm2Var = (mm2) tj5Var.a.get(iIntValue);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (mm2Var != null) {
                    r3.invoke(mm2Var);
                }
                set.add(Integer.valueOf(iIntValue));
            }
        }
        Iterator it2 = setE1.iterator();
        while (it2.hasNext()) {
            int iIntValue2 = ((Number) it2.next()).intValue();
            tj5Var.b(this, iIntValue2);
            if (this.B.contains(Integer.valueOf(iIntValue2))) {
                tj5Var.c(this, iIntValue2);
                this.B.remove(Integer.valueOf(iIntValue2));
            }
            set.remove(Integer.valueOf(iIntValue2));
            this.z.remove(Integer.valueOf(iIntValue2));
        }
    }

    public final void k(List list) throws Exception {
        LinkedHashSet linkedHashSet = this.B;
        LinkedHashMap linkedHashMap = this.C;
        Set setE1 = gl0.e1(linkedHashMap.keySet());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            setE1.remove(Integer.valueOf(((kj5) it.next()).b));
        }
        RNGestureHandlerModule.Companion.getClass();
        tj5 tj5Var = (tj5) RNGestureHandlerModule.access$getRegistries$cp().get(Integer.valueOf(this.D));
        if (tj5Var == null) {
            throw new Exception("Tried to access a non-existent registry");
        }
        Iterator it2 = setE1.iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Number) it2.next()).intValue();
            Object obj = linkedHashMap.get(Integer.valueOf(iIntValue));
            obj.getClass();
            Iterator it3 = ((Set) obj).iterator();
            while (it3.hasNext()) {
                int iIntValue2 = ((Number) it3.next()).intValue();
                tj5Var.b(this, iIntValue2);
                if (linkedHashSet.contains(Integer.valueOf(iIntValue2))) {
                    tj5Var.c(this, iIntValue2);
                    linkedHashSet.remove(Integer.valueOf(iIntValue2));
                }
            }
            linkedHashMap.remove(Integer.valueOf(iIntValue));
        }
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            kj5 kj5Var = (kj5) it4.next();
            int i = kj5Var.b;
            if (!linkedHashMap.containsKey(Integer.valueOf(i))) {
                linkedHashMap.put(Integer.valueOf(i), new LinkedHashSet());
            }
            List list2 = kj5Var.a;
            Object obj2 = linkedHashMap.get(Integer.valueOf(i));
            obj2.getClass();
            i(list2, i, 6, (Set) obj2);
        }
    }

    public final void l() {
        RNGestureHandlerModule.Companion.getClass();
        tj5 tj5Var = (tj5) RNGestureHandlerModule.access$getRegistries$cp().get(Integer.valueOf(this.D));
        if (tj5Var != null) {
            synchronized (tj5Var) {
                Iterator it = tj5Var.d.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    ((Map) entry.getValue()).remove(this);
                    if (((Map) entry.getValue()).isEmpty()) {
                        it.remove();
                    }
                }
            }
            Iterator it2 = this.B.iterator();
            while (it2.hasNext()) {
                tj5Var.c(this, ((Number) it2.next()).intValue());
            }
        }
        this.B.clear();
        this.C.clear();
        this.A.clear();
        this.z.clear();
    }

    public final void m(ku1 ku1Var) {
        z97 reactContext = getReactContext();
        getId();
        t73.o(reactContext).e(ku1Var);
    }

    public final void n(mm2 mm2Var) {
        vj5 vj5Var;
        om2 om2Var;
        wj5 wj5Var = null;
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof wj5) {
                wj5Var = (wj5) parent;
                if (wj5Var.y) {
                    break;
                }
            }
        }
        if (wj5Var == null || (vj5Var = wj5Var.A) == null || (om2Var = vj5Var.c) == null) {
            return;
        }
        om2Var.g(mm2Var, null);
    }

    public final void o(View view) throws Exception {
        LinkedHashSet linkedHashSet = this.z;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        getChildCount();
        RNGestureHandlerModule.Companion.getClass();
        tj5 tj5Var = (tj5) RNGestureHandlerModule.access$getRegistries$cp().get(Integer.valueOf(this.D));
        if (tj5Var == null) {
            throw new Exception("Tried to access a non-existent registry");
        }
        int id = view instanceof st5 ? ((st5) view).getChildAt(0).getId() : view.getId();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (tj5Var.f(iIntValue) != null) {
                tj5Var.a(iIntValue, id, 5, this);
                this.B.add(Integer.valueOf(iIntValue));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws Exception {
        super.onAttachedToWindow();
        if (this.D != -1) {
            j(this, this.x);
            k(this.y);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        l();
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        LinkedHashSet linkedHashSet = this.B;
        RNGestureHandlerModule.Companion.getClass();
        tj5 tj5Var = (tj5) RNGestureHandlerModule.access$getRegistries$cp().get(Integer.valueOf(this.D));
        if (tj5Var != null) {
            Iterator it = this.z.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (linkedHashSet.contains(Integer.valueOf(iIntValue))) {
                    tj5Var.c(this, iIntValue);
                    linkedHashSet.remove(Integer.valueOf(iIntValue));
                }
            }
        }
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        om2 orchestrator;
        super.requestDisallowInterceptTouchEvent(z);
        if (z) {
            wj5 wj5Var = null;
            for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
                if (parent instanceof wj5) {
                    wj5Var = (wj5) parent;
                    if (wj5Var.y) {
                        break;
                    }
                }
            }
            if (wj5Var == null || (orchestrator = wj5Var.getOrchestrator()) == null || orchestrator.l) {
                return;
            }
            RNGestureHandlerModule.Companion.getClass();
            tj5 tj5Var = (tj5) RNGestureHandlerModule.access$getRegistries$cp().get(Integer.valueOf(this.D));
            if (tj5Var == null) {
                return;
            }
            Iterator it = this.B.iterator();
            while (it.hasNext()) {
                mm2 mm2VarF = tj5Var.f(((Number) it.next()).intValue());
                if (mm2VarF != null) {
                    if (mm2VarF.f == null) {
                        mm2VarF = null;
                    }
                    if (mm2VarF != null) {
                        mm2VarF.e();
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [dr1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
    public final void setHandlerTags(ReadableArray readableArray) throws Exception {
        ?? arrayList;
        ArrayList arrayList2;
        if (readableArray == null || (arrayList2 = readableArray.toArrayList()) == null) {
            arrayList = dr1.x;
        } else {
            arrayList = new ArrayList(il0.j0(arrayList2, 10));
            for (Object obj : arrayList2) {
                obj.getClass();
                arrayList.add(Integer.valueOf((int) ((Double) obj).doubleValue()));
            }
        }
        this.x = arrayList;
        if (this.D != -1) {
            j(this, arrayList);
        }
    }

    public final void setModuleId(int i) throws Exception {
        if (this.D == i) {
            return;
        }
        this.D = i;
        j(this, this.x);
        k(this.y);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [lj5] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.ArrayList] */
    public final void setVirtualChildren(ReadableArray readableArray) throws Exception {
        ?? arrayList;
        kj5 kj5Var;
        List list = dr1.x;
        ArrayList arrayList2 = null;
        if (readableArray != null) {
            int size = readableArray.size();
            ArrayList arrayList3 = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                ReadableMap map = readableArray.getMap(i);
                if (map == null) {
                    kj5Var = null;
                } else {
                    ReadableArray array = map.getArray("handlerTags");
                    if (array != null) {
                        int size2 = array.size();
                        arrayList = new ArrayList(size2);
                        for (int i2 = 0; i2 < size2; i2++) {
                            arrayList.add(Integer.valueOf(array.getInt(i2)));
                        }
                    } else {
                        arrayList = 0;
                    }
                    if (arrayList == 0) {
                        arrayList = list;
                    }
                    kj5Var = new kj5(map.getInt("viewTag"), arrayList);
                }
                arrayList3.add(kj5Var);
            }
            arrayList2 = new ArrayList();
            for (Object obj : arrayList3) {
                if (obj != null) {
                    arrayList2.add(obj);
                }
            }
        }
        if (arrayList2 != null) {
            list = arrayList2;
        }
        this.y = list;
        if (this.D != -1) {
            k(list);
        }
    }
}
