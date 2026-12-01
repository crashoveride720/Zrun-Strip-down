package com.baidu.p055ar;

import android.content.Context;
import android.os.Process;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.ar.iq */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC3221iq implements Runnable {
    private Object mLock;

    /* JADX INFO: renamed from: of */
    private WeakReference<Context> f15273of;

    /* JADX INFO: renamed from: zb */
    private int f15274zb;

    /* JADX INFO: renamed from: zc */
    private volatile boolean f15275zc;

    /* JADX INFO: renamed from: zd */
    private C3222ir[] f15276zd;

    public RunnableC3221iq(Context context, Object obj, C3222ir[] c3222irArr) {
        c3222irArr.getClass();
        this.f15273of = new WeakReference<>(context);
        this.f15274zb = 0;
        this.f15275zc = false;
        this.mLock = obj;
        this.f15276zd = c3222irArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i10;
        int size;
        if (this.f15276zd.length == 0) {
            return;
        }
        Process.setThreadPriority(19);
        while (true) {
            if (Thread.currentThread().isInterrupted()) {
                break;
            }
            C3222ir[] c3222irArr = this.f15276zd;
            int length = c3222irArr.length;
            C3222ir c3222ir = null;
            int i11 = 0;
            boolean z10 = false;
            List<List<C3213ij>> list = null;
            while (i11 < length) {
                C3222ir c3222ir2 = c3222irArr[i11];
                List<List<C3213ij>> listMo14204fZ = c3222ir2.mo14204fZ();
                if (c3222ir2.m14205ga()) {
                    z10 = true;
                }
                if (listMo14204fZ != null && listMo14204fZ.size() > 0) {
                    c3222ir = c3222ir2;
                    list = listMo14204fZ;
                    break;
                } else {
                    i11++;
                    list = listMo14204fZ;
                }
            }
            if (list == null || list.size() <= 0 || c3222ir == null) {
                if (this.f15275zc) {
                    break;
                }
                if (z10) {
                    Thread.currentThread();
                    Thread.sleep(10L);
                } else {
                    synchronized (this.mLock) {
                        try {
                            this.mLock.wait();
                        } catch (InterruptedException e10) {
                            e10.printStackTrace();
                            Thread.currentThread().interrupt();
                        }
                    }
                }
            } else {
                Context context = this.f15273of.get();
                if (context == null) {
                    break;
                }
                try {
                    size = 0;
                    for (List<C3213ij> list2 : list) {
                        try {
                            c3222ir.m14203a(context, list2);
                            size += list2.size();
                        } catch (Exception e11) {
                            e = e11;
                            this.f15274zb++;
                            e.printStackTrace(System.out);
                        }
                    }
                    this.f15274zb = 0;
                } catch (Exception e12) {
                    e = e12;
                    size = 0;
                }
                if (size > 0) {
                    c3222ir.update(size);
                }
                if (this.f15274zb <= 0) {
                    continue;
                } else {
                    if (this.f15275zc) {
                        break;
                    }
                    try {
                        int i12 = this.f15274zb;
                        int i13 = i12 * 2000;
                        if (i12 >= 7) {
                            i13 = 60000;
                        }
                        Thread.currentThread();
                        Thread.sleep(i13);
                    } catch (InterruptedException e13) {
                        e13.printStackTrace();
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
        for (C3222ir c3222ir3 : this.f15276zd) {
            c3222ir3.save();
        }
    }

    public void shutdown() {
        this.f15275zc = true;
    }
}
