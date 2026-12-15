package defpackage;

import expo.modules.appmetrics.storage.JsDebugSession;
import expo.modules.appmetrics.storage.JsLogRecord;
import expo.modules.appmetrics.storage.JsMetric;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qi extends i47 implements dk2 {
    public final /* synthetic */ int x;
    public int y;
    public final /* synthetic */ wi z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qi(int i, wi wiVar, rt0 rt0Var) {
        super(3, rt0Var);
        this.x = i;
        this.z = wiVar;
    }

    public final Object g(Object obj, Object obj2, Object obj3) {
        int i = this.x;
        wi wiVar = this.z;
        rt0 rt0Var = (rt0) obj3;
        switch (i) {
            case 0:
                return new qi(0, wiVar, rt0Var).invokeSuspend(Unit.INSTANCE);
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return new qi(1, wiVar, rt0Var).invokeSuspend(Unit.INSTANCE);
            default:
                return new qi(2, wiVar, rt0Var).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object invokeSuspend(Object obj) {
        Object objY;
        Object objY2;
        int i = this.x;
        wi wiVar = this.z;
        ov0 ov0Var = ov0.x;
        switch (i) {
            case 0:
                int i2 = this.y;
                if (i2 == 0) {
                    tn2.C(obj);
                    sk6 sk6VarD = wiVar.d();
                    this.y = 1;
                    mk6 mk6VarZ = sk6VarD.b.z();
                    objY = g07.y(this, mk6VarZ.a, new i1(28, mk6VarZ), true, true);
                    if (objY == ov0Var) {
                        return ov0Var;
                    }
                } else {
                    if (i2 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                    objY = obj;
                }
                Iterable<dl6> iterable = (Iterable) objY;
                int i3 = 10;
                ArrayList arrayList = new ArrayList(il0.j0(iterable, 10));
                for (dl6 dl6Var : iterable) {
                    JsDebugSession.Companion.getClass();
                    dl6Var.getClass();
                    ik6 ik6Var = dl6Var.a;
                    String str = ik6Var.a;
                    String str2 = ik6Var.b;
                    String str3 = ik6Var.c;
                    List<zd4> list = dl6Var.b;
                    ArrayList arrayList2 = new ArrayList(il0.j0(list, i3));
                    for (zd4 zd4Var : list) {
                        JsMetric.Companion.getClass();
                        zd4Var.getClass();
                        arrayList2.add(new JsMetric(zd4Var.b, zd4Var.d, zd4Var.e, zd4Var.f, zd4Var.c, zd4Var.g, zd4Var.h, ve2.c(zd4Var.i)));
                    }
                    List<ex3> list2 = dl6Var.c;
                    ArrayList arrayList3 = new ArrayList(il0.j0(list2, 10));
                    for (ex3 ex3Var : list2) {
                        JsLogRecord.Companion.getClass();
                        ex3Var.getClass();
                        arrayList3.add(new JsLogRecord(ex3Var.c, ex3Var.d, ex3Var.e, ex3Var.f, ve2.c(ex3Var.g)));
                    }
                    ww0 ww0Var = (ww0) gl0.D0(dl6Var.d);
                    arrayList.add(new JsDebugSession(str, "main", str2, str3, arrayList2, arrayList3, ve2.c(ww0Var != null ? ww0Var.c : null)));
                    i3 = 10;
                }
                return arrayList;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                int i4 = this.y;
                if (i4 == 0) {
                    tn2.C(obj);
                    sk6 sk6VarD2 = wiVar.d();
                    this.y = 1;
                    objY2 = g07.y(this, sk6VarD2.b.w().a, new ul(13), true, false);
                    if (objY2 == ov0Var) {
                        return ov0Var;
                    }
                } else {
                    if (i4 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                    objY2 = obj;
                }
                ArrayList arrayList4 = new ArrayList();
                for (ww0 ww0Var2 : (Iterable) objY2) {
                    LinkedHashMap linkedHashMapJ = hm5.J(ww0Var2.c);
                    Map mapX = linkedHashMapJ != null ? x14.X(linkedHashMapJ, new Pair("sessionId", ww0Var2.b)) : null;
                    if (mapX != null) {
                        arrayList4.add(mapX);
                    }
                }
                return arrayList4;
            default:
                int i5 = this.y;
                if (i5 == 0) {
                    tn2.C(obj);
                    sk6 sk6VarD3 = wiVar.d();
                    this.y = 1;
                    if (sk6VarD3.c(this) == ov0Var) {
                        return ov0Var;
                    }
                } else {
                    if (i5 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
        }
    }
}
