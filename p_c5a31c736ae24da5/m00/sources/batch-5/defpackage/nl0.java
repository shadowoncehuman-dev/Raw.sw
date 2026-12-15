package defpackage;

import android.os.Build;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.MenuItem;
import expo.modules.imagepicker.ExpoCropImageActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class nl0 implements Function1 {
    public final /* synthetic */ int x = 0;
    public final /* synthetic */ int y;

    public /* synthetic */ nl0(int i) {
        this.y = i;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        int i2 = this.y;
        switch (i) {
            case 0:
                ((Integer) obj).intValue();
                throw new IndexOutOfBoundsException("Collection doesn't contain element at index " + i2 + '.');
            default:
                MenuItem menuItem = (MenuItem) obj;
                int i3 = ExpoCropImageActivity.b0;
                menuItem.getClass();
                CharSequence title = menuItem.getTitle();
                if (title != null && !m17.s0(title)) {
                    try {
                        String string = title.toString();
                        SpannableString spannableString = new SpannableString(title);
                        spannableString.setSpan(new ForegroundColorSpan(i2), 0, spannableString.length(), 33);
                        if (Build.VERSION.SDK_INT >= 33) {
                            ja1.s(menuItem, string);
                            gu5.w(menuItem, string);
                        }
                        menuItem.setTitle(spannableString);
                    } catch (Exception e) {
                        Log.w("ExpoCropImage", "Failed to update menu item color", e);
                    }
                    break;
                } else {
                    Log.w("ExpoCropImage", "Menu item title is null or blank, cannot update text color");
                }
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ nl0(ExpoCropImageActivity expoCropImageActivity, int i) {
        this.y = i;
    }
}
