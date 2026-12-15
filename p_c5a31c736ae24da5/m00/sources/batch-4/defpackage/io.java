package defpackage;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class io implements j37 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Context y;

    public /* synthetic */ io(Context context, int i) {
        this.x = i;
        this.y = context;
    }

    public final Object get() {
        h71 h71Var;
        int i = this.x;
        Context context = this.y;
        switch (i) {
            case 0:
                return to.m(context);
            case 1:
                return new ga1(context, new r81());
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return new cc1(context);
            default:
                g06 g06Var = h71.p;
                synchronized (h71.class) {
                    try {
                        if (h71.v == null) {
                            Context applicationContext = context.getApplicationContext();
                            HashMap map = new HashMap(8);
                            map.put(0, 1000000L);
                            map.put(2, -9223372036854775807L);
                            map.put(3, -9223372036854775807L);
                            map.put(4, -9223372036854775807L);
                            map.put(5, -9223372036854775807L);
                            map.put(10, -9223372036854775807L);
                            map.put(9, -9223372036854775807L);
                            map.put(7, -9223372036854775807L);
                            h71.v = new h71(applicationContext, map);
                        }
                        h71Var = h71.v;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return h71Var;
        }
    }
}
