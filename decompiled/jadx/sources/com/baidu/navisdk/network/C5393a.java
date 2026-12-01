package com.baidu.navisdk.network;

import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7329c;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.network.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5393a {

    /* JADX INFO: renamed from: a */
    public static final C5393a f26375a = new C5393a();

    /* JADX INFO: renamed from: com.baidu.navisdk.network.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo25943a();

        /* JADX INFO: renamed from: b */
        void mo25944b();

        /* JADX INFO: renamed from: c */
        void mo25945c();
    }

    private C5393a() {
    }

    /* JADX INFO: renamed from: a */
    public final void m25942a(String str, a aVar) {
        str.getClass();
        aVar.getClass();
        C7418c.m39119a().mo39126c(new b(str, aVar), new C7420e(203, 0));
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.network.a$b */
    public static final class b extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f26376a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ a f26377b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, a aVar) {
            super("setNameRequest", null);
            this.f26376a = str;
            this.f26377b = aVar;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C7336j("words", this.f26376a));
            C7328b.m38537a().mo18692a("https://client.map.baidu.com/opn/pvn/baseline/checktext?words=小华", C7329c.m38542a(arrayList), new a(this.f26377b), null);
            return "";
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.network.a$b$a */
        public static final class a extends AbstractC7333g {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ a f26378a;

            /* JADX INFO: renamed from: com.baidu.navisdk.network.a$b$a$a, reason: collision with other inner class name */
            public static final class C21522a extends AbstractRunnableC7425b {

                /* JADX INFO: renamed from: a */
                final /* synthetic */ a f26379a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21522a(a aVar) {
                    super("BNLegalCheckUtils");
                    this.f26379a = aVar;
                }

                @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
                public void run() {
                    this.f26379a.mo25943a();
                }
            }

            /* JADX INFO: renamed from: com.baidu.navisdk.network.a$b$a$b, reason: collision with other inner class name */
            public static final class C21523b extends AbstractRunnableC7425b {

                /* JADX INFO: renamed from: a */
                final /* synthetic */ a f26380a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21523b(a aVar) {
                    super("BNLegalCheckUtils");
                    this.f26380a = aVar;
                }

                @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
                public void run() {
                    this.f26380a.mo25944b();
                }
            }

            /* JADX INFO: renamed from: com.baidu.navisdk.network.a$b$a$c */
            public static final class c extends AbstractRunnableC7425b {

                /* JADX INFO: renamed from: a */
                final /* synthetic */ a f26381a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(a aVar) {
                    super("BNLegalCheckUtils");
                    this.f26381a = aVar;
                }

                @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
                public void run() {
                    this.f26381a.mo25945c();
                }
            }

            public a(a aVar) {
                this.f26378a = aVar;
            }

            @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
            /* JADX INFO: renamed from: a */
            public void mo18937a(int i10, String str) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNLegalCheckUtils", str);
                }
                if (str != null) {
                    String strOptString = new JSONObject(str).optString("errno");
                    strOptString.getClass();
                    int i11 = Integer.parseInt(strOptString);
                    a aVar = this.f26378a;
                    if (i11 == 0) {
                        C7424a.m39137c(new C21523b(aVar));
                    } else {
                        C7424a.m39137c(new c(aVar));
                    }
                }
            }

            @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
            /* JADX INFO: renamed from: a */
            public void mo18938a(int i10, String str, Throwable th2) {
                C7424a.m39137c(new C21522a(this.f26378a));
            }
        }
    }
}
