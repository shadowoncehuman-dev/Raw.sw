package defpackage;

import android.R;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.content.res.TypedArray;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i6 implements View.OnClickListener {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ i6(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        Message message2;
        Message message3;
        int i = this.x;
        Message messageObtain = null;
        String strFlattenToShortString = null;
        messageObtain = null;
        Object obj = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                ((lr7) obj).b();
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                l9 l9Var = (l9) obj;
                if (view == l9Var.i && (message3 = l9Var.k) != null) {
                    messageObtain = Message.obtain(message3);
                } else if (view == l9Var.l && (message2 = l9Var.n) != null) {
                    messageObtain = Message.obtain(message2);
                } else if (view == l9Var.o && (message = l9Var.q) != null) {
                    messageObtain = Message.obtain(message);
                }
                if (messageObtain != null) {
                    messageObtain.sendToTarget();
                }
                l9Var.E.obtainMessage(1, l9Var.b).sendToTarget();
                break;
            case 2:
                ie2 ie2Var = (ie2) obj;
                if (ie2Var.G && ie2Var.isShowing()) {
                    if (!ie2Var.I) {
                        TypedArray typedArrayObtainStyledAttributes = ie2Var.getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
                        ie2Var.H = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                        ie2Var.I = true;
                    }
                    if (ie2Var.H) {
                        ie2Var.cancel();
                    }
                    break;
                }
                break;
            case 3:
                c34 c34Var = (c34) obj;
                int i2 = c34Var.x0;
                if (i2 == 2) {
                    c34Var.d0(1);
                } else if (i2 == 1) {
                    c34Var.d0(2);
                }
                c34Var.e0(((uf2) c34Var).e0);
                break;
            case 4:
                mb4 itemData = ((ml4) view).getItemData();
                w30 w30Var = (w30) obj;
                boolean zQ = ((ql4) w30Var).m0.a.q(itemData, ((ql4) w30Var).l0, 0);
                if (itemData != null && itemData.isCheckable()) {
                    if (!zQ || itemData.isChecked()) {
                        w30Var.setCheckedItem(itemData);
                    }
                    break;
                }
                break;
            case 5:
                gz0 gz0Var = (gz0) obj;
                SearchView.SearchAutoComplete searchAutoComplete = gz0Var.M;
                if (view == gz0Var.Q) {
                    gz0Var.x(false);
                    searchAutoComplete.requestFocus();
                    searchAutoComplete.setImeVisibility(true);
                    View.OnClickListener onClickListener = gz0Var.n0;
                    if (onClickListener != null) {
                        onClickListener.onClick(gz0Var);
                    }
                    break;
                } else if (view == gz0Var.S) {
                    gz0Var.m();
                    break;
                } else if (view == gz0Var.R) {
                    gz0Var.q();
                    break;
                } else if (view != gz0Var.T) {
                    if (view == searchAutoComplete) {
                        gz0Var.l();
                    }
                    break;
                } else {
                    SearchableInfo searchableInfo = gz0Var.B0;
                    if (searchableInfo != null) {
                        try {
                            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                                Intent intent = new Intent(gz0Var.h0);
                                ComponentName searchActivity = searchableInfo.getSearchActivity();
                                if (searchActivity != null) {
                                    strFlattenToShortString = searchActivity.flattenToShortString();
                                }
                                intent.putExtra("calling_package", strFlattenToShortString);
                                gz0Var.getContext().startActivity(intent);
                            } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                                gz0Var.getContext().startActivity(gz0Var.k(gz0Var.i0, searchableInfo));
                            }
                        } catch (ActivityNotFoundException unused) {
                            Log.w("SearchView", "Could not find voice search activity");
                            return;
                        }
                        break;
                    }
                }
                break;
            default:
                ec7 ec7Var = ((Toolbar) obj).m0;
                mb4 mb4Var = ec7Var != null ? ec7Var.y : null;
                if (mb4Var != null) {
                    mb4Var.collapseActionView();
                }
                break;
        }
    }
}
