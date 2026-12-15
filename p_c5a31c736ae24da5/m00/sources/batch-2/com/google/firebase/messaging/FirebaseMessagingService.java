package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import defpackage.os1;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Locale;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class FirebaseMessagingService extends os1 {
    public static final String ACTION_DIRECT_BOOT_REMOTE_INTENT = "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT";
    static final String ACTION_NEW_TOKEN = "com.google.firebase.messaging.NEW_TOKEN";
    static final String ACTION_REMOTE_INTENT = "com.google.android.c2dm.intent.RECEIVE";
    static final String EXTRA_TOKEN = "token";
    private static final int RECENTLY_RECEIVED_MESSAGE_IDS_MAX_SIZE = 10;
    private static final Queue<String> recentlyReceivedMessageIds = new ArrayDeque(10);
    private k76 rpc;

    public static void resetForTesting() {
        recentlyReceivedMessageIds.clear();
    }

    @Override // defpackage.os1
    public Intent getStartCommandIntent(Intent intent) {
        return (Intent) ((ArrayDeque) fk6.D().A).poll();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0089 */
    /* JADX WARN: Code duplicated, block: B:31:0x0094 */
    /* JADX WARN: Code duplicated, block: B:34:0x009d */
    /* JADX WARN: Code duplicated, block: B:35:0x009f */
    /* JADX WARN: Code duplicated, block: B:38:0x00a8 */
    /* JADX WARN: Code duplicated, block: B:39:0x00aa */
    /* JADX WARN: Code duplicated, block: B:42:0x00b3 */
    /* JADX WARN: Code duplicated, block: B:43:0x00b5 */
    /* JADX WARN: Code duplicated, block: B:46:0x00be */
    /* JADX WARN: Code duplicated, block: B:48:0x00c2 */
    /* JADX WARN: Code duplicated, block: B:49:0x00cd */
    /* JADX WARN: Code duplicated, block: B:50:0x00d6 */
    /* JADX WARN: Code duplicated, block: B:52:0x00dc */
    /* JADX WARN: Code duplicated, block: B:56:0x00ee */
    /* JADX WARN: Code duplicated, block: B:58:0x00fb */
    /* JADX WARN: Code duplicated, block: B:60:0x0104 */
    /* JADX WARN: Code duplicated, block: B:63:0x0114 */
    /* JADX WARN: Code duplicated, block: B:66:0x012f */
    /* JADX WARN: Code duplicated, block: B:67:0x0133 */
    /* JADX WARN: Code duplicated, block: B:69:0x013c */
    /* JADX WARN: Code duplicated, block: B:73:0x014b */
    /* JADX WARN: Code duplicated, block: B:74:0x0154 */
    @Override // defpackage.os1
    public void handleIntent(Intent intent) {
        String stringExtra;
        byte b;
        Bundle extras;
        lq4 lq4Var;
        ExecutorService executorServiceNewSingleThreadExecutor;
        String stringExtra2;
        String stringExtra3;
        int i;
        String action = intent.getAction();
        if (!ACTION_REMOTE_INTENT.equals(action) && !ACTION_DIRECT_BOOT_REMOTE_INTENT.equals(action)) {
            if (ACTION_NEW_TOKEN.equals(action)) {
                onNewToken(intent.getStringExtra(EXTRA_TOKEN));
                return;
            }
            Log.d("FirebaseMessaging", "Unknown intent action: " + intent.getAction());
            return;
        }
        String stringExtra4 = intent.getStringExtra("google.message_id");
        if (TextUtils.isEmpty(stringExtra4)) {
            stringExtra = intent.getStringExtra("message_type");
            if (stringExtra == null) {
                stringExtra = "gcm";
            }
            b = -1;
            switch (stringExtra.hashCode()) {
                case -2062414158:
                    if (stringExtra.equals("deleted_messages")) {
                        b = 0;
                    }
                    break;
                case 102161:
                    if (stringExtra.equals("gcm")) {
                        b = 1;
                    }
                    break;
                case 814694033:
                    if (stringExtra.equals("send_error")) {
                        b = 2;
                    }
                    break;
                case 814800675:
                    if (stringExtra.equals("send_event")) {
                        b = 3;
                    }
                    break;
            }
            switch (b) {
                case 0:
                    onDeletedMessages();
                    break;
                case 1:
                    u53.w(intent);
                    extras = intent.getExtras();
                    if (extras == null) {
                        extras = new Bundle();
                    }
                    extras.remove("androidx.content.wakelockid");
                    if (lq4.k(extras)) {
                        onMessageReceived(new i16(extras));
                    } else {
                        lq4Var = new lq4(0, extras);
                        executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new zi4("Firebase-Messaging-Network-Io", 0));
                        try {
                            if (new t58(this, lq4Var, executorServiceNewSingleThreadExecutor).H()) {
                                executorServiceNewSingleThreadExecutor.shutdown();
                                if (u53.F(intent)) {
                                    u53.x("_nf", intent.getExtras());
                                }
                                onMessageReceived(new i16(extras));
                            } else {
                                executorServiceNewSingleThreadExecutor.shutdown();
                            }
                        } catch (Throwable th) {
                            executorServiceNewSingleThreadExecutor.shutdown();
                            throw th;
                        }
                    }
                    break;
                case 2:
                    stringExtra2 = intent.getStringExtra("google.message_id");
                    if (stringExtra2 == null) {
                        stringExtra2 = intent.getStringExtra("message_id");
                    }
                    stringExtra3 = intent.getStringExtra("error");
                    bj6 bj6Var = new bj6(stringExtra3);
                    if (stringExtra3 != null) {
                        stringExtra3.toLowerCase(Locale.US).getClass();
                    }
                    onSendError(stringExtra2, bj6Var);
                    break;
                case 3:
                    onMessageSent(intent.getStringExtra("google.message_id"));
                    break;
                default:
                    Log.w("FirebaseMessaging", "Received message with unknown type: ".concat(stringExtra));
                    break;
            }
        } else {
            Queue<String> queue = recentlyReceivedMessageIds;
            if (!queue.contains(stringExtra4)) {
                if (queue.size() >= 10) {
                    queue.remove();
                }
                queue.add(stringExtra4);
                stringExtra = intent.getStringExtra("message_type");
                if (stringExtra == null) {
                    stringExtra = "gcm";
                }
                b = -1;
                switch (stringExtra.hashCode()) {
                    case -2062414158:
                        if (stringExtra.equals("deleted_messages")) {
                            b = 0;
                        }
                        break;
                    case 102161:
                        if (stringExtra.equals("gcm")) {
                            b = 1;
                        }
                        break;
                    case 814694033:
                        if (stringExtra.equals("send_error")) {
                            b = 2;
                        }
                        break;
                    case 814800675:
                        if (stringExtra.equals("send_event")) {
                            b = 3;
                        }
                        break;
                }
                switch (b) {
                    case 0:
                        onDeletedMessages();
                        break;
                    case 1:
                        u53.w(intent);
                        extras = intent.getExtras();
                        if (extras == null) {
                            extras = new Bundle();
                        }
                        extras.remove("androidx.content.wakelockid");
                        if (lq4.k(extras)) {
                            onMessageReceived(new i16(extras));
                        } else {
                            lq4Var = new lq4(0, extras);
                            executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new zi4("Firebase-Messaging-Network-Io", 0));
                            try {
                                if (new t58(this, lq4Var, executorServiceNewSingleThreadExecutor).H()) {
                                    executorServiceNewSingleThreadExecutor.shutdown();
                                    if (u53.F(intent)) {
                                        u53.x("_nf", intent.getExtras());
                                    }
                                    onMessageReceived(new i16(extras));
                                } else {
                                    executorServiceNewSingleThreadExecutor.shutdown();
                                }
                            } catch (Throwable th2) {
                                executorServiceNewSingleThreadExecutor.shutdown();
                                throw th2;
                            }
                        }
                        break;
                    case 2:
                        stringExtra2 = intent.getStringExtra("google.message_id");
                        if (stringExtra2 == null) {
                            stringExtra2 = intent.getStringExtra("message_id");
                        }
                        stringExtra3 = intent.getStringExtra("error");
                        bj6 bj6Var2 = new bj6(stringExtra3);
                        if (stringExtra3 != null) {
                            stringExtra3.toLowerCase(Locale.US).getClass();
                        }
                        onSendError(stringExtra2, bj6Var2);
                        break;
                    case 3:
                        onMessageSent(intent.getStringExtra("google.message_id"));
                        break;
                    default:
                        Log.w("FirebaseMessaging", "Received message with unknown type: ".concat(stringExtra));
                        break;
                }
            } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Received duplicate message: " + stringExtra4);
            }
        }
        if (this.rpc == null) {
            this.rpc = new k76(getApplicationContext());
        }
        k76 k76Var = this.rpc;
        if (k76Var.c.f() < 233700000) {
            q23.q(new IOException("SERVICE_NOT_AVAILABLE"));
            return;
        }
        Bundle bundle = new Bundle();
        String stringExtra5 = intent.getStringExtra("google.message_id");
        if (stringExtra5 == null) {
            stringExtra5 = intent.getStringExtra("message_id");
        }
        bundle.putString("google.message_id", stringExtra5);
        Integer numValueOf = intent.hasExtra("google.product_id") ? Integer.valueOf(intent.getIntExtra("google.product_id", 0)) : null;
        if (numValueOf != null) {
            bundle.putInt("google.product_id", numValueOf.intValue());
        }
        mr8 mr8VarE = mr8.e(k76Var.b);
        synchronized (mr8VarE) {
            i = mr8VarE.a;
            mr8VarE.a = i + 1;
        }
        mr8VarE.f(new vq8(i, 3, bundle, 0));
    }

    public void setRpcForTesting(k76 k76Var) {
        this.rpc = k76Var;
    }

    public void onDeletedMessages() {
    }

    public void onMessageReceived(i16 i16Var) {
    }

    @Deprecated
    public void onMessageSent(String str) {
    }

    public void onNewToken(String str) {
    }

    @Deprecated
    public void onSendError(String str, Exception exc) {
    }
}
