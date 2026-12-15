package io.sentry;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class v6 extends vv6 {
    public static final List w = Collections.unmodifiableList(Arrays.asList("Content-Type", "Content-Length", "Accept"));
    public Double f;
    public Double g;
    public io.sentry.protocol.u n;
    public List r;
    public List s;
    public boolean t;
    public List u;
    public List v;
    public volatile boolean e = false;
    public final u6 h = u6.MEDIUM;
    public final int i = 1;
    public final long j = 30000L;
    public final long k = 5000L;
    public final long l = 3600000L;
    public final boolean m = true;
    public boolean o = false;
    public m4 p = m4.PIXEL_COPY;
    public boolean q = false;

    public v6(boolean z, io.sentry.protocol.u uVar) {
        List list = Collections.EMPTY_LIST;
        this.r = list;
        this.s = list;
        this.t = true;
        List list2 = w;
        this.u = list2;
        this.v = list2;
        if (z) {
            return;
        }
        ((CopyOnWriteArraySet) ((vv6) this).c).add("android.widget.TextView");
        ((CopyOnWriteArraySet) ((vv6) this).c).add("android.widget.ImageView");
        ((CopyOnWriteArraySet) ((vv6) this).c).add("android.webkit.WebView");
        ((CopyOnWriteArraySet) ((vv6) this).c).add("android.widget.VideoView");
        ((CopyOnWriteArraySet) ((vv6) this).c).add("androidx.camera.view.PreviewView");
        ((CopyOnWriteArraySet) ((vv6) this).c).add("androidx.media3.ui.PlayerView");
        ((CopyOnWriteArraySet) ((vv6) this).c).add("com.google.android.exoplayer2.ui.PlayerView");
        ((CopyOnWriteArraySet) ((vv6) this).c).add("com.google.android.exoplayer2.ui.StyledPlayerView");
        this.n = uVar;
    }

    public final void A(boolean z) {
        this.t = z;
    }

    public final void B(Double d) {
        if (io.sentry.util.c.n(d, true)) {
            this.g = d;
        } else {
            a2.k(d, " is not valid. Use null to disable or values >= 0.0 and <= 1.0.", "The value ");
        }
    }

    public final void C(Double d) {
        if (io.sentry.util.c.n(d, true)) {
            this.f = d;
        } else {
            a2.k(d, " is not valid. Use null to disable or values >= 0.0 and <= 1.0.", "The value ");
        }
    }

    public final void b(String str) {
        p();
        super.b(str);
    }

    public final void n(boolean z) {
        if (!z) {
            p();
        }
        super.n(z);
    }

    public final void o(boolean z) {
        if (!z) {
            p();
        }
        super.o(z);
    }

    public final void p() {
        if (this.e) {
            return;
        }
        this.e = true;
        io.sentry.util.c.a("ReplayCustomMasking");
    }

    public final List q() {
        return this.r;
    }

    public final List r() {
        return this.s;
    }

    public final List s() {
        return this.u;
    }

    public final List t() {
        return this.v;
    }

    public final Double u() {
        return this.g;
    }

    public final Double v() {
        return this.f;
    }

    public final boolean w() {
        return this.q;
    }

    public final boolean x() {
        return this.t;
    }

    public final void y(boolean z) {
        this.q = z;
    }

    public final void z(boolean z) {
        this.o = z;
    }
}
