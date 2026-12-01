package p745y2;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Looper;
import p631t2.InterfaceC18614i;
import p631t2.InterfaceC18634s;

/* JADX INFO: renamed from: y2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C20404e {

    /* JADX INFO: renamed from: a */
    public final Context f100628a;

    /* JADX INFO: renamed from: b */
    public final a f100629b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC18634s f100630c;

    /* JADX INFO: renamed from: d */
    public boolean f100631d;

    /* JADX INFO: renamed from: y2.e$a */
    public final class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        public final b f100632a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC18634s f100633b;

        public a(InterfaceC18634s interfaceC18634s, b bVar) {
            this.f100633b = interfaceC18634s;
            this.f100632a = bVar;
        }

        /* JADX INFO: renamed from: b */
        public final void m96394b() {
            if (C20404e.this.f100631d) {
                this.f100632a.mo96328s();
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f100633b.mo90197g(new Runnable() { // from class: y2.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f100599a.m96394b();
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: y2.e$b */
    public interface b {
        /* JADX INFO: renamed from: s */
        void mo96328s();
    }

    public C20404e(Context context, Looper looper, Looper looper2, b bVar, InterfaceC18614i interfaceC18614i) {
        this.f100628a = context.getApplicationContext();
        this.f100630c = interfaceC18614i.mo90080d(looper, null);
        this.f100629b = new a(interfaceC18614i.mo90080d(looper2, null), bVar);
    }

    @SuppressLint({"UnprotectedReceiver"})
    /* JADX INFO: renamed from: d */
    public void m96392d(boolean z10) {
        if (z10 == this.f100631d) {
            return;
        }
        InterfaceC18634s interfaceC18634s = this.f100630c;
        if (z10) {
            interfaceC18634s.mo90197g(new Runnable() { // from class: y2.b
                @Override // java.lang.Runnable
                public final void run() {
                    C20404e c20404e = this.f100472a;
                    c20404e.f100628a.registerReceiver(c20404e.f100629b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
                }
            });
            this.f100631d = true;
        } else {
            interfaceC18634s.mo90197g(new Runnable() { // from class: y2.c
                @Override // java.lang.Runnable
                public final void run() {
                    C20404e c20404e = this.f100501a;
                    c20404e.f100628a.unregisterReceiver(c20404e.f100629b);
                }
            });
            this.f100631d = false;
        }
    }
}
