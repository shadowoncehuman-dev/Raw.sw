package defpackage;

import android.content.SharedPreferences;
import android.os.SystemClock;
import java.io.File;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class py6 implements f44 {
    public final Object A;
    public Object B;
    public long x;
    public long y;
    public boolean z;

    public py6(ph8 ph8Var, String str, long j) {
        Objects.requireNonNull(ph8Var);
        this.B = ph8Var;
        lq7.i(str);
        this.A = str;
        this.x = j;
    }

    public void a(b55 b55Var) {
        if (this.z) {
            b(f());
        }
        this.B = b55Var;
    }

    public void b(long j) {
        this.x = j;
        if (this.z) {
            ((j57) this.A).getClass();
            this.y = SystemClock.elapsedRealtime();
        }
    }

    public void c() {
        if (this.z) {
            return;
        }
        ((j57) this.A).getClass();
        this.y = SystemClock.elapsedRealtime();
        this.z = true;
    }

    public long d() {
        if (!this.z) {
            this.z = true;
            ph8 ph8Var = (ph8) this.B;
            this.y = ph8Var.k1().getLong((String) this.A, this.x);
        }
        return this.y;
    }

    public b55 e() {
        return (b55) this.B;
    }

    public long f() {
        long j = this.x;
        if (!this.z) {
            return j;
        }
        ((j57) this.A).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.y;
        b55 b55Var = (b55) this.B;
        return (b55Var.a == 1.0f ? sq7.O(jElapsedRealtime) : jElapsedRealtime * ((long) b55Var.c)) + j;
    }

    public void h(long j) {
        SharedPreferences.Editor editorEdit = ((ph8) this.B).k1().edit();
        editorEdit.putLong((String) this.A, j);
        editorEdit.apply();
        this.y = j;
    }

    public py6(j57 j57Var) {
        this.A = j57Var;
        this.B = b55.d;
    }

    public py6(long j, long j2, boolean z, File file, HashMap map) {
        this.x = j;
        this.A = file;
        this.y = j2;
        this.B = map;
        this.z = z;
    }
}
