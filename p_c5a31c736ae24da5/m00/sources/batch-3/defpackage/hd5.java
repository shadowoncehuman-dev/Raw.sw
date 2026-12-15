package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.uimanager.events.EventDispatcher;
import expo.modules.notifications.service.NotificationsService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hd5 {
    public String a;
    public String b;
    public String c;
    public String d;

    public final void a(Context context, String str, final String str2, final Function1 function1) {
        context.getClass();
        this.a = str;
        this.b = str2;
        if (t73.d(str, this.c) && t73.d(str2, this.d)) {
            function1.invoke(ky2.a);
            return;
        }
        this.c = str;
        this.d = str2;
        if (str != null) {
            function1.invoke(new jy2(ve2.n(context, str)));
        } else if (str2 == null) {
            function1.invoke(new jy2(null));
        } else {
            final int i = 0;
            qj8.s(context, str2, new Function1() { // from class: gd5
                public final Object invoke(Object obj) {
                    int i2 = i;
                    Object obj2 = function1;
                    Object obj3 = this;
                    Object obj4 = str2;
                    switch (i2) {
                        case NotificationsService.SUCCESS_CODE /* 0 */:
                            hd5 hd5Var = (hd5) obj3;
                            Function1 function2 = (Function1) obj2;
                            Drawable drawable = (Drawable) obj;
                            if (t73.d((String) obj4, hd5Var.b) && hd5Var.a == null) {
                                function2.invoke(new jy2(drawable));
                            }
                            break;
                        case NotificationsService.ERROR_CODE /* 1 */:
                            ReactInstance reactInstance = (ReactInstance) obj;
                            AtomicInteger atomicInteger = ReactHostImpl.y;
                            reactInstance.getClass();
                            reactInstance.callFunctionOnModule((String) obj4, (String) obj3, (NativeArray) obj2);
                            break;
                        default:
                            q67 q67Var = (q67) obj4;
                            m67 m67Var = (m67) obj;
                            m67Var.getClass();
                            q67Var.getClass();
                            n67 eventEmitter$react_native_screens_release = m67Var.getEventEmitter$react_native_screens_release();
                            eventEmitter$react_native_screens_release.getClass();
                            ((EventDispatcher) ((kx) eventEmitter$react_native_screens_release).c).e(new ii3(t73.r((ReactContext) ((kx) eventEmitter$react_native_screens_release).b), ((kx) eventEmitter$react_native_screens_release).a, q67Var, (t67) obj3, (s67) obj2));
                            break;
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
