package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import expo.modules.video.player.VideoPlayer;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d55 implements ServiceConnection {
    public final WeakReference x;
    public final WeakReference y;

    public d55(mh mhVar, WeakReference weakReference) {
        mhVar.getClass();
        this.x = weakReference;
        this.y = new WeakReference(mhVar);
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) throws qv1 {
        mh mhVar = (mh) this.y.get();
        if (mhVar == null) {
            throw new qv1();
        }
        lx3 lx3VarF = mhVar.f();
        if (lx3VarF != null) {
            lx3VarF.a("Expo-video has lost connection to the playback service binder. This will cause issues with now playing notification and sustaining background playback.");
        }
        super.onBindingDied(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) throws qv1 {
        componentName.getClass();
        mh mhVar = (mh) this.y.get();
        if (mhVar == null) {
            throw new qv1();
        }
        lx3 lx3VarF = mhVar.f();
        if (lx3VarF != null) {
            lx3VarF.a("Expo Video could not bind to the playback service. Make sure that the expo-video config plugin is properly configured to avoid issues with displaying the now playing notification and sustaining background playback.");
        }
        super.onNullBinding(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) throws qv1 {
        componentName.getClass();
        iBinder.getClass();
        if (((VideoPlayer) this.x.get()) == null) {
            return;
        }
        if (iBinder instanceof c55) {
            dr0.q(iBinder);
        }
        mh mhVar = (mh) this.y.get();
        if (mhVar == null) {
            throw new qv1();
        }
        lx3 lx3VarF = mhVar.f();
        if (lx3VarF != null) {
            lx3VarF.a("Expo-video could not bind to the playback service. Make sure that the expo-video config plugin is properly configured to avoid issues with displaying the now playing notification and sustaining background playback.");
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        componentName.getClass();
    }
}
