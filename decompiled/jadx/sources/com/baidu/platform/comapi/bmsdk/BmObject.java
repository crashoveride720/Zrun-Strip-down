package com.baidu.platform.comapi.bmsdk;

import com.baidu.platform.comapi.util.MapTaskManager;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BmObject implements AutoCloseable {
    private static final boolean DEBUG = false;
    private boolean isRelease;
    private String mName;
    protected final int mObjType;
    private String mTag;
    protected final long nativeInstance;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.bmsdk.BmObject$a */
    public class RunnableC7586a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ long f36598a;

        public RunnableC7586a(long j10) {
            this.f36598a = j10;
        }

        @Override // java.lang.Runnable
        public void run() {
            BmFinalizerObject.m40453a(this.f36598a);
        }
    }

    private BmObject() {
        this.mName = "";
        this.mTag = "";
        this.isRelease = false;
        this.mObjType = 0;
        this.nativeInstance = 0L;
    }

    private synchronized void dispose() {
        long j10 = this.nativeInstance;
        if (j10 != 0 && !this.isRelease) {
            this.isRelease = true;
            MapTaskManager.getSingleThreadPool().submit(new RunnableC7586a(j10));
        }
    }

    private static native void nativeFinalizer(long j10);

    private static native boolean nativeSetLayerTag(long j10, String str);

    private void printDebugFinalize() {
    }

    private void printDebugNew() {
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
        try {
            dispose();
        } catch (Throwable unused) {
        }
    }

    public String getName() {
        return this.mName;
    }

    public long getNativeInstance() {
        return this.nativeInstance;
    }

    public int getObjType() {
        return this.mObjType;
    }

    public String getTag() {
        return this.mTag;
    }

    public boolean setLayerTag(String str) {
        return nativeSetLayerTag(this.nativeInstance, str);
    }

    public void setName(String str) {
        this.mName = str;
    }

    public void setTag(String str) {
        this.mTag = str;
    }

    public BmObject(int i10, long j10) {
        this.mName = "";
        this.mTag = "";
        this.isRelease = false;
        this.mObjType = i10;
        this.nativeInstance = j10;
    }
}
