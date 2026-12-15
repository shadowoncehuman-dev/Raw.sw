package com.testranker.android;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import com.facebook.react.bridge.ReactMarker;
import defpackage.f66;
import defpackage.qm5;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class MainActivity extends qm5 {
    public boolean Y;

    @Override // defpackage.qm5, defpackage.u81
    public final void b() {
        if (Build.VERSION.SDK_INT > 30) {
            super.b();
        } else {
            if (moveTaskToBack(false)) {
                return;
            }
            super.b();
        }
    }

    @Override // defpackage.qm5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z = bundle != null;
        if (!ai.a) {
            ai.a = true;
            ai.b = z;
        }
        if (bundle != null) {
            Intent intent = new Intent(getIntent());
            intent.replaceExtras(new Bundle());
            intent.setData(null);
            setIntent(intent);
        }
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        if (!f66.c) {
            f66.c = true;
            ko5 ko5Var = ko5.e;
            ko5Var.a(R.font.xml_inter_400regular, applicationContext, "Inter_400Regular");
            ko5Var.a(R.font.xml_inter_500medium, applicationContext, "Inter_500Medium");
            ko5Var.a(R.font.xml_inter_600semi_bold, applicationContext, "Inter_600SemiBold");
            ko5Var.a(R.font.xml_inter_700bold, applicationContext, "Inter_700Bold");
            ko5Var.a(R.font.xml_noto_sans_devanagari_400regular, applicationContext, "NotoSansDevanagari_400Regular");
            ko5Var.a(R.font.xml_noto_sans_devanagari_500medium, applicationContext, "NotoSansDevanagari_500Medium");
            ko5Var.a(R.font.xml_noto_sans_devanagari_600semi_bold, applicationContext, "NotoSansDevanagari_600SemiBold");
            ko5Var.a(R.font.xml_noto_sans_devanagari_700bold, applicationContext, "NotoSansDevanagari_700Bold");
            ko5Var.a(R.font.xml_noto_sans_400regular, applicationContext, "NotoSans_400Regular");
            ko5Var.a(R.font.xml_noto_sans_700bold, applicationContext, "NotoSans_700Bold");
            ko5Var.a(R.font.xml_jet_brains_mono_400regular, applicationContext, "JetBrainsMono_400Regular");
            ko5Var.a(R.font.xml_jet_brains_mono_500medium, applicationContext, "JetBrainsMono_500Medium");
            ko5Var.a(R.font.xml_jet_brains_mono_600semi_bold, applicationContext, "JetBrainsMono_600SemiBold");
            ko5Var.a(R.font.xml_jet_brains_mono_700bold, applicationContext, "JetBrainsMono_700Bold");
            ko5Var.a(R.font.xml_anton_400regular, applicationContext, "Anton_400Regular");
            ko5Var.a(R.font.xml_rajdhani_300light, applicationContext, "Rajdhani_300Light");
            ko5Var.a(R.font.xml_rajdhani_400regular, applicationContext, "Rajdhani_400Regular");
            ko5Var.a(R.font.xml_rajdhani_500medium, applicationContext, "Rajdhani_500Medium");
            ko5Var.a(R.font.xml_rajdhani_600semi_bold, applicationContext, "Rajdhani_600SemiBold");
            ko5Var.a(R.font.xml_rajdhani_700bold, applicationContext, "Rajdhani_700Bold");
        }
        boolean z2 = wu6.a;
        int i = Build.VERSION.SDK_INT;
        u9 vu6Var = i >= 31 ? new vu6(this) : new u9(this);
        vu6Var.a();
        ReactMarker.addListener(wu6.d);
        View viewFindViewById = findViewById(android.R.id.content);
        viewFindViewById.getViewTreeObserver().addOnPreDrawListener(new ju0(3, viewFindViewById));
        vu6Var.c(new a66(12));
        super.onCreate(null);
        if (i < 31 || i > 33) {
            return;
        }
        n82.u(y66.l(this));
    }

    @Override // defpackage.qm5, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        if (this.Y) {
            return;
        }
        setIntent(intent);
    }

    @Override // defpackage.qm5, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.Y = true;
    }
}
