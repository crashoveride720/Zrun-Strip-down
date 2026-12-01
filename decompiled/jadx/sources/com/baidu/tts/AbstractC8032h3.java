package com.baidu.tts;

import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: com.baidu.tts.h3 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8032h3 implements InterfaceC8039i3 {

    /* JADX INFO: renamed from: a */
    public final Lock f38857a;

    /* JADX INFO: renamed from: b */
    public final Condition f38858b;

    public AbstractC8032h3() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f38857a = reentrantLock;
        this.f38858b = reentrantLock.newCondition();
    }

    /* JADX INFO: renamed from: b */
    public boolean m42930b() {
        while (mo42931c()) {
            try {
                try {
                    this.f38857a.lock();
                    LoggerProxy.m42870d("ASafeLife", "before await");
                    this.f38858b.await();
                    LoggerProxy.m42870d("ASafeLife", "after await");
                    this.f38857a.unlock();
                } catch (Throwable th2) {
                    this.f38857a.unlock();
                    throw th2;
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        return !mo42932d();
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo42931c();

    @Override // com.baidu.tts.InterfaceC8039i3
    public synchronized TtsError create() {
        return mo42933e();
    }

    /* JADX INFO: renamed from: d */
    public abstract boolean mo42932d();

    @Override // com.baidu.tts.InterfaceC8039i3
    public synchronized void destroy() {
        mo42934f();
    }

    /* JADX INFO: renamed from: e */
    public abstract TtsError mo42933e();

    /* JADX INFO: renamed from: f */
    public abstract void mo42934f();

    /* JADX INFO: renamed from: g */
    public abstract void mo42935g();

    /* JADX INFO: renamed from: h */
    public abstract void mo42936h();

    /* JADX INFO: renamed from: i */
    public abstract void mo42937i();

    /* JADX INFO: renamed from: j */
    public abstract void mo42938j();

    @Override // com.baidu.tts.InterfaceC8039i3
    public synchronized void pause() {
        mo42935g();
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public synchronized void resume() {
        mo42936h();
        try {
            try {
                this.f38857a.lock();
                this.f38858b.signalAll();
                this.f38857a.unlock();
            } catch (Throwable th2) {
                this.f38857a.unlock();
                throw th2;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            this.f38857a.unlock();
        }
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public synchronized void start() {
        mo42937i();
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public synchronized void stop() {
        mo42938j();
    }
}
