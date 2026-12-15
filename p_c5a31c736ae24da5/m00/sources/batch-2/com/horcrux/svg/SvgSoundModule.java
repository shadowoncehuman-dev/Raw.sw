package com.horcrux.svg;

import android.media.AudioManager;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = "RNSVGSoundModule")
class SvgSoundModule extends NativeSvgSoundModuleSpec {
    public static final String NAME = "RNSVGSoundModule";

    public SvgSoundModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.horcrux.svg.NativeSvgSoundModuleSpec
    @ReactMethod
    public void playTouchSound() {
        ((AudioManager) getReactApplicationContext().getSystemService("audio")).playSoundEffect(0);
    }
}
