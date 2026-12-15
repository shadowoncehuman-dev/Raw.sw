package defpackage;

import androidx.media3.exoplayer.ExoPlayer;
import expo.modules.audio.AudioPlaylist;
import expo.modules.audio.AudioSource;
import expo.modules.audio.BaseAudioPlayer;
import expo.modules.audio.LoopMode;
import expo.modules.kotlin.sharedobjects.SharedRef;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ip implements pj2 {
    public final /* synthetic */ LoopMode A;
    public final /* synthetic */ bq x;
    public final /* synthetic */ List y;
    public final /* synthetic */ double z;

    public ip(bq bqVar, List list, double d, LoopMode loopMode) {
        this.x = bqVar;
        this.y = list;
        this.z = d;
        this.A = loopMode;
    }

    public final Object invoke() {
        y54 y54Var;
        bq bqVar = this.x;
        AudioPlaylist audioPlaylist = new AudioPlaylist(bqVar.h(), bqVar.getAppContext(), this.y, this.z, new s58(bqVar.h(), 10));
        audioPlaylist.S0(this.A);
        audioPlaylist.W = new bp(bqVar, 1);
        ArrayList arrayList = new ArrayList();
        Iterator it = audioPlaylist.Q.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            Object obj = ((SharedRef) audioPlaylist).z;
            if (!zHasNext) {
                audioPlaylist.Q = arrayList;
                ((wx1) ((ExoPlayer) obj)).b();
                ((BaseAudioPlayer) audioPlaylist).H = new bp(bqVar, 2);
                ((BaseAudioPlayer) audioPlaylist).J = new hp(bqVar, audioPlaylist, 0);
                bqVar.e.put(((BaseAudioPlayer) audioPlaylist).D, audioPlaylist);
                return audioPlaylist;
            }
            AudioSource audioSource = (AudioSource) it.next();
            bp bpVar = audioPlaylist.W;
            if (bpVar != null && (y54Var = (y54) bpVar.invoke(audioSource)) != null) {
                arrayList.add(audioSource);
                wx1 wx1Var = (wx1) ((ExoPlayer) obj);
                wx1Var.getClass();
                wx1Var.w0(e33.o(y54Var));
            }
        }
    }
}
