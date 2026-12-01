package com.baidu.p055ar;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.baidu.ar.nr */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3391nr extends AbstractC3393nt {

    /* JADX INFO: renamed from: HK */
    private boolean f15837HK;

    /* JADX INFO: renamed from: HL */
    private boolean f15838HL;

    /* JADX INFO: renamed from: HM */
    private ScheduledExecutorService f15839HM;

    /* JADX INFO: renamed from: HN */
    private ScheduledFuture f15840HN;

    /* JADX INFO: renamed from: HJ */
    private final InterfaceC3444pq f15836HJ = C3445pr.m15028a((Class<?>) AbstractC3391nr.class);

    /* JADX INFO: renamed from: HO */
    private long f15841HO = 60000000000L;

    /* JADX INFO: renamed from: HP */
    private boolean f15842HP = false;

    /* JADX INFO: renamed from: HQ */
    private final Object f15843HQ = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m14822a(InterfaceC3392ns interfaceC3392ns, long j10) {
        if (interfaceC3392ns instanceof C3394nu) {
            C3394nu c3394nu = (C3394nu) interfaceC3392ns;
            if (c3394nu.m14863jd() < j10) {
                this.f15836HJ.mo15024b("Closing connection due to no pong received: {}", c3394nu);
                c3394nu.m14858f(1006, "The connection was closed because the other endpoint did not respond with a pong in time. For more information check: https://github.com/TooTallNate/Java-WebSocket/wiki/Lost-connection-detection");
            } else if (c3394nu.isOpen()) {
                c3394nu.m14860ja();
            } else {
                this.f15836HJ.mo15024b("Trying to ping a non open connection: {}", c3394nu);
            }
        }
    }

    /* JADX INFO: renamed from: iU */
    private void m14823iU() {
        m14824iW();
        this.f15839HM = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC3442po("connectionLostChecker"));
        Runnable runnable = new Runnable() { // from class: com.baidu.ar.nr.1

            /* JADX INFO: renamed from: HR */
            private ArrayList<InterfaceC3392ns> f15844HR = new ArrayList<>();

            @Override // java.lang.Runnable
            public void run() {
                this.f15844HR.clear();
                try {
                    this.f15844HR.addAll(AbstractC3391nr.this.mo14828iV());
                    long jNanoTime = (long) (System.nanoTime() - (AbstractC3391nr.this.f15841HO * 1.5d));
                    Iterator<InterfaceC3392ns> it = this.f15844HR.iterator();
                    while (it.hasNext()) {
                        AbstractC3391nr.this.m14822a(it.next(), jNanoTime);
                    }
                } catch (Exception unused) {
                }
                this.f15844HR.clear();
            }
        };
        ScheduledExecutorService scheduledExecutorService = this.f15839HM;
        long j10 = this.f15841HO;
        this.f15840HN = scheduledExecutorService.scheduleAtFixedRate(runnable, j10, j10, TimeUnit.NANOSECONDS);
    }

    /* JADX INFO: renamed from: iW */
    private void m14824iW() {
        ScheduledExecutorService scheduledExecutorService = this.f15839HM;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
            this.f15839HM = null;
        }
        ScheduledFuture scheduledFuture = this.f15840HN;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.f15840HN = null;
        }
    }

    /* JADX INFO: renamed from: aj */
    public void m14825aj(boolean z10) {
        this.f15838HL = z10;
    }

    /* JADX INFO: renamed from: iS */
    public void m14826iS() {
        synchronized (this.f15843HQ) {
            try {
                if (this.f15839HM != null || this.f15840HN != null) {
                    this.f15842HP = false;
                    this.f15836HJ.mo15026cP("Connection lost timer stopped");
                    m14824iW();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: iT */
    public void m14827iT() {
        synchronized (this.f15843HQ) {
            try {
                long j10 = this.f15841HO;
                InterfaceC3444pq interfaceC3444pq = this.f15836HJ;
                if (j10 <= 0) {
                    interfaceC3444pq.mo15026cP("Connection lost timer deactivated");
                } else {
                    interfaceC3444pq.mo15026cP("Connection lost timer started");
                    this.f15842HP = true;
                    m14823iU();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: iV */
    public abstract Collection<InterfaceC3392ns> mo14828iV();

    /* JADX INFO: renamed from: iX */
    public boolean m14829iX() {
        return this.f15837HK;
    }

    /* JADX INFO: renamed from: iY */
    public boolean m14830iY() {
        return this.f15838HL;
    }

    public void setTcpNoDelay(boolean z10) {
        this.f15837HK = z10;
    }
}
