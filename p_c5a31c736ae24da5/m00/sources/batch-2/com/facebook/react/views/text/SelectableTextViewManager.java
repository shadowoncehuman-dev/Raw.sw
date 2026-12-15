package com.facebook.react.views.text;

import defpackage.nu5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\nB\u0015\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/facebook/react/views/text/SelectableTextViewManager;", "Lcom/facebook/react/views/text/ReactTextViewManager;", "Lnu5;", "reactTextViewManagerCallback", "<init>", "(Lnu5;)V", "", "getName", "()Ljava/lang/String;", "Companion", "si6", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SelectableTextViewManager extends ReactTextViewManager {
    public static final si6 Companion = new si6();
    public static final String REACT_CLASS = "RCTSelectableText";

    public /* synthetic */ SelectableTextViewManager(nu5 nu5Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : nu5Var);
    }

    @Override // com.facebook.react.views.text.ReactTextViewManager
    public String getName() {
        return REACT_CLASS;
    }

    public SelectableTextViewManager() {
        this(null, 1, null);
    }

    public SelectableTextViewManager(nu5 nu5Var) {
        super(nu5Var);
    }
}
