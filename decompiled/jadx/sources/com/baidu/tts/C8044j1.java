package com.baidu.tts;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: renamed from: com.baidu.tts.j1 */
/* JADX INFO: loaded from: classes3.dex */
public class C8044j1 {

    /* JADX INFO: renamed from: a */
    public C8065m3 f38909a;

    /* JADX INFO: renamed from: b */
    public C8037i1 f38910b;

    /* JADX INFO: renamed from: c */
    public ReadWriteLock f38911c;

    /* JADX INFO: renamed from: d */
    public Lock f38912d;

    /* JADX INFO: renamed from: e */
    public Lock f38913e;

    public C8044j1(C8065m3 c8065m3) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f38911c = reentrantReadWriteLock;
        this.f38912d = reentrantReadWriteLock.writeLock();
        this.f38913e = this.f38911c.readLock();
        this.f38909a = c8065m3;
        this.f38910b = new C8037i1(this.f38909a.m43000b());
    }
}
