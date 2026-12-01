package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import p276d6.C13019d;
import p276d6.InterfaceC13018c;
import p362h6.C14170p;
import p431k6.InterfaceC15243a;
import p748y5.AbstractC20542j;
import p748y5.C20537e;
import p774z5.C21081i;
import p774z5.InterfaceC21074b;

/* JADX INFO: renamed from: androidx.work.impl.foreground.a */
/* JADX INFO: loaded from: classes.dex */
public class C1298a implements InterfaceC13018c, InterfaceC21074b {

    /* JADX INFO: renamed from: k */
    public static final String f6109k = AbstractC20542j.m96938f("SystemFgDispatcher");

    /* JADX INFO: renamed from: a */
    public Context f6110a;

    /* JADX INFO: renamed from: b */
    public C21081i f6111b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC15243a f6112c;

    /* JADX INFO: renamed from: d */
    public final Object f6113d = new Object();

    /* JADX INFO: renamed from: e */
    public String f6114e;

    /* JADX INFO: renamed from: f */
    public final Map<String, C20537e> f6115f;

    /* JADX INFO: renamed from: g */
    public final Map<String, C14170p> f6116g;

    /* JADX INFO: renamed from: h */
    public final Set<C14170p> f6117h;

    /* JADX INFO: renamed from: i */
    public final C13019d f6118i;

    /* JADX INFO: renamed from: j */
    public b f6119j;

    /* JADX INFO: renamed from: androidx.work.impl.foreground.a$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ WorkDatabase f6120a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f6121b;

        public a(WorkDatabase workDatabase, String str) {
            this.f6120a = workDatabase;
            this.f6121b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C14170p c14170pMo74574h = this.f6120a.mo6857n().mo74574h(this.f6121b);
            if (c14170pMo74574h == null || !c14170pMo74574h.m74562b()) {
                return;
            }
            synchronized (C1298a.this.f6113d) {
                C1298a.this.f6116g.put(this.f6121b, c14170pMo74574h);
                C1298a.this.f6117h.add(c14170pMo74574h);
                C1298a c1298a = C1298a.this;
                c1298a.f6118i.m70163d(c1298a.f6117h);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.foreground.a$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo6908a(int i10, Notification notification);

        /* JADX INFO: renamed from: c */
        void mo6909c(int i10, int i11, Notification notification);

        /* JADX INFO: renamed from: d */
        void mo6910d(int i10);

