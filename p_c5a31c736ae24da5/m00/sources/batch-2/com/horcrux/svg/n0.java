package com.horcrux.svg;

import com.facebook.react.module.model.ReactModuleInfo;
import defpackage.jq5;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n0 implements jq5 {
    @Override // defpackage.jq5
    public final Map a() {
        HashMap map = new HashMap();
        Class[] clsArr = {SvgViewModule.class, RNSVGRenderableManager.class, SvgSoundModule.class};
        for (int i = 0; i < 3; i++) {
            Class cls = clsArr[i];
            iq5 iq5Var = (iq5) cls.getAnnotation(iq5.class);
            String strName = iq5Var.name();
            String strName2 = iq5Var.name();
            String name = cls.getName();
            boolean zCanOverrideExistingModule = iq5Var.canOverrideExistingModule();
            boolean zNeedsEagerInit = iq5Var.needsEagerInit();
            iq5Var.isCxxModule();
            map.put(strName, new ReactModuleInfo(strName2, name, zCanOverrideExistingModule, zNeedsEagerInit, true));
        }
        return map;
    }
}
