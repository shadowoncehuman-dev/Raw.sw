package io.sentry.android.replay;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n {
    public final long a;
    public final w b;
    public final io.sentry.protocol.w c;
    public final io.sentry.android.replay.capture.c d;

    public n(long j, w wVar, io.sentry.protocol.w wVar2, io.sentry.android.replay.capture.c cVar) {
        wVar.getClass();
        wVar2.getClass();
        this.a = j;
        this.b = wVar;
        this.c = wVar2;
        this.d = cVar;
    }

    public static n a(n nVar, w wVar, io.sentry.protocol.w wVar2, io.sentry.android.replay.capture.c cVar, int i) {
        long j = nVar.a;
        if ((i & 2) != 0) {
            wVar = nVar.b;
        }
        w wVar3 = wVar;
        if ((i & 4) != 0) {
            wVar2 = nVar.c;
        }
        io.sentry.protocol.w wVar4 = wVar2;
        if ((i & 8) != 0) {
            cVar = nVar.d;
        }
        wVar3.getClass();
        wVar4.getClass();
        return new n(j, wVar3, wVar4, cVar);
    }

    public final boolean b() {
        w wVar = w.STARTED;
        w wVar2 = this.b;
        return wVar2.compareTo(wVar) >= 0 && wVar2.compareTo(w.STOPPED) < 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.a == nVar.a && this.b == nVar.b && t73.d(this.c, nVar.c) && t73.d(this.d, nVar.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31)) * 31;
        io.sentry.android.replay.capture.c cVar = this.d;
        return iHashCode + (cVar == null ? 0 : cVar.hashCode());
    }

    public final String toString() {
        return "ReplayState(generation=" + this.a + ", lifecycleState=" + this.b + ", replayId=" + this.c + ", captureStrategy=" + this.d + ')';
    }
}