        void stop();
    }

    public C1298a(Context context) {
        this.f6110a = context;
        C21081i c21081iM98462k = C21081i.m98462k(context);
        this.f6111b = c21081iM98462k;
        InterfaceC15243a interfaceC15243aM98471p = c21081iM98462k.m98471p();
        this.f6112c = interfaceC15243aM98471p;
        this.f6114e = null;
        this.f6115f = new LinkedHashMap();
        this.f6117h = new HashSet();
        this.f6116g = new HashMap();
        this.f6118i = new C13019d(this.f6110a, interfaceC15243aM98471p, this);
        this.f6111b.m98468m().m98429c(this);
    }

    /* JADX INFO: renamed from: a */
    public static Intent m6911a(Context context, String str, C20537e c20537e) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", c20537e.m96931c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c20537e.m96929a());
        intent.putExtra("KEY_NOTIFICATION", c20537e.m96930b());
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    /* JADX INFO: renamed from: c */
    public static Intent m6912c(Context context, String str, C20537e c20537e) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NOTIFICATION_ID", c20537e.m96931c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c20537e.m96929a());
        intent.putExtra("KEY_NOTIFICATION", c20537e.m96930b());
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    /* JADX INFO: renamed from: f */
    public static Intent m6913f(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    @Override // p276d6.InterfaceC13018c
    /* JADX INFO: renamed from: b */
    public void mo706b(List<String> list) {
        if (list.isEmpty()) {
            return;
        }
        for (String str : list) {
            AbstractC20542j.m96936c().mo96939a(f6109k, String.format("Constraints unmet for WorkSpec %s", str), new Throwable[0]);
            this.f6111b.m98478w(str);
        }
    }

    @Override // p774z5.InterfaceC21074b
    /* JADX INFO: renamed from: d */
    public void mo708d(String str, boolean z10) {
        Map.Entry<String, C20537e> entry;
        synchronized (this.f6113d) {
            try {
                C14170p c14170pRemove = this.f6116g.remove(str);
                if (c14170pRemove != null ? this.f6117h.remove(c14170pRemove) : false) {
                    this.f6118i.m70163d(this.f6117h);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C20537e c20537eRemove = this.f6115f.remove(str);
        if (str.equals(this.f6114e) && this.f6115f.size() > 0) {
            Iterator<Map.Entry<String, C20537e>> it = this.f6115f.entrySet().iterator();
            Map.Entry<String, C20537e> next = it.next();
            while (true) {
                entry = next;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            }
            this.f6114e = entry.getKey();
            if (this.f6119j != null) {
                C20537e value = entry.getValue();
                this.f6119j.mo6909c(value.m96931c(), value.m96929a(), value.m96930b());
                this.f6119j.mo6910d(value.m96931c());
            }
        }
        b bVar = this.f6119j;
        if (c20537eRemove == null || bVar == null) {
            return;
        }
        AbstractC20542j.m96936c().mo96939a(f6109k, String.format("Removing Notification (id: %s, workSpecId: %s ,notificationType: %s)", Integer.valueOf(c20537eRemove.m96931c()), str, Integer.valueOf(c20537eRemove.m96929a())), new Throwable[0]);
        bVar.mo6910d(c20537eRemove.m96931c());
    }

    @Override // p276d6.InterfaceC13018c
    /* JADX INFO: renamed from: e */
    public void mo709e(List<String> list) {
    }

    /* JADX INFO: renamed from: g */
    public final void m6914g(Intent intent) {
        AbstractC20542j.m96936c().mo96941d(f6109k, String.format("Stopping foreground work for %s", intent), new Throwable[0]);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.f6111b.m98463f(UUID.fromString(stringExtra));
    }

    /* JADX INFO: renamed from: h */
    public final void m6915h(Intent intent) {
        int iM96929a = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        AbstractC20542j.m96936c().mo96939a(f6109k, String.format("Notifying with (id: %s, workSpecId: %s, notificationType: %s)", Integer.valueOf(intExtra), stringExtra, Integer.valueOf(intExtra2)), new Throwable[0]);
        if (notification == null || this.f6119j == null) {
            return;
        }
        this.f6115f.put(stringExtra, new C20537e(intExtra, notification, intExtra2));
        if (TextUtils.isEmpty(this.f6114e)) {
            this.f6114e = stringExtra;
            this.f6119j.mo6909c(intExtra, intExtra2, notification);
            return;
        }
        this.f6119j.mo6908a(intExtra, notification);
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator<Map.Entry<String, C20537e>> it = this.f6115f.entrySet().iterator();
        while (it.hasNext()) {
            iM96929a |= it.next().getValue().m96929a();
        }
        C20537e c20537e = this.f6115f.get(this.f6114e);
        if (c20537e != null) {
            this.f6119j.mo6909c(c20537e.m96931c(), iM96929a, c20537e.m96930b());
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m6916i(Intent intent) {
        AbstractC20542j.m96936c().mo96941d(f6109k, String.format("Started foreground service %s", intent), new Throwable[0]);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        this.f6112c.mo78890b(new a(this.f6111b.m98470o(), stringExtra));
    }

    /* JADX INFO: renamed from: j */
    public void m6917j(Intent intent) {
        AbstractC20542j.m96936c().mo96941d(f6109k, "Stopping foreground service", new Throwable[0]);
        b bVar = this.f6119j;
        if (bVar != null) {
            bVar.stop();
        }
    }

    /* JADX INFO: renamed from: k */
    public void m6918k() {
        this.f6119j = null;
        synchronized (this.f6113d) {
            this.f6118i.m70164e();
        }
        this.f6111b.m98468m().m98433i(this);
    }

    /* JADX INFO: renamed from: l */
    public void m6919l(Intent intent) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            m6916i(intent);
            m6915h(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            m6915h(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            m6914g(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            m6917j(intent);
        }
    }

    /* JADX INFO: renamed from: m */
    public void m6920m(b bVar) {
        if (this.f6119j != null) {
            AbstractC20542j.m96936c().mo96940b(f6109k, "A callback already exists.", new Throwable[0]);
        } else {
            this.f6119j = bVar;
        }
    }
}
