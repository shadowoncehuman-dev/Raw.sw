package defpackage;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Bundle;
import kotlin.Metadata;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lo9;", "Ljh1;", "Landroid/content/DialogInterface$OnClickListener;", "<init>", "()V", "qj8", "ReactAndroid"}, k = WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER, mv = {2, 2, 0}, xi = 48)
public final class o9 extends jh1 implements DialogInterface.OnClickListener {
    public final kh1 J0;

    public o9(kh1 kh1Var, Bundle bundle) {
        this.J0 = kh1Var;
        Y(bundle);
    }

    public final Dialog b0() {
        xf2 xf2VarU = U();
        Bundle bundle = ((uf2) this).C;
        if (bundle == null) {
            c82.i(this, " does not have any arguments.", "Fragment ");
            return null;
        }
        TypedArray typedArrayObtainStyledAttributes = xf2VarU.obtainStyledAttributes(fi5.j);
        typedArrayObtainStyledAttributes.getClass();
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(117);
        typedArrayObtainStyledAttributes.recycle();
        if (!zHasValue) {
            AlertDialog.Builder builder = new AlertDialog.Builder(xf2VarU);
            if (bundle.containsKey("title")) {
                String string = bundle.getString("title");
                sn2.c(string);
                builder.setCustomTitle(qj8.i(xf2VarU, string));
            }
            if (bundle.containsKey("button_positive")) {
                builder.setPositiveButton(bundle.getString("button_positive"), this);
            }
            if (bundle.containsKey("button_negative")) {
                builder.setNegativeButton(bundle.getString("button_negative"), this);
            }
            if (bundle.containsKey("button_neutral")) {
                builder.setNeutralButton(bundle.getString("button_neutral"), this);
            }
            if (bundle.containsKey("message")) {
                builder.setMessage(bundle.getString("message"));
            }
            if (bundle.containsKey("items")) {
                builder.setItems(bundle.getCharSequenceArray("items"), this);
            }
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.getClass();
            return alertDialogCreate;
        }
        m9 m9Var = new m9(xf2VarU);
        boolean zContainsKey = bundle.containsKey("title");
        i9 i9Var = m9Var.a;
        if (zContainsKey) {
            String string2 = bundle.getString("title");
            sn2.c(string2);
            i9Var.e = qj8.i(xf2VarU, string2);
        }
        if (bundle.containsKey("button_positive")) {
            i9Var.g = bundle.getString("button_positive");
            i9Var.h = this;
        }
        if (bundle.containsKey("button_negative")) {
            i9Var.i = bundle.getString("button_negative");
            i9Var.j = this;
        }
        if (bundle.containsKey("button_neutral")) {
            i9Var.k = bundle.getString("button_neutral");
            i9Var.l = this;
        }
        if (bundle.containsKey("message")) {
            i9Var.f = bundle.getString("message");
        }
        if (bundle.containsKey("items")) {
            i9Var.o = bundle.getCharSequenceArray("items");
            i9Var.q = this;
        }
        n9 n9VarCreate = m9Var.create();
        n9VarCreate.getClass();
        return n9VarCreate;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.getClass();
        kh1 kh1Var = this.J0;
        if (kh1Var != null) {
            kh1Var.onClick(dialogInterface, i);
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        kh1 kh1Var = this.J0;
        if (kh1Var != null) {
            kh1Var.onDismiss(dialogInterface);
        }
    }

    public o9() {
        this.J0 = null;
    }
}
