package p640tb;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* JADX INFO: renamed from: tb.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C18755b {

    /* JADX INFO: renamed from: a */
    public final Context f95204a;

    /* JADX INFO: renamed from: b */
    public final a f95205b;

    /* JADX INFO: renamed from: c */
    public boolean f95206c;

    /* JADX INFO: renamed from: tb.b$a */
    public final class a extends BroadcastReceiver implements Runnable {

        /* JADX INFO: renamed from: a */
        public final b f95207a;

        /* JADX INFO: renamed from: b */
        public final Handler f95208b;

        public a(Handler handler, b bVar) {
            this.f95208b = handler;
            this.f95207a = bVar;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f95208b.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C18755b.this.f95206c) {
                this.f95207a.mo90933s();
            }
        }
    }

    /* JADX INFO: renamed from: tb.b$b */
    public interface b {
        /* JADX INFO: renamed from: s */
        void mo90933s();
    }

    public C18755b(Context context, Handler handler, b bVar) {
        this.f95204a = context.getApplicationContext();
        this.f95205b = new a(handler, bVar);
    }

    /* JADX INFO: renamed from: b */
    public void m90932b(boolean z10) {
        if (z10 && !this.f95206c) {
            this.f95204a.registerReceiver(this.f95205b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.f95206c = true;
        } else {
            if (z10 || !this.f95206c) {
                return;
            }
            this.f95204a.unregisterReceiver(this.f95205b);
            this.f95206c = false;
        }
    }
}
