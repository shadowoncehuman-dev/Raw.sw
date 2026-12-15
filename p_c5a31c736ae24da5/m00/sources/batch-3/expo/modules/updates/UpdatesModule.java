package expo.modules.updates;

import android.net.Uri;
import android.os.Trace;
import com.facebook.react.bridge.ReactApplicationContext;
import defpackage.f47;
import defpackage.fv1;
import defpackage.fz;
import defpackage.gy2;
import defpackage.h56;
import defpackage.ih7;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.notifications.service.NotificationsService;
import expo.modules.updates.reloadscreen.ReloadScreenOptions;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lexpo/modules/updates/UpdatesModule;", "Lhf4;", "Lgy2;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "UpdatesConfigurationOverrideParam", "expo-updates_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class UpdatesModule extends hf4 implements gy2 {
    public final ReactApplicationContext a() {
        ReactApplicationContext reactApplicationContextF = getAppContext().b.f();
        if (reactApplicationContextF != null) {
            return reactApplicationContextF;
        }
        of7.o();
        return null;
    }

    public final mf4 definition() {
        Object z46Var;
        Object z46Var2;
        Object z46Var3;
        Object z46Var4;
        Object z46Var5;
        Object obj;
        Object z46Var6;
        String str;
        im imVar;
        j30 j30Var;
        Object z46Var7;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", UpdatesModule.class);
        try {
            lf4 lf4Var = new lf4(this, false);
            LinkedHashMap linkedHashMap = ((ru4) lf4Var).f;
            LinkedHashMap linkedHashMap2 = ((ru4) lf4Var).d;
            ih7 ih7Var = ((ru4) lf4Var).a;
            lf4Var.l = "ExpoUpdates";
            lf4Var.b(new String[]{"Expo.nativeUpdatesStateChangeEvent"});
            ((ru4) lf4Var).b = new ko7(this, 0);
            lf4Var.c("Expo.nativeUpdatesStateChangeEvent", new ko7(this, 1));
            lf4Var.d("Expo.nativeUpdatesStateChangeEvent", iu6.B);
            LinkedHashMap linkedHashMap3 = lf4Var.n;
            fv1 fv1Var = fv1.y;
            linkedHashMap3.put(fv1Var, new fz(fv1Var, new oo7(0)));
            em emVarA = lf4Var.a("reload");
            String str2 = emVarA.a;
            ih7 ih7Var2 = emVarA.b;
            Map map = od.a;
            kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(ReloadScreenOptions.class), Boolean.TRUE));
            if (kdVar == null) {
                try {
                    z46Var = new lh7(q40.H(kz4.a(ReloadScreenOptions.class, true, x06.a)), iu6.D);
                } catch (Throwable th) {
                    z46Var = new z46(th);
                }
                if (z46Var instanceof z46) {
                    z46Var = null;
                }
                lh7 lh7VarG = (lh7) z46Var;
                if (lh7VarG == null) {
                    lh7VarG = x78.G(iz5.b(ReloadScreenOptions.class));
                }
                kdVar = new kd(lh7VarG, ih7Var2);
            }
            emVarA.c = new f47(str2, new kd[]{kdVar}, new ui(3, null, 18));
            em emVarA2 = lf4Var.a("checkForUpdateAsync");
            emVarA2.c = new f47(emVarA2.a, new kd[0], new no7(3, null, 0));
            em emVarA3 = lf4Var.a("fetchUpdateAsync");
            emVarA3.c = new f47(emVarA3.a, new kd[0], new no7(3, null, 1));
            em emVarA4 = lf4Var.a("getExtraParamsAsync");
            emVarA4.c = new f47(emVarA4.a, new kd[0], new mo7(null, this, 1));
            em emVarA5 = lf4Var.a("setExtraParamAsync");
            String str3 = emVarA5.a;
            ih7 ih7Var3 = emVarA5.b;
            Map map2 = od.a;
            kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            if (kdVar2 == null) {
                try {
                    z46Var2 = new lh7(q40.H(kz4.i), iu6.E);
                } catch (Throwable th2) {
                    z46Var2 = new z46(th2);
                }
                if (z46Var2 instanceof z46) {
                    z46Var2 = null;
                }
                lh7 lh7VarG2 = (lh7) z46Var2;
                if (lh7VarG2 == null) {
                    lh7VarG2 = x78.G(iz5.d(String.class));
                }
                kdVar2 = new kd(lh7VarG2, ih7Var3);
            }
            kd kdVar3 = kdVar2;
            Map map3 = od.a;
            kd kdVar4 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.TRUE));
            if (kdVar4 == null) {
                try {
                    z46Var3 = new lh7(q40.H(kz4.j), iu6.F);
                } catch (Throwable th3) {
                    z46Var3 = new z46(th3);
                }
                if (z46Var3 instanceof z46) {
                    z46Var3 = null;
                }
                lh7 lh7VarG3 = (lh7) z46Var3;
                if (lh7VarG3 == null) {
                    lh7VarG3 = x78.G(iz5.b(String.class));
                }
                kdVar4 = new kd(lh7VarG3, ih7Var3);
            }
            emVarA5.c = new f47(str3, new kd[]{kdVar3, kdVar4}, new lo7(null, this, 1));
            em emVarA6 = lf4Var.a("readLogEntriesAsync");
            String str4 = emVarA6.a;
            ih7 ih7Var4 = emVarA6.b;
            Map map4 = od.a;
            kd kdVar5 = (kd) od.a.get(new Pair(iz5.a.b(Long.class), Boolean.FALSE));
            if (kdVar5 == null) {
                try {
                    z46Var4 = new lh7(q40.H(kz4.c), iu6.G);
                } catch (Throwable th4) {
                    z46Var4 = new z46(th4);
                }
                if (z46Var4 instanceof z46) {
                    z46Var4 = null;
                }
                lh7 lh7VarG4 = (lh7) z46Var4;
                if (lh7VarG4 == null) {
                    lh7VarG4 = x78.G(iz5.d(Long.TYPE));
                }
                kdVar5 = new kd(lh7VarG4, ih7Var4);
            }
            emVarA6.c = new f47(str4, new kd[]{kdVar5}, new lo7(null, this, 0));
            em emVarA7 = lf4Var.a("clearLogEntriesAsync");
            emVarA7.c = new f47(emVarA7.a, new kd[0], new mo7(null, this, 0));
            Map map5 = od.a;
            kd kdVar6 = (kd) od.a.get(new Pair(iz5.a.b(UpdatesConfigurationOverrideParam.class), Boolean.TRUE));
            if (kdVar6 == null) {
                try {
                    z46Var5 = new lh7(q40.H(kz4.a(UpdatesConfigurationOverrideParam.class, true, a.a)), iu6.H);
                } catch (Throwable th5) {
                    z46Var5 = new z46(th5);
                }
                if (z46Var5 instanceof z46) {
                    z46Var5 = null;
                }
                lh7 lh7VarG5 = (lh7) z46Var5;
                if (lh7VarG5 == null) {
                    lh7VarG5 = x78.G(iz5.b(UpdatesConfigurationOverrideParam.class));
                }
                kdVar6 = new kd(lh7VarG5, ih7Var);
            }
            kd[] kdVarArr = {kdVar6};
            LinkedHashMap linkedHashMap4 = j56.a;
            h56 h56Var = (h56) linkedHashMap4.get(Unit.class);
            if (h56Var == null) {
                x93 x93VarS = un2.s(Unit.class);
                if (x93VarS == null) {
                    x93VarS = un2.w(Unit.class, null);
                }
                h56 h56Var2 = new h56(x93VarS);
                linkedHashMap4.put(Unit.class, h56Var2);
                h56Var = h56Var2;
            }
            linkedHashMap2.put("setUpdateURLAndRequestHeadersOverride", new u47("setUpdateURLAndRequestHeadersOverride", kdVarArr, h56Var, new c72(25)));
            Map map6 = od.a;
            kd kdVar7 = (kd) od.a.get(new Pair(iz5.a.b(Map.class), Boolean.TRUE));
            if (kdVar7 == null) {
                try {
                    fz4 fz4Var = kz4.i;
                    z46Var7 = new lh7(q40.H(kz4.b(Map.class, true, Arrays.asList(fz4Var, fz4Var))), iu6.I);
                } catch (Throwable th6) {
                    z46Var7 = new z46(th6);
                }
                if (z46Var7 instanceof z46) {
                    z46Var7 = null;
                }
                lh7 lh7VarG6 = (lh7) z46Var7;
                if (lh7VarG6 == null) {
                    lk3 lk3Var = lk3.c;
                    lh7VarG6 = x78.G(iz5.c(Map.class, ek8.s(iz5.d(String.class)), ek8.s(iz5.d(String.class))));
                }
                kdVar7 = new kd(lh7VarG6, ih7Var);
            }
            kd[] kdVarArr2 = {kdVar7};
            LinkedHashMap linkedHashMap5 = j56.a;
            h56 h56Var3 = (h56) linkedHashMap5.get(Unit.class);
            if (h56Var3 != null) {
                obj = null;
            } else {
                x93 x93VarS2 = un2.s(Unit.class);
                if (x93VarS2 == null) {
                    obj = null;
                    x93VarS2 = un2.w(Unit.class, null);
                } else {
                    obj = null;
                }
                h56 h56Var4 = new h56(x93VarS2);
                linkedHashMap5.put(Unit.class, h56Var4);
                h56Var3 = h56Var4;
            }
            linkedHashMap2.put("setUpdateRequestHeadersOverride", new u47("setUpdateRequestHeadersOverride", kdVarArr2, h56Var3, new c72(26)));
            String str5 = "showReloadScreen";
            if (ReloadScreenOptions.class.equals(cd5.class)) {
                imVar = new im("showReloadScreen", new kd[0], new ru7(13), 0);
            } else {
                Map map7 = od.a;
                kd kdVar8 = (kd) od.a.get(new Pair(iz5.a.b(ReloadScreenOptions.class), Boolean.TRUE));
                if (kdVar8 == null) {
                    try {
                        z46Var6 = new lh7(q40.H(kz4.a(ReloadScreenOptions.class, true, x06.a)), iu6.C);
                    } catch (Throwable th7) {
                        z46Var6 = new z46(th7);
                    }
                    lh7 lh7VarG7 = (lh7) (z46Var6 instanceof z46 ? obj : z46Var6);
                    if (lh7VarG7 == null) {
                        lh7VarG7 = x78.G(iz5.b(ReloadScreenOptions.class));
                    }
                    kdVar8 = new kd(lh7VarG7, ih7Var);
                }
                kd[] kdVarArr3 = {kdVar8};
                c72 c72Var = new c72(23);
                if (Unit.class.equals(Integer.TYPE)) {
                    str = "showReloadScreen";
                    j30Var = new j30(str, kdVarArr3, c72Var, false, 3);
                    imVar = j30Var;
                    str5 = str;
                } else {
                    str = "showReloadScreen";
                    if (Unit.class.equals(Boolean.TYPE)) {
                        j30Var = new j30(str, kdVarArr3, c72Var, false, 0);
                        imVar = j30Var;
                        str5 = str;
                    } else if (Unit.class.equals(Double.TYPE)) {
                        j30Var = new j30(str, kdVarArr3, c72Var, false, 1);
                        imVar = j30Var;
                        str5 = str;
                    } else if (Unit.class.equals(Float.TYPE)) {
                        j30Var = new j30(str, kdVarArr3, c72Var, false, 2);
                        imVar = j30Var;
                        str5 = str;
                    } else if (Unit.class.equals(String.class)) {
                        str5 = str;
                        imVar = new j30(str, kdVarArr3, c72Var, false, 4);
                    } else {
                        str5 = str;
                        imVar = new im(str5, kdVarArr3, c72Var, 1);
                    }
                }
            }
            linkedHashMap.put(str5, imVar);
            rh5 rh5Var = rh5.x;
            imVar.g = rh5Var;
            im imVar2 = new im("hideReloadScreen", new kd[0], new c72(24), 1);
            linkedHashMap.put("hideReloadScreen", imVar2);
            imVar2.g = rh5Var;
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th8) {
            Trace.endSection();
            throw th8;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0081\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001'B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u001c\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J0\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010 \u0012\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u0011R,\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010$\u0012\u0004\b&\u0010#\u001a\u0004\b%\u0010\u0013¨\u0006("}, d2 = {"Lexpo/modules/updates/UpdatesModule$UpdatesConfigurationOverrideParam;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "Landroid/net/Uri;", "updateUrl", "", "", "requestHeaders", "<init>", "(Landroid/net/Uri;Ljava/util/Map;)V", "Lco7;", "toUpdatesConfigurationOverride",
        "()Lco7;", "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()Landroid/net/Uri;", "component2", "()Ljava/util/Map;", "copy", "(Landroid/net/Uri;Ljava/util/Map;)Lexpo/modules/updates/UpdatesModule$UpdatesConfigurationOverrideParam;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/net/Uri;", "getUpdateUrl", "getUpdateUrl$annotations", "()V", "Ljava/util/Map;", "getRequestHeaders", "getRequestHeaders$annotations", "expo/modules/updates/a", "expo-updates_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
    public static final /* data */ class UpdatesConfigurationOverrideParam implements Record, az4 {
        public Map<String, String> requestHeaders;
        public Uri updateUrl;

        public UpdatesConfigurationOverrideParam(Uri uri, Map<String, String> map) {
            uri.getClass();
            map.getClass();
            this.updateUrl = uri;
            this.requestHeaders = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UpdatesConfigurationOverrideParam copy$default(UpdatesConfigurationOverrideParam updatesConfigurationOverrideParam, Uri uri, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                uri = updatesConfigurationOverrideParam.updateUrl;
            }
            if ((i & 2) != 0) {
                map = updatesConfigurationOverrideParam.requestHeaders;
            }
            return updatesConfigurationOverrideParam.copy(uri, map);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Uri getUpdateUrl() {
            return this.updateUrl;
        }

        public final Map<String, String> component2() {
            return this.requestHeaders;
        }

        public final UpdatesConfigurationOverrideParam copy(Uri updateUrl, Map<String, String> requestHeaders) {
            updateUrl.getClass();
            requestHeaders.getClass();
            return new UpdatesConfigurationOverrideParam(updateUrl, requestHeaders);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdatesConfigurationOverrideParam)) {
                return false;
            }
            UpdatesConfigurationOverrideParam updatesConfigurationOverrideParam = (UpdatesConfigurationOverrideParam) other;
            return t73.d(this.updateUrl, updatesConfigurationOverrideParam.updateUrl) && t73.d(this.requestHeaders, updatesConfigurationOverrideParam.requestHeaders);
        }

        public zy4 getIntrospectionData() {
            return a.a;
        }

        public final Map<String, String> getRequestHeaders() {
            return this.requestHeaders;
        }

        public final Uri getUpdateUrl() {
            return this.updateUrl;
        }

        public int hashCode() {
            return this.requestHeaders.hashCode() + (this.updateUrl.hashCode() * 31);
        }

        public String toString() {
            return "UpdatesConfigurationOverrideParam(updateUrl=" + this.updateUrl + ", requestHeaders=" + this.requestHeaders + ")";
        }

        public final co7 toUpdatesConfigurationOverride() {
            return new co7(this.updateUrl, this.requestHeaders);
        }

        @Field
        public static /* synthetic */ void getRequestHeaders$annotations() {
        }

        @Field
        public static /* synthetic */ void getUpdateUrl$annotations() {
        }
    }
}
