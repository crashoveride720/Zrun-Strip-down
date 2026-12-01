package p789zl;

import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: zl.u0 */
/* JADX INFO: loaded from: classes5.dex */
public class C21320u0 {

    /* JADX INFO: renamed from: a */
    public Timer f103257a;

    /* JADX INFO: renamed from: b */
    public TimerTask f103258b;

    /* JADX INFO: renamed from: zl.u0$a */
    public class a extends TimerTask {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ b f103259a;

        public a(b bVar) {
            this.f103259a = bVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C21320u0.this.m99371b();
            this.f103259a.run();
        }
    }

    /* JADX INFO: renamed from: zl.u0$b */
    public interface b {
        void run();
    }

    /* JADX INFO: renamed from: a */
    public void m99370a(long j10, b bVar) {
        m99371b();
        synchronized (this) {
            this.f103257a = new Timer();
            a aVar = new a(bVar);
            this.f103258b = aVar;
            this.f103257a.schedule(aVar, j10);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m99371b() {
        Timer timer = this.f103257a;
        if (timer != null) {
            timer.cancel();
            this.f103257a = null;
        }
        TimerTask timerTask = this.f103258b;
        if (timerTask != null) {
            timerTask.cancel();
            this.f103258b = null;
        }
    }
}
