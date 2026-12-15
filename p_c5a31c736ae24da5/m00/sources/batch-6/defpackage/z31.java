package defpackage;

import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import io.sentry.android.replay.x;
import io.sentry.android.replay.y;
import io.sentry.util.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z31 extends go3 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z31(int i, Object obj) {
        super(1);
        this.x = i;
        this.y = obj;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        Object obj2 = this.y;
        switch (i) {
            case 0:
                Throwable th = (Throwable) obj;
                c41 c41Var = (c41) obj2;
                z47 z47Var = c41Var.G;
                if (th != null) {
                    c41Var.E.v(new b92(th));
                }
                if (z47Var.b()) {
                    ((l52) z47Var.getValue()).close();
                }
                return Unit.INSTANCE;
            case 1:
                ((IOException) obj).getClass();
                byte[] bArr = rq7.a;
                ((ej1) obj2).G = true;
                return Unit.INSTANCE;
            case 2:
                Throwable th2 = (Throwable) obj;
                ol6 ol6Var = ((zb3) obj2).x;
                if (th2 == null) {
                    if (!ol6Var.isDone()) {
                        p70.s("Failed requirement.");
                        return null;
                    }
                } else if (th2 instanceof CancellationException) {
                    ol6Var.cancel(true);
                } else {
                    Throwable cause = th2.getCause();
                    if (cause != null) {
                        th2 = cause;
                    }
                    ol6Var.j(th2);
                }
                return Unit.INSTANCE;
            case 3:
                ((Context) obj).getClass();
                Context context = (Context) obj2;
                context.getClass();
                MeasurementManager measurementManagerC = is.c(context);
                measurementManagerC.getClass();
                return new y34(measurementManagerC);
            default:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                y yVar = (y) obj2;
                a aVar = yVar.y;
                aVar.e();
                try {
                    x xVar = yVar.A;
                    xVar.addAll(arrayList);
                    j93.e(aVar, null);
                    return xVar;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        j93.e(aVar, th3);
                        throw th4;
                    }
                }
        }
    }
}
