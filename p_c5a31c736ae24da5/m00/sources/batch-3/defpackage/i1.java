package defpackage;

import android.app.Activity;
import com.canhub.cropper.CropImageActivity;
import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.devsupport.inspector.FrameTimingSequence;
import com.facebook.react.fabric.mounting.MountItemDispatcher;
import com.facebook.react.fabric.mounting.mountitems.DispatchCommandMountItem;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactHostInspectorTarget;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.reanimated.NativeProxy;
import expo.modules.notifications.service.NotificationsService;
import expo.modules.video.VideoView;
import io.github.expo.modules.v2.converters.EnumConverter;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class i1 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ i1(ni4 ni4Var, mi4 mi4Var) {
        this.x = 13;
        this.y = ni4Var;
    }

    public final Object invoke(Object obj) throws Exception {
        Throwable th;
        j86 j86Var;
        int i = this.x;
        Object obj2 = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return obj == ((d3) obj2) ? "(this Collection)" : String.valueOf(obj);
            case NotificationsService.ERROR_CODE /* 1 */:
                pe3 pe3Var = (pe3) obj2;
                md3 md3Var = (md3) obj;
                md3Var.getClass();
                pe3Var.L(md3Var, (String) gl0.J0(pe3Var.a));
                return Unit.INSTANCE;
            case 2:
                String str = (String) obj;
                str.getClass();
                String str2 = (String) ((LinkedHashMap) obj2).get(str);
                if (str2 == null) {
                    str2 = "";
                }
                return bv0.i(str, ":", str2);
            case 3:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                ((Function2) ((ki3) obj2)).invoke(objArr[0], objArr[1]);
                return Unit.INSTANCE;
            case 4:
                int i2 = CropImageActivity.d0;
                ((mw4) obj).getClass();
                ((CropImageActivity) obj2).v();
                return Unit.INSTANCE;
            case 5:
                lo3 lo3Var = (lo3) obj;
                lo3Var.getClass();
                hz6 hz6Var = ((nr1) obj2).r;
                hz6Var.getClass();
                hz6Var.K = lo3Var;
                return Unit.INSTANCE;
            case 6:
                return EnumConverter.a((EnumConverter) obj2, obj);
            case 7:
                ((qv5) obj2).cancel();
                return Unit.INSTANCE;
            case 8:
                ((cj2) obj2).t(new kp7(((Double) obj).doubleValue()));
                return Unit.INSTANCE;
            case 9:
                g32 g32Var = (g32) obj2;
                sn7 sn7Var = (sn7) obj;
                sn7Var.getClass();
                tn7 tn7Var = sn7Var.c;
                ko8 ko8Var = tn7Var != null ? tn7Var.d : null;
                if (ko8Var != null) {
                    if ((ko8Var instanceof qn7) || (ko8Var instanceof pn7)) {
                        return new ku3(false);
                    }
                    c82.b();
                    return null;
                }
                un7 un7Var = sn7Var.b;
                if (un7Var == null) {
                    return new ku3(false);
                }
                mn7 mn7Var = un7Var.d;
                zu4 zu4Var = g32Var.G;
                rn7 rn7VarD = mn7Var.d();
                rn7 rn7Var = g32Var.H;
                q46 q46Var = sn7Var.a;
                return new ku3(zu4Var.m(rn7VarD, rn7Var, q46Var != null ? q46Var.a() : null));
            case 10:
                int iIntValue = ((Integer) obj).intValue();
                p30 p30Var = ((je2) obj2).i;
                wj3 wj3Var = je2.j[0];
                p30Var.getClass();
                wj3Var.getClass();
                me2 me2Var = (me2) ((bv4) p30Var).a;
                if (me2Var != null) {
                    ((EventDispatcher) ((kx) me2Var).c).e(new om1(t73.r((ReactContext) ((kx) me2Var).b), ((kx) me2Var).a, iIntValue, 1));
                }
                return Unit.INSTANCE;
            case 11:
                int i3 = 1;
                ur2 ur2Var = (ur2) obj2;
                ii4 ii4Var = (ii4) obj;
                da5 da5Var = ur2.c;
                Map mapA = ii4Var.a();
                LinkedHashMap linkedHashMap = ii4Var.a;
                long j = 0;
                for (Map.Entry entry : mapA.entrySet()) {
                    if (entry.getValue() instanceof Set) {
                        da5 da5Var2 = (da5) entry.getKey();
                        Set set = (Set) entry.getValue();
                        String strB = ur2Var.b(System.currentTimeMillis());
                        if (set.contains(strB)) {
                            Object[] objArr2 = {strB};
                            HashSet hashSet = new HashSet(i3);
                            Object obj3 = objArr2[0];
                            Objects.requireNonNull(obj3);
                            if (!hashSet.add(obj3)) {
                                p70.s(pa3.h(obj3, "duplicate element: "));
                                return null;
                            }
                            ii4Var.c(da5Var2, Collections.unmodifiableSet(hashSet));
                            j++;
                        } else {
                            da5Var2.getClass();
                            ii4Var.b();
                            linkedHashMap.remove(da5Var2);
                        }
                    }
                    i3 = 1;
                }
                if (j != 0) {
                    ii4Var.c(da5Var, Long.valueOf(j));
                    return null;
                }
                da5Var.getClass();
                ii4Var.b();
                linkedHashMap.remove(da5Var);
                return null;
            case 12:
                return MountItemDispatcher.a((MountItemDispatcher) obj2, (DispatchCommandMountItem) obj);
            case 13:
                ((ni4) obj2).i(null);
                return Unit.INSTANCE;
            case 14:
                return NativeAnimatedModule.a((HashSet) obj2, (ReadableArrayBuilder) obj);
            case 15:
                return NativeProxy.f((NativeProxy) obj2, (pj2) obj);
            case 16:
                Boolean bool = (Boolean) ((Function1) obj).invoke((u46) obj2);
                bool.getClass();
                return bool;
            case 17:
                uk4 uk4Var = (uk4) obj2;
                uk4 uk4Var2 = (uk4) obj;
                TypeDescriptor.Parametrized parametrized = uk4.d;
                uk4Var2.getClass();
                return Boolean.valueOf(uk4Var2 == uk4Var);
            case 18:
                WeakReference weakReference = (WeakReference) obj;
                weakReference.getClass();
                return Boolean.valueOf(!t73.d(weakReference.get(), (VideoView) obj2));
            case 19:
                pj6 pj6Var = (pj6) obj2;
                int iIntValue2 = ((Integer) obj).intValue();
                return pj6Var.e(iIntValue2) + ": " + pj6Var.g(iIntValue2).a();
            case 20:
                bn5 bn5Var = (bn5) obj2;
                return ((cn5) obj).a(bn5Var.f, bn5Var.getReactHost());
            case 21:
                ReactHostImpl reactHostImpl = (ReactHostImpl) obj2;
                o77 o77Var = (o77) obj;
                AtomicInteger atomicInteger = ReactHostImpl.y;
                o77Var.getClass();
                if (o77Var.f()) {
                    reactHostImpl.e.execute(new j03(reactHostImpl, 29, o77Var));
                    return Unit.INSTANCE;
                }
                Object objD = o77Var.d();
                if (objD == null) {
                    a66.m("Required value was null.");
                    return null;
                }
                hp5 hp5Var = (hp5) objD;
                k50 k50Var = hp5Var.b;
                boolean z = hp5Var.c;
                d68 d68Var = reactHostImpl.o;
                LifecycleState lifecycleState = (LifecycleState) d68Var.z;
                fa2 fa2Var = (fa2) d68Var.y;
                LifecycleState lifecycleState2 = LifecycleState.z;
                boolean z2 = lifecycleState == lifecycleState2;
                if (!z || z2) {
                    Activity activityB = reactHostImpl.b();
                    if (((LifecycleState) d68Var.z) == lifecycleState2) {
                        fa2Var.i("ReactContext.onHostResume()", null);
                        k50Var.onHostResume(activityB);
                    }
                } else {
                    Activity activityB2 = reactHostImpl.b();
                    if (((LifecycleState) d68Var.z) != lifecycleState2) {
                        fa2Var.i("ReactContext.onHostResume()", null);
                        k50Var.onHostResume(activityB2);
                        d68Var.z = lifecycleState2;
                    }
                }
                reactHostImpl.n.i("getOrCreateReactInstanceTask()", "Executing ReactInstanceEventListeners");
                Iterator it = reactHostImpl.r.iterator();
                while (it.hasNext()) {
                    ((vp5) it.next()).a(k50Var);
                }
                return Unit.INSTANCE;
            case 22:
                FrameTimingSequence frameTimingSequence = (FrameTimingSequence) obj;
                AtomicInteger atomicInteger2 = ReactHostImpl.y;
                frameTimingSequence.getClass();
                ((ReactHostInspectorTarget) obj2).recordFrameTimings(frameTimingSequence);
                return Unit.INSTANCE;
            case 23:
                ti2 ti2Var = (ti2) obj;
                ti2Var.getClass();
                ((de1) obj2).h = ti2Var;
                return Unit.INSTANCE;
            case 24:
                h41 h41Var = (h41) obj;
                h41Var.getClass();
                return ((e66) obj2).g(h41Var);
            case 25:
                ((w76) obj).getClass();
                return ((gf4) obj2).invoke();
            case 26:
                return ch6.i((ch6) obj2, (gz0) obj);
            case 27:
                obj.getClass();
                return ((pj2) obj2).invoke();
            case 28:
                mk6 mk6Var = (mk6) obj2;
                w76 w76Var = (w76) obj;
                w76Var.getClass();
                j86 j86VarB0 = w76Var.B0("SELECT * FROM sessions WHERE isActive = 0 ORDER BY startTimestamp DESC");
                try {
                    int iN = qs5.n(j86VarB0, "id");
                    int iN2 = qs5.n(j86VarB0, "startTimestamp");
                    int iN3 = qs5.n(j86VarB0, "endTimestamp");
                    int iN4 = qs5.n(j86VarB0, "isActive");
                    int iN5 = qs5.n(j86VarB0, "environment");
                    int iN6 = qs5.n(j86VarB0, "appName");
                    int iN7 = qs5.n(j86VarB0, "appIdentifier");
                    int iN8 = qs5.n(j86VarB0, "appVersion");
                    int iN9 = qs5.n(j86VarB0, "appBuildNumber");
                    int iN10 = qs5.n(j86VarB0, "appUpdateId");
                    int iN11 = qs5.n(j86VarB0, "appUpdateRuntimeVersion");
                    int iN12 = qs5.n(j86VarB0, "appUpdateRequestHeaders");
                    int iN13 = qs5.n(j86VarB0, "appEasBuildId");
                    int iN14 = qs5.n(j86VarB0, "deviceOs");
                    int iN15 = qs5.n(j86VarB0, "deviceOsVersion");
                    int iN16 = qs5.n(j86VarB0, "deviceModel");
                    int iN17 = qs5.n(j86VarB0, "deviceName");
                    int iN18 = qs5.n(j86VarB0, "expoSdkVersion");
                    int iN19 = qs5.n(j86VarB0, "reactNativeVersion");
                    int iN20 = qs5.n(j86VarB0, "clientVersion");
                    int iN21 = qs5.n(j86VarB0, "languageTag");
                    int i4 = iN12;
                    ok okVar = new ok(0);
                    int i5 = iN11;
                    ok okVar2 = new ok(0);
                    int i6 = iN10;
                    ok okVar3 = new ok(0);
                    while (j86VarB0.v0()) {
                        String strD0 = j86VarB0.d0(iN);
                        if (!okVar.containsKey(strD0)) {
                            okVar.put(strD0, new ArrayList());
                        }
                        String strD1 = j86VarB0.d0(iN);
                        if (!okVar2.containsKey(strD1)) {
                            okVar2.put(strD1, new ArrayList());
                        }
                        String strD2 = j86VarB0.d0(iN);
                        if (!okVar3.containsKey(strD2)) {
                            okVar3.put(strD2, new ArrayList());
                        }
                        iN9 = iN9;
                    }
                    int i7 = iN9;
                    j86VarB0.reset();
                    mk6Var.c(w76Var, okVar);
                    mk6Var.b(w76Var, okVar2);
                    mk6Var.a(w76Var, okVar3);
                    ArrayList arrayList = new ArrayList();
                    while (j86VarB0.v0()) {
                        String strD3 = j86VarB0.d0(iN);
                        String strD4 = j86VarB0.d0(iN2);
                        String strD5 = j86VarB0.isNull(iN3) ? null : j86VarB0.d0(iN3);
                        int i8 = iN3;
                        boolean z3 = ((int) j86VarB0.getLong(iN4)) != 0;
                        String strD6 = j86VarB0.isNull(iN5) ? null : j86VarB0.d0(iN5);
                        String strD7 = j86VarB0.isNull(iN6) ? null : j86VarB0.d0(iN6);
                        String strD8 = j86VarB0.isNull(iN7) ? null : j86VarB0.d0(iN7);
                        String strD9 = j86VarB0.isNull(iN8) ? null : j86VarB0.d0(iN8);
                        int i9 = i7;
                        String strD10 = j86VarB0.isNull(i9) ? null : j86VarB0.d0(i9);
                        int i10 = i6;
                        String strD11 = j86VarB0.isNull(i10) ? null : j86VarB0.d0(i10);
                        int i11 = i5;
                        String strD12 = j86VarB0.isNull(i11) ? null : j86VarB0.d0(i11);
                        String strD13 = j86VarB0.isNull(i4) ? null : j86VarB0.d0(i4);
                        int i12 = i4;
                        int i13 = iN13;
                        String strD14 = j86VarB0.isNull(i13) ? null : j86VarB0.d0(i13);
                        iN13 = i13;
                        int i14 = iN14;
                        String strD15 = j86VarB0.isNull(i14) ? null : j86VarB0.d0(i14);
                        iN14 = i14;
                        int i15 = iN15;
                        String strD16 = j86VarB0.isNull(i15) ? null : j86VarB0.d0(i15);
                        iN15 = i15;
                        int i16 = iN16;
                        String strD17 = j86VarB0.isNull(i16) ? null : j86VarB0.d0(i16);
                        iN16 = i16;
                        int i17 = iN17;
                        String strD18 = j86VarB0.isNull(i17) ? null : j86VarB0.d0(i17);
                        iN17 = i17;
                        int i18 = iN18;
                        String strD19 = j86VarB0.isNull(i18) ? null : j86VarB0.d0(i18);
                        iN18 = i18;
                        int i19 = iN19;
                        String strD20 = j86VarB0.isNull(i19) ? null : j86VarB0.d0(i19);
                        iN19 = i19;
                        int i20 = iN20;
                        String strD21 = j86VarB0.isNull(i20) ? null : j86VarB0.d0(i20);
                        iN20 = i20;
                        int i21 = iN21;
                        ik6 ik6Var = new ik6(strD3, strD4, strD5, z3, strD6, strD7, strD8, strD9, strD10, strD11, strD12, strD13, strD14, strD15, strD16, strD17, strD18, strD19, strD20, strD21, j86VarB0.isNull(i21) ? null : j86VarB0.d0(i21));
                        iN21 = i21;
                        Object objS = x14.S(okVar, j86VarB0.d0(iN));
                        objS.getClass();
                        List list = (List) objS;
                        ok okVar4 = okVar;
                        Object objS2 = x14.S(okVar2, j86VarB0.d0(iN));
                        objS2.getClass();
                        List list2 = (List) objS2;
                        ok okVar5 = okVar2;
                        Object objS3 = x14.S(okVar3, j86VarB0.d0(iN));
                        objS3.getClass();
                        j86Var = j86VarB0;
                        try {
                            arrayList.add(new dl6(ik6Var, list, list2, (List) objS3));
                            i6 = i10;
                            iN3 = i8;
                            okVar = okVar4;
                            okVar2 = okVar5;
                            j86VarB0 = j86Var;
                            i7 = i9;
                            iN2 = iN2;
                            i4 = i12;
                            i5 = i11;
                        } catch (Throwable th2) {
                            th = th2;
                            j86Var.close();
                            throw th;
                        }
                        break;
                    }
                    j86VarB0.close();
                    return arrayList;
                } catch (Throwable th3) {
                    th = th3;
                    j86Var = j86VarB0;
                }
                break;
            default:
                return Float.valueOf(((po6) obj2).b().getHeight());
        }
    }

    public /* synthetic */ i1(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }
}
