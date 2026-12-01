package com.baidu.navisdk.ugc.report.p158ui.innavi.main;

import com.baidu.navisdk.ugc.report.p158ui.innavi.verifyevent.C6595b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6577a implements InterfaceC6579c {

    /* JADX INFO: renamed from: a */
    private InterfaceC6583g f31004a;

    /* JADX INFO: renamed from: b */
    private final C6595b f31005b;

    /* JADX INFO: renamed from: c */
    private int f31006c;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.a$a */
    public enum a {
        CLICK_EXIST,
        CLICK_NONE_EXIST,
        CLICK_ADD_PROGRESS,
        CLICK_CLOSE
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.a$c */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f31012a;

        static {
            int[] iArr = new int[a.values().length];
            iArr[a.CLICK_ADD_PROGRESS.ordinal()] = 1;
            iArr[a.CLICK_NONE_EXIST.ordinal()] = 2;
            iArr[a.CLICK_EXIST.ordinal()] = 3;
            iArr[a.CLICK_CLOSE.ordinal()] = 4;
            f31012a = iArr;
        }
    }

    static {
        new b(null);
    }

    public AbstractC6577a(InterfaceC6583g interfaceC6583g, C6595b c6595b) {
        c6595b.getClass();
        this.f31004a = interfaceC6583g;
        this.f31005b = c6595b;
    }

    /* JADX INFO: renamed from: a */
    public final void m32917a(a aVar) {
        aVar.getClass();
        InterfaceC6583g interfaceC6583g = this.f31004a;
        if (interfaceC6583g == null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("AbsUgcEventVerifyPanel", "[executeAction] " + aVar);
        }
        C6595b c6595b = this.f31005b;
        String str = c6595b.f31150a;
        int i10 = c6595b.f31151b;
        int i11 = c.f31012a[aVar.ordinal()];
        if (i11 == 1) {
            interfaceC6583g.mo32947a(str, i10, 2);
            C7411b.m39083r().m39087a("e.1.4", this.f31006c + "", "4", null);
            return;
        }
        if (i11 == 2) {
            interfaceC6583g.mo32947a(str, i10, 0);
            C7411b.m39083r().m39087a("e.1.4", this.f31006c + "", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
            return;
        }
        if (i11 == 3) {
            interfaceC6583g.mo32947a(str, i10, 1);
            C7411b.m39083r().m39087a("e.1.4", this.f31006c + "", "3", null);
            return;
        }
        if (i11 != 4) {
            return;
        }
        interfaceC6583g.mo32947a(str, i10, 3);
        C7411b.m39083r().m39087a("e.1.4", this.f31006c + "", "5", null);
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6579c
    public void onDestroy() {
        this.f31004a = null;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.a$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final C6595b m32914a() {
        return this.f31005b;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6579c
    /* JADX INFO: renamed from: a */
    public void mo32916a(long j10) {
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6579c
    /* JADX INFO: renamed from: a */
    public void mo32915a(int i10) {
        this.f31006c = i10;
    }
}
