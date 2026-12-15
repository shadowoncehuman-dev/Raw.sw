package io.github.expo.modules.v2.async;

import defpackage.fv0;
import defpackage.hv0;
import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010¨\u0006\u0011"}, d2 = {"Lio/github/expo/modules/v2/async/JSDispatcher;", "Lhv0;", "Lio/github/expo/modules/v2/async/JSScheduler;", "scheduler", "<init>", "(Lio/github/expo/modules/v2/async/JSScheduler;)V", "Lfv0;", "context", "Ljava/lang/Runnable;", "block", "", "dispatch", "(Lfv0;Ljava/lang/Runnable;)V", "", "toString", "()Ljava/lang/String;", "Lio/github/expo/modules/v2/async/JSScheduler;", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class JSDispatcher extends hv0 {
    private final JSScheduler scheduler;

    public JSDispatcher(JSScheduler jSScheduler) {
        jSScheduler.getClass();
        this.scheduler = jSScheduler;
    }

    @Override // defpackage.hv0
    public void dispatch(fv0 context, Runnable block) {
        context.getClass();
        block.getClass();
        this.scheduler.post(block);
    }

    @Override // defpackage.hv0
    public String toString() {
        return "JSDispatcher";
    }
}
