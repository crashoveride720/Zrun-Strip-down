package com.baidu.navisdk.module.newguide.recommendvoice;

import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.voicesquare.interfaces.RequestCallback;
import com.baidu.voicesquare.interfaces.VoiceInterfaceImplProxy;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.recommendvoice.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5132b implements InterfaceC5233a {

    /* JADX INFO: renamed from: e */
    public static final a f24709e = new a(null);

    /* JADX INFO: renamed from: f */
    private static final c f24710f = new c("个性语音包", C4662R.drawable.bn_ic_short_fun_guide_voice);

    /* JADX INFO: renamed from: a */
    private ArrayList<c> f24711a;

    /* JADX INFO: renamed from: b */
    private ArrayList<c> f24712b;

    /* JADX INFO: renamed from: c */
    private boolean f24713c;

    /* JADX INFO: renamed from: d */
    private int f24714d;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.recommendvoice.b$b */
    public interface b {
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.recommendvoice.b$d */
    public static final class d implements RequestCallback {
        public d(C5132b c5132b) {
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m23795f() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("clearAllData");
        }
        ArrayList<c> arrayList = this.f24711a;
        if (arrayList != null) {
            arrayList.clear();
        }
        ArrayList<c> arrayList2 = this.f24712b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m23796g() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("generateShowTopicVoiceList");
        }
        this.f24714d = 0;
        ArrayList<c> arrayList = this.f24711a;
        if (arrayList == null || arrayList.isEmpty()) {
            m23795f();
            return;
        }
        ArrayList<c> arrayList2 = this.f24711a;
        arrayList2.getClass();
        int size = arrayList2.size();
        ArrayList<c> arrayList3 = this.f24712b;
        if (arrayList3 == null) {
            this.f24712b = new ArrayList<>((size / 2) + size);
        } else {
            arrayList3.clear();
        }
        if (size == 1) {
            ArrayList<c> arrayList4 = this.f24712b;
            arrayList4.getClass();
            ArrayList<c> arrayList5 = this.f24711a;
            arrayList5.getClass();
            arrayList4.add(arrayList5.get(0));
            ArrayList<c> arrayList6 = this.f24712b;
            arrayList6.getClass();
            arrayList6.add(f24710f);
            return;
        }
        ArrayList<c> arrayList7 = this.f24711a;
        arrayList7.getClass();
        Collections.shuffle(arrayList7);
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 > 0) {
                try {
                    if (i10 % 2 == 0) {
                        ArrayList<c> arrayList8 = this.f24712b;
                        arrayList8.getClass();
                        arrayList8.add(f24710f);
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    return;
                }
            }
            ArrayList<c> arrayList9 = this.f24712b;
            arrayList9.getClass();
            ArrayList<c> arrayList10 = this.f24711a;
            arrayList10.getClass();
            arrayList9.add(arrayList10.get(i10));
        }
    }

    /* JADX INFO: renamed from: h */
    private final void m23797h() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RecommendVoicePlay", "isTopicLoading:" + this.f24713c);
        }
        if (this.f24713c) {
            return;
        }
        this.f24713c = true;
        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
        if (voiceInterfaceImplProxyM21165o == null) {
            return;
        }
        voiceInterfaceImplProxyM21165o.requestRecommend(new d(this));
    }

    /* JADX INFO: renamed from: a */
    public final boolean m23799a() {
        ArrayList<c> arrayList = this.f24712b;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public final c m23800b() {
        int i10 = this.f24714d;
        ArrayList<c> arrayList = this.f24712b;
        arrayList.getClass();
        if (i10 >= arrayList.size()) {
            m23796g();
            this.f24714d = 0;
        }
        ArrayList<c> arrayList2 = this.f24712b;
        arrayList2.getClass();
        c cVar = arrayList2.get(this.f24714d);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("next：");
            sb2.append(this.f24714d);
            sb2.append(", ");
            sb2.append(cVar != null ? cVar.m23806c() : null);
            enumC7268i.m38121e(sb2.toString());
        }
        this.f24714d++;
        return cVar;
    }

    /* JADX INFO: renamed from: c */
    public final int m23801c() {
        ArrayList<c> arrayList = this.f24712b;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m23802d() {
        ArrayList<c> arrayList = this.f24712b;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    @Override // com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a
    public void release() {
        this.f24714d = 0;
        m23795f();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.recommendvoice.b$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        private String f24715a;

        /* JADX INFO: renamed from: b */
        private String f24716b;

        /* JADX INFO: renamed from: c */
        private int f24717c;

        /* JADX INFO: renamed from: d */
        private int f24718d;

        static {
            new a(null);
        }

        public c(String str, int i10) {
            this.f24715a = str;
            this.f24717c = i10;
            this.f24716b = null;
        }

        /* JADX INFO: renamed from: a */
        public final int m23804a() {
            return this.f24717c;
        }

        /* JADX INFO: renamed from: b */
        public final String m23805b() {
            return this.f24716b;
        }

        /* JADX INFO: renamed from: c */
        public final String m23806c() {
            return this.f24715a;
        }

        /* JADX INFO: renamed from: d */
        public final int m23807d() {
            return this.f24718d;
        }

        public String toString() {
            return "PlayVoiceBean(name=" + this.f24715a + ", imageUrl=" + this.f24716b + ", imageId=" + this.f24717c + ')';
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.recommendvoice.b$c$a */
        public static final class a {
            public /* synthetic */ a(C15509j c15509j) {
                this();
            }

            private a() {
            }
        }

        public c() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.recommendvoice.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final c m23803a() {
            return C5132b.f24710f;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m23798a(b bVar) {
        bVar.getClass();
        m23797h();
    }
}
