package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e34 extends View.BaseSavedState {
    public static final Parcelable.Creator<e34> CREATOR = new ia8(20);
    public int x;

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("MaterialCheckBox.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" CheckedState=");
        int i = this.x;
        if (i != 1) {
            str = i != 2 ? "unchecked" : ReactProgressBarViewManager.PROP_INDETERMINATE;
        } else {
            str = "checked";
        }
        return bv0.j(sb, str, "}");
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeValue(Integer.valueOf(this.x));
    }
}
