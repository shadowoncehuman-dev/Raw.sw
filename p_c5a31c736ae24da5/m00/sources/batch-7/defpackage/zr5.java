package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zr5 extends dw4 {
    /* JADX INFO: renamed from: e0, reason: from bridge method before code generation */
    public final void N(cw4 cw4Var, s58 s58Var) {
        boolean z;
        HashMap map;
        boolean z2;
        boolean z3;
        HashMap map2;
        cw4Var.getClass();
        cw4Var.f = SystemClock.elapsedRealtime();
        ky kyVar = ((b32) cw4Var).b;
        Uri uri = kyVar.a.b;
        uri.getClass();
        d23 d23Var = kyVar.a;
        boolean z4 = true;
        boolean z5 = false;
        int i = -1;
        if (d23Var instanceof yr5) {
            yr5 yr5Var = (yr5) d23Var;
            ReadableMap readableMap = yr5Var.s;
            if (readableMap == null) {
                map2 = null;
            } else {
                ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
                map2 = new HashMap();
                while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                    String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                    String string = readableMap.getString(strNextKey);
                    if (string != null) {
                        map2.put(strNextKey, string);
                    }
                }
            }
            int iOrdinal = yr5Var.t.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    i = Integer.MAX_VALUE;
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    if (iOrdinal == 2) {
                        timeUnit.getClass();
                    } else if (iOrdinal != 3) {
                        c82.b();
                        return;
                    } else {
                        timeUnit.getClass();
                        z5 = true;
                        z4 = false;
                    }
                } else {
                    z5 = false;
                    z5 = true;
                }
                z3 = z5;
                z2 = z4;
                z = z5;
                map = map2;
            } else {
                z5 = true;
            }
            z4 = false;
            z3 = z5;
            z2 = z4;
            z = z5;
            map = map2;
        } else {
            z = true;
            map = null;
            z2 = false;
            z3 = false;
        }
        int i2 = i;
        Map map3 = map;
        if (map == null) {
            map3 = er1.x;
        }
        fr2 fr2VarA = un2.a(map3);
        nc1 nc1Var = new nc1(5);
        nc1Var.A = fr2VarA.c();
        nc1Var.f(new aa0(z2, z, -1, -1, false, false, false, i2, -1, z3, false, false, null));
        String string2 = uri.toString();
        string2.getClass();
        nc1Var.r(string2);
        nc1Var.m("GET", null);
        f0(cw4Var, s58Var, nc1Var.c());
    }
}
