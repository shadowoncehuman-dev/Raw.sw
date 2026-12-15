package com.reactnativecommunity.asyncstorage;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Build;
import android.util.Log;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import java.nio.file.LinkOption;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = "RNCAsyncStorage")
public final class AsyncStorageModule extends NativeAsyncStorageModuleSpec {
    private static final int MAX_SQL_KEYS = 999;
    public static final String NAME = "RNCAsyncStorage";
    private final sj6 executor;
    private rn5 mReactDatabaseSupplier;
    private boolean mShuttingDown;

    public AsyncStorageModule(ReactApplicationContext reactApplicationContext, Executor executor) throws Throwable {
        File file;
        long jC;
        Throwable th;
        FileChannel channel;
        FileChannel channel2;
        super(reactApplicationContext);
        this.mShuttingDown = false;
        if (!reactApplicationContext.getDatabasePath("RKStorage").exists()) {
            ArrayList<File> arrayList = new ArrayList();
            try {
                File[] fileArrListFiles = reactApplicationContext.getDatabasePath("noop").getParentFile().listFiles();
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2.getName().startsWith("RKStorage-scoped-experience-") && !file2.getName().endsWith("-journal")) {
                            arrayList.add(file2);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (arrayList.size() == 0) {
                file = null;
            } else {
                file = null;
                long j = -1;
                for (File file3 : arrayList) {
                    try {
                        if (Build.VERSION.SDK_INT >= 26) {
                            try {
                                jC = jm.c(jm.p(jm.o(a.j(file3), jm.m(), new LinkOption[0])));
                            } catch (Exception unused) {
                                jC = -1;
                            }
                        } else {
                            jC = file3.lastModified();
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    if (jC > j) {
                        j = jC;
                        file = file3;
                    }
                }
                if (file == null) {
                    file = (File) arrayList.get(0);
                }
            }
            if (file == null) {
                Log.v("AsyncStorageExpoMigration", "No scoped database found");
            } else {
                try {
                    if (rn5.A == null) {
                        Context applicationContext = reactApplicationContext.getApplicationContext();
                        rn5 rn5Var = new rn5(applicationContext, "RKStorage", null, 1);
                        rn5Var.z = 6291456L;
                        rn5Var.x = applicationContext;
                        rn5.A = rn5Var;
                    }
                    rn5.A.p();
                    FileInputStream fileInputStream = new FileInputStream(file);
                    FileOutputStream fileOutputStream = new FileOutputStream(reactApplicationContext.getDatabasePath("RKStorage"));
                    try {
                        channel = fileInputStream.getChannel();
                        try {
                            channel2 = fileOutputStream.getChannel();
                            try {
                                channel.transferTo(0L, channel.size(), channel2);
                                try {
                                    channel.close();
                                    if (channel2 != null) {
                                        channel2.close();
                                    }
                                    Log.v("AsyncStorageExpoMigration", "Migrated most recently modified database " + file.getName() + " to RKStorage");
                                    try {
                                        for (File file4 : arrayList) {
                                            if (file4.delete()) {
                                                Log.v("AsyncStorageExpoMigration", "Deleted scoped database " + file4.getName());
                                            } else {
                                                Log.v("AsyncStorageExpoMigration", "Failed to delete scoped database " + file4.getName());
                                            }
                                        }
                                    } catch (Exception e3) {
                                        e3.printStackTrace();
                                    }
                                    Log.v("AsyncStorageExpoMigration", "Completed the scoped AsyncStorage migration");
                                } catch (Throwable th2) {
                                    if (channel2 != null) {
                                        channel2.close();
                                    }
                                    throw th2;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                if (channel != null) {
                                    try {
                                        channel.close();
                                    } finally {
                                        if (channel2 != null) {
                                            channel2.close();
                                        }
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            channel2 = null;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        channel = null;
                        channel2 = null;
                    }
                } catch (Exception e4) {
                    Log.v("AsyncStorageExpoMigration", "Failed to migrate scoped database " + file.getName());
                    e4.printStackTrace();
                }
            }
        }
        this.executor = new sj6(executor);
        if (rn5.A == null) {
            Context applicationContext2 = reactApplicationContext.getApplicationContext();
            rn5 rn5Var2 = new rn5(applicationContext2, "RKStorage", null, 1);
            rn5Var2.z = 6291456L;
            rn5Var2.x = applicationContext2;
            rn5.A = rn5Var2;
        }
        this.mReactDatabaseSupplier = rn5.A;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ensureDatabase() {
        if (this.mShuttingDown) {
            return false;
        }
        this.mReactDatabaseSupplier.i();
        return true;
    }

    @Override // com.reactnativecommunity.asyncstorage.NativeAsyncStorageModuleSpec
    @ReactMethod
    public void clear(Callback callback) {
        new om(this, getReactApplicationContext(), callback).executeOnExecutor(this.executor, new Void[0]);
    }

    @Override // com.reactnativecommunity.asyncstorage.NativeAsyncStorageModuleSpec
    @ReactMethod
    public void getAllKeys(Callback callback) {
        new pm(this, getReactApplicationContext(), callback).executeOnExecutor(this.executor, new Void[0]);
    }

    @Override // com.reactnativecommunity.asyncstorage.NativeAsyncStorageModuleSpec
    public String getName() {
        return "RNCAsyncStorage";
    }

    public void initialize() {
        super.initialize();
        this.mShuttingDown = false;
    }

    public void invalidate() {
        this.mShuttingDown = true;
        this.mReactDatabaseSupplier.e();
    }

    @Override // com.reactnativecommunity.asyncstorage.NativeAsyncStorageModuleSpec
    @ReactMethod
    public void multiGet(ReadableArray readableArray, Callback callback) {
        if (readableArray == null) {
            callback.invoke(new Object[]{un2.t("Invalid key"), null});
        } else {
            new km(this, getReactApplicationContext(), callback, readableArray).executeOnExecutor(this.executor, new Void[0]);
        }
    }

    @Override // com.reactnativecommunity.asyncstorage.NativeAsyncStorageModuleSpec
    @ReactMethod
    public void multiMerge(ReadableArray readableArray, Callback callback) {
        new nm(this, getReactApplicationContext(), callback, readableArray).executeOnExecutor(this.executor, new Void[0]);
    }

    @Override // com.reactnativecommunity.asyncstorage.NativeAsyncStorageModuleSpec
    @ReactMethod
    public void multiRemove(ReadableArray readableArray, Callback callback) {
        if (readableArray.size() == 0) {
            callback.invoke(new Object[0]);
        } else {
            new mm(this, getReactApplicationContext(), callback, readableArray).executeOnExecutor(this.executor, new Void[0]);
        }
    }

    @Override // com.reactnativecommunity.asyncstorage.NativeAsyncStorageModuleSpec
    @ReactMethod
    public void multiSet(ReadableArray readableArray, Callback callback) {
        if (readableArray.size() == 0) {
            callback.invoke(new Object[0]);
        } else {
            new lm(this, getReactApplicationContext(), callback, readableArray).executeOnExecutor(this.executor, new Void[0]);
        }
    }

    public AsyncStorageModule(ReactApplicationContext reactApplicationContext) {
        this(reactApplicationContext, AsyncTask.THREAD_POOL_EXECUTOR);
    }
}
