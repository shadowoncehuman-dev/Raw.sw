package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import com.facebook.imageutils.JfifUtil;
import defpackage.a66;
import defpackage.w43;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/ProcessLifecycleInitializer;", "Lw43;", "Lgr3;", "<init>", "()V", "lifecycle-process_release"}, k = 1, mv = {2, JfifUtil.MARKER_ESCAPE_BYTE, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public final class ProcessLifecycleInitializer implements w43 {
    @Override // defpackage.w43
    public final Object create(Context context) {
        context.getClass();
        n21 n21VarV = n21.v(context);
        n21VarV.getClass();
        if (!((HashSet) n21VarV.y).contains(ProcessLifecycleInitializer.class)) {
            a66.m("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!zq3.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new yq3());
        }
        ProcessLifecycleOwner processLifecycleOwner = ProcessLifecycleOwner.F;
        processLifecycleOwner.getClass();
        processLifecycleOwner.B = new Handler();
        processLifecycleOwner.C.d(uq3.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new nb5(processLifecycleOwner));
        return processLifecycleOwner;
    }

    @Override // defpackage.w43
    public final List dependencies() {
        return dr1.x;
    }
}
