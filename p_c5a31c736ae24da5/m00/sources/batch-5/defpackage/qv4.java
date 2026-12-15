package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Rect;
import android.util.Log;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qv4 implements y40, t21, jz7 {
    public static final byte[] A = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, -43, -59, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, 56, 1, -128, -69, 0, 0, 0, 0, 0};
    public static final byte[] B = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, 83, 1, 16, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};
    public int x;
    public int y;
    public Object z;

    public qv4(Context context, XmlResourceParser xmlResourceParser) {
        this.z = new ArrayList();
        this.y = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), wh5.h);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 0) {
                this.x = typedArrayObtainStyledAttributes.getResourceId(index, this.x);
            } else if (index == 1) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.y);
                this.y = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new kr0().b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void e(ByteBuffer byteBuffer, long j, int i, int i2, boolean z) {
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        byteBuffer.put((byte) 0);
        byteBuffer.put(z ? (byte) 2 : (byte) 0);
        byteBuffer.putLong(j);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i);
        byteBuffer.putInt(0);
        byteBuffer.put(v05.E(i2));
    }

    public int a() {
        return this.x;
    }

    public int b() {
        return this.y;
    }

    public int c() {
        int i = this.x;
        return i == -1 ? ((y05) this.z).E() : i;
    }

    public void d(iz7 iz7Var, Rect rect, Rect rect2, boolean z) {
        rect.getClass();
        rect2.getClass();
        ((EventDispatcher) this.z).e(new kz7(this.y, this.x, iz7Var, rect, rect2, z));
    }

    public synchronized int f() {
        PackageInfo packageInfoC;
        if (this.x == 0) {
            try {
                packageInfoC = m68.a((Context) this.z).c(0, "com.google.android.gms");
            } catch (PackageManager.NameNotFoundException e) {
                Log.w("Metadata", "Failed to find package ".concat(e.toString()));
                packageInfoC = null;
            }
            if (packageInfoC != null) {
                this.x = packageInfoC.versionCode;
            }
        }
        return this.x;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0050 */
    /* JADX WARN: Code duplicated, block: B:31:0x007b */
    /* JADX WARN: Code duplicated, block: B:32:0x007c */
    public synchronized int g() {
        List<ResolveInfo> listQueryBroadcastReceivers;
        int i = this.y;
        if (i != 0) {
            return i;
        }
        Context context = (Context) this.z;
        PackageManager packageManager = context.getPackageManager();
        if (m68.a(context).a.getPackageManager().checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("Metadata", "Google Play services missing or without correct permission.");
            return 0;
        }
        int i2 = 1;
        if (v05.S()) {
            Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
            intent.setPackage("com.google.android.gms");
            listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
            if (listQueryBroadcastReceivers != null) {
            }
            Log.w("Metadata", "Failed to resolve IID implementation package, falling back");
            if (true != v05.S()) {
                i2 = 2;
            }
            this.y = i2;
            return i2;
        }
        Intent intent2 = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent2, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            Intent intent3 = new Intent("com.google.iid.TOKEN_REQUEST");
            intent3.setPackage("com.google.android.gms");
            listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent3, 0);
            if (listQueryBroadcastReceivers != null || listQueryBroadcastReceivers.isEmpty()) {
                Log.w("Metadata", "Failed to resolve IID implementation package, falling back");
                if (true != v05.S()) {
                    i2 = 2;
                }
                this.y = i2;
                return i2;
            }
            i2 = 2;
        }
        this.y = i2;
        return i2;
    }

    public w21 m() {
        return new e91(this.x, this.y, (d68) this.z);
    }

    public qv4(int i) {
        switch (i) {
            case 5:
                this.z = new qv4[256];
                this.x = 0;
                this.y = 0;
                break;
            default:
                this.z = new d68(16);
                this.x = 8000;
                this.y = 8000;
                break;
        }
    }

    public /* synthetic */ qv4(int i, int i2, Object obj) {
        this.x = i;
        this.y = i2;
        this.z = obj;
    }
}
