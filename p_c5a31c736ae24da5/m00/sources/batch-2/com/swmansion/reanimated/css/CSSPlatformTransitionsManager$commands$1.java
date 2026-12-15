package com.swmansion.reanimated.css;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final /* synthetic */ class CSSPlatformTransitionsManager$commands$1 extends yk2 implements Function1 {
    public CSSPlatformTransitionsManager$commands$1(Object obj) {
        super(1, obj, CSSPlatformTransitionsManager.class, "executeCommand", "executeCommand(Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$Command;)V", 0);
    }

    public final void invoke(CSSPlatformTransitionsManager.Command command) {
        command.getClass();
        ((CSSPlatformTransitionsManager) ((hb0) this).receiver).executeCommand(command);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((CSSPlatformTransitionsManager.Command) obj);
        return Unit.INSTANCE;
    }
}
