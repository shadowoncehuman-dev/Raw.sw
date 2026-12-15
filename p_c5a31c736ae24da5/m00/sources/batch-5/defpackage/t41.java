package defpackage;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.testranker.android.R;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t41 extends BaseAdapter {
    public static final int A;
    public final Calendar x;
    public final int y;
    public final int z;

    static {
        A = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public t41() {
        Calendar calendarC = kq7.c(null);
        this.x = calendarC;
        this.y = calendarC.getMaximum(7);
        this.z = calendarC.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.y;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        int i2 = this.y;
        if (i >= i2) {
            return null;
        }
        int i3 = i + this.z;
        if (i3 > i2) {
            i3 -= i2;
        }
        return Integer.valueOf(i3);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        int i2 = i + this.z;
        int i3 = this.y;
        if (i2 > i3) {
            i2 -= i3;
        }
        Calendar calendar = this.x;
        calendar.set(7, i2);
        textView.setText(calendar.getDisplayName(7, A, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R.string.mtrl_picker_day_of_week_column_header), calendar.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public t41(int i) {
        Calendar calendarC = kq7.c(null);
        this.x = calendarC;
        this.y = calendarC.getMaximum(7);
        this.z = i;
    }
}
