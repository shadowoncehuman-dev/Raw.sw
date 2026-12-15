package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Trace;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReactContext;
import com.testranker.android.MainActivity;
import expo.modules.appmetrics.networkrequests.NetworkRequestFilter;
import expo.modules.appmetrics.storage.SessionSharedObject;
import expo.modules.kotlin.jni.JNIDeallocator;
import expo.modules.kotlin.jni.JavaScriptModuleObject;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import expo.modules.notifications.R;
import expo.modules.notifications.service.NotificationsService;
import expo.modules.video.player.VideoPlayer;
import io.github.expo.modules.v2.react.ReactRuntime;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class gf4 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ gf4(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    public final Object invoke() {
        tw4 tw4VarA;
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                hf4 hf4Var = (hf4) obj;
                return hf4Var.getAppContext().a(hf4Var);
            case NotificationsService.ERROR_CODE /* 1 */:
                qf4 qf4Var = (qf4) obj;
                qf4Var.d = true;
                hf4 hf4Var2 = qf4Var.a;
                Trace.beginSection(xq7.V("[ExpoModulesCore] ".concat(qf4Var.c().concat(".jsObject"))));
                try {
                    mh appContext = hf4Var2.getAppContext();
                    p76 runtime = hf4Var2.getRuntime();
                    JNIDeallocator jNIDeallocatorC = runtime.c();
                    JSDecoratorsBridgingObject jSDecoratorsBridgingObject = new JSDecoratorsBridgingObject(jNIDeallocatorC);
                    qf4.a(qf4Var, jSDecoratorsBridgingObject, appContext, runtime);
                    JavaScriptModuleObject javaScriptModuleObject = new JavaScriptModuleObject(jNIDeallocatorC, qf4Var.c());
                    javaScriptModuleObject.decorate(jSDecoratorsBridgingObject);
                    return javaScriptModuleObject;
                } finally {
                    Trace.endSection();
                }
            case 2:
                sn4 sn4Var = (sn4) obj;
                return new NetworkRequestFilter(sn4Var.b, sn4Var.c);
            case 3:
                m15 m15Var = (m15) obj;
                return m15Var.x.c(m15Var.y);
            case 4:
                return new v75((x75) obj);
            case 5:
                return ReactRuntime.Companion.a((ReactRuntime) obj);
            case 6:
                return ((Callable) obj).call();
            case 7:
                return hm5.W((zx7) obj);
            case 8:
                fd6 fd6Var = (fd6) obj;
                fd6Var.j().a(new lw5(0, fd6Var));
                return Unit.INSTANCE;
            case 9:
                return new po6((fe6) obj);
            case 10:
                return obj;
            case 11:
                rj6 rj6Var = (rj6) obj;
                return Integer.valueOf(pb6.C(rj6Var, rj6Var.j));
            case 12:
                SessionSharedObject sessionSharedObject = (SessionSharedObject) obj;
                return qj8.q(sessionSharedObject.A, null, null, new z7(14, null, sessionSharedObject), 3);
            case 13:
                jg5 jg5Var = (jg5) obj;
                String strB = jg5Var.b();
                e66 e66Var = (e66) jg5Var.b;
                e66Var.getClass();
                e66Var.a();
                e66Var.b();
                return e66Var.k().V().p(strB);
            case 14:
                ku6 ku6Var = (ku6) obj;
                TextToSpeech textToSpeech = new TextToSpeech(ku6Var.getAppContext().b.f(), new eu6(ku6Var));
                ku6Var.e = textToSpeech;
                return textToSpeech;
            case 15:
                View viewInflate = View.inflate((MainActivity) ((ba5) obj).x, R.layout.splash_screen_view, null);
                viewInflate.getClass();
                return (ViewGroup) viewInflate;
            case 16:
                Context context = ((ww6) obj).U.getContext();
                ReactContext reactContext = context instanceof ReactContext ? (ReactContext) context : null;
                Activity currentActivity = reactContext != null ? reactContext.getCurrentActivity() : null;
                uw4 uw4Var = currentActivity instanceof uw4 ? (uw4) currentActivity : null;
                if (uw4Var != null && (tw4VarA = uw4Var.a()) != null) {
                    tw4VarA.d();
                }
                return Unit.INSTANCE;
            case 17:
                return TypeDescriptor.Parametrized.a((TypeDescriptor.Parametrized) obj);
            case 18:
                return TypeDescriptor.Simple.a((TypeDescriptor.Simple) obj);
            case 19:
                return (fk3) obj;
            case 20:
                bo7 bo7Var = (bo7) obj;
                String str = bo7Var.k;
                if (str != null) {
                    return new kk0(str, bo7Var.l, bo7Var.m, bo7Var.n);
                }
                return null;
            default:
                wj3[] wj3VarArr = VideoPlayer.j0;
                ((VideoPlayer) obj).Q0(new v65());
                return Unit.INSTANCE;
        }
    }
}
