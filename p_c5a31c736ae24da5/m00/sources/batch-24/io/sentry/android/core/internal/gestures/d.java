package io.sentry.android.core.internal.gestures;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.c4;
import io.sentry.c7;
import io.sentry.d4;
import io.sentry.d7;
import io.sentry.e1;
import io.sentry.e4;
import io.sentry.h4;
import io.sentry.protocol.d0;
import io.sentry.protocol.i0;
import io.sentry.protocol.w;
import io.sentry.q1;
import io.sentry.r5;
import io.sentry.r6;
import io.sentry.x3;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class d implements h4, e4, d4, c4 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ d(Object obj, int i, Object obj2) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
    }

    @Override // io.sentry.c4
    public void a(x3 x3Var) {
        e1 e1Var = (e1) this.y;
        r6 r6Var = (r6) this.z;
        io.sentry.c cVar = (io.sentry.c) x3Var.e;
        if (cVar.f) {
            x3 x3VarB = e1Var.B();
            w wVarI = e1Var.i();
            cVar.d("sentry-trace_id", ((w) x3VarB.b).a());
            cVar.d("sentry-public_key", r6Var.retrieveParsedDsn().b);
            cVar.d("sentry-release", r6Var.getRelease());
            cVar.d("sentry-environment", r6Var.getEnvironment());
            if (!w.y.equals(wVarI)) {
                cVar.d("sentry-replay_id", wVarI.a());
            }
            cVar.d("sentry-org_id", r6Var.getEffectiveOrgId());
            cVar.d("sentry-transaction", null);
            if (cVar.f) {
                cVar.c = null;
            }
            cVar.d("sentry-sampled", null);
            cVar.f = false;
        }
    }

    @Override // io.sentry.d4
    public void b(d7 d7Var) {
        e1 e1Var = (e1) this.y;
        AtomicReference atomicReference = (AtomicReference) this.z;
        if (d7Var == null || !d7Var.d(c7.Crashed, null, true, null)) {
            return;
        }
        d7Var.b();
        e1Var.clearSession();
        atomicReference.set(d7Var.a());
    }

    @Override // io.sentry.e4
    public void g(q1 q1Var) {
        h hVar = (h) this.y;
        e1 e1Var = (e1) this.z;
        if (q1Var == hVar.B) {
            e1Var.s();
        }
    }

    @Override // io.sentry.h4
    public void l(e1 e1Var) {
        int i = this.x;
        Object obj = this.z;
        Object obj2 = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                e1Var.P(new fm((h) obj2, e1Var, (q1) obj, 18));
                break;
            case 1:
            default:
                ReadableMap readableMap = (ReadableMap) obj2;
                String str = (String) obj;
                if (readableMap != null) {
                    e1Var.J(readableMap.toHashMap(), str);
                } else {
                    e1Var.w(str);
                }
                break;
            case BinaryTag.INT /* 2 */:
                ReadableMap readableMap2 = (ReadableMap) obj2;
                ReadableMap readableMap3 = (ReadableMap) obj;
                io.sentry.react.b bVar = io.sentry.react.h.r;
                if (readableMap2 == null && readableMap3 == null) {
                    e1Var.m(null);
                } else {
                    try {
                        i0 i0VarB = d0.b(new io.sentry.util.i(readableMap2 != null ? io.sentry.react.c.c(readableMap2) : new HashMap()), bVar);
                        if (readableMap3 != null) {
                            HashMap map = new HashMap();
                            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap3.keySetIterator();
                            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                                String string = readableMap3.getString(strNextKey);
                                if (string != null) {
                                    map.put(strNextKey, string);
                                }
                            }
                            i0VarB.D = io.sentry.util.c.p(map);
                        }
                        e1Var.m(i0VarB);
                    } catch (Exception e) {
                        bVar.m(r5.ERROR, "Failed to deserialize user from map.", e);
                        e1Var.m(null);
                        return;
                    }
                }
                break;
        }
    }
}
