package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.QwertyKeyListener;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class co5 implements TextWatcher {
    public final /* synthetic */ fo5 x;

    public co5(fo5 fo5Var) {
        this.x = fo5Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        editable.getClass();
        fo5 fo5Var = this.x;
        if (fo5Var.F || (copyOnWriteArrayList = fo5Var.J) == null) {
            return;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ((TextWatcher) it.next()).afterTextChanged(editable);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        charSequence.getClass();
        fo5 fo5Var = this.x;
        if (fo5Var.F || (copyOnWriteArrayList = fo5Var.J) == null) {
            return;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ((TextWatcher) it.next()).beforeTextChanged(charSequence, i, i2, i3);
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        charSequence.getClass();
        QwertyKeyListener qwertyKeyListener = fo5.q0;
        fo5 fo5Var = this.x;
        if (!fo5Var.F && (copyOnWriteArrayList = fo5Var.J) != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((TextWatcher) it.next()).onTextChanged(charSequence, i, i2, i3);
            }
        }
        fo5Var.l();
        fo5Var.i();
    }
}
