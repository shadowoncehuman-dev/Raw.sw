package defpackage;

import android.net.Uri;
import expo.modules.video.enums.PlayerStatus;
import expo.modules.video.player.VideoPlayer;
import expo.modules.video.records.AudioTrack;
import expo.modules.video.records.SubtitleTrack;
import expo.modules.video.records.VideoRange;
import expo.modules.video.records.VideoSize;
import expo.modules.video.records.VideoSource;
import expo.modules.video.records.VideoTrack;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yu7 implements o55 {
    public final /* synthetic */ VideoPlayer x;

    public yu7(VideoPlayer videoPlayer) {
        this.x = videoPlayer;
    }

    public final void A(zd7 zd7Var) {
        dt2 dt2Var;
        VideoRange videoRange;
        VideoTrack videoTrack;
        et2 et2Var;
        List list;
        Object next;
        zd7Var.getClass();
        VideoPlayer videoPlayer = this.x;
        zu7 zu7Var = videoPlayer.D;
        ArrayList arrayList = new ArrayList(zu7Var.C);
        zu7 zu7Var2 = videoPlayer.E;
        ArrayList arrayList2 = new ArrayList(zu7Var2.C);
        w27 w27Var = SubtitleTrack.Companion;
        ue2 ue2Var = zu7Var.A;
        w27Var.getClass();
        SubtitleTrack subtitleTrackA = w27.a(ue2Var);
        as asVar = AudioTrack.Companion;
        ue2 ue2Var2 = zu7Var2.A;
        asVar.getClass();
        AudioTrack audioTrackA = as.a(ue2Var2);
        videoPlayer.Q0(new c75(zd7Var));
        ArrayList arrayList3 = zu7Var.C;
        ArrayList arrayList4 = zu7Var2.C;
        ue2 ue2Var3 = zu7Var.A;
        w27Var.getClass();
        SubtitleTrack subtitleTrackA2 = w27.a(ue2Var3);
        ue2 ue2Var4 = zu7Var2.A;
        asVar.getClass();
        AudioTrack audioTrackA2 = as.a(ue2Var4);
        wx1 wx1Var = videoPlayer.F;
        kb7 kb7VarY0 = wx1Var.y0();
        Object obj = kb7VarY0.p() ? null : kb7VarY0.m(wx1Var.l0(), wx1Var.b, 0L).c;
        ps2 ps2Var = obj instanceof ps2 ? (ps2) obj : null;
        ArrayList arrayList5 = new ArrayList();
        int i = 0;
        c33 c33VarM = zd7Var.a.m(0);
        c33VarM.getClass();
        while (c33VarM.hasNext()) {
            yd7 yd7Var = (yd7) c33VarM.next();
            int i2 = yd7Var.a;
            int i3 = i;
            while (i3 < i2) {
                ue2 ue2Var5 = yd7Var.b.d[i3];
                ue2Var5.getClass();
                String str = ue2Var5.a;
                boolean zA = yd7Var.a(i3);
                c33 c33Var = c33VarM;
                if (ps2Var == null || (et2Var = ps2Var.a) == null || (list = et2Var.e) == null) {
                    dt2Var = null;
                } else {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        Iterator it2 = it;
                        if (t73.d(((dt2) next).b.a, str)) {
                            break;
                        } else {
                            it = it2;
                        }
                    }
                    dt2Var = (dt2) next;
                }
                Uri uri = dt2Var != null ? dt2Var.a : null;
                if (je4.o(ue2Var5.n)) {
                    VideoTrack.Companion.getClass();
                    if (str == null) {
                        videoTrack = null;
                    } else {
                        VideoSize videoSize = new VideoSize(ue2Var5);
                        String str2 = ue2Var5.n;
                        int i4 = ue2Var5.h;
                        Integer numValueOf = i4 != -1 ? Integer.valueOf(i4) : null;
                        int i5 = ue2Var5.i;
                        Integer numValueOf2 = i5 != -1 ? Integer.valueOf(i5) : null;
                        float f = ue2Var5.y;
                        Float fValueOf = f == -1.0f ? null : Float.valueOf(f);
                        ev7 ev7Var = VideoRange.Companion;
                        sl0 sl0Var = ue2Var5.D;
                        Integer numValueOf3 = sl0Var != null ? Integer.valueOf(sl0Var.c) : null;
                        ev7Var.getClass();
                        if (numValueOf3 != null) {
                            Integer num = numValueOf3;
                            videoRange = num.intValue() == 6 ? VideoRange.PQ : num.intValue() == 7 ? VideoRange.HLG : VideoRange.SDR;
                        } else {
                            videoRange = VideoRange.SDR;
                        }
                        videoTrack = new VideoTrack(str, uri, videoSize, str2, zA, numValueOf == null ? numValueOf2 : numValueOf, numValueOf, numValueOf2, fValueOf, videoRange, ue2Var5);
                    }
                    arrayList5.add(videoTrack);
                } else {
                    wx1Var = wx1Var;
                }
                i3++;
                c33VarM = c33Var;
                wx1Var = wx1Var;
                i = 0;
            }
        }
        wx1 wx1Var2 = wx1Var;
        ArrayList arrayList6 = new ArrayList();
        for (Object obj2 : arrayList5) {
            if (obj2 != null) {
                arrayList6.add(obj2);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList7 = new ArrayList();
        for (Object obj3 : arrayList6) {
            ue2 format = ((VideoTrack) obj3).getFormat();
            if (hashSet.add(format != null ? format.a : null)) {
                arrayList7.add(obj3);
            }
        }
        videoPlayer.e0 = arrayList7;
        videoPlayer.T = wx1Var2.getDuration() / 1000.0f;
        videoPlayer.U = wx1Var2.S0();
        if (videoPlayer.a0) {
            wy2 wy2Var = videoPlayer.M;
            wj3 wj3Var = VideoPlayer.j0[2];
            wy2Var.getClass();
            wj3Var.getClass();
            videoPlayer.Q0(new d75((VideoSource) wy2Var.a, videoPlayer.T, videoPlayer.e0, arrayList3, arrayList4));
            videoPlayer.a0 = false;
        }
        if (!Arrays.equals(arrayList.toArray(), arrayList3.toArray())) {
            videoPlayer.Q0(new q65(arrayList3, arrayList));
        }
        if (!Arrays.equals(arrayList2.toArray(), arrayList4.toArray())) {
            videoPlayer.Q0(new p65(arrayList4, arrayList2));
        }
        if (!t73.d(subtitleTrackA, subtitleTrackA2)) {
            videoPlayer.Q0(new y65(subtitleTrackA2, subtitleTrackA));
        }
        if (t73.d(audioTrackA, audioTrackA2)) {
            return;
        }
        videoPlayer.Q0(new o65(audioTrackA2, audioTrackA));
    }

    public final void B(u45 u45Var) {
        VideoPlayer videoPlayer = this.x;
        if (u45Var == null) {
            VideoPlayer.E0(videoPlayer, VideoPlayer.D0(videoPlayer, videoPlayer.F.b0()), null);
            return;
        }
        videoPlayer.T = 0.0f;
        videoPlayer.U = false;
        VideoPlayer.E0(videoPlayer, PlayerStatus.ERROR, u45Var);
    }

    public final void L(b55 b55Var) {
        b55Var.getClass();
        this.x.X.a(VideoPlayer.j0[5], b55Var);
    }

    public final void Q(boolean z) {
        this.x.K.a(VideoPlayer.j0[1], Boolean.valueOf(z));
    }

    public final void l(vd7 vd7Var) {
        vd7Var.getClass();
        VideoPlayer videoPlayer = this.x;
        zu7 zu7Var = videoPlayer.D;
        w27 w27Var = SubtitleTrack.Companion;
        ue2 ue2Var = zu7Var.A;
        w27Var.getClass();
        SubtitleTrack subtitleTrackA = w27.a(ue2Var);
        zu7 zu7Var2 = videoPlayer.E;
        as asVar = AudioTrack.Companion;
        ue2 ue2Var2 = zu7Var2.A;
        asVar.getClass();
        AudioTrack audioTrackA = as.a(ue2Var2);
        videoPlayer.Q0(new b75(vd7Var));
        ue2 ue2Var3 = zu7Var.A;
        w27Var.getClass();
        SubtitleTrack subtitleTrackA2 = w27.a(ue2Var3);
        ue2 ue2Var4 = zu7Var2.A;
        asVar.getClass();
        AudioTrack audioTrackA2 = as.a(ue2Var4);
        videoPlayer.Q0(new y65(subtitleTrackA2, subtitleTrackA));
        videoPlayer.Q0(new o65(audioTrackA2, audioTrackA));
    }

    public final void p(float f) {
        VideoPlayer videoPlayer = this.x;
        if (videoPlayer.K0()) {
            return;
        }
        videoPlayer.S0(f);
    }

    public final void q(int i, y54 y54Var) {
        VideoPlayer videoPlayer = this.x;
        if (i == 0) {
            u65 u65Var = new u65();
            wj3[] wj3VarArr = VideoPlayer.j0;
            videoPlayer.Q0(u65Var);
        } else {
            videoPlayer.T = 0.0f;
            videoPlayer.U = false;
        }
        videoPlayer.D.z(false);
    }

    public final void u(int i) {
        VideoPlayer videoPlayer = this.x;
        wx1 wx1Var = videoPlayer.F;
        if (i == 1) {
            wx1Var.z1();
            if (wx1Var.t0.f != null) {
                return;
            }
        }
        if (i == 3) {
            videoPlayer.T = wx1Var.getDuration() / 1000.0f;
            videoPlayer.U = wx1Var.S0();
        }
        VideoPlayer.E0(videoPlayer, VideoPlayer.D0(videoPlayer, i), null);
    }
}
