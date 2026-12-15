package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s93 {
    public static final int[] j = {0, 0};
    public static final Rect k = new Rect(0, 0, 1, 1);
    public final ViewGroup a;
    public HashMap b;
    public HashMap c;
    public final HashMap d;
    public final HashSet e;
    public int f;
    public int g;
    public int h;
    public int i;

    public s93(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.a = viewGroup;
        this.d = new HashMap();
        this.e = new HashSet();
        this.f = -1;
        this.g = -1;
    }

    public final void a(int i, w75 w75Var, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        List arrayList;
        List arrayList2;
        y75 y75Var;
        y75 y75Var2;
        int i2;
        int i3 = w75Var.b;
        HashMap map = w75Var.f;
        if (i == -1 || (arrayList = (List) map.get(Integer.valueOf(i3))) == null) {
            arrayList = new ArrayList();
        }
        HashMap map2 = this.b;
        if (map2 == null || !map2.containsKey(Integer.valueOf(i3)) || (arrayList2 = (List) map2.get(Integer.valueOf(i3))) == null) {
            arrayList2 = new ArrayList();
        }
        int i4 = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            int iMin = Math.min(arrayList.size(), arrayList2.size());
            y75Var = y75.G;
            y75Var2 = y75.E;
            if (i4 >= iMin || !t73.d(arrayList.get((arrayList.size() - 1) - i4), arrayList2.get((arrayList2.size() - 1) - i4))) {
                break;
            }
            View view = ((cd7) arrayList.get((arrayList.size() - 1) - i4)).b;
            if (!z && yh7.A(view, y75Var2)) {
                z = true;
            }
            if (!z2 && yh7.A(view, y75Var)) {
                z2 = true;
            }
            i4++;
        }
        if (i4 < Math.max(arrayList.size(), arrayList2.size())) {
            this.h = (this.h + 1) % Integer.MAX_VALUE;
            if (arrayList2.isEmpty()) {
                i2 = i3;
            } else {
                int i5 = ((cd7) arrayList2.get(0)).a;
                i2 = i3;
                if (to4.k(arrayList2, y75.L, y75.M)) {
                    d95 d95Var = x75.h;
                    eventDispatcher.e(g07.u("topPointerOut", i5, w75Var, motionEvent, null));
                }
                ArrayList arrayListJ = to4.j(arrayList2.subList(0, arrayList2.size() - i4), y75.F, y75Var, z2);
                if (!arrayListJ.isEmpty()) {
                    to4.i("topPointerLeave", w75Var, motionEvent, arrayListJ, eventDispatcher);
                }
            }
            if (to4.k(arrayList, y75.N, y75.O)) {
                d95 d95Var2 = x75.h;
                eventDispatcher.e(g07.u("topPointerOver", i, w75Var, motionEvent, null));
            }
            ArrayList arrayListJ2 = to4.j(arrayList.subList(0, arrayList.size() - i4), y75.D, y75Var2, z);
            if (!arrayListJ2.isEmpty()) {
                Collections.reverse(arrayListJ2);
                to4.i("topPointerEnter", w75Var, motionEvent, arrayListJ2, eventDispatcher);
            }
        } else {
            i2 = i3;
        }
        HashMap map3 = new HashMap(map);
        if (i == -1) {
            map3.remove(Integer.valueOf(i2));
        }
        this.b = map3;
    }

    public final void b(MotionEvent motionEvent, EventDispatcher eventDispatcher, boolean z) {
        int[] iArr;
        gr5 gr5Var;
        boolean z2;
        ViewGroup viewGroup;
        cd7 cd7Var;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        float[] fArr;
        char c;
        gr5 gr5Var2 = ak4.c;
        motionEvent.getClass();
        eventDispatcher.getClass();
        if (this.f != -1) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 10 || motionEvent.getButtonState() == 0) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            HashSet hashSet = this.e;
            int i3 = 0;
            if (actionMasked == 0) {
                this.g = motionEvent.getPointerId(0);
            } else if (actionMasked == 7) {
                hashSet.add(Integer.valueOf(pointerId));
            }
            boolean z3 = z && actionMasked == 10;
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            HashMap map4 = new HashMap();
            int pointerCount = motionEvent.getPointerCount();
            while (true) {
                iArr = j;
                gr5Var = gr5Var2;
                z2 = z3;
                viewGroup = this.a;
                if (i3 >= pointerCount) {
                    break;
                }
                float[] fArr2 = new float[2];
                HashSet hashSet2 = hashSet;
                float[] fArr3 = {motionEvent.getX(i3), motionEvent.getY(i3)};
                int i4 = pointerId;
                ArrayList arrayListA = dd7.a(fArr3[0], fArr3[1], viewGroup, fArr2);
                int pointerId2 = motionEvent.getPointerId(i3);
                map.put(Integer.valueOf(pointerId2), fArr2);
                map2.put(Integer.valueOf(pointerId2), arrayListA);
                map3.put(Integer.valueOf(pointerId2), fArr3);
                Integer numValueOf = Integer.valueOf(pointerId2);
                viewGroup.getLocationOnScreen(iArr);
                map4.put(numValueOf, new float[]{fArr3[0] + iArr[0], fArr3[1] + iArr[1]});
                i3++;
                z3 = z2;
                gr5Var2 = gr5Var;
                pointerId = i4;
                hashSet = hashSet2;
            }
            HashSet hashSet3 = hashSet;
            int i5 = pointerId;
            dr1 dr1Var = dr1.x;
            if (z2) {
                map2.put(Integer.valueOf(i5), dr1Var);
            }
            w75 w75Var = new w75(this.g, i5, this.i, t73.s(viewGroup), map, map2, map3, map4, hashSet3);
            if (z2) {
                HashMap map5 = this.b;
                List list = map5 != null ? (List) map5.get(Integer.valueOf(i5)) : null;
                if (list == null || list.isEmpty()) {
                    return;
                }
                cd7Var = (cd7) list.get(list.size() - 1);
                i = cd7Var.a;
            } else {
                List list2 = (List) map2.get(Integer.valueOf(i5));
                if (list2 == null || list2.isEmpty()) {
                    return;
                }
                cd7Var = (cd7) list2.get(0);
                i = cd7Var.a;
            }
            View view = cd7Var.b;
            a(i, w75Var, motionEvent, eventDispatcher);
            y75 y75Var = y75.A;
            y75 y75Var2 = y75.z;
            HashMap map6 = this.d;
            switch (actionMasked) {
                case 0:
                case 5:
                    List list3 = (List) map2.get(Integer.valueOf(i5));
                    if (list3 == null) {
                        list3 = dr1Var;
                    }
                    this.h = (this.h + 1) % Integer.MAX_VALUE;
                    if (hashSet3.contains(Integer.valueOf(i5))) {
                        arrayList = null;
                    } else {
                        if (to4.k(list3, y75.N, y75.O)) {
                            d95 d95Var = x75.h;
                            arrayList = null;
                            eventDispatcher.e(g07.u("topPointerOver", i, w75Var, motionEvent, null));
                        } else {
                            arrayList = null;
                        }
                        ArrayList arrayListJ = to4.j(list3, y75.D, y75.E, false);
                        Collections.reverse(arrayListJ);
                        to4.i("topPointerEnter", w75Var, motionEvent, arrayListJ, eventDispatcher);
                    }
                    if (to4.k(list3, y75Var2, y75Var)) {
                        map6.put(Integer.valueOf(i5), new ArrayList(list3));
                    }
                    if (to4.k(list3, y75.B, y75.C)) {
                        ArrayList arrayListA2 = gr5Var.cxxNativeAnimatedEnabled() ? w75Var.a() : arrayList;
                        d95 d95Var2 = x75.h;
                        eventDispatcher.e(g07.u("topPointerDown", i, w75Var, motionEvent, arrayListA2));
                    }
                    break;
                case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                case 6:
                    this.h = (this.h + 1) % Integer.MAX_VALUE;
                    List<cd7> list4 = (List) map2.get(Integer.valueOf(i5));
                    if (list4 == null) {
                        list4 = dr1Var;
                    }
                    if (to4.k(list4, y75.J, y75.K)) {
                        ArrayList arrayListA3 = gr5Var.cxxNativeAnimatedEnabled() ? w75Var.a() : null;
                        d95 d95Var3 = x75.h;
                        eventDispatcher.e(g07.u("topPointerUp", i, w75Var, motionEvent, arrayListA3));
                    }
                    if (!hashSet3.contains(Integer.valueOf(i5))) {
                        if (to4.k(list4, y75.L, y75.M)) {
                            d95 d95Var4 = x75.h;
                            eventDispatcher.e(g07.u("topPointerOut", i, w75Var, motionEvent, null));
                        }
                        to4.i("topPointerLeave", w75Var, motionEvent, to4.j(list4, y75.F, y75.G, false), eventDispatcher);
                    }
                    List list5 = (List) map6.remove(Integer.valueOf(i5));
                    if (list5 != null && to4.k(list4, y75Var2, y75Var)) {
                        if (list5.isEmpty() || list4.isEmpty()) {
                            arrayList2 = new ArrayList();
                        } else {
                            HashSet hashSet4 = new HashSet(list5);
                            arrayList2 = new ArrayList();
                            for (cd7 cd7Var2 : list4) {
                                if (hashSet4.contains(cd7Var2)) {
                                    arrayList2.add(cd7Var2);
                                }
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            cd7 cd7Var3 = (cd7) arrayList2.get(0);
                            d95 d95Var5 = x75.h;
                            eventDispatcher.e(g07.u("topClick", cd7Var3.a, w75Var, motionEvent, null));
                        }
                    }
                    if (motionEvent.getActionMasked() == 1) {
                        this.g = -1;
                    }
                    hashSet3.remove(Integer.valueOf(i5));
                    break;
                case 2:
                    d(i, w75Var, motionEvent, eventDispatcher);
                    break;
                case 3:
                    sn2.b(this.f == -1, "Expected to not have already sent a cancel for this gesture");
                    List list6 = (List) map2.get(Integer.valueOf(i5));
                    if (list6 == null) {
                        list6 = dr1Var;
                    }
                    if (list6.isEmpty() || view == null) {
                        i2 = -1;
                    } else {
                        if (to4.k(list6, y75.x, y75.y)) {
                            int i6 = ((cd7) list6.get(0)).a;
                            Rect rect = k;
                            rect.set(0, 0, 1, 1);
                            if (view.getRootView() == viewGroup.getRootView()) {
                                viewGroup.offsetDescendantRectToMyCoords(view, rect);
                            }
                            float f = rect.left;
                            float f2 = rect.top;
                            HashMap map7 = new HashMap(map);
                            HashMap map8 = new HashMap(map3);
                            HashMap map9 = new HashMap(map4);
                            float[] fArr4 = {f, f2};
                            for (Object obj : map7.entrySet()) {
                                obj.getClass();
                                ((Map.Entry) obj).setValue(fArr4);
                            }
                            float[] fArr5 = {0.0f, 0.0f};
                            for (Object obj2 : map8.entrySet()) {
                                obj2.getClass();
                                ((Map.Entry) obj2).setValue(fArr5);
                            }
                            viewGroup.getLocationOnScreen(iArr);
                            float[] fArr6 = {fArr4[0] + iArr[0], fArr4[1] + iArr[1]};
                            for (Object obj3 : map9.entrySet()) {
                                obj3.getClass();
                                ((Map.Entry) obj3).setValue(fArr6);
                            }
                            w75 w75Var2 = new w75(w75Var.a, w75Var.b, w75Var.c, w75Var.d, map7, new HashMap(map2), map8, map9, new HashSet(w75Var.i));
                            d95 d95Var6 = x75.h;
                            eventDispatcher.e(g07.u("topPointerCancel", i6, w75Var2, motionEvent, null));
                        }
                        this.h = (this.h + 1) % Integer.MAX_VALUE;
                        i2 = -1;
                        this.g = -1;
                    }
                    a(i2, w75Var, motionEvent, eventDispatcher);
                    break;
                case 4:
                case 8:
                default:
                    g12.s("ReactNative", "Motion Event was ignored. Action=" + actionMasked + " Target=" + i);
                    return;
                case 7:
                    float[] fArr7 = (float[]) map3.get(Integer.valueOf(i5));
                    HashMap map10 = this.c;
                    if (map10 == null || (fArr = (float[]) map10.get(Integer.valueOf(i5))) == null) {
                        c = 0;
                        fArr = new float[]{0.0f, 0.0f};
                    } else {
                        c = 0;
                    }
                    if (fArr7 == null) {
                        return;
                    }
                    if (Math.abs(fArr[c] - fArr7[c]) <= 0.1f && Math.abs(fArr[1] - fArr7[1]) <= 0.1f) {
                        return;
                    } else {
                        d(i, w75Var, motionEvent, eventDispatcher);
                    }
                    break;
                case 9:
                    return;
                case 10:
                    if (z2) {
                        d(i, w75Var, motionEvent, eventDispatcher);
                    }
                    break;
            }
            HashMap map11 = new HashMap(w75Var.g);
            this.c = map11;
            this.i = motionEvent.getButtonState();
            Set setKeySet = map11.keySet();
            setKeySet.getClass();
            hashSet3.retainAll(setKeySet);
        }
    }

    public final void c(View view, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        eventDispatcher.getClass();
        if (this.f != -1 || view == null) {
            return;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr = new int[2];
        this.a.getLocationOnScreen(iArr);
        motionEventObtain.setLocation(motionEvent.getRawX() - iArr[0], motionEvent.getRawY() - iArr[1]);
        motionEventObtain.setAction(3);
        b(motionEventObtain, eventDispatcher, false);
        this.f = view.getId();
    }

    public final void d(int i, w75 w75Var, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        List list = (List) w75Var.f.get(Integer.valueOf(w75Var.b));
        if (list == null) {
            list = dr1.x;
        }
        if (to4.k(list, y75.H, y75.I)) {
            d95 d95Var = x75.h;
            short s = (short) (this.h & 65535);
            x75 x75Var = (x75) x75.h.f();
            if (x75Var == null) {
                x75Var = new x75();
            }
            sn2.c(motionEvent);
            x75Var.init(w75Var.d, i, motionEvent.getEventTime());
            x75Var.b = "topPointerMove";
            x75Var.a = MotionEvent.obtain(motionEvent);
            x75Var.c = s;
            x75Var.e = w75Var;
            x75Var.f = null;
            eventDispatcher.e(x75Var);
        }
    }
}
