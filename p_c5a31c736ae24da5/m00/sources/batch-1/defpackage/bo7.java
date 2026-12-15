package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bo7 {
    public static final /* synthetic */ int u = 0;
    public final String a;
    public final Uri b;
    public final Uri c;
    public final String d;
    public final int e;
    public final ao7 f;
    public final boolean g;
    public final boolean h;
    public final Map i;
    public final Map j;
    public final String k;
    public final Map l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final int r;
    public final boolean s;
    public final z47 t;

    /* JADX WARN: Code duplicated, block: B:159:0x038b */
    /* JADX WARN: Code duplicated, block: B:177:0x03fc */
    /* JADX WARN: Code duplicated, block: B:195:0x046b */
    /* JADX WARN: Code duplicated, block: B:213:0x04d8 */
    /* JADX WARN: Code duplicated, block: B:232:0x0547 */
    /* JADX WARN: Code duplicated, block: B:37:0x00ab */
    /* JADX WARN: Code duplicated, block: B:44:0x00c2 */
    /* JADX WARN: Code duplicated, block: B:6:0x0026 */
    /* JADX WARN: Multi-variable type inference failed */
    public bo7(Context context, boolean z, co7 co7Var) throws Throwable {
        String strI;
        Throwable th;
        Integer numValueOf;
        int i;
        String string;
        ao7 ao7VarValueOf;
        Map mapX;
        Map map;
        boolean z2;
        Map map2;
        Object string2;
        Object obj;
        String string3;
        LinkedHashMap linkedHashMap;
        boolean z3;
        Boolean boolValueOf;
        boolean z4;
        Boolean boolValueOf2;
        boolean z5;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Integer numValueOf2;
        int i2;
        Class cls = Integer.TYPE;
        Class cls2 = Boolean.TYPE;
        if (context != null) {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT).metaData;
            if (bundle.containsKey("expo.modules.updates.EXPO_SCOPE_KEY")) {
                jz5 jz5Var = iz5.a;
                nh3 nh3VarB = jz5Var.b(String.class);
                strI = nh3VarB.equals(jz5Var.b(String.class)) ? bundle.getString("expo.modules.updates.EXPO_SCOPE_KEY") : nh3VarB.equals(jz5Var.b(cls2)) ? (String) Boolean.valueOf(bundle.getBoolean("expo.modules.updates.EXPO_SCOPE_KEY")) : nh3VarB.equals(jz5Var.b(cls)) ? (String) Integer.valueOf(bundle.getInt("expo.modules.updates.EXPO_SCOPE_KEY")) : (String) bundle.get("expo.modules.updates.EXPO_SCOPE_KEY");
            } else {
                strI = null;
            }
        } else {
            strI = null;
        }
        Uri uriY = (!z || co7Var == null) ? pb6.y(context) : co7Var.a;
        uriY.getClass();
        if (strI == null) {
            String scheme = uriY.getScheme();
            int port = uriY.getPort();
            if (scheme != null) {
                switch (scheme) {
                    case "ws":
                        i2 = 80;
                        break;
                    case "ftp":
                        i2 = 21;
                        break;
                    case "wss":
                        i2 = 443;
                        break;
                    case "http":
                        i2 = 80;
                        break;
                    case "https":
                        i2 = 443;
                        break;
                    default:
                        i2 = -1;
                        break;
                }
            } else {
                i2 = -1;
            }
            port = port == i2 ? -1 : port;
            if (port > -1) {
                strI = scheme + "://" + uriY.getHost() + ":" + port;
            } else {
                strI = bv0.i(scheme, "://", uriY.getHost());
            }
        }
        Uri uriY2 = (!z || co7Var == null) ? pb6.y(context) : co7Var.a;
        uriY2.getClass();
        Uri uriY3 = pb6.y(context);
        uriY3.getClass();
        String strA = pb6.A(context);
        if (context != null) {
            Bundle bundle2 = context.getPackageManager().getApplicationInfo(context.getPackageName(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT).metaData;
            if (bundle2.containsKey("expo.modules.updates.EXPO_UPDATES_LAUNCH_WAIT_MS")) {
                jz5 jz5Var2 = iz5.a;
                th = null;
                nh3 nh3VarB2 = jz5Var2.b(Integer.class);
                numValueOf = nh3VarB2.equals(jz5Var2.b(String.class)) ? (Integer) bundle2.getString("expo.modules.updates.EXPO_UPDATES_LAUNCH_WAIT_MS") : nh3VarB2.equals(jz5Var2.b(cls2)) ? (Integer) Boolean.valueOf(bundle2.getBoolean("expo.modules.updates.EXPO_UPDATES_LAUNCH_WAIT_MS")) : nh3VarB2.equals(jz5Var2.b(cls)) ? Integer.valueOf(bundle2.getInt("expo.modules.updates.EXPO_UPDATES_LAUNCH_WAIT_MS")) : (Integer) bundle2.get("expo.modules.updates.EXPO_UPDATES_LAUNCH_WAIT_MS");
            } else {
                numValueOf = null;
                th = null;
            }
        } else {
            th = null;
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        if (context != null) {
            Bundle bundle3 = context.getPackageManager().getApplicationInfo(context.getPackageName(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT).metaData;
            if (bundle3.containsKey("expo.modules.updates.EXPO_UPDATES_CHECK_ON_LAUNCH")) {
                jz5 jz5Var3 = iz5.a;
                nh3 nh3VarB3 = jz5Var3.b(String.class);
                i = iIntValue;
                string = nh3VarB3.equals(jz5Var3.b(String.class)) ? bundle3.getString("expo.modules.updates.EXPO_UPDATES_CHECK_ON_LAUNCH") : nh3VarB3.equals(jz5Var3.b(cls2)) ? (String) Boolean.valueOf(bundle3.getBoolean("expo.modules.updates.EXPO_UPDATES_CHECK_ON_LAUNCH")) : nh3VarB3.equals(jz5Var3.b(cls)) ? (String) Integer.valueOf(bundle3.getInt("expo.modules.updates.EXPO_UPDATES_CHECK_ON_LAUNCH")) : (String) bundle3.get("expo.modules.updates.EXPO_UPDATES_CHECK_ON_LAUNCH");
            } else {
                i = iIntValue;
                string = th;
            }
            string = string == 0 ? "ALWAYS" : string;
        } else {
            i = iIntValue;
        }
        try {
            ao7VarValueOf = ao7.valueOf(string);
        } catch (IllegalArgumentException unused) {
            Log.e("bo7", "Invalid value " + string + " for expo.modules.updates.EXPO_UPDATES_CHECK_ON_LAUNCH in AndroidManifest; defaulting to ALWAYS");
            ao7VarValueOf = ao7.y;
        }
        boolean z6 = (!z || co7Var == null) ? pb6.z(context) : false;
        boolean z7 = pb6.z(context);
        if (co7Var == null || (mapX = co7Var.b) == null) {
            mapX = pb6.x(context);
        } else if (!pb6.H(pb6.x(context), mapX) && !z) {
            Log.w("bo7", "Invalid update requestHeaders override, falling back to embedded requestHeaders - override requestHeaders: " + mapX);
            mapX = pb6.x(context);
        }
        Map mapX2 = pb6.x(context);
        if (context != null) {
            map = mapX2;
            Bundle bundle4 = context.getPackageManager().getApplicationInfo(context.getPackageName(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT).metaData;
            if (bundle4.containsKey("expo.modules.updates.CODE_SIGNING_CERTIFICATE")) {
                jz5 jz5Var4 = iz5.a;
                map2 = mapX;
                nh3 nh3VarB4 = jz5Var4.b(String.class);
                z2 = z7;
                string2 = nh3VarB4.equals(jz5Var4.b(String.class)) ? bundle4.getString("expo.modules.updates.CODE_SIGNING_CERTIFICATE") : nh3VarB4.equals(jz5Var4.b(cls2)) ? (String) Boolean.valueOf(bundle4.getBoolean("expo.modules.updates.CODE_SIGNING_CERTIFICATE")) : nh3VarB4.equals(jz5Var4.b(cls)) ? (String) Integer.valueOf(bundle4.getInt("expo.modules.updates.CODE_SIGNING_CERTIFICATE")) : (String) bundle4.get("expo.modules.updates.CODE_SIGNING_CERTIFICATE");
            } else {
                z2 = z7;
                map2 = mapX;
                string2 = th;
            }
        } else {
            map = mapX2;
            z2 = z7;
            map2 = mapX;
            string2 = th;
        }
        if (context != null) {
            Bundle bundle5 = context.getPackageManager().getApplicationInfo(context.getPackageName(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT).metaData;
            if (bundle5.containsKey("expo.modules.updates.CODE_SIGNING_METADATA")) {
                jz5 jz5Var5 = iz5.a;
                nh3 nh3VarB5 = jz5Var5.b(String.class);
                obj = string2;
                string3 = nh3VarB5.equals(jz5Var5.b(String.class)) ? bundle5.getString("expo.modules.updates.CODE_SIGNING_METADATA") : nh3VarB5.equals(jz5Var5.b(cls2)) ? (String) Boolean.valueOf(bundle5.getBoolean("expo.modules.updates.CODE_SIGNING_METADATA")) : nh3VarB5.equals(jz5Var5.b(cls)) ? (String) Integer.valueOf(bundle5.getInt("expo.modules.updates.CODE_SIGNING_METADATA")) : (String) bundle5.get("expo.modules.updates.CODE_SIGNING_METADATA");
            } else {
                obj = string2;
                string3 = th;
            }
            string3 = string3 == 0 ? "{}" : string3;
        } else {
            obj = string2;
        }
        LinkedHashMap linkedHashMapB = tp7.b(string3);
        if (context != null) {
            Bundle bundle6 = context.getPackageManager().getApplicationInfo(context.getPackageName(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT).metaData;
            if (bundle6.containsKey("expo.modules.updates.CODE_SIGNING_INCLUDE_MANIFEST_RESPONSE_CERTIFICATE_CHAIN")) {
                jz5 jz5Var6 = iz5.a;
                linkedHashMap = linkedHashMapB;
                nh3 nh3VarB6 = jz5Var6.b(Boolean.class);
                z3 = z6;
                boolValueOf = nh3VarB6.equals(jz5Var6.b(String.class)) ? (Boolean) bundle6.getString("expo.modules.updates.CODE_SIGNING_INCLUDE_MANIFEST_RESPONSE_CERTIFICATE_CHAIN") : nh3VarB6.equals(jz5Var6.b(cls2)) ? Boolean.valueOf(bundle6.getBoolean("expo.modules.updates.CODE_SIGNING_INCLUDE_MANIFEST_RESPONSE_CERTIFICATE_CHAIN")) : nh3VarB6.equals(jz5Var6.b(cls)) ? (Boolean) Integer.valueOf(bundle6.getInt("expo.modules.updates.CODE_SIGNING_INCLUDE_MANIFEST_RESPONSE_CERTIFICATE_CHAIN")) : (Boolean) bundle6.get("expo.modules.updates.CODE_SIGNING_INCLUDE_MANIFEST_RESPONSE_CERTIFICATE_CHAIN");
            } else {
                linkedHashMap = linkedHashMapB;
                z3 = z6;
                boolValueOf = th;
            }
        } else {
            linkedHashMap = linkedHashMapB;
            z3 = z6;
            boolValueOf = th;
        }
        boolean zBooleanValue = boolValueOf != 0 ? boolValueOf.booleanValue() : false;
        if (context != null) {
            Bundle bundle7 = context.getPackageManager().getApplicationInfo(context.getPackageName(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT).metaData;
            if (bundle7.containsKey("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS")) {
                jz5 jz5Var7 = iz5.a;
                nh3 nh3VarB7 = jz5Var7.b(Boolean.class);
                z4 = zBooleanValue;
                boolValueOf2 = nh3VarB7.equals(jz5Var7.b(String.class)) ? (Boolean) bundle7.getString("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS") : nh3VarB7.equals(jz5Var7.b(cls2)) ? Boolean.valueOf(bundle7.getBoolean("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS")) : nh3VarB7.equals(jz5Var7.b(cls)) ? (Boolean) Integer.valueOf(bundle7.getInt("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS")) : (Boolean) bundle7.get("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS");
            } else {
                z4 = zBooleanValue;
                boolValueOf2 = th;
            }
        } else {
            z4 = zBooleanValue;
            boolValueOf2 = th;
        }
        boolean zBooleanValue2 = boolValueOf2 != 0 ? boolValueOf2.booleanValue() : false;
        if (context != null) {
            Bundle bundle8 = context.getPackageManager().getApplicationInfo(context.getPackageName(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT).metaData;
            if (bundle8.containsKey("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE")) {
                jz5 jz5Var8 = iz5.a;
                nh3 nh3VarB8 = jz5Var8.b(Boolean.class);
                z5 = zBooleanValue2;
                boolValueOf3 = nh3VarB8.equals(jz5Var8.b(String.class)) ? (Boolean) bundle8.getString("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE") : nh3VarB8.equals(jz5Var8.b(cls2)) ? Boolean.valueOf(bundle8.getBoolean("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE")) : nh3VarB8.equals(jz5Var8.b(cls)) ? (Boolean) Integer.valueOf(bundle8.getInt("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE")) : (Boolean) bundle8.get("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE");
            } else {
                z5 = zBooleanValue2;
                boolValueOf3 = th;
            }
        } else {
            z5 = zBooleanValue2;
            boolValueOf3 = th;
        }
        boolean zBooleanValue3 = boolValueOf3 != 0 ? boolValueOf3.booleanValue() : false;
        if (context != null) {
            Bundle bundle9 = context.getPackageManager().getApplicationInfo(context.getPackageName(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT).metaData;
            if (bundle9.containsKey("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT")) {
                jz5 jz5Var9 = iz5.a;
                nh3 nh3VarB9 = jz5Var9.b(Boolean.class);
                boolValueOf4 = nh3VarB9.equals(jz5Var9.b(String.class)) ? (Boolean) bundle9.getString("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT") : nh3VarB9.equals(jz5Var9.b(cls2)) ? Boolean.valueOf(bundle9.getBoolean("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT")) : nh3VarB9.equals(jz5Var9.b(cls)) ? (Boolean) Integer.valueOf(bundle9.getInt("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT")) : (Boolean) bundle9.get("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT");
            } else {
                boolValueOf4 = th;
            }
        } else {
            boolValueOf4 = th;
        }
        boolean zBooleanValue4 = boolValueOf4 != 0 ? boolValueOf4.booleanValue() : true;
        boolean zS = pb6.s(context);
        if (context != null) {
            Bundle bundle10 = context.getPackageManager().getApplicationInfo(context.getPackageName(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT).metaData;
            if (bundle10.containsKey("expo.modules.updates.EXPO_UPDATES_MAX_UPDATES_TO_KEEP")) {
                jz5 jz5Var10 = iz5.a;
                nh3 nh3VarB10 = jz5Var10.b(Integer.class);
                numValueOf2 = nh3VarB10.equals(jz5Var10.b(String.class)) ? (Integer) bundle10.getString("expo.modules.updates.EXPO_UPDATES_MAX_UPDATES_TO_KEEP") : nh3VarB10.equals(jz5Var10.b(cls2)) ? (Integer) Boolean.valueOf(bundle10.getBoolean("expo.modules.updates.EXPO_UPDATES_MAX_UPDATES_TO_KEEP")) : nh3VarB10.equals(jz5Var10.b(cls)) ? Integer.valueOf(bundle10.getInt("expo.modules.updates.EXPO_UPDATES_MAX_UPDATES_TO_KEEP")) : (Integer) bundle10.get("expo.modules.updates.EXPO_UPDATES_MAX_UPDATES_TO_KEEP");
            } else {
                numValueOf2 = th;
            }
        } else {
            numValueOf2 = th;
        }
        int iIntValue2 = numValueOf2 != 0 ? numValueOf2.intValue() : 2;
        boolean z8 = co7Var != null;
        ao7VarValueOf.getClass();
        this.a = strI;
        this.b = uriY2;
        this.c = uriY3;
        this.d = strA;
        this.e = i;
        this.f = ao7VarValueOf;
        this.g = z3;
        this.h = z2;
        this.i = map2;
        this.j = map;
        this.k = obj;
        this.l = linkedHashMap;
        this.m = z4;
        this.n = z5;
        this.o = zBooleanValue3;
        this.p = zBooleanValue4;
        this.q = zS;
        this.r = iIntValue2;
        this.s = z8;
        if (iIntValue2 >= 2) {
            this.t = new z47(new gf4(20, this));
        } else {
            p70.g("UpdatesConfiguration failed to initialize: maxUpdatesToKeep must be >= 2");
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bo7)) {
            return false;
        }
        bo7 bo7Var = (bo7) obj;
        return t73.d(this.a, bo7Var.a) && t73.d(this.b, bo7Var.b) && t73.d(this.c, bo7Var.c) && t73.d(this.d, bo7Var.d) && this.e == bo7Var.e && this.f == bo7Var.f && this.g == bo7Var.g && this.h == bo7Var.h && t73.d(this.i, bo7Var.i) && t73.d(this.j, bo7Var.j) && t73.d(this.k, bo7Var.k) && t73.d(this.l, bo7Var.l) && this.m == bo7Var.m && this.n == bo7Var.n && this.o == bo7Var.o && this.p == bo7Var.p && this.q == bo7Var.q && this.r == bo7Var.r && this.s == bo7Var.s;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        String str = this.d;
        int iHashCode2 = (this.j.hashCode() + ((this.i.hashCode() + bv0.c(bv0.c((this.f.hashCode() + d37.d(this.e, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31)) * 31, 31, this.g), 31, this.h)) * 31)) * 31;
        String str2 = this.k;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map map = this.l;
        return bv0.c(d37.d(this.r, bv0.c(bv0.c(bv0.c(bv0.c(bv0.c((iHashCode3 + (map != null ? map.hashCode() : 0)) * 31, 31, this.m), 31, this.n), 31, this.o), 31, this.p), 31, this.q), 31), 31, this.s);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UpdatesConfiguration(scopeKey=");
        sb.append(this.a);
        sb.append(", updateUrl=");
        sb.append(this.b);
        sb.append(", originalEmbeddedUpdateUrl=");
        sb.append(this.c);
        sb.append(", runtimeVersionRaw=");
        sb.append(this.d);
        sb.append(", launchWaitMs=");
        sb.append(this.e);
        sb.append(", checkOnLaunch=");
        sb.append(this.f);
        sb.append(", hasEmbeddedUpdate=");
        sb.append(this.g);
        sb.append(", originalHasEmbeddedUpdate=");
        sb.append(this.h);
        sb.append(", requestHeaders=");
        sb.append(this.i);
        sb.append(", originalEmbeddedRequestHeaders=");
        sb.append(this.j);
        sb.append(", codeSigningCertificate=");
        sb.append(this.k);
        sb.append(", codeSigningMetadata=");
        sb.append(this.l);
        sb.append(", codeSigningIncludeManifestResponseCertificateChain=");
        sb.append(this.m);
        sb.append(", codeSigningAllowUnsignedManifests=");
        sb.append(this.n);
        sb.append(", enableExpoUpdatesProtocolV0CompatibilityMode=");
        sb.append(this.o);
        sb.append(", enableBsdiffPatchSupport=");
        sb.append(this.p);
        sb.append(", disableAntiBrickingMeasures=");
        sb.append(this.q);
        sb.append(", maxUpdatesToKeep=");
        sb.append(this.r);
        sb.append(", hasUpdatesOverride=");
        return bv0.k(sb, this.s, ", cachedOverrideMap=null)");
    }
}
