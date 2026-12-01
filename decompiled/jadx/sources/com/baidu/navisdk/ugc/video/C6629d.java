package com.baidu.navisdk.ugc.video;

import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.ugc.eventdetails.model.C6495e;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.video.d */
/* JADX INFO: loaded from: classes2.dex */
public class C6629d {

    /* JADX INFO: renamed from: a */
    private b f31335a;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.video.d$a */
    public class a implements c {
        public a(C6495e.b bVar) {
        }

        @Override // com.baidu.navisdk.ugc.video.C6629d.c
        /* JADX INFO: renamed from: a */
        public void mo33327a() {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("UgcModule_PlayVideo", "upload thumbnail failed");
            }
            if (C6629d.this.f31335a != null) {
                C6629d.this.f31335a.mo32413a(1);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.video.d$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo32413a(int i10);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.video.d$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo33327a();
    }

    /* JADX INFO: renamed from: b */
    private void m33324b(C6495e.b bVar) {
        c cVar;
        C6630e c6630e = new C6630e(bVar.f30193b, new a(bVar));
        if (C4666b.m21031b(c6630e) || (cVar = c6630e.f31337a) == null) {
            return;
        }
        cVar.mo33327a();
    }

    /* JADX INFO: renamed from: a */
    public void m33325a(C6495e.b bVar) {
        m33324b(bVar);
    }

    /* JADX INFO: renamed from: a */
    public void m33326a(b bVar) {
        this.f31335a = bVar;
    }
}
