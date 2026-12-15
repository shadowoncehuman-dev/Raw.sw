package com.bumptech.glide.request;

import defpackage.h26;
import defpackage.p26;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ThumbnailRequestCoordinator implements p26, h26 {
    private volatile h26 full;
    private o26 fullState;
    private boolean isRunningDuringBegin;
    private final p26 parent;
    private final Object requestLock;
    private volatile h26 thumb;
    private o26 thumbState;

    public ThumbnailRequestCoordinator(Object obj, p26 p26Var) {
        o26 o26Var = o26.A;
        this.fullState = o26Var;
        this.thumbState = o26Var;
        this.requestLock = obj;
        this.parent = p26Var;
    }

    private boolean parentCanNotifyCleared() {
        p26 p26Var = this.parent;
        return p26Var == null || p26Var.canNotifyCleared(this);
    }

    private boolean parentCanNotifyStatusChanged() {
        p26 p26Var = this.parent;
        return p26Var == null || p26Var.canNotifyStatusChanged(this);
    }

    private boolean parentCanSetImage() {
        p26 p26Var = this.parent;
        return p26Var == null || p26Var.canSetImage(this);
    }

    @Override // defpackage.h26
    public void begin() {
        synchronized (this.requestLock) {
            try {
                this.isRunningDuringBegin = true;
                try {
                    if (this.fullState != o26.B) {
                        o26 o26Var = this.thumbState;
                        o26 o26Var2 = o26.y;
                        if (o26Var != o26Var2) {
                            this.thumbState = o26Var2;
                            this.thumb.begin();
                        }
                    }
                    if (this.isRunningDuringBegin) {
                        o26 o26Var3 = this.fullState;
                        o26 o26Var4 = o26.y;
                        if (o26Var3 != o26Var4) {
                            this.fullState = o26Var4;
                            this.full.begin();
                        }
                    }
                    this.isRunningDuringBegin = false;
                } catch (Throwable th) {
                    this.isRunningDuringBegin = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.p26
    public boolean canNotifyCleared(h26 h26Var) {
        boolean z;
        synchronized (this.requestLock) {
            try {
                z = parentCanNotifyCleared() && h26Var.equals(this.full) && this.fullState != o26.z;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.p26
    public boolean canNotifyStatusChanged(h26 h26Var) {
        boolean z;
        synchronized (this.requestLock) {
            try {
                z = parentCanNotifyStatusChanged() && h26Var.equals(this.full) && !isAnyResourceSet();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.p26
    public boolean canSetImage(h26 h26Var) {
        boolean z;
        synchronized (this.requestLock) {
            try {
                z = parentCanSetImage() && (h26Var.equals(this.full) || this.fullState != o26.B);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.h26
    public void clear() {
        synchronized (this.requestLock) {
            this.isRunningDuringBegin = false;
            o26 o26Var = o26.A;
            this.fullState = o26Var;
            this.thumbState = o26Var;
            this.thumb.clear();
            this.full.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [p26] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // defpackage.p26
    public p26 getRoot() {
        ?? root;
        synchronized (this.requestLock) {
            try {
                p26 p26Var = this.parent;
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

    @Override // defpackage.p26, defpackage.h26
    public boolean isAnyResourceSet() {
        boolean z;
        synchronized (this.requestLock) {
            try {
                z = this.thumb.isAnyResourceSet() || this.full.isAnyResourceSet();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.h26
    public boolean isCleared() {
        boolean z;
        synchronized (this.requestLock) {
            z = this.fullState == o26.A;
        }
        return z;
    }

    @Override // defpackage.h26
    public boolean isComplete() {
        boolean z;
        synchronized (this.requestLock) {
            z = this.fullState == o26.B;
        }
        return z;
    }

    @Override // defpackage.h26
    public boolean isEquivalentTo(h26 h26Var) {
        if (h26Var instanceof ThumbnailRequestCoordinator) {
            ThumbnailRequestCoordinator thumbnailRequestCoordinator = (ThumbnailRequestCoordinator) h26Var;
            if (this.full != null ? this.full.isEquivalentTo(thumbnailRequestCoordinator.full) : thumbnailRequestCoordinator.full == null) {
                if (this.thumb == null) {
                    if (thumbnailRequestCoordinator.thumb == null) {
                        return true;
                    }
                } else if (this.thumb.isEquivalentTo(thumbnailRequestCoordinator.thumb)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.h26
    public boolean isRunning() {
        boolean z;
        synchronized (this.requestLock) {
            z = this.fullState == o26.y;
        }
        return z;
    }

    @Override // defpackage.p26
    public void onRequestFailed(h26 h26Var) {
        synchronized (this.requestLock) {
            try {
                if (!h26Var.equals(this.full)) {
                    this.thumbState = o26.C;
                    return;
                }
                this.fullState = o26.C;
                p26 p26Var = this.parent;
                if (p26Var != null) {
                    p26Var.onRequestFailed(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.p26
    public void onRequestSuccess(h26 h26Var) {
        synchronized (this.requestLock) {
            try {
                if (h26Var.equals(this.thumb)) {
                    this.thumbState = o26.B;
                    return;
                }
                this.fullState = o26.B;
                p26 p26Var = this.parent;
                if (p26Var != null) {
                    p26Var.onRequestSuccess(this);
                }
                if (!this.thumbState.x) {
                    this.thumb.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.h26
    public void pause() {
        synchronized (this.requestLock) {
            try {
                if (!this.thumbState.x) {
                    this.thumbState = o26.z;
                    this.thumb.pause();
                }
                if (!this.fullState.x) {
                    this.fullState = o26.z;
                    this.full.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setRequests(h26 h26Var, h26 h26Var2) {
        this.full = h26Var;
        this.thumb = h26Var2;
    }
}
