package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ja8 extends Fragment implements cr3 {
    public static final WeakHashMap y = new WeakHashMap();
    public final qi2 x = new qi2();

    public final void c(String str, h98 h98Var) {
        this.x.b0(str, h98Var);
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.x.z).values().iterator();
        while (it.hasNext()) {
            ((h98) it.next()).getClass();
        }
    }

    public final h98 f(String str, Class cls) {
        return (h98) cls.cast(((Map) this.x.z).get(str));
    }

    public final Activity g() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        this.x.d0(i, i2, intent);
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.x.c0(bundle);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        qi2 qi2Var = this.x;
        qi2Var.y = 5;
        Iterator it = ((Map) qi2Var.z).values().iterator();
        while (it.hasNext()) {
            ((h98) it.next()).d();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        qi2 qi2Var = this.x;
        qi2Var.y = 3;
        Iterator it = ((Map) qi2Var.z).values().iterator();
        while (it.hasNext()) {
            ((h98) it.next()).e();
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.x.e0(bundle);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        qi2 qi2Var = this.x;
        qi2Var.y = 2;
        Iterator it = ((Map) qi2Var.z).values().iterator();
        while (it.hasNext()) {
            ((h98) it.next()).f();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        qi2 qi2Var = this.x;
        qi2Var.y = 4;
        Iterator it = ((Map) qi2Var.z).values().iterator();
        while (it.hasNext()) {
            ((h98) it.next()).g();
        }
    }
}
