package defpackage;

import android.content.Intent;
import android.os.Build;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.audio.AudioLockScreenOptions;
import expo.modules.audio.Metadata;
import expo.modules.kotlin.sharedobjects.SharedObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface ow3 extends r45 {
    void B(AudioLockScreenOptions audioLockScreenOptions);

    void G(Metadata metadata);

    oq J();

    void K(boolean z);

    /* JADX WARN: Multi-variable type inference failed */
    default void e(Metadata metadata) {
        lx3 lx3VarF;
        metadata.getClass();
        if (i()) {
            G(metadata);
            J().getClass();
            mh mhVarU0 = ((SharedObject) this).u0();
            if (mhVarU0 == null || (lx3VarF = mhVarU0.f()) == null) {
                return;
            }
            lx3VarF.b(ix3.C, q23.u("Cannot update lock screen metadata - service not connected"), null);
        }
    }

    boolean i();

    /* JADX WARN: Multi-variable type inference failed */
    default void w(boolean z, Metadata metadata, AudioLockScreenOptions audioLockScreenOptions) {
        mh mhVarU0;
        lx3 lx3VarF;
        boolean zBindService = false;
        if (!z) {
            if (i()) {
                K(false);
                J().getClass();
                return;
            }
            return;
        }
        G(metadata);
        B(audioLockScreenOptions);
        K(true);
        ck6 ck6VarB = J().b();
        ck6 ck6Var = ck6.x;
        if (ck6VarB == ck6Var) {
            oq oqVarJ = J();
            if (oqVarJ.b() != ck6.z) {
                ck6 ck6VarB2 = oqVarJ.b();
                ck6 ck6Var2 = ck6.y;
                if (ck6VarB2 != ck6Var2 && oqVarJ.b() != ck6.A && (oqVarJ.b() == ck6Var || oqVarJ.b() == ck6.B)) {
                    ReactApplicationContext reactApplicationContextF = oqVarJ.a().b.f();
                    if (reactApplicationContextF == null) {
                        ry.d(oqVarJ, "Binding with the expo-audio playback service failed: React context lost");
                    } else {
                        ReactApplicationContext reactApplicationContextF2 = oqVarJ.a().b.f();
                        if (reactApplicationContextF2 != null) {
                            Intent intent = new Intent(reactApplicationContextF, (Class<?>) go.class);
                            intent.setAction("androidx.media3.session.MediaSessionService");
                            reactApplicationContextF2.startService(intent);
                            zBindService = reactApplicationContextF2.bindService(intent, oqVarJ, Build.VERSION.SDK_INT >= 29 ? 4097 : 1);
                        }
                        if (zBindService) {
                            synchronized (oqVarJ) {
                                ((ry) oqVarJ).x = ck6Var2;
                            }
                        } else {
                            ry.d(oqVarJ, "Failed to start the expo-audio playback service.");
                        }
                    }
                }
            }
        }
        J().getClass();
        if (J().b() == ck6.y || (mhVarU0 = ((SharedObject) this).u0()) == null || (lx3VarF = mhVarU0.f()) == null) {
            return;
        }
        lx3VarF.a(q23.u("Failed to activate lock screen controls - service binding failed"));
    }
}
