package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tt1 implements p26, h26 {
    public final Object a;
    public final p26 b;
    public volatile h26 c;
    public volatile h26 d;
    public o26 e;
    public o26 f;

    public tt1(Object obj, p26 p26Var) {
        o26 o26Var = o26.CLEARED;
        this.e = o26Var;
        this.f = o26Var;
        this.a = obj;
        this.b = p26Var;
    }

    public final void begin() {
        synchronized (this.a) {
            try {
                o26 o26Var = this.e;
                o26 o26Var2 = o26.RUNNING;
                if (o26Var != o26Var2) {
                    this.e = o26Var2;
                    this.c.begin();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean canNotifyCleared(h26 h26Var) {
        boolean z;
        synchronized (this.a) {
            p26 p26Var = this.b;
            z = (p26Var == null || p26Var.canNotifyCleared(this)) && h26Var.equals(this.c);
        }
        return z;
    }

    public final boolean canNotifyStatusChanged(h26 h26Var) {
        boolean z;
        boolean zEquals;
        o26 o26Var;
        synchronized (this.a) {
            p26 p26Var = this.b;
            z = false;
            if (p26Var == null || p26Var.canNotifyStatusChanged(this)) {
                o26 o26Var2 = this.e;
                o26 o26Var3 = o26.FAILED;
                if (o26Var2 != o26Var3) {
                    zEquals = h26Var.equals(this.c);
                } else {
                    zEquals = h26Var.equals(this.d) && ((o26Var = this.f) == o26.SUCCESS || o26Var == o26Var3);
                }
                if (zEquals) {
                    z = true;
                }
            }
        }
        return z;
    }

    public final boolean canSetImage(h26 h26Var) {
        boolean z;
        synchronized (this.a) {
            p26 p26Var = this.b;
            z = p26Var == null || p26Var.canSetImage(this);
        }
        return z;
    }

    public final void clear() {
        synchronized (this.a) {
            try {
                o26 o26Var = o26.CLEARED;
                this.e = o26Var;
                this.c.clear();
                if (this.f != o26Var) {
                    this.f = o26Var;
                    this.d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [p26] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public final p26 getRoot() {
        ?? root;
        synchronized (this.a) {
            try {
                p26 p26Var = this.b;
                this = this;
                if (p26Var != null) {
                    root = p26Var.getRoot();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    public final boolean isAnyResourceSet() {
        boolean z;
        synchronized (this.a) {
            try {
                z = this.c.isAnyResourceSet() || this.d.isAnyResourceSet();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final boolean isCleared() {
        boolean z;
        synchronized (this.a) {
            try {
                o26 o26Var = this.e;
                o26 o26Var2 = o26.CLEARED;
                z = o26Var == o26Var2 && this.f == o26Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final boolean isComplete() {
        boolean z;
        synchronized (this.a) {
            try {
                o26 o26Var = this.e;
                o26 o26Var2 = o26.SUCCESS;
                z = o26Var == o26Var2 || this.f == o26Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final boolean isEquivalentTo(h26 h26Var) {
        if (h26Var instanceof tt1) {
            tt1 tt1Var = (tt1) h26Var;
            if (this.c.isEquivalentTo(tt1Var.c) && this.d.isEquivalentTo(tt1Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final boolean isRunning() {
        boolean z;
        synchronized (this.a) {
            try {
                o26 o26Var = this.e;
                o26 o26Var2 = o26.RUNNING;
                z = o26Var == o26Var2 || this.f == o26Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final void onRequestFailed(h26 h26Var) {
        synchronized (this.a) {
            try {
                if (h26Var.equals(this.d)) {
                    this.f = o26.FAILED;
                    p26 p26Var = this.b;
                    if (p26Var != null) {
                        p26Var.onRequestFailed(this);
                    }
                    return;
                }
                this.e = o26.FAILED;
                o26 o26Var = this.f;
                o26 o26Var2 = o26.RUNNING;
                if (o26Var != o26Var2) {
                    this.f = o26Var2;
                    this.d.begin();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void onRequestSuccess(h26 h26Var) {
        synchronized (this.a) {
            try {
                if (h26Var.equals(this.c)) {
                    this.e = o26.SUCCESS;
                } else if (h26Var.equals(this.d)) {
                    this.f = o26.SUCCESS;
                }
                p26 p26Var = this.b;
                if (p26Var != null) {
                    p26Var.onRequestSuccess(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void pause() {
        synchronized (this.a) {
            try {
                o26 o26Var = this.e;
                o26 o26Var2 = o26.RUNNING;
                if (o26Var == o26Var2) {
                    this.e = o26.PAUSED;
                    this.c.pause();
                }
                if (this.f == o26Var2) {
                    this.f = o26.PAUSED;
                    this.d.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
