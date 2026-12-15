package defpackage;

import android.app.RemoteInput;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d16 {
    public final CharSequence a;
    public final Bundle b;
    public final HashSet c;

    public d16(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput a(d16 d16Var) {
        d16Var.getClass();
        RemoteInput.Builder builderAddExtras = new RemoteInput.Builder("userTextResponse").setLabel(d16Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(d16Var.b);
        if (Build.VERSION.SDK_INT >= 26) {
            Iterator it = d16Var.c.iterator();
            while (it.hasNext()) {
                wd.s(builderAddExtras, (String) it.next());
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            yi.r(builderAddExtras);
        }
        return builderAddExtras.build();
    }

    public static RemoteInput[] b(d16[] d16VarArr) {
        if (d16VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[d16VarArr.length];
        for (int i = 0; i < d16VarArr.length; i++) {
            remoteInputArr[i] = a(d16VarArr[i]);
        }
        return remoteInputArr;
    }

    public static Intent c(Intent intent) {
        ClipData clipData = intent.getClipData();
        if (clipData == null) {
            return null;
        }
        ClipDescription description = clipData.getDescription();
        if (description.hasMimeType("text/vnd.android.intent") && description.getLabel().toString().contentEquals("android.remoteinput.results")) {
            return clipData.getItemAt(0).getIntent();
        }
        return null;
    }
}
