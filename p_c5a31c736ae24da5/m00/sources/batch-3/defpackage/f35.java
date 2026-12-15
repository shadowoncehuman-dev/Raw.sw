package defpackage;

import expo.modules.notifications.service.NotificationsService;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class f35 implements pj2 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ int x;
    public final /* synthetic */ g35 y;
    public final /* synthetic */ Function1 z;

    public /* synthetic */ f35(g35 g35Var, Object obj, Function1 function1, int i) {
        this.x = i;
        this.y = g35Var;
        this.A = obj;
        this.z = function1;
    }

    public final Object invoke() {
        int i = this.x;
        Function1 function1 = this.z;
        Object obj = this.A;
        g35 g35Var = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                tr2 tr2Var = (tr2) obj;
                try {
                    ArrayList arrayListC = g35Var.c();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : arrayListC) {
                        if (((Boolean) tr2Var.invoke(obj2)).booleanValue()) {
                            arrayList.add(obj2);
                        }
                    }
                    File file = new File(g35Var.a);
                    String strH0 = gl0.H0(arrayList, "\n", null, null, null, 62);
                    Charset charsetDefaultCharset = Charset.defaultCharset();
                    charsetDefaultCharset.getClass();
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        k82.Q(fileOutputStream, strH0, charsetDefaultCharset);
                        fileOutputStream.close();
                        function1.invoke(null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            qj8.f(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    function1.invoke(new Exception(th3));
                }
                return Unit.INSTANCE;
            default:
                String str = (String) obj;
                try {
                    if (g35Var.b() != 0) {
                        str = "\n" + str;
                    }
                    File file2 = new File(g35Var.a);
                    Charset charsetDefaultCharset2 = Charset.defaultCharset();
                    charsetDefaultCharset2.getClass();
                    k82.H(file2, str, charsetDefaultCharset2);
                    function1.invoke(null);
                    break;
                } catch (IOException e) {
                    function1.invoke(new Error(e));
                } catch (Error e2) {
                    function1.invoke(e2);
                }
                return Unit.INSTANCE;
        }
    }
}
