package com.baidu.mapauto.auth;

import com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess;
import com.baidu.mapauto.auth.util.LogUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.b */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC3931b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19924a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ILicenseAuthListener f19925b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AuthCore.AuthParam f19926c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AuthCore f19927d;

    /* JADX INFO: renamed from: com.baidu.mapauto.auth.b$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Map f19928a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BaseLicenseAuthDataStandardProcess f19929b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AtomicReference f19930c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ CountDownLatch f19931d;

        public a(HashMap map, BaseLicenseAuthDataStandardProcess baseLicenseAuthDataStandardProcess, AtomicReference atomicReference, CountDownLatch countDownLatch) {
            this.f19928a = map;
            this.f19929b = baseLicenseAuthDataStandardProcess;
            this.f19930c = atomicReference;
            this.f19931d = countDownLatch;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                try {
                    this.f19928a.putAll(this.f19929b.m17289a(RunnableC3931b.this.f19926c.m17279a()));
                } catch (BaseLicenseAuthDataStandardProcess.ProcessException e10) {
                    this.f19930c.set(e10);
                }
            } finally {
                this.f19931d.countDown();
            }
        }
    }

    public RunnableC3931b(AuthCore authCore, int i10, AuthCore.C3929b c3929b, AuthCore.AuthParam authParam) {
        this.f19927d = authCore;
        this.f19924a = i10;
        this.f19925b = c3929b;
        this.f19926c = authParam;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        synchronized (AuthCore.class) {
            try {
                try {
                    ArrayList<BaseLicenseAuthDataStandardProcess> arrayList = new ArrayList(2);
                    if ((this.f19924a & 1) == 1) {
                        arrayList.add(this.f19927d.f19910e);
                        LogUtil.getInstance().mo17297i(AuthCore.TAG, "添加 license file 授权流程");
                    }
                    if ((this.f19924a & 2) == 2) {
                        arrayList.add(this.f19927d.f19911f);
                        LogUtil.getInstance().mo17297i(AuthCore.TAG, "添加 license function 授权流程");
                    }
                    if (arrayList.isEmpty()) {
                        this.f19925b.onSuccess(new HashMap(0));
                        return;
                    }
                    HashMap map = new HashMap();
                    CountDownLatch countDownLatch = new CountDownLatch(arrayList.size());
                    AtomicReference atomicReference = new AtomicReference();
                    for (BaseLicenseAuthDataStandardProcess baseLicenseAuthDataStandardProcess : arrayList) {
                        this.f19927d.f19909d.submit(new a(map, baseLicenseAuthDataStandardProcess, atomicReference, countDownLatch));
                    }
                    try {
                        countDownLatch.await();
                    } catch (InterruptedException unused) {
                        atomicReference.set(new BaseLicenseAuthDataStandardProcess.ProcessException(-1001, "获取数据取消异常"));
                    }
                    BaseLicenseAuthDataStandardProcess.ProcessException processException = (BaseLicenseAuthDataStandardProcess.ProcessException) atomicReference.get();
                    ILicenseAuthListener iLicenseAuthListener = this.f19925b;
                    if (processException != null) {
                        iLicenseAuthListener.onError(processException.getCode(), processException.getMessage());
                    } else {
                        iLicenseAuthListener.onSuccess(map);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        }
    }
}
