package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Handler;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class th3 implements mh3 {

    /* JADX INFO: renamed from: d */
    public static th3 f57027d;

    /* JADX INFO: renamed from: a */
    public float f57028a = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: b */
    public hh3 f57029b;

    /* JADX INFO: renamed from: c */
    public lh3 f57030c;

    public th3(ih3 ih3Var, eh3 eh3Var) {
    }

    /* JADX INFO: renamed from: b */
    public static th3 m56143b() {
        if (f57027d == null) {
            f57027d = new th3(new ih3(), new eh3());
        }
        return f57027d;
    }

    @Override // com.google.android.gms.internal.ads.mh3
    /* JADX INFO: renamed from: a */
    public final void mo51360a(boolean z10) {
        if (z10) {
            dj3.m48245b().m48250c();
        } else {
            dj3.m48245b().m48252e();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m56144c(Context context) {
        this.f57029b = new hh3(new Handler(), context, new dh3(), this);
    }

    /* JADX INFO: renamed from: d */
    public final void m56145d() {
        kh3.m51806j().m53480h(this);
        kh3.m51806j().m53477e();
        dj3.m48245b().m48250c();
        this.f57029b.m50334a();
    }

    /* JADX INFO: renamed from: e */
    public final void m56146e() {
        dj3.m48245b().m48251d();
        kh3.m51806j().m53478f();
        this.f57029b.m50335b();
    }

    /* JADX INFO: renamed from: f */
    public final void m56147f(float f10) {
        this.f57028a = f10;
        if (this.f57030c == null) {
            this.f57030c = lh3.m52285a();
        }
        Iterator it = this.f57030c.m52290f().iterator();
        while (it.hasNext()) {
            ((dg3) it.next()).m48208g().m49283o(f10);
        }
    }

    /* JADX INFO: renamed from: g */
    public final float m56148g() {
        return this.f57028a;
    }
}
