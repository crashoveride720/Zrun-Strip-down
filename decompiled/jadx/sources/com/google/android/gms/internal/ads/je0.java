package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.TimeoutException;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class je0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ af0 f50739a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ vd0 f50740b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ArrayList f50741c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f50742d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ bf0 f50743e;

    public je0(bf0 bf0Var, af0 af0Var, vd0 vd0Var, ArrayList arrayList, long j10) {
        this.f50739a = af0Var;
        this.f50740b = vd0Var;
        this.f50741c = arrayList;
        this.f50742d = j10;
        Objects.requireNonNull(bf0Var);
        this.f50743e = bf0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        C21183m1.m98902k("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Trying to acquire lock");
        bf0 bf0Var = this.f50743e;
        synchronized (bf0Var.m46946g()) {
            try {
                C21183m1.m98902k("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock acquired");
                af0 af0Var = this.f50739a;
                if (af0Var.m57938e() != -1 && af0Var.m57938e() != 1) {
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43665S8)).booleanValue()) {
                        af0Var.m57937d(new TimeoutException("Unable to fully load JS engine."), "SdkJavascriptFactory.loadJavascriptEngine.Runnable");
                    } else {
                        af0Var.m57936c();
                    }
                    tf4 tf4Var = kq0.f51522f;
                    final vd0 vd0Var = this.f50740b;
                    Objects.requireNonNull(vd0Var);
                    tf4Var.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.ie0
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            vd0Var.mo48683I0();
                        }
                    });
                    String strValueOf = String.valueOf(C19327a0.m93451c().m58502d(b40.f43864e));
                    int iM57938e = af0Var.m57938e();
                    int iM46950k = bf0Var.m46950k();
                    ArrayList arrayList = this.f50741c;
                    if (arrayList.isEmpty()) {
                        string = ". Still waiting for the engine to be loaded";
                    } else {
                        String strValueOf2 = String.valueOf(arrayList.get(0));
                        StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 88);
                        sb2.append(". While waiting for the /jsLoaded gmsg, observed the loadNewJavascriptEngine latency is ");
                        sb2.append(strValueOf2);
                        string = sb2.toString();
                    }
                    long jMo89628b = C19070s.m92449o().mo89628b() - this.f50742d;
                    StringBuilder sb3 = new StringBuilder(strValueOf.length() + 107 + String.valueOf(iM57938e).length() + 36 + String.valueOf(iM46950k).length() + string.length() + 39 + String.valueOf(jMo89628b).length() + 26);
                    sb3.append("Could not finish the full JS engine loading in ");
                    sb3.append(strValueOf);
                    sb3.append(" ms. JS engine session reference status(fullLoadTimeout) is ");
                    sb3.append(iM57938e);
                    sb3.append(". Update status(fullLoadTimeout) is ");
                    sb3.append(iM46950k);
                    sb3.append(string);
                    sb3.append(" ms. Total latency(fullLoadTimeout) is ");
                    sb3.append(jMo89628b);
                    sb3.append(" ms at timeout. Rejecting.");
                    C21183m1.m98902k(sb3.toString());
                    C21183m1.m98902k("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock released");
                    return;
                }
                C21183m1.m98902k("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock released, the promise is already settled");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
