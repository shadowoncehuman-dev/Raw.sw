package io.sentry.android.replay;

import io.sentry.s6;
import java.util.Date;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d {
    public final b0 a;
    public final j b;
    public final Date c;
    public final int d;
    public final long e;
    public final s6 f;
    public final String g;
    public final List h;

    public d(b0 b0Var, j jVar, Date date, int i, long j, s6 s6Var, String str, List list) {
        this.a = b0Var;
        this.b = jVar;
        this.c = date;
        this.d = i;
        this.e = j;
        this.f = s6Var;
        this.g = str;
        this.h = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.a.equals(dVar.a) && this.b == dVar.b && this.c.equals(dVar.c) && this.d == dVar.d && this.e == dVar.e && this.f == dVar.f && t73.d(this.g, dVar.g) && this.h.equals(dVar.h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + d37.f(d37.d(this.d, (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31), 31, this.e)) * 31;
        String str = this.g;
        return this.h.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "LastSegmentData(recorderConfig=" + this.a + ", cache=" + this.b + ", timestamp=" + this.c + ", id=" + this.d + ", duration=" + this.e + ", replayType=" + this.f + ", screenAtStart=" + this.g + ", events=" + this.h + ')';
    }
}
