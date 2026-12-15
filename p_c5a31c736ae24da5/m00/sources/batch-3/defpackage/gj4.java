package defpackage;

import android.util.SparseArray;
import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gj4 extends fj4 {
    public final /* synthetic */ int b = 0;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public gj4(int i, String str, ReadableMap readableMap) {
        this.c = i;
        this.d = str;
        this.e = readableMap;
    }

    @Override // defpackage.fj4
    public final void a(pj4 pj4Var) {
        int i = this.b;
        int i2 = this.c;
        Object obj = this.d;
        Object obj2 = this.e;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                pj4Var.getClass();
                pj4Var.a(i2, (String) obj, (ReadableMap) obj2);
                break;
            default:
                ReadableArray readableArray = (ReadableArray) obj2;
                pj4Var.getClass();
                SparseArray sparseArray = pj4Var.b;
                NativeAnimatedModule nativeAnimatedModule = (NativeAnimatedModule) obj;
                NativeAnimatedModule.access$getReactApplicationContextIfActiveOrWarn(nativeAnimatedModule);
                int i3 = 0;
                while (i3 < i2) {
                    int i4 = i3 + 1;
                    int i5 = readableArray.getInt(i3);
                    cj4.x.getClass();
                    cj4[] cj4VarArrValues = cj4.y;
                    if (cj4VarArrValues == null) {
                        cj4VarArrValues = cj4.values();
                    }
                    if (cj4.y == null) {
                        cj4.y = cj4VarArrValues;
                    }
                    switch (cj4VarArrValues[i5 - 1].ordinal()) {
                        case NotificationsService.SUCCESS_CODE /* 0 */:
                            int i6 = i3 + 2;
                            int i7 = readableArray.getInt(i4);
                            i3 += 3;
                            ReadableMap map = readableArray.getMap(i6);
                            if (map == null) {
                                a66.m("Required value was null.");
                            } else {
                                pj4Var.d(i7, map);
                            }
                            break;
                        case NotificationsService.ERROR_CODE /* 1 */:
                            int i8 = i3 + 2;
                            int i9 = readableArray.getInt(i4);
                            i3 += 3;
                            ReadableMap map2 = readableArray.getMap(i8);
                            if (map2 == null) {
                                a66.m("Required value was null.");
                            } else {
                                pj4Var.u(i9, map2);
                            }
                            break;
                        case 2:
                            i3 += 2;
                            pj4Var.j(readableArray.getInt(i4), null);
                            break;
                        case 3:
                            i3 += 2;
                            int i10 = readableArray.getInt(i4);
                            pj4Var.q(i10, new aj4(nativeAnimatedModule, i10, 1));
                            break;
                        case 4:
                            i3 += 2;
                            pj4Var.t(readableArray.getInt(i4));
                            break;
                        case 5:
                            int i11 = i3 + 2;
                            i3 += 3;
                            pj4Var.c(readableArray.getInt(i4), readableArray.getInt(i11));
                            break;
                        case 6:
                            int i12 = i3 + 2;
                            i3 += 3;
                            pj4Var.f(readableArray.getInt(i4), readableArray.getInt(i12));
                            break;
                        case 7:
                            int i13 = readableArray.getInt(i4);
                            int i14 = i3 + 3;
                            int i15 = readableArray.getInt(i3 + 2);
                            i3 += 4;
                            ReadableMap map3 = readableArray.getMap(i14);
                            if (map3 == null) {
                                a66.m("Required value was null.");
                            } else {
                                pj4Var.p(i13, map3, null, i15);
                            }
                            break;
                        case 8:
                            i3 += 2;
                            pj4Var.r(readableArray.getInt(i4));
                            break;
                        case 9:
                            int i16 = i3 + 2;
                            i3 += 3;
                            pj4Var.o(readableArray.getInt(i4), readableArray.getDouble(i16));
                            break;
                        case 10:
                            int i17 = i3 + 2;
                            i3 += 3;
                            pj4Var.n(readableArray.getInt(i4), readableArray.getDouble(i17));
                            break;
                        case 11:
                            i3 += 2;
                            pj4Var.h(readableArray.getInt(i4));
                            break;
                        case 12:
                            i3 += 2;
                            pj4Var.g(readableArray.getInt(i4));
                            break;
                        case 13:
                            int i18 = i3 + 2;
                            i3 += 3;
                            pj4Var.b(readableArray.getInt(i4), readableArray.getInt(i18));
                            break;
                        case 14:
                            int i19 = i3 + 2;
                            i3 += 3;
                            pj4Var.e(readableArray.getInt(i4), readableArray.getInt(i19));
                            break;
                        case 15:
                            i3 += 2;
                            rb rbVar = (rb) sparseArray.get(readableArray.getInt(i4));
                            if (rbVar != null && !(rbVar instanceof zd5)) {
                                jf4.p("Animated node connected to view [?] should be of type PropsAnimatedNode");
                            }
                            break;
                        case 16:
                            i3 += 2;
                            int i20 = readableArray.getInt(i4);
                            sparseArray.remove(i20);
                            pj4Var.d.remove(i20);
                            break;
                        case 17:
                            int i21 = readableArray.getInt(i4);
                            int i22 = i3 + 3;
                            String string = readableArray.getString(i3 + 2);
                            if (string == null) {
                                a66.m("Required value was null.");
                            } else {
                                i3 += 4;
                                ReadableMap map4 = readableArray.getMap(i22);
                                if (map4 == null) {
                                    a66.m("Required value was null.");
                                } else {
                                    pj4Var.a(i21, string, map4);
                                }
                            }
                            break;
                        case 18:
                            int i23 = readableArray.getInt(i4);
                            int i24 = i3 + 3;
                            String string2 = readableArray.getString(i3 + 2);
                            if (string2 == null) {
                                a66.m("Required value was null.");
                            } else {
                                i3 += 4;
                                pj4Var.l(i23, readableArray.getInt(i24), string2);
                            }
                            break;
                        case 19:
                        case 20:
                            i3 += 2;
                            break;
                        default:
                            c82.b();
                            break;
                    }
                }
                break;
        }
    }

    public gj4(NativeAnimatedModule nativeAnimatedModule, int i, ReadableArray readableArray) {
        this.d = nativeAnimatedModule;
        this.c = i;
        this.e = readableArray;
    }
}
