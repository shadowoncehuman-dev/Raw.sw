package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u85 implements j86 {
    public final j86 x;
    public final long y;
    public final /* synthetic */ a95 z;

    public u85(a95 a95Var, j86 j86Var) {
        j86Var.getClass();
        this.z = a95Var;
        this.x = j86Var;
        this.y = qx4.j();
    }

    public final void N(int i, String str) {
        str.getClass();
        if (this.z.e.get()) {
            v05.b0(21, "Statement is recycled");
            throw null;
        }
        if (this.y == qx4.j()) {
            this.x.N(i, str);
        } else {
            v05.b0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    public final void R(double d) {
        if (this.z.e.get()) {
            v05.b0(21, "Statement is recycled");
            throw null;
        }
        if (this.y == qx4.j()) {
            this.x.R(d);
        } else {
            v05.b0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        if (this.z.e.get()) {
            v05.b0(21, "Statement is recycled");
            throw null;
        }
        if (this.y == qx4.j()) {
            this.x.close();
        } else {
            v05.b0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    public final String d0(int i) {
        if (this.z.e.get()) {
            v05.b0(21, "Statement is recycled");
            throw null;
        }
        if (this.y == qx4.j()) {
            return this.x.d0(i);
        }
        v05.b0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    public final int getColumnCount() {
        if (this.z.e.get()) {
            v05.b0(21, "Statement is recycled");
            throw null;
        }
        if (this.y == qx4.j()) {
            return this.x.getColumnCount();
        }
        v05.b0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    public final String getColumnName(int i) {
        if (this.z.e.get()) {
            v05.b0(21, "Statement is recycled");
            throw null;
        }
        if (this.y == qx4.j()) {
            return this.x.getColumnName(i);
        }
        v05.b0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    public final double getDouble(int i) {
        if (this.z.e.get()) {
            v05.b0(21, "Statement is recycled");
            throw null;
        }
        if (this.y == qx4.j()) {
            return this.x.getDouble(i);
        }
        v05.b0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    public final long getLong(int i) {
        if (this.z.e.get()) {
            v05.b0(21, "Statement is recycled");
            throw null;
        }
        if (this.y == qx4.j()) {
            return this.x.getLong(i);
        }
        v05.b0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    public final void h(int i, long j) {
        if (this.z.e.get()) {
            v05.b0(21, "Statement is recycled");
            throw null;
        }
        if (this.y == qx4.j()) {
            this.x.h(i, j);
        } else {
            v05.b0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    public final boolean isNull(int i) {
        if (this.z.e.get()) {
            v05.b0(21, "Statement is recycled");
            throw null;
        }
        if (this.y == qx4.j()) {
            return this.x.isNull(i);
        }
        v05.b0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    public final void k(int i) {
        if (this.z.e.get()) {
            v05.b0(21, "Statement is recycled");
            throw null;
        }
        if (this.y == qx4.j()) {
            this.x.k(i);
        } else {
            v05.b0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    public final void reset() {
        if (this.z.e.get()) {
            v05.b0(21, "Statement is recycled");
            throw null;
        }
        if (this.y == qx4.j()) {
            this.x.reset();
        } else {
            v05.b0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    public final boolean v0() {
        if (this.z.e.get()) {
            v05.b0(21, "Statement is recycled");
            throw null;
        }
        if (this.y == qx4.j()) {
            return this.x.v0();
        }
        v05.b0(21, "Attempted to use statement on a different thread");
        throw null;
    }
}
