package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import expo.modules.notifications.notifications.categories.ExpoNotificationCategoriesModule;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class a02 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ a02(Object obj, int i, Object obj2) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009d */
    /* JADX WARN: Code duplicated, block: B:29:0x00a1 */
    /* JADX WARN: Code duplicated, block: B:45:0x00ce */
    public final Object invoke(Object obj, Object obj2) throws IOException {
        List listB;
        Object next;
        ql qlVar;
        String str;
        InputStream inputStreamOpen;
        FileOutputStream fileOutputStream;
        int i = this.x;
        Object obj3 = this.z;
        Object obj4 = this.y;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return ExpoNotificationCategoriesModule.b((cd5) obj4, (ExpoNotificationCategoriesModule) obj3, ((Integer) obj).intValue(), (Bundle) obj2);
            case 1:
                g16 g16Var = (g16) obj4;
                bo7 bo7Var = (bo7) obj3;
                ql qlVar2 = (ql) obj;
                File file = (File) obj2;
                qlVar2.getClass();
                String str2 = qlVar2.a;
                file.getClass();
                to4 to4Var = g16Var.s;
                Context context = ((ru3) g16Var).a;
                to4Var.getClass();
                context.getClass();
                bo7Var.getClass();
                aq1 aq1VarU = pb6.u(context, bo7Var);
                if (aq1VarU != null && (listB = aq1VarU.b()) != null) {
                    Iterator it = listB.iterator();
                    do {
                        if (it.hasNext()) {
                            next = it.next();
                        } else {
                            next = null;
                        }
                        qlVar = (ql) next;
                        if (qlVar != null) {
                            str = qlVar.n;
                            if (str != null) {
                                c82.l(dr0.j("Embedded launch asset ", str2, " has no APK asset filename"));
                                return null;
                            }
                            inputStreamOpen = context.getAssets().open(str);
                            try {
                                fileOutputStream = new FileOutputStream(file);
                                try {
                                    inputStreamOpen.getClass();
                                    a51.d(inputStreamOpen, fileOutputStream, 8192);
                                    fileOutputStream.close();
                                    inputStreamOpen.close();
                                    return Unit.INSTANCE;
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        qj8.f(fileOutputStream, th);
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    qj8.f(inputStreamOpen, th3);
                                    throw th4;
                                }
                            }
                        }
                    } while (!t73.d(((ql) next).a, str2));
                    qlVar = (ql) next;
                    if (qlVar != null) {
                        str = qlVar.n;
                        if (str != null) {
                            c82.l(dr0.j("Embedded launch asset ", str2, " has no APK asset filename"));
                            return null;
                        }
                        inputStreamOpen = context.getAssets().open(str);
                        try {
                            fileOutputStream = new FileOutputStream(file);
                            try {
                                inputStreamOpen.getClass();
                                a51.d(inputStreamOpen, fileOutputStream, 8192);
                                fileOutputStream.close();
                                inputStreamOpen.close();
                                return Unit.INSTANCE;
                            } catch (Throwable th5) {
                                try {
                                    throw th5;
                                } catch (Throwable th6) {
                                    qj8.f(fileOutputStream, th5);
                                    throw th6;
                                }
                            }
                        } catch (Throwable th7) {
                            try {
                                throw th7;
                            } catch (Throwable th8) {
                                qj8.f(inputStreamOpen, th7);
                                throw th8;
                            }
                        }
                    }
                }
                c82.l(dr0.i("No embedded asset matches launch asset ", str2));
                return null;
            default:
                ww6 ww6Var = (ww6) obj4;
                lw6 lw6Var = (lw6) obj3;
                String str3 = (String) obj;
                MenuItem menuItem = (MenuItem) obj2;
                str3.getClass();
                menuItem.getClass();
                if (menuItem.isCheckable()) {
                    String strZ = ww6Var.z(lw6Var.getToolbar(), str3, null);
                    if (strZ != null) {
                        ww6Var.A(lw6Var.getToolbar(), strZ);
                    }
                } else {
                    qw6 qw6Var = ww6Var.a0;
                    if (qw6Var != null) {
                        rw6 eventEmitter$react_native_screens_release = qw6Var.getEventEmitter$react_native_screens_release();
                        eventEmitter$react_native_screens_release.getClass();
                        ((EventDispatcher) eventEmitter$react_native_screens_release.c).e(new zt5(str3, t73.r((ReactContext) eventEmitter$react_native_screens_release.b), eventEmitter$react_native_screens_release.a, 5));
                    }
                }
                return Unit.INSTANCE;
        }
    }
}
