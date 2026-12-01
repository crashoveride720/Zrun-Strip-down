package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class an1 extends vk1 implements InterfaceC9356pw {

    /* JADX INFO: renamed from: b */
    public final Map f42864b;

    /* JADX INFO: renamed from: c */
    public final Context f42865c;

    /* JADX INFO: renamed from: d */
    public final z43 f42866d;

    public an1(Context context, Set set, z43 z43Var) {
        super(set);
        this.f42864b = new WeakHashMap(1);
        this.f42865c = context;
        this.f42866d = z43Var;
    }

    /* JADX INFO: renamed from: R0 */
    public final synchronized void m46347R0(View view) {
        try {
            Map map = this.f42864b;
            ViewOnAttachStateChangeListenerC9430rw viewOnAttachStateChangeListenerC9430rw = (ViewOnAttachStateChangeListenerC9430rw) map.get(view);
            if (viewOnAttachStateChangeListenerC9430rw == null) {
                ViewOnAttachStateChangeListenerC9430rw viewOnAttachStateChangeListenerC9430rw2 = new ViewOnAttachStateChangeListenerC9430rw(this.f42865c, view);
                viewOnAttachStateChangeListenerC9430rw2.m55313a(this);
                map.put(view, viewOnAttachStateChangeListenerC9430rw2);
                viewOnAttachStateChangeListenerC9430rw = viewOnAttachStateChangeListenerC9430rw2;
            }
            if (this.f42866d.f60738X) {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43939i2)).booleanValue()) {
                    viewOnAttachStateChangeListenerC9430rw.m55316d(((Long) C19327a0.m93451c().m58502d(b40.f43921h2)).longValue());
                    return;
                }
            }
            viewOnAttachStateChangeListenerC9430rw.m55317e();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9356pw
    /* JADX INFO: renamed from: V */
    public final synchronized void mo46348V(final C9318ow c9318ow) {
        m56996O0(new tk1() { // from class: com.google.android.gms.internal.ads.zm1
            @Override // com.google.android.gms.internal.ads.tk1
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46264a(Object obj) {
                ((InterfaceC9356pw) obj).mo46348V(c9318ow);
            }
        });
    }

    /* JADX INFO: renamed from: t1 */
    public final synchronized void m46349t1(View view) {
        Map map = this.f42864b;
        if (map.containsKey(view)) {
            ((ViewOnAttachStateChangeListenerC9430rw) map.get(view)).m55314b(this);
            map.remove(view);
        }
    }
}
