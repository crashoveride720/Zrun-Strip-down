package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.ads.internal.client.zzr;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class ut1 {

    /* JADX INFO: renamed from: a */
    public final bz1 f58085a;

    /* JADX INFO: renamed from: b */
    public final px1 f58086b;

    /* JADX INFO: renamed from: c */
    public final z51 f58087c;

    /* JADX INFO: renamed from: d */
    public final os1 f58088d;

    public ut1(bz1 bz1Var, px1 px1Var, z51 z51Var, os1 os1Var) {
        this.f58085a = bz1Var;
        this.f58086b = px1Var;
        this.f58087c = z51Var;
        this.f58088d = os1Var;
    }

    /* JADX INFO: renamed from: a */
    public final View m56703a() throws iw0 {
        sv0 sv0VarM47411a = this.f58085a.m47411a(zzr.zzb(), null, null);
        sv0VarM47411a.mo54455y().setVisibility(8);
        sv0VarM47411a.mo54429h1("/sendMessageToSdk", new eb0() { // from class: com.google.android.gms.internal.ads.tt1
            @Override // com.google.android.gms.internal.ads.eb0
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46122a(Object obj, Map map) {
                this.f57381a.m56704b((sv0) obj, map);
            }
        });
        sv0VarM47411a.mo54429h1("/adMuted", new eb0() { // from class: com.google.android.gms.internal.ads.ot1
            @Override // com.google.android.gms.internal.ads.eb0
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46122a(Object obj, Map map) {
                this.f54048a.m56705c((sv0) obj, map);
            }
        });
        WeakReference weakReference = new WeakReference(sv0VarM47411a);
        eb0 eb0Var = new eb0() { // from class: com.google.android.gms.internal.ads.pt1
            @Override // com.google.android.gms.internal.ads.eb0
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46122a(Object obj, final Map map) {
                sv0 sv0Var = (sv0) obj;
                tx0 tx0VarMo54418b0 = sv0Var.mo54418b0();
                final ut1 ut1Var = this.f54643a;
                tx0VarMo54418b0.mo48907R(new rx0() { // from class: com.google.android.gms.internal.ads.st1
                    @Override // com.google.android.gms.internal.ads.rx0
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ void mo46580a(boolean z10, int i10, String str, String str2) {
                        ut1Var.m56708f(map, z10, i10, str, str2);
                    }
                });
                String str = (String) map.get("overlayHtml");
                String str2 = (String) map.get("baseUrl");
                if (TextUtils.isEmpty(str2)) {
                    sv0Var.loadData(str, "text/html", "UTF-8");
                } else {
                    sv0Var.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
                }
            }
        };
        px1 px1Var = this.f58086b;
        px1Var.m54466h(weakReference, "/loadHtml", eb0Var);
        px1Var.m54466h(new WeakReference(sv0VarM47411a), "/showOverlay", new eb0() { // from class: com.google.android.gms.internal.ads.qt1
            @Override // com.google.android.gms.internal.ads.eb0
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46122a(Object obj, Map map) {
                this.f55159a.m56706d((sv0) obj, map);
            }
        });
        px1Var.m54466h(new WeakReference(sv0VarM47411a), "/hideOverlay", new eb0() { // from class: com.google.android.gms.internal.ads.rt1
            @Override // com.google.android.gms.internal.ads.eb0
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46122a(Object obj, Map map) {
                this.f55804a.m56707e((sv0) obj, map);
            }
        });
        return sv0VarM47411a.mo54455y();
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m56704b(sv0 sv0Var, Map map) {
        this.f58086b.m54464f("sendMessageToNativeJs", map);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m56705c(sv0 sv0Var, Map map) {
        this.f58088d.mo51962Q0();
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m56706d(sv0 sv0Var, Map map) {
        int i10 = C21183m1.f102850b;
        C0195o.m906e("Showing native ads overlay.");
        sv0Var.mo54455y().setVisibility(0);
        this.f58087c.m58522h(true);
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m56707e(sv0 sv0Var, Map map) {
        int i10 = C21183m1.f102850b;
        C0195o.m906e("Hiding native ads overlay.");
        sv0Var.mo54455y().setVisibility(8);
        this.f58087c.m58522h(false);
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m56708f(Map map, boolean z10, int i10, String str, String str2) {
        HashMap map2 = new HashMap();
        map2.put("messageType", "htmlLoaded");
        map2.put("id", (String) map.get("id"));
        this.f58086b.m54464f("sendMessageToNativeJs", map2);
    }
}
