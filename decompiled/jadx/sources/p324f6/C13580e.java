package p324f6;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import p276d6.C13017b;
import p431k6.InterfaceC15243a;
import p548p1.C17380a;
import p748y5.AbstractC20542j;

/* JADX INFO: renamed from: f6.e */
/* JADX INFO: loaded from: classes.dex */
public class C13580e extends AbstractC13579d<C13017b> {

    /* JADX INFO: renamed from: j */
    public static final String f76065j = AbstractC20542j.m96938f("NetworkStateTracker");

    /* JADX INFO: renamed from: g */
    public final ConnectivityManager f76066g;

    /* JADX INFO: renamed from: h */
    public b f76067h;

    /* JADX INFO: renamed from: i */
    public a f76068i;

    /* JADX INFO: renamed from: f6.e$a */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || intent.getAction() == null || !intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                return;
            }
            AbstractC20542j.m96936c().mo96939a(C13580e.f76065j, "Network broadcast received", new Throwable[0]);
            C13580e c13580e = C13580e.this;
            c13580e.m72682d(c13580e.m72684g());
        }
    }

    /* JADX INFO: renamed from: f6.e$b */
    public class b extends ConnectivityManager.NetworkCallback {
        public b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            AbstractC20542j.m96936c().mo96939a(C13580e.f76065j, String.format("Network capabilities changed: %s", networkCapabilities), new Throwable[0]);
            C13580e c13580e = C13580e.this;
            c13580e.m72682d(c13580e.m72684g());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            AbstractC20542j.m96936c().mo96939a(C13580e.f76065j, "Network connection lost", new Throwable[0]);
            C13580e c13580e = C13580e.this;
            c13580e.m72682d(c13580e.m72684g());
        }
    }

    public C13580e(Context context, InterfaceC15243a interfaceC15243a) {
        super(context, interfaceC15243a);
        this.f76066g = (ConnectivityManager) this.f76059b.getSystemService("connectivity");
        if (m72683j()) {
            this.f76067h = new b();
        } else {
            this.f76068i = new a();
        }
    }

    /* JADX INFO: renamed from: j */
    public static boolean m72683j() {
        return true;
    }

    @Override // p324f6.AbstractC13579d
    /* JADX INFO: renamed from: e */
    public void mo72678e() {
        if (!m72683j()) {
            AbstractC20542j.m96936c().mo96939a(f76065j, "Registering broadcast receiver", new Throwable[0]);
            this.f76059b.registerReceiver(this.f76068i, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            return;
        }
        try {
            AbstractC20542j.m96936c().mo96939a(f76065j, "Registering network callback", new Throwable[0]);
            this.f76066g.registerDefaultNetworkCallback(this.f76067h);
        } catch (IllegalArgumentException | SecurityException e10) {
            AbstractC20542j.m96936c().mo96940b(f76065j, "Received exception while registering network callback", e10);
        }
    }

    @Override // p324f6.AbstractC13579d
    /* JADX INFO: renamed from: f */
    public void mo72679f() {
        if (!m72683j()) {
            AbstractC20542j.m96936c().mo96939a(f76065j, "Unregistering broadcast receiver", new Throwable[0]);
            this.f76059b.unregisterReceiver(this.f76068i);
            return;
        }
        try {
            AbstractC20542j.m96936c().mo96939a(f76065j, "Unregistering network callback", new Throwable[0]);
            this.f76066g.unregisterNetworkCallback(this.f76067h);
        } catch (IllegalArgumentException | SecurityException e10) {
            AbstractC20542j.m96936c().mo96940b(f76065j, "Received exception while unregistering network callback", e10);
        }
    }

    /* JADX INFO: renamed from: g */
    public C13017b m72684g() {
        NetworkInfo activeNetworkInfo = this.f76066g.getActiveNetworkInfo();
        boolean z10 = false;
        boolean z11 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        boolean zM72686i = m72686i();
        boolean zM84981a = C17380a.m84981a(this.f76066g);
        if (activeNetworkInfo != null && !activeNetworkInfo.isRoaming()) {
            z10 = true;
        }
        return new C13017b(z11, zM72686i, zM84981a, z10);
    }

    @Override // p324f6.AbstractC13579d
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public C13017b mo72672b() {
        return m72684g();
    }

    /* JADX INFO: renamed from: i */
    public boolean m72686i() {
        try {
            NetworkCapabilities networkCapabilities = this.f76066g.getNetworkCapabilities(this.f76066g.getActiveNetwork());
            return networkCapabilities != null && networkCapabilities.hasCapability(16);
        } catch (SecurityException e10) {
            AbstractC20542j.m96936c().mo96940b(f76065j, "Unable to validate active network", e10);
            return false;
        }
    }
}
