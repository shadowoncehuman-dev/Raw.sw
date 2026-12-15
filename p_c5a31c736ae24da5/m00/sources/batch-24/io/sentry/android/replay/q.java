package io.sentry.android.replay;

import defpackage.go3;
import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class q extends go3 implements Function2 {
    public static final q A;
    public static final q y;
    public static final q z;
    public final /* synthetic */ int x;

    static {
        int i = 2;
        y = new q(i, 0);
        z = new q(i, 1);
        A = new q(i, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(int i, int i2) {
        super(i);
        this.x = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                io.sentry.android.replay.capture.c cVar = (io.sentry.android.replay.capture.c) obj;
                Function1 function1 = (Function1) obj2;
                cVar.getClass();
                function1.getClass();
                cVar.a(false, function1);
                return Unit.INSTANCE;
            case 1:
                io.sentry.android.replay.capture.c cVar2 = (io.sentry.android.replay.capture.c) obj;
                Function1 function2 = (Function1) obj2;
                cVar2.getClass();
                function2.getClass();
                cVar2.d(function2);
                return Unit.INSTANCE;
            default:
                String str = (String) obj;
                ((String) obj2).getClass();
                return str;
        }
    }
}
