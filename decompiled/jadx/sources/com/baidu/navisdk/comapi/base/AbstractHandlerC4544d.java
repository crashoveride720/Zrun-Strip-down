package com.baidu.navisdk.comapi.base;

import android.os.Handler;
import android.os.Looper;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.base.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractHandlerC4544d extends Handler {
    private Set<Integer> mInterests;

    public AbstractHandlerC4544d(Looper looper) {
        super(looper);
        this.mInterests = new HashSet();
        careAbout();
    }

    public abstract void careAbout();

    public Set<Integer> getInterests() {
        return this.mInterests;
    }

    public synchronized void ignore(Integer[] numArr) {
        Set<Integer> set = this.mInterests;
        if (set != null && !set.isEmpty() && numArr != null) {
            this.mInterests.removeAll(Arrays.asList(numArr));
        }
    }

    public synchronized boolean isObserved(int i10) {
        Set<Integer> set = this.mInterests;
        return set != null && set.contains(Integer.valueOf(i10));
    }

    public synchronized void observe(int[] iArr) {
        if (this.mInterests != null && iArr != null) {
            for (int i10 : iArr) {
                this.mInterests.add(Integer.valueOf(i10));
            }
        }
    }

    public AbstractHandlerC4544d() {
        this.mInterests = new HashSet();
        careAbout();
    }

    public synchronized void ignore(Collection<Integer> collection) {
        Set<Integer> set = this.mInterests;
        if (set != null && !set.isEmpty() && collection != null) {
            this.mInterests.removeAll(collection);
        }
    }

    public synchronized boolean ignore(int i10) {
        Set<Integer> set = this.mInterests;
        if (set == null) {
            return false;
        }
        return set.remove(Integer.valueOf(i10));
    }

    public synchronized void observe(Collection<Integer> collection) {
        Set<Integer> set = this.mInterests;
        if (set != null && collection != null) {
            set.addAll(collection);
        }
    }

    public synchronized void observe(int i10) {
        Set<Integer> set = this.mInterests;
        if (set != null) {
            set.add(Integer.valueOf(i10));
        }
    }
}
