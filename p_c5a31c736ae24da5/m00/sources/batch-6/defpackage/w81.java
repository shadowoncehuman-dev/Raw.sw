package defpackage;

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class w81 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ x81 b;

    public /* synthetic */ w81(x81 x81Var, int i) {
        this.a = i;
        this.b = x81Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String string;
        switch (this.a) {
            case 0:
                x81 x81Var = this.b;
                synchronized (x81Var) {
                    try {
                        ur2 ur2Var = (ur2) x81Var.a.get();
                        ArrayList arrayListA = ur2Var.a();
                        synchronized (ur2Var) {
                            ur2Var.a.a(new i1(11, ur2Var));
                        }
                        JSONArray jSONArray = new JSONArray();
                        for (int i = 0; i < arrayListA.size(); i++) {
                            zt ztVar = (zt) arrayListA.get(i);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("agent", ztVar.a);
                            jSONObject.put("dates", new JSONArray((Collection) ztVar.b));
                            jSONArray.put(jSONObject);
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("heartbeats", jSONArray);
                        jSONObject2.put("version", "2");
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                        try {
                            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                            try {
                                gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                                gZIPOutputStream.close();
                                base64OutputStream.close();
                                string = byteArrayOutputStream.toString("UTF-8");
                            } catch (Throwable th) {
                                try {
                                    gZIPOutputStream.close();
                                    break;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            try {
                                base64OutputStream.close();
                                break;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
                return string;
            default:
                x81 x81Var2 = this.b;
                synchronized (x81Var2) {
                    ur2 ur2Var2 = (ur2) x81Var2.a.get();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String strA = ((hc1) x81Var2.c.get()).a();
                    synchronized (ur2Var2) {
                        String strB = ur2Var2.b(jCurrentTimeMillis);
                        strA.getClass();
                        ur2Var2.a.a(new sr2(ur2Var2, strB, strA, new da5(strA)));
                    }
                }
                return null;
        }
    }
}
