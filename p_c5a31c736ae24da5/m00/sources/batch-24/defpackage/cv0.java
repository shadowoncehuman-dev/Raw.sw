package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.android.replay.capture.f;
import io.sentry.android.replay.capture.i;
import io.sentry.android.replay.capture.k;
import io.sentry.android.replay.capture.o;
import io.sentry.g1;
import io.sentry.rrweb.b;
import io.sentry.util.c;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cv0 extends go3 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cv0(Object obj, int i, Object obj2) {
        super(1);
        this.x = i;
        this.y = obj;
        this.z = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit;
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                Throwable th = (Throwable) obj;
                nb0 nb0Var = (nb0) this.y;
                if (th == null) {
                    Object objY = ((mc1) this.z).y();
                    nb0Var.d = true;
                    qb0 qb0Var = nb0Var.b;
                    if (qb0Var != null && qb0Var.y.j(objY)) {
                        nb0Var.a = null;
                        nb0Var.b = null;
                        nb0Var.c = null;
                    }
                } else if (th instanceof CancellationException) {
                    nb0Var.d = true;
                    qb0 qb0Var2 = nb0Var.b;
                    if (qb0Var2 != null && qb0Var2.y.cancel(true)) {
                        nb0Var.a = null;
                        nb0Var.b = null;
                        nb0Var.c = null;
                    }
                } else {
                    nb0Var.d = true;
                    qb0 qb0Var3 = nb0Var.b;
                    if (qb0Var3 != null && qb0Var3.y.k(th)) {
                        nb0Var.a = null;
                        nb0Var.b = null;
                        nb0Var.c = null;
                    }
                }
                return Unit.INSTANCE;
            case 1:
                ((IOException) obj).getClass();
                ej1 ej1Var = (ej1) this.y;
                cj2 cj2Var = (cj2) this.z;
                synchronized (ej1Var) {
                    cj2Var.d();
                }
                return Unit.INSTANCE;
            case BinaryTag.INT /* 2 */:
                Throwable th2 = (Throwable) obj;
                ((z31) this.y).invoke(th2);
                g60 g60Var = (g60) ((r57) this.z).A;
                g60Var.g(th2, false);
                do {
                    Object objJ = g60Var.j();
                    if (objJ instanceof we0) {
                        objJ = null;
                    }
                    if (objJ != null) {
                        ((nc4) objJ).b.N(new fn0(th2 == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th2, false));
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                } while (unit != null);
                return Unit.INSTANCE;
            case BinaryTag.LONG /* 3 */:
                k kVar = (k) obj;
                kVar.getClass();
                f fVar = (f) this.y;
                ArrayList arrayList = fVar.y;
                g1 g1Var = fVar.w;
                arrayList.getClass();
                i iVar = (i) (arrayList.isEmpty() ? null : arrayList.remove(0));
                while (iVar != null) {
                    i.a(iVar, g1Var);
                    iVar = (i) (arrayList.isEmpty() ? null : arrayList.remove(0));
                    Thread.sleep(100L);
                }
                if (kVar instanceof i) {
                    i iVar2 = (i) kVar;
                    i.a(iVar2, g1Var);
                    Function1 function1 = (Function1) this.z;
                    Date date = iVar2.a.R;
                    date.getClass();
                    function1.invoke(date);
                }
                return Unit.INSTANCE;
            case BinaryTag.FLOAT /* 4 */:
                b bVar = (b) obj;
                bVar.getClass();
                if (bVar.y >= ((Date) this.y).getTime()) {
                    ((ArrayList) this.z).add(bVar);
                }
                return Unit.INSTANCE;
            default:
                k kVar2 = (k) obj;
                o oVar = (o) this.y;
                kVar2.getClass();
                if (kVar2 instanceof i) {
                    i.a((i) kVar2, oVar.w);
                }
                oVar.l(-1);
                c.g((File) this.z);
                return Unit.INSTANCE;
        }
    }
}
