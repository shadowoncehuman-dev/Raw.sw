package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pa1 {
    public final Context a;
    public final sw b;
    public boolean c;

    public pa1(Context context) {
        this.a = context;
        this.b = new sw(6, context);
    }

    public final py[] a(Handler handler, rx1 rx1Var, rx1 rx1Var2, rx1 rx1Var3, rx1 rx1Var4) {
        ArrayList arrayList = new ArrayList();
        boolean z = this.c;
        Context context = this.a;
        w44 w44Var = new w44(context);
        sw swVar = this.b;
        w44Var.c = swVar;
        w44Var.d = 5000L;
        w44Var.e = z;
        w44Var.f = handler;
        w44Var.g = rx1Var;
        w44Var.h = 50;
        t78.s(!w44Var.b);
        Handler handler2 = w44Var.f;
        t78.s((handler2 == null && w44Var.g == null) || !(handler2 == null || w44Var.g == null));
        w44Var.b = true;
        arrayList.add(new y44(w44Var));
        u9 u9Var = new u9();
        u9Var.x = context;
        co coVar = co.c;
        t78.s(!u9Var.y);
        u9Var.y = true;
        if (((t58) u9Var.z) == null) {
            u9Var.z = new t58(new wq[0]);
        }
        ks ksVar = (ks) u9Var.B;
        be1 be1Var = (be1) u9Var.C;
        if (ksVar == null) {
            if (be1Var == null) {
                u9Var.C = new be1(context);
            }
            if (((wo4) u9Var.A) == null) {
                u9Var.A = wo4.A;
            }
            r57 r57Var = new r57(context);
            Context context2 = (Context) r57Var.y;
            if (context2 == null) {
                r57Var.B = null;
            }
            be1 be1Var2 = (be1) u9Var.C;
            r57Var.z = be1Var2;
            r57Var.A = (wo4) u9Var.A;
            if (be1Var2 == null) {
                r57Var.z = new be1(context2);
            }
            u9Var.B = new ks(r57Var);
        } else {
            t78.s(be1Var == null);
            t78.s(((wo4) u9Var.A) == null);
        }
        arrayList.add(new i44(context, swVar, this.c, handler, rx1Var2, new f71(u9Var)));
        arrayList.add(new s97(rx1Var3, handler.getLooper()));
        Looper looper = handler.getLooper();
        arrayList.add(new rd4(rx1Var4, looper));
        arrayList.add(new rd4(rx1Var4, looper));
        arrayList.add(new oc0());
        arrayList.add(new a23(new h10(context, false)));
        return (py[]) arrayList.toArray(new py[0]);
    }
}
