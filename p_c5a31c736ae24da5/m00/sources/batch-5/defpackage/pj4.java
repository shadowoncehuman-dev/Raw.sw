package defpackage;

import android.util.SparseArray;
import com.facebook.react.animated.EventAnimationDriver;
import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pj4 implements mu1 {
    public final ReactApplicationContext a;
    public int f;
    public boolean h;
    public boolean i;
    public final SparseArray b = new SparseArray();
    public final SparseArray c = new SparseArray();
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final LinkedList g = new LinkedList();

    public pj4(ReactApplicationContext reactApplicationContext) {
        this.a = reactApplicationContext;
    }

    public final void a(int i, String str, ReadableMap readableMap) {
        int i2 = readableMap.getInt("animatedValueTag");
        rb rbVar = (rb) this.b.get(i2);
        if (rbVar == null) {
            jf4.p(bv0.g("addAnimatedEventToView: Animated node with tag [", i2, "] does not exist"));
            return;
        }
        if (!(rbVar instanceof mr7)) {
            throw new JSApplicationIllegalArgumentException("addAnimatedEventToView: Animated node on view [" + i + "] connected to event handler (" + str + ") should be of type ValueAnimatedNode");
        }
        ReadableArray array = readableMap.getArray("nativeEventPath");
        if (array == null) {
            a66.m("Required value was null.");
            return;
        }
        ArrayList arrayList = new ArrayList(array.size());
        int size = array.size();
        for (int i3 = 0; i3 < size; i3++) {
            String string = array.getString(i3);
            if (string == null) {
                a66.m("Required value was null.");
                return;
            }
            arrayList.add(string);
        }
        if (u17.h0(str, "on", false)) {
            str = "top".concat(str.substring(2));
        }
        this.e.add(new EventAnimationDriver(str, i, arrayList, (mr7) rbVar));
        if (str.equals("topScroll")) {
            a(i, "topScrollEnded", readableMap);
        }
    }

    public final void b(int i, int i2) {
        rb rbVar = (rb) this.b.get(i);
        if (rbVar == null) {
            jf4.p(bv0.g("connectAnimatedNodeToView: Animated node with tag [", i, "] does not exist"));
            return;
        }
        if (!(rbVar instanceof zd5)) {
            jf4.p(bv0.g("connectAnimatedNodeToView: Animated node connected to view [", i2, "] should be of type PropsAnimatedNode"));
            return;
        }
        UIManager uIManagerT = t73.t(this.a);
        if (uIManagerT == null) {
            ReactSoftExceptionLogger.logSoftException("NativeAnimatedNodesManager", new ReactNoCrashSoftException(pa3.g(i2, "connectAnimatedNodeToView: Animated node could not be connected to UIManager - uiManager disappeared for tag: ")));
            return;
        }
        zd5 zd5Var = (zd5) rbVar;
        int i3 = zd5Var.f;
        if (i3 != -1) {
            jf4.p(bv0.f("Animated node ", ((rb) zd5Var).d, i3, " is already attached to a view: "));
            return;
        }
        zd5Var.f = i2;
        zd5Var.i = uIManagerT;
        this.d.put(i, rbVar);
    }

    public final void c(int i, int i2) {
        SparseArray sparseArray = this.b;
        rb rbVar = (rb) sparseArray.get(i);
        if (rbVar == null) {
            jf4.p(bv0.g("connectAnimatedNodes: Animated node with tag (parent) [", i, "] does not exist"));
            return;
        }
        rb rbVar2 = (rb) sparseArray.get(i2);
        if (rbVar2 == null) {
            jf4.p(bv0.g("connectAnimatedNodes: Animated node with tag (child) [", i2, "] does not exist"));
            return;
        }
        ArrayList arrayList = rbVar.a;
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            rbVar.a = arrayList;
        }
        arrayList.add(rbVar2);
        rbVar2.a(rbVar);
        this.d.put(i2, rbVar2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void d(int i, ReadableMap readableMap) {
        rb r8Var;
        SparseArray sparseArray = this.b;
        if (sparseArray.get(i) != null) {
            jf4.p(bv0.g("createAnimatedNode: Animated node [", i, "] already exists"));
            return;
        }
        String string = readableMap.getString("type");
        if (string != null) {
            switch (string.hashCode()) {
                case -1774341004:
                    if (string.equals("subtraction")) {
                        r8Var = new r8(readableMap, this, 3);
                        r8Var.d = i;
                        sparseArray.put(i, r8Var);
                        this.d.put(i, r8Var);
                        return;
                    }
                    break;
                case -1226589444:
                    if (string.equals("addition")) {
                        r8Var = new r8(readableMap, this, 0);
                        r8Var.d = i;
                        sparseArray.put(i, r8Var);
                        this.d.put(i, r8Var);
                        return;
                    }
                    break;
                case -1023368385:
                    if (string.equals("object")) {
                        r8Var = new nu4(readableMap, this);
                        r8Var.d = i;
                        sparseArray.put(i, r8Var);
                        this.d.put(i, r8Var);
                        return;
                    }
                    break;
                case 94842723:
                    if (string.equals("color")) {
                        r8Var = new ol0(readableMap, this, this.a);
                        r8Var.d = i;
                        sparseArray.put(i, r8Var);
                        this.d.put(i, r8Var);
                        return;
                    }
                    break;
                case 106940784:
                    if (string.equals("props")) {
                        r8Var = new zd5(readableMap, this);
                        r8Var.d = i;
                        sparseArray.put(i, r8Var);
                        this.d.put(i, r8Var);
                        return;
                    }
                    break;
                case 109780401:
                    if (string.equals("style")) {
                        r8Var = new d27(readableMap, this);
                        r8Var.d = i;
                        sparseArray.put(i, r8Var);
                        this.d.put(i, r8Var);
                        return;
                    }
                    break;
                case 111972721:
                    if (string.equals("value")) {
                        r8Var = new mr7(readableMap);
                        r8Var.d = i;
                        sparseArray.put(i, r8Var);
                        this.d.put(i, r8Var);
                        return;
                    }
                    break;
                case 364720301:
                    if (string.equals("division")) {
                        r8Var = new r8(readableMap, this, 1);
                        r8Var.d = i;
                        sparseArray.put(i, r8Var);
                        this.d.put(i, r8Var);
                        return;
                    }
                    break;
                case 559331748:
                    if (string.equals("interpolation")) {
                        r8Var = new k73(readableMap);
                        r8Var.d = i;
                        sparseArray.put(i, r8Var);
                        this.d.put(i, r8Var);
                        return;
                    }
                    break;
                case 668845958:
                    if (string.equals("multiplication")) {
                        r8Var = new r8(readableMap, this, 2);
                        r8Var.d = i;
                        sparseArray.put(i, r8Var);
                        this.d.put(i, r8Var);
                        return;
                    }
                    break;
                case 1052666732:
                    if (string.equals("transform")) {
                        r8Var = new ie7(readableMap, this);
                        r8Var.d = i;
                        sparseArray.put(i, r8Var);
                        this.d.put(i, r8Var);
                        return;
                    }
                    break;
                case 1227434359:
                    if (string.equals("modulus")) {
                        r8Var = new zf4(readableMap, this);
                        r8Var.d = i;
                        sparseArray.put(i, r8Var);
                        this.d.put(i, r8Var);
                        return;
                    }
                    break;
                case 1270488759:
                    if (string.equals("tracking")) {
                        r8Var = new xd7(readableMap, this);
                        r8Var.d = i;
                        sparseArray.put(i, r8Var);
                        this.d.put(i, r8Var);
                        return;
                    }
                    break;
                case 1300649942:
                    if (string.equals("diffclamp")) {
                        r8Var = new oh1(readableMap, this);
                        r8Var.d = i;
                        sparseArray.put(i, r8Var);
                        this.d.put(i, r8Var);
                        return;
                    }
                    break;
            }
        }
        jf4.p(dr0.i("Unsupported node type: ", string));
    }

    public final void e(int i, int i2) {
        rb rbVar = (rb) this.b.get(i);
        if (rbVar == null) {
            jf4.p(bv0.g("disconnectAnimatedNodeFromView: Animated node with tag [", i, "] does not exist"));
            return;
        }
        if (!(rbVar instanceof zd5)) {
            jf4.p(bv0.g("disconnectAnimatedNodeFromView: Animated node connected to view [", i2, "] should be of type PropsAnimatedNode"));
            return;
        }
        zd5 zd5Var = (zd5) rbVar;
        int i3 = zd5Var.f;
        if (i3 == i2 || i3 == -1) {
            zd5Var.f = -1;
        } else {
            jf4.p(bv0.f("Attempting to disconnect view that has not been connected with the given animated node: ", i2, i3, " but is connected to view "));
        }
    }

    public final void f(int i, int i2) {
        SparseArray sparseArray = this.b;
        rb rbVar = (rb) sparseArray.get(i);
        if (rbVar == null) {
            jf4.p(bv0.g("disconnectAnimatedNodes: Animated node with tag (parent) [", i, "] does not exist"));
            return;
        }
        rb rbVar2 = (rb) sparseArray.get(i2);
        if (rbVar2 == null) {
            jf4.p(bv0.g("disconnectAnimatedNodes: Animated node with tag (child) [", i2, "] does not exist"));
            return;
        }
        ArrayList arrayList = rbVar.a;
        if (arrayList != null) {
            rbVar2.b(rbVar);
            arrayList.remove(rbVar2);
        }
        this.d.put(i2, rbVar2);
    }

    public final void g(int i) {
        rb rbVar = (rb) this.b.get(i);
        if (rbVar == null || !(rbVar instanceof mr7)) {
            jf4.p(bv0.g("extractAnimatedNodeOffset: Animated node [", i, "] does not exist, or is not a 'value' node"));
            return;
        }
        mr7 mr7Var = (mr7) rbVar;
        mr7Var.f += mr7Var.e;
        mr7Var.e = 0.0d;
    }

    public final void h(int i) {
        rb rbVar = (rb) this.b.get(i);
        if (rbVar == null || !(rbVar instanceof mr7)) {
            jf4.p(bv0.g("flattenAnimatedNodeOffset: Animated node [", i, "] does not exist, or is not a 'value' node"));
            return;
        }
        mr7 mr7Var = (mr7) rbVar;
        mr7Var.e += mr7Var.f;
        mr7Var.f = 0.0d;
    }

    public final rb i(int i) {
        return (rb) this.b.get(i);
    }

    public final void j(int i, Callback callback) {
        rb rbVar = (rb) this.b.get(i);
        if (rbVar == null || !(rbVar instanceof mr7)) {
            jf4.p(bv0.g("getValue: Animated node with tag [", i, "] does not exist or is not a 'value' node"));
            return;
        }
        double dF = ((mr7) rbVar).f();
        if (callback != null) {
            callback.invoke(new Object[]{Double.valueOf(dF)});
            return;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put("tag", i);
        readableMapBuilder.put("value", dF);
        this.a.emitDeviceEvent("onNativeAnimatedModuleGetValue", writableMapCreateMap);
    }

    public final void k(ku1 ku1Var) {
        LinkedList linkedList;
        ArrayList arrayList = this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        gu1 eventAnimationDriverMatchSpec = ku1Var.getEventAnimationDriverMatchSpec();
        Iterator it = arrayList.iterator();
        boolean z = false;
        while (true) {
            boolean zHasNext = it.hasNext();
            linkedList = this.g;
            if (!zHasNext) {
                break;
            }
            EventAnimationDriver eventAnimationDriver = (EventAnimationDriver) it.next();
            if (eventAnimationDriverMatchSpec != null && eventAnimationDriverMatchSpec.a(eventAnimationDriver.viewTag, eventAnimationDriver.eventName)) {
                s(eventAnimationDriver.valueNode);
                ku1Var.dispatchModern(eventAnimationDriver);
                linkedList.add(eventAnimationDriver.valueNode);
                z = true;
            }
        }
        if (z) {
            v(linkedList);
            linkedList.clear();
        }
    }

    public final void l(int i, int i2, String str) {
        Object next;
        if (u17.h0(str, "on", false)) {
            str = "top".concat(str.substring(2));
        }
        ArrayList arrayList = this.e;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EventAnimationDriver eventAnimationDriver = (EventAnimationDriver) next;
            if (str.equals(eventAnimationDriver.eventName) && i == eventAnimationDriver.viewTag && i2 == ((rb) eventAnimationDriver.valueNode).d) {
                break;
            }
        }
        EventAnimationDriver eventAnimationDriver2 = (EventAnimationDriver) next;
        if (eventAnimationDriver2 != null) {
            arrayList.remove(eventAnimationDriver2);
        }
        if (str.equals("topScroll")) {
            l(i, i2, "topScrollEnded");
        }
    }

    public final void m(long j) {
        LinkedList linkedList;
        UiThreadUtil.assertOnUiThread();
        SparseArray sparseArray = this.d;
        int size = sparseArray.size();
        int i = 0;
        while (true) {
            linkedList = this.g;
            if (i >= size) {
                break;
            }
            rb rbVar = (rb) sparseArray.valueAt(i);
            rbVar.getClass();
            linkedList.add(rbVar);
            i++;
        }
        sparseArray.clear();
        SparseArray sparseArray2 = this.c;
        int size2 = sparseArray2.size();
        boolean z = false;
        for (int i2 = 0; i2 < size2; i2++) {
            ac acVar = (ac) sparseArray2.valueAt(i2);
            acVar.b(j);
            mr7 mr7Var = acVar.b;
            if (mr7Var != null) {
                linkedList.add(mr7Var);
            }
            if (acVar.a) {
                z = true;
            }
        }
        v(linkedList);
        linkedList.clear();
        if (z) {
            WritableArray writableArrayCreateArray = null;
            for (int size3 = sparseArray2.size() - 1; -1 < size3; size3--) {
                ac acVar2 = (ac) sparseArray2.valueAt(size3);
                if (acVar2.a) {
                    mr7 mr7Var2 = acVar2.b;
                    if (mr7Var2 == null) {
                        a66.m("Required value was null.");
                        return;
                    }
                    if (acVar2.c != null) {
                        WritableMap writableMapCreateMap = Arguments.createMap();
                        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
                        readableMapBuilder.put("finished", true);
                        readableMapBuilder.put("value", mr7Var2.e);
                        readableMapBuilder.put("offset", mr7Var2.f);
                        Callback callback = acVar2.c;
                        if (callback != null) {
                            callback.invoke(new Object[]{writableMapCreateMap});
                        }
                    } else {
                        WritableMap writableMapCreateMap2 = Arguments.createMap();
                        ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(writableMapCreateMap2);
                        readableMapBuilder2.put("animationId", acVar2.d);
                        readableMapBuilder2.put("finished", true);
                        readableMapBuilder2.put("value", mr7Var2.e);
                        readableMapBuilder2.put("offset", mr7Var2.f);
                        if (writableArrayCreateArray == null) {
                            writableArrayCreateArray = Arguments.createArray();
                        }
                        writableArrayCreateArray.pushMap(writableMapCreateMap2);
                    }
                    sparseArray2.removeAt(size3);
                }
            }
            if (writableArrayCreateArray != null) {
                this.a.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", writableArrayCreateArray);
            }
        }
    }

    public final void n(int i, double d) {
        rb rbVar = (rb) this.b.get(i);
        if (rbVar == null || !(rbVar instanceof mr7)) {
            jf4.p(bv0.g("setAnimatedNodeOffset: Animated node [", i, "] does not exist, or is not a 'value' node"));
        } else {
            ((mr7) rbVar).f = d;
            this.d.put(i, rbVar);
        }
    }

    public final void o(int i, double d) {
        rb rbVar = (rb) this.b.get(i);
        if (rbVar == null || !(rbVar instanceof mr7)) {
            jf4.p(bv0.g("setAnimatedNodeValue: Animated node [", i, "] does not exist, or is not a 'value' node"));
            return;
        }
        s(rbVar);
        ((mr7) rbVar).e = d;
        this.d.put(i, rbVar);
    }

    public final void onEventDispatch(ku1 ku1Var) {
        if (UiThreadUtil.isOnUiThread()) {
            k(ku1Var);
        } else {
            UiThreadUtil.runOnUiThread(new j03(this, 18, ku1Var));
        }
    }

    public final void p(int i, ReadableMap readableMap, Callback callback, int i2) {
        ac mv6Var;
        readableMap.getClass();
        rb rbVar = (rb) this.b.get(i2);
        if (rbVar == null) {
            jf4.p(bv0.g("startAnimatingNode: Animated node [", i2, "] does not exist"));
            return;
        }
        if (!(rbVar instanceof mr7)) {
            jf4.p(bv0.g("startAnimatingNode: Animated node [", i2, "] should be of type ValueAnimatedNode"));
            return;
        }
        SparseArray sparseArray = this.c;
        ac acVar = (ac) sparseArray.get(i);
        if (acVar != null) {
            acVar.a(readableMap);
            return;
        }
        String string = readableMap.getString("type");
        if (string != null) {
            int iHashCode = string.hashCode();
            if (iHashCode != -1266514778) {
                if (iHashCode != -895679987) {
                    if (iHashCode == 95459258 && string.equals("decay")) {
                        d51 d51Var = new d51();
                        d51Var.g = -1L;
                        d51Var.j = 1;
                        d51Var.k = 1;
                        d51Var.a(readableMap);
                        mv6Var = d51Var;
                        mv6Var.d = i;
                        mv6Var.c = callback;
                        mv6Var.b = (mr7) rbVar;
                        sparseArray.put(i, mv6Var);
                        return;
                    }
                } else if (string.equals("spring")) {
                    mv6Var = new mv6(readableMap);
                    mv6Var.d = i;
                    mv6Var.c = callback;
                    mv6Var.b = (mr7) rbVar;
                    sparseArray.put(i, mv6Var);
                    return;
                }
            } else if (string.equals("frames")) {
                qh2 qh2Var = new qh2();
                qh2Var.e = -1L;
                qh2Var.f = new double[0];
                qh2Var.i = 1;
                qh2Var.j = 1;
                qh2Var.a(readableMap);
                mv6Var = qh2Var;
                mv6Var.d = i;
                mv6Var.c = callback;
                mv6Var.b = (mr7) rbVar;
                sparseArray.put(i, mv6Var);
                return;
            }
        }
        throw new JSApplicationIllegalArgumentException("startAnimatingNode: Unsupported animation type [" + i2 + "]: " + string);
    }

    public final void q(int i, aj4 aj4Var) {
        rb rbVar = (rb) this.b.get(i);
        if (rbVar == null || !(rbVar instanceof mr7)) {
            jf4.p(bv0.g("startListeningToAnimatedNodeValue: Animated node [", i, "] does not exist, or is not a 'value' node"));
        } else {
            ((mr7) rbVar).g = aj4Var;
        }
    }

    public final void r(int i) {
        WritableArray writableArrayCreateArray;
        SparseArray sparseArray = this.c;
        int size = sparseArray.size();
        int i2 = 0;
        while (true) {
            writableArrayCreateArray = null;
            if (i2 >= size) {
                break;
            }
            ac acVar = (ac) sparseArray.valueAt(i2);
            if (acVar.d == i) {
                if (acVar.c != null) {
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
                    readableMapBuilder.put("finished", false);
                    mr7 mr7Var = acVar.b;
                    if (mr7Var == null) {
                        a66.m("Required value was null.");
                        return;
                    }
                    readableMapBuilder.put("value", mr7Var.e);
                    mr7 mr7Var2 = acVar.b;
                    if (mr7Var2 == null) {
                        a66.m("Required value was null.");
                        return;
                    }
                    readableMapBuilder.put("offset", mr7Var2.f);
                    Callback callback = acVar.c;
                    if (callback == null) {
                        a66.m("Required value was null.");
                        return;
                    }
                    callback.invoke(new Object[]{writableMapCreateMap});
                } else {
                    WritableMap writableMapCreateMap2 = Arguments.createMap();
                    ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(writableMapCreateMap2);
                    readableMapBuilder2.put("animationId", acVar.d);
                    readableMapBuilder2.put("finished", false);
                    mr7 mr7Var3 = acVar.b;
                    if (mr7Var3 == null) {
                        a66.m("Required value was null.");
                        return;
                    }
                    readableMapBuilder2.put("value", mr7Var3.e);
                    mr7 mr7Var4 = acVar.b;
                    if (mr7Var4 == null) {
                        a66.m("Required value was null.");
                        return;
                    } else {
                        readableMapBuilder2.put("offset", mr7Var4.f);
                        writableArrayCreateArray = Arguments.createArray();
                        writableArrayCreateArray.pushMap(writableMapCreateMap2);
                    }
                }
                sparseArray.removeAt(i2);
                break;
            }
            i2++;
        }
        if (writableArrayCreateArray != null) {
            this.a.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", writableArrayCreateArray);
        }
    }

    public final void s(rb rbVar) {
        WritableArray writableArrayCreateArray = null;
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.c;
            if (i >= sparseArray.size()) {
                if (writableArrayCreateArray != null) {
                    this.a.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", writableArrayCreateArray);
                    return;
                }
                return;
            }
            ac acVar = (ac) sparseArray.valueAt(i);
            if (t73.d(rbVar, acVar.b)) {
                mr7 mr7Var = acVar.b;
                if (mr7Var == null) {
                    a66.m("Required value was null.");
                    return;
                }
                if (acVar.c != null) {
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
                    readableMapBuilder.put("finished", false);
                    readableMapBuilder.put("value", mr7Var.e);
                    readableMapBuilder.put("offset", mr7Var.f);
                    Callback callback = acVar.c;
                    if (callback != null) {
                        callback.invoke(new Object[]{writableMapCreateMap});
                    }
                } else {
                    WritableMap writableMapCreateMap2 = Arguments.createMap();
                    ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(writableMapCreateMap2);
                    readableMapBuilder2.put("animationId", acVar.d);
                    readableMapBuilder2.put("finished", false);
                    readableMapBuilder2.put("value", mr7Var.e);
                    readableMapBuilder2.put("offset", mr7Var.f);
                    if (writableArrayCreateArray == null) {
                        writableArrayCreateArray = Arguments.createArray();
                    }
                    writableArrayCreateArray.pushMap(writableMapCreateMap2);
                }
                sparseArray.removeAt(i);
                i--;
            }
            i++;
        }
    }

    public final void t(int i) {
        rb rbVar = (rb) this.b.get(i);
        if (rbVar == null || !(rbVar instanceof mr7)) {
            jf4.p(bv0.g("startListeningToAnimatedNodeValue: Animated node [", i, "] does not exist, or is not a 'value' node"));
        } else {
            ((mr7) rbVar).g = null;
        }
    }

    public final void u(int i, ReadableMap readableMap) {
        rb rbVar = (rb) this.b.get(i);
        if (rbVar == null) {
            jf4.p(bv0.g("updateAnimatedNode: Animated node [", i, "] does not exist"));
        } else if (rbVar instanceof ol0) {
            s(rbVar);
            ((ol0) rbVar).f(readableMap);
            this.d.put(i, rbVar);
        }
    }

    public final void v(LinkedList linkedList) {
        ArrayList<rb> arrayList;
        mr7 mr7Var;
        aj4 aj4Var;
        ArrayList<rb> arrayList2;
        int i = this.f;
        int i2 = i + 1;
        this.f = i2;
        if (i2 == 0) {
            this.f = i + 2;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        Iterator it = linkedList.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            rb rbVar = (rb) it.next();
            int i4 = rbVar.c;
            int i5 = this.f;
            if (i4 != i5) {
                rbVar.c = i5;
                i3++;
                arrayDeque.add(rbVar);
            }
        }
        while (!arrayDeque.isEmpty()) {
            rb rbVar2 = (rb) arrayDeque.poll();
            if (rbVar2 != null && (arrayList2 = rbVar2.a) != null) {
                for (rb rbVar3 : arrayList2) {
                    rbVar3.b++;
                    int i6 = rbVar3.c;
                    int i7 = this.f;
                    if (i6 != i7) {
                        rbVar3.c = i7;
                        i3++;
                        arrayDeque.add(rbVar3);
                    }
                }
            }
        }
        int i8 = this.f;
        int i9 = i8 + 1;
        this.f = i9;
        if (i9 == 0) {
            this.f = i8 + 2;
        }
        Iterator it2 = linkedList.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            rb rbVar4 = (rb) it2.next();
            if (rbVar4.b == 0) {
                int i11 = rbVar4.c;
                int i12 = this.f;
                if (i11 != i12) {
                    rbVar4.c = i12;
                    i10++;
                    arrayDeque.add(rbVar4);
                }
            }
        }
        int i13 = 0;
        while (!arrayDeque.isEmpty()) {
            rb rbVar5 = (rb) arrayDeque.poll();
            try {
                if (rbVar5 != null) {
                    rbVar5.d();
                }
                if (rbVar5 instanceof zd5) {
                    ((zd5) rbVar5).e();
                }
            } catch (JSApplicationCausedNativeException e) {
                g12.h("NativeAnimatedNodesManager", "Native animation workaround, frame lost as result of race condition", e);
            }
            if ((rbVar5 instanceof mr7) && (aj4Var = (mr7Var = (mr7) rbVar5).g) != null) {
                double dF = mr7Var.f();
                double d = mr7Var.f;
                double d2 = dF - d;
                switch (aj4Var.a) {
                    case 0:
                        NativeAnimatedModule.b(aj4Var.b, aj4Var.c, d2, d);
                        break;
                    default:
                        NativeAnimatedModule nativeAnimatedModule = aj4Var.b;
                        int i14 = aj4Var.c;
                        WritableMap writableMapCreateMap = Arguments.createMap();
                        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
                        readableMapBuilder.put("tag", i14);
                        readableMapBuilder.put("value", d2);
                        readableMapBuilder.put("offset", d);
                        ReactApplicationContext reactApplicationContextAccess$getReactApplicationContextIfActiveOrWarn = NativeAnimatedModule.access$getReactApplicationContextIfActiveOrWarn(nativeAnimatedModule);
                        if (reactApplicationContextAccess$getReactApplicationContextIfActiveOrWarn != null) {
                            reactApplicationContextAccess$getReactApplicationContextIfActiveOrWarn.emitDeviceEvent("onAnimatedValueUpdate", writableMapCreateMap);
                        }
                        break;
                }
            }
            if (rbVar5 != null && (arrayList = rbVar5.a) != null) {
                for (rb rbVar6 : arrayList) {
                    int i15 = rbVar6.b - 1;
                    rbVar6.b = i15;
                    int i16 = rbVar6.c;
                    int i17 = this.f;
                    if (i16 != i17 && i15 == 0) {
                        rbVar6.c = i17;
                        i10++;
                        arrayDeque.add(rbVar6);
                    } else if (i16 == i17) {
                        i13++;
                    }
                }
            }
        }
        if (i3 == i10) {
            this.i = false;
            return;
        }
        if (this.i) {
            return;
        }
        this.i = true;
        g12.g("NativeAnimatedNodesManager", "Detected animation cycle or disconnected graph. ");
        Iterator it3 = linkedList.iterator();
        while (it3.hasNext()) {
            rb rbVar7 = (rb) it3.next();
            ArrayList arrayList3 = rbVar7.a;
            String strH0 = arrayList3 != null ? gl0.H0(arrayList3, " ", null, null, null, 62) : null;
            g12.g("NativeAnimatedNodesManager", rbVar7.c().concat((strH0 == null || m17.s0(strH0)) ? "" : " children: ".concat(strH0)));
        }
        ReactSoftExceptionLogger.logSoftException("NativeAnimatedNodesManager", new ReactNoCrashSoftException(new IllegalStateException("Looks like animated nodes graph has " + (i13 > 0 ? bv0.g("cycles (", i13, ")") : "disconnected regions") + ", there are " + i3 + " but toposort visited only " + i10)));
    }
}
