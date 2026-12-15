package defpackage;

import android.graphics.drawable.Drawable;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.rnscreens.ScreenFragment;
import expo.modules.sqlite.SQLiteModule;
import expo.modules.sqlite.b;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class sw0 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ sw0(Object obj, int i, Object obj2) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c9 */
    public final Object invoke(Object obj) throws Exception {
        boolean z;
        long j;
        Drawable drawable;
        int i = this.x;
        Object obj2 = this.z;
        Object obj3 = this.y;
        switch (i) {
            case 0:
                w76 w76Var = (w76) obj;
                w76Var.getClass();
                ((vw0) obj3).b.U(w76Var, (ww0) obj2);
                return Unit.INSTANCE;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                ((pq2) obj3).x.removeCallbacks((e) obj2);
                return Unit.INSTANCE;
            case 2:
                String str = (String) obj2;
                ii4 ii4Var = (ii4) obj;
                ii4Var.c(ur2.d, str);
                ((ur2) obj3).d(ii4Var, str);
                return null;
            case 3:
                w76 w76Var2 = (w76) obj;
                w76Var2.getClass();
                ((uw3) obj3).b.V(w76Var2, (ArrayList) obj2);
                return Unit.INSTANCE;
            case 4:
                w76 w76Var3 = (w76) obj;
                w76Var3.getClass();
                ((ce4) obj3).b.V(w76Var3, (ArrayList) obj2);
                return Unit.INSTANCE;
            case 5:
                Function1 function1 = (Function1) obj2;
                u46 u46Var = (u46) obj;
                u46Var.getClass();
                if (((List) obj3).contains(u46Var)) {
                    function1.invoke(u46Var);
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 6:
                g16 g16Var = (g16) obj3;
                ql qlVar = (ql) obj2;
                Double d = (Double) obj;
                d.getClass();
                qlVar.getClass();
                ((ru3) g16Var).n.put(qlVar, d);
                g16Var.g();
                return Unit.INSTANCE;
            case 7:
                b bVar = (b) obj2;
                i41 i41Var = (i41) obj;
                TypeDescriptor.Parametrized parametrized = SQLiteModule.e;
                i41Var.getClass();
                return Boolean.valueOf(i41Var.a.equals((String) obj3) && i41Var.b.equals(bVar) && !bVar.b);
            case 8:
                jf6 jf6Var = (jf6) obj2;
                af6 af6Var = (af6) obj;
                af6Var.getClass();
                return Boolean.valueOf(!(af6Var == ((yx5) obj3).x || gl0.w0(jf6Var.F, af6Var)) || ((ScreenFragment) af6Var).e0().getActivityState() == ae6.x);
            case 9:
                w76 w76Var4 = (w76) obj;
                w76Var4.getClass();
                ((mk6) obj3).b.U(w76Var4, (ik6) obj2);
                return Unit.INSTANCE;
            case 10:
                List list = (List) obj2;
                w76 w76Var5 = (w76) obj;
                w76Var5.getClass();
                j86 j86VarB0 = w76Var5.B0((String) obj3);
                try {
                    Iterator it = list.iterator();
                    int i2 = 1;
                    while (it.hasNext()) {
                        j86VarB0.N(i2, (String) it.next());
                        i2++;
                    }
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
                    ArrayList arrayList = new ArrayList();
                    while (j86VarB0.v0()) {
                        String strD0 = j86VarB0.d0(iN);
                        String strD1 = j86VarB0.d0(iN2);
                        String strD2 = j86VarB0.isNull(iN3) ? null : j86VarB0.d0(iN3);
                        boolean z2 = ((int) j86VarB0.getLong(iN4)) != 0;
                        String strD3 = j86VarB0.isNull(iN5) ? null : j86VarB0.d0(iN5);
                        String strD4 = j86VarB0.isNull(iN6) ? null : j86VarB0.d0(iN6);
                        String strD5 = j86VarB0.isNull(iN7) ? null : j86VarB0.d0(iN7);
                        String strD6 = j86VarB0.isNull(iN8) ? null : j86VarB0.d0(iN8);
                        String strD7 = j86VarB0.isNull(iN9) ? null : j86VarB0.d0(iN9);
                        String strD8 = j86VarB0.isNull(iN10) ? null : j86VarB0.d0(iN10);
                        String strD9 = j86VarB0.isNull(iN11) ? null : j86VarB0.d0(iN11);
                        String strD10 = j86VarB0.isNull(iN12) ? null : j86VarB0.d0(iN12);
                        String strD11 = j86VarB0.isNull(iN13) ? null : j86VarB0.d0(iN13);
                        String strD12 = j86VarB0.isNull(iN14) ? null : j86VarB0.d0(iN14);
                        int i3 = iN15;
                        String strD13 = j86VarB0.isNull(i3) ? null : j86VarB0.d0(i3);
                        int i4 = iN16;
                        String strD14 = j86VarB0.isNull(i4) ? null : j86VarB0.d0(i4);
                        int i5 = iN;
                        int i6 = iN17;
                        String strD15 = j86VarB0.isNull(i6) ? null : j86VarB0.d0(i6);
                        iN17 = i6;
                        int i7 = iN18;
                        String strD16 = j86VarB0.isNull(i7) ? null : j86VarB0.d0(i7);
                        iN18 = i7;
                        int i8 = iN19;
                        String strD17 = j86VarB0.isNull(i8) ? null : j86VarB0.d0(i8);
                        iN19 = i8;
                        int i9 = iN20;
                        String strD18 = j86VarB0.isNull(i9) ? null : j86VarB0.d0(i9);
                        iN20 = i9;
                        int i10 = iN21;
                        iN21 = i10;
                        arrayList.add(new ik6(strD0, strD1, strD2, z2, strD3, strD4, strD5, strD6, strD7, strD8, strD9, strD10, strD11, strD12, strD13, strD14, strD15, strD16, strD17, strD18, j86VarB0.isNull(i10) ? null : j86VarB0.d0(i10)));
                        iN = i5;
                        iN15 = i3;
                        iN16 = i4;
                        iN2 = iN2;
                        iN3 = iN3;
                        break;
                    }
                    return arrayList;
                } finally {
                    j86VarB0.close();
                }
            case 11:
                ht6 ht6Var = (ht6) obj2;
                w76 w76Var6 = (w76) obj;
                w76Var6.getClass();
                uw0 uw0Var = ((kt6) obj3).b;
                if (ht6Var == null) {
                    j = -1;
                } else {
                    j86 j86VarB1 = w76Var6.B0("INSERT OR ABORT INTO `spans` (`id`,`sessionId`,`traceId`,`spanId`,`parentSpanId`,`name`,`kind`,`startTimestampMs`,`endTimestampMs`,`statusCode`,`statusMessage`,`attributes`,`events`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)");
                    try {
                        uw0Var.p(j86VarB1, ht6Var);
                        j86VarB1.v0();
                        j93.e(j86VarB1, null);
                        j86 j86VarB2 = w76Var6.B0("SELECT changes()");
                        try {
                            j86VarB2.v0();
                            int i11 = (int) j86VarB2.getLong(0);
                            j93.e(j86VarB2, null);
                            if (i11 == 0) {
                                j = -1;
                            } else {
                                j86 j86VarB3 = w76Var6.B0("SELECT last_insert_rowid()");
                                try {
                                    j86VarB3.v0();
                                    long j2 = j86VarB3.getLong(0);
                                    j93.e(j86VarB3, null);
                                    j = j2;
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        j93.e(j86VarB3, th);
                                        throw th2;
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                j93.e(j86VarB2, th3);
                                throw th4;
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            j93.e(j86VarB1, th5);
                            throw th6;
                        }
                    }
                }
                return Long.valueOf(j);
            case 12:
                qw6 qw6Var = (qw6) obj3;
                String str2 = (String) obj2;
                ly2 ly2Var = (ly2) obj;
                ly2Var.getClass();
                if (ly2Var.equals(ky2.a)) {
                    drawable = (Drawable) qw6Var.V.get(str2);
                } else {
                    if (!(ly2Var instanceof jy2)) {
                        c82.b();
                        return null;
                    }
                    Map map = qw6Var.V;
                    drawable = ((jy2) ly2Var).a;
                    qw6Var.V = x14.X(map, new Pair(str2, drawable));
                }
                fx6 toolbarMenu = qw6Var.getToolbarMenu();
                toolbarMenu.getClass();
                str2.getClass();
                List list2 = toolbarMenu.b;
                List listB = fx6.b(list2, str2, drawable);
                fx6 fx6VarA = listB != list2 ? fx6.a(toolbarMenu, listB) : toolbarMenu;
                if (fx6VarA != toolbarMenu) {
                    qw6Var.setToolbarMenu$react_native_screens_release(fx6VarA);
                    if (!qw6Var.g0) {
                        qw6Var.k();
                    }
                }
                return Unit.INSTANCE;
            default:
                q67 q67Var = (q67) obj3;
                m67 m67Var = (m67) obj;
                m67Var.getClass();
                q67Var.getClass();
                n67 eventEmitter$react_native_screens_release = m67Var.getEventEmitter$react_native_screens_release();
                eventEmitter$react_native_screens_release.getClass();
                ((EventDispatcher) ((kx) eventEmitter$react_native_screens_release).c).e(new p53(t73.r((ReactContext) ((kx) eventEmitter$react_native_screens_release).b), ((kx) eventEmitter$react_native_screens_release).a, q67Var, (String) obj2));
                return Unit.INSTANCE;
        }
    }
}
