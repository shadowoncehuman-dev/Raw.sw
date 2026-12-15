package io.sentry.android.replay;

import defpackage.go3;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Date;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h extends go3 implements Function1 {
    public static final h y;
    public static final h z;
    public final /* synthetic */ int x;

    static {
        int i = 1;
        y = new h(i, 0);
        z = new h(i, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(int i, int i2) {
        super(i);
        this.x = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return ((String) entry.getKey()) + '=' + ((String) entry.getValue());
            default:
                ((Date) obj).getClass();
                return Unit.INSTANCE;
        }
    }
}
