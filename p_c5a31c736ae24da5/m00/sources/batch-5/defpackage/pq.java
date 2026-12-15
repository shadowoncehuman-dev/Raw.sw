package defpackage;

import android.media.audiofx.Visualizer;
import androidx.media3.exoplayer.ExoPlayer;
import expo.modules.audio.AudioPlayer;
import expo.modules.kotlin.sharedobjects.SharedRef;
import java.util.ArrayList;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pq implements Visualizer.OnDataCaptureListener {
    public final /* synthetic */ AudioPlayer a;

    public pq(AudioPlayer audioPlayer) {
        this.a = audioPlayer;
    }

    @Override // android.media.audiofx.Visualizer.OnDataCaptureListener
    public final void onWaveFormDataCapture(Visualizer visualizer, byte[] bArr, int i) {
        if (bArr != null) {
            AudioPlayer audioPlayer = this.a;
            boolean z = audioPlayer.V;
            Object obj = ((SharedRef) audioPlayer).z;
            if (z && ((wx1) ((ExoPlayer) obj)).f0()) {
                ArrayList arrayList = new ArrayList(bArr.length);
                for (byte b : bArr) {
                    arrayList.add(Float.valueOf((float) (((double) ((b & 255) - 128)) / 128.0d)));
                }
                audioPlayer.m0("audioSampleUpdate", x14.U(new Pair[]{new Pair("channels", hl0.S(y14.R(new Pair("frames", arrayList)))), new Pair("timestamp", Long.valueOf(((wx1) ((ExoPlayer) obj)).Q0()))}));
            }
        }
    }

    @Override // android.media.audiofx.Visualizer.OnDataCaptureListener
    public final void onFftDataCapture(Visualizer visualizer, byte[] bArr, int i) {
    }
}
