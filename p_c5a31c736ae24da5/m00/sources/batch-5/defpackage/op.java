package defpackage;

import expo.modules.audio.AudioLockScreenOptions;
import expo.modules.audio.AudioMode;
import expo.modules.audio.AudioPlayer;
import expo.modules.audio.AudioPlaylist;
import expo.modules.audio.AudioRecorder;
import expo.modules.audio.AudioSource;
import expo.modules.audio.AudioStream;
import expo.modules.audio.LoopMode;
import expo.modules.audio.Metadata;
import java.util.List;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class op implements pj2 {
    public final /* synthetic */ int x;
    public static final op y = new op(0);
    public static final op z = new op(1);
    public static final op A = new op(2);
    public static final op B = new op(3);
    public static final op C = new op(4);
    public static final op D = new op(5);
    public static final op E = new op(6);
    public static final op F = new op(7);
    public static final op G = new op(8);
    public static final op H = new op(9);
    public static final op I = new op(10);
    public static final op J = new op(11);
    public static final op K = new op(12);
    public static final op L = new op(13);
    public static final op M = new op(14);
    public static final op N = new op(15);
    public static final op O = new op(16);
    public static final op P = new op(17);
    public static final op Q = new op(18);
    public static final op R = new op(19);
    public static final op S = new op(20);
    public static final op T = new op(21);
    public static final op U = new op(22);
    public static final op V = new op(23);
    public static final op W = new op(24);
    public static final op X = new op(25);
    public static final op Y = new op(26);
    public static final op Z = new op(27);
    public static final op a0 = new op(28);
    public static final op b0 = new op(29);

    public /* synthetic */ op(int i) {
        this.x = i;
    }

    public final Object invoke() {
        int i = this.x;
        Class cls = Boolean.TYPE;
        Class cls2 = Double.TYPE;
        Class cls3 = Integer.TYPE;
        switch (i) {
            case 0:
                return iz5.d(cd5.class);
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return iz5.d(AudioMode.class);
            case 2:
                return iz5.d(cls);
            case 3:
                return iz5.d(cd5.class);
            case 4:
                return iz5.d(AudioPlayer.class);
            case 5:
                return iz5.d(AudioRecorder.class);
            case 6:
                return iz5.d(AudioStream.class);
            case 7:
                return iz5.d(AudioPlaylist.class);
            case 8:
                return iz5.d(AudioSource.class);
            case 9:
                return iz5.d(cls2);
            case 10:
                return iz5.d(AudioSource.class);
            case 11:
                return iz5.d(AudioPlaylist.class);
            case 12:
                return iz5.d(cls2);
            case 13:
                lk3 lk3Var = lk3.c;
                return iz5.e(List.class, ek8.s(iz5.d(AudioSource.class)));
            case 14:
                return iz5.d(cls2);
            case 15:
                return iz5.d(LoopMode.class);
            case 16:
                return iz5.d(cls3);
            case 17:
                return iz5.d(AudioPlaylist.class);
            case 18:
                return iz5.d(AudioSource.class);
            case 19:
                return iz5.d(AudioPlaylist.class);
            case 20:
                return iz5.d(AudioSource.class);
            case 21:
                return iz5.d(cls3);
            case 22:
                return iz5.d(AudioPlaylist.class);
            case 23:
                return iz5.d(AudioPlaylist.class);
            case 24:
                return iz5.d(cls3);
            case 25:
                return iz5.d(AudioPlaylist.class);
            case 26:
                return iz5.d(AudioPlaylist.class);
            case 27:
                return iz5.d(cls);
            case 28:
                return iz5.b(Metadata.class);
            default:
                return iz5.b(AudioLockScreenOptions.class);
        }
    }
}
