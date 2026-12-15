package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.audio.AudioPlayer;
import expo.modules.kotlin.services.AppDirectoriesService;
import expo.modules.kotlin.services.FilePermissionService;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mh {
    public final uf4 a;
    public final r04 b;
    public final z47 c;
    public final zp5 d;
    public boolean e;
    public final nt0 f;
    public final nt0 g;
    public final nt0 h;
    public final tf4 i;
    public final s58 j;
    public WeakReference k;
    public final b8 l;
    public final z61 m;
    public final z47 n;

    public mh(yf4 yf4Var, uf4 uf4Var, WeakReference weakReference) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        uf4Var.getClass();
        this.a = uf4Var;
        this.b = new r04(this, weakReference);
        final int i = 0;
        this.c = new z47(new kh(this, i, weakReference));
        zp5 zp5Var = new zp5(this);
        this.d = zp5Var;
        HandlerThread handlerThread = new HandlerThread("expo.modules.AsyncFunctionQueue");
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        int i2 = qq2.a;
        pq2 pq2Var = new pq2(handler, false);
        ra1 ra1Var = xj1.a;
        this.f = zj4.c(m91.x.plus(a51.a()).plus(new jv0("expo.modules.BackgroundCoroutineScope")));
        this.g = zj4.c(pq2Var.plus(a51.a()).plus(new jv0("expo.modules.AsyncFunctionQueue")));
        this.h = zj4.c(n04.a.plus(a51.a()).plus(new jv0("expo.modules.MainQueue")));
        this.i = new tf4(new WeakReference(this));
        s58 s58Var = new s58(new WeakReference(this));
        this.j = s58Var;
        b8 b8Var = new b8(this);
        this.l = b8Var;
        this.m = new z61(b8Var);
        Object obj = weakReference.get();
        if (obj == null) {
            p70.s("The app context should be created with valid react context.");
            throw null;
        }
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) obj;
        new WeakReference(this);
        reactApplicationContext.addLifecycleEventListener(zp5Var);
        reactApplicationContext.addActivityEventListener(zp5Var);
        s58Var.t(FilePermissionService.class);
        s58Var.t(AppDirectoriesService.class);
        List services = yf4Var.getServices();
        services.getClass();
        Iterator it = services.iterator();
        while (it.hasNext()) {
            s58Var.t((Class) it.next());
        }
        this.i.g(new ek4(), null);
        this.i.g(new l93(), null);
        this.i.h(yf4Var);
        try {
            Object objNewInstance = pz1.class.getConstructor(null).newInstance(null);
            objNewInstance.getClass();
            this.i.h((yf4) objNewInstance);
        } catch (ClassNotFoundException unused) {
        }
        su0.a.b(ix3.Info, "✅ AppContext was initialized", null);
        this.n = new z47(new pj2(this) { // from class: lh
            public final /* synthetic */ mh y;

            {
                this.y = this;
            }

            /* JADX WARN: Code duplicated, block: B:18:0x003d */
            /* JADX WARN: Code duplicated, block: B:19:0x0040 */
            /* JADX WARN: Code duplicated, block: B:22:0x0045 */
            /* JADX WARN: Code duplicated, block: B:25:0x004a */
            /* JADX WARN: Code duplicated, block: B:31:? */
            public final Object invoke() {
                Object next;
                qf4 qf4Var;
                hf4 hf4Var;
                l93 l93Var;
                int i3 = i;
                mh mhVar = this.y;
                switch (i3) {
                    case 0:
                        Iterator it2 = mhVar.i.y.values().iterator();
                        do {
                            if (it2.hasNext()) {
                                next = it2.next();
                            } else {
                                next = null;
                            }
                            qf4Var = (qf4) next;
                            if (qf4Var != null) {
                                hf4Var = qf4Var.a;
                            } else {
                                hf4Var = null;
                            }
                            if (!(hf4Var instanceof l93)) {
                                hf4Var = null;
                            }
                            l93Var = (l93) hf4Var;
                            if (l93Var != null) {
                                return l93Var.a;
                            }
                            return null;
                        } while (!(((qf4) next).a instanceof l93));
                        qf4Var = (qf4) next;
                        if (qf4Var != null) {
                            hf4Var = qf4Var.a;
                        } else {
                            hf4Var = null;
                        }
                        if (!(hf4Var instanceof l93)) {
                            hf4Var = null;
                        }
                        l93Var = (l93) hf4Var;
                        if (l93Var != null) {
                            return l93Var.a;
                        }
                        return null;
                    default:
                        String str = AudioPlayer.X;
                        ReactApplicationContext reactApplicationContextF = mhVar.b.f();
                        if (reactApplicationContextF != null) {
                            return reactApplicationContextF;
                        }
                        of7.o();
                        return null;
                }
            }
        });
    }

    public final oi3 a(hf4 hf4Var) {
        Object obj;
        Object next;
        try {
            obj = this.a.a.get(ou1.class);
        } catch (Exception unused) {
            obj = null;
        }
        ou1 ou1Var = (ou1) obj;
        if (ou1Var == null) {
            return null;
        }
        tf4 tf4Var = this.i;
        tf4Var.getClass();
        LinkedHashMap linkedHashMap = tf4Var.y;
        Iterator it = linkedHashMap.values().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((qf4) next).a != hf4Var);
        qf4 qf4Var = next instanceof qf4 ? (qf4) next : null;
        if (qf4Var != null) {
            return new oi3(qf4Var, ou1Var, this.b.a);
        }
        p70.o("Cannot create an event emitter for module ", hf4Var.getClass(), " that isn't present in the module registry. Available modules: [", gl0.H0(linkedHashMap.keySet(), ", ", null, null, null, 62), "].");
        return null;
    }

    public final AppDirectoriesService b() {
        Object obj = ((LinkedHashMap) this.j.z).get(AppDirectoriesService.class);
        if (!(obj instanceof AppDirectoriesService)) {
            obj = null;
        }
        AppDirectoriesService appDirectoriesService = (AppDirectoriesService) obj;
        if (appDirectoriesService != null) {
            return appDirectoriesService;
        }
        a66.m("AppDirectoriesService is not registered in the ServicesRegistry.");
        return null;
    }

    public final File c() {
        Object obj = b().a.get();
        if (obj == null) {
            p70.s("Required value was null.");
            return null;
        }
        File cacheDir = ((Context) obj).getCacheDir();
        cacheDir.getClass();
        return cacheDir;
    }

    public final Activity d() {
        Object obj;
        Activity currentActivity;
        try {
            obj = this.a.a.get(uj7.class);
        } catch (Exception unused) {
            obj = null;
        }
        uj7 uj7Var = (uj7) obj;
        if (uj7Var != null && (currentActivity = uj7Var.a.getCurrentActivity()) != null) {
            return currentActivity;
        }
        ReactApplicationContext reactApplicationContextF = this.b.f();
        if (reactApplicationContextF == null) {
            reactApplicationContextF = null;
        }
        if (reactApplicationContextF != null) {
            return reactApplicationContextF.getCurrentActivity();
        }
        return null;
    }

    public final FilePermissionService e() {
        Object obj = ((LinkedHashMap) this.j.z).get(FilePermissionService.class);
        if (!(obj instanceof FilePermissionService)) {
            obj = null;
        }
        FilePermissionService filePermissionService = (FilePermissionService) obj;
        if (filePermissionService != null) {
            return filePermissionService;
        }
        a66.m("FilePermissionService is not registered in the ServicesRegistry.");
        return null;
    }

    public final lx3 f() {
        return (lx3) this.n.getValue();
    }

    public final p25 g() {
        Object obj;
        try {
            obj = this.a.a.get(p25.class);
        } catch (Exception unused) {
            obj = null;
        }
        return (p25) obj;
    }

    public final File h() {
        Object obj = b().a.get();
        if (obj == null) {
            p70.s("Required value was null.");
            return null;
        }
        File filesDir = ((Context) obj).getFilesDir();
        filesDir.getClass();
        return filesDir;
    }

    public final Activity i() throws vv1 {
        Object obj;
        Activity currentActivity;
        Activity currentActivity2 = null;
        try {
            obj = this.a.a.get(uj7.class);
        } catch (Exception unused) {
            obj = null;
        }
        uj7 uj7Var = (uj7) obj;
        if (uj7Var == null || (currentActivity = uj7Var.a.getCurrentActivity()) == null) {
            ReactApplicationContext reactApplicationContextF = this.b.f();
            if (reactApplicationContextF == null) {
                reactApplicationContextF = null;
            }
            if (reactApplicationContextF != null) {
                currentActivity2 = reactApplicationContextF.getCurrentActivity();
            }
        } else {
            currentActivity2 = currentActivity;
        }
        if (currentActivity2 != null) {
            return currentActivity2;
        }
        throw new vv1();
    }
}
