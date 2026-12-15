package io.sentry.react;

import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.q4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a implements q4 {
    public final List a;

    public a(q4... q4VarArr) {
        ArrayList arrayList = new ArrayList(q4VarArr.length);
        for (q4 q4Var : q4VarArr) {
            Objects.requireNonNull(q4Var);
            arrayList.add(q4Var);
        }
        this.a = Collections.unmodifiableList(arrayList);
    }

    public final void a(SentryAndroidOptions sentryAndroidOptions) {
        for (q4 q4Var : this.a) {
            if (q4Var != null) {
                q4Var.a(sentryAndroidOptions);
            }
        }
    }
}
