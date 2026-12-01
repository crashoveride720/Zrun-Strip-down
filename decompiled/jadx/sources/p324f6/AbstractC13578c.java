package p324f6;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import p431k6.InterfaceC15243a;
import p748y5.AbstractC20542j;

/* JADX INFO: renamed from: f6.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13578c<T> extends AbstractC13579d<T> {

    /* JADX INFO: renamed from: h */
    public static final String f76054h = AbstractC20542j.m96938f("BrdcstRcvrCnstrntTrckr");

    /* JADX INFO: renamed from: g */
    public final BroadcastReceiver f76055g;

    /* JADX INFO: renamed from: f6.c$a */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                AbstractC13578c.this.mo72674h(context, intent);
            }
        }
    }

    public AbstractC13578c(Context context, InterfaceC15243a interfaceC15243a) {
        super(context, interfaceC15243a);
        this.f76055g = new a();
    }

    @Override // p324f6.AbstractC13579d
    /* JADX INFO: renamed from: e */
    public void mo72678e() {
        AbstractC20542j.m96936c().mo96939a(f76054h, String.format("%s: registering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f76059b.registerReceiver(this.f76055g, mo72673g());
    }

    @Override // p324f6.AbstractC13579d
    /* JADX INFO: renamed from: f */
    public void mo72679f() {
        AbstractC20542j.m96936c().mo96939a(f76054h, String.format("%s: unregistering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f76059b.unregisterReceiver(this.f76055g);
    }

    /* JADX INFO: renamed from: g */
    public abstract IntentFilter mo72673g();

    /* JADX INFO: renamed from: h */
    public abstract void mo72674h(Context context, Intent intent);
}
