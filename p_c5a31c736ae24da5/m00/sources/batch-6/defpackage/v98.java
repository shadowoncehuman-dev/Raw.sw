package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.util.Base64;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v98 extends so2 {
    public final GoogleSignInOptions W;

    public v98(Context context, Looper looper, sa6 sa6Var, GoogleSignInOptions googleSignInOptions, d88 d88Var, d88 d88Var2) {
        cp2 cp2Var;
        super(context, looper, 91, sa6Var, d88Var, d88Var2, 0);
        Set<Scope> set = (Set) sa6Var.z;
        if (googleSignInOptions != null) {
            cp2Var = new cp2();
            cp2Var.a = new HashSet();
            cp2Var.h = new HashMap();
            cp2Var.a = new HashSet(googleSignInOptions.y);
            cp2Var.b = googleSignInOptions.B;
            cp2Var.c = googleSignInOptions.C;
            cp2Var.d = googleSignInOptions.A;
            cp2Var.e = googleSignInOptions.D;
            cp2Var.f = googleSignInOptions.z;
            cp2Var.g = googleSignInOptions.E;
            cp2Var.h = GoogleSignInOptions.c(googleSignInOptions.F);
            cp2Var.i = googleSignInOptions.G;
        } else {
            cp2Var = new cp2();
            cp2Var.a = new HashSet();
            cp2Var.h = new HashMap();
        }
        byte[] bArr = new byte[16];
        o98.a.nextBytes(bArr);
        cp2Var.i = Base64.encodeToString(bArr, 11);
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = cp2Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = cp2Var.a;
        if (hashSet2.contains(GoogleSignInOptions.K)) {
            Scope scope2 = GoogleSignInOptions.J;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (cp2Var.d && (cp2Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.I);
        }
        this.W = new GoogleSignInOptions(3, new ArrayList(hashSet2), cp2Var.f, cp2Var.d, cp2Var.b, cp2Var.c, cp2Var.e, cp2Var.g, cp2Var.h, cp2Var.i);
    }

    public final int g() {
        return 12451000;
    }

    public final IInterface m(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof aa8 ? (aa8) iInterfaceQueryLocalInterface : new aa8(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", 1);
    }

    public final String t() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    public final String u() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
