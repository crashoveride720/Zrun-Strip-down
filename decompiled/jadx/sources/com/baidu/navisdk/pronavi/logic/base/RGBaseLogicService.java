package com.baidu.navisdk.pronavi.logic.base;

import android.os.Bundle;
import android.os.Message;
import com.baidu.navisdk.comapi.base.AbstractHandlerC4544d;
import com.baidu.navisdk.comapi.routeguide.AbstractC4563b;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.pageframe.logic.BNLogicService;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.msg.AbstractHandlerC5790b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b;
import java.util.List;
import p765yn.C20803r;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RGBaseLogicService<C extends C5758a> extends BNLogicService<C> {

    /* JADX INFO: renamed from: l */
    private AbstractHandlerC4544d f27673l;

    /* JADX INFO: renamed from: m */
    private AbstractC4584a f27674m;

    /* JADX INFO: renamed from: n */
    private AbstractC5759b f27675n;

    /* JADX INFO: renamed from: o */
    private AbstractC4563b f27676o;

    /* JADX INFO: renamed from: p */
    private AbstractHandlerC4544d f27677p;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService$a */
    public static final class HandlerC5754a extends AbstractHandlerC5790b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ List<Integer> f27678a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ RGBaseLogicService<C> f27679b;

        public HandlerC5754a(List<Integer> list, RGBaseLogicService<C> rGBaseLogicService) {
            this.f27678a = list;
            this.f27679b = rGBaseLogicService;
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(this.f27678a);
        }

        @Override // com.baidu.navisdk.pronavi.logic.msg.AbstractHandlerC5790b
        public void onMessage(Message message) {
            if (message != null) {
                this.f27679b.m28064f(message);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService$b */
    public static final class HandlerC5755b extends AbstractHandlerC7427b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ List<Integer> f27680a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ RGBaseLogicService<C> f27681b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HandlerC5755b(List<Integer> list, RGBaseLogicService<C> rGBaseLogicService, String str) {
            super(str);
            this.f27680a = list;
            this.f27681b = rGBaseLogicService;
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(this.f27680a);
        }

        @Override // com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b
        public void onMessage(Message message) {
            if (message != null) {
                this.f27681b.m28064f(message);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService$c */
    public static final class HandlerC5756c extends AbstractHandlerC5790b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int[] f27682a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ RGBaseLogicService<C> f27683b;

        public HandlerC5756c(int[] iArr, RGBaseLogicService<C> rGBaseLogicService) {
            this.f27682a = iArr;
            this.f27683b = rGBaseLogicService;
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(this.f27682a);
        }

        @Override // com.baidu.navisdk.pronavi.logic.msg.AbstractHandlerC5790b
        public void onMessage(Message message) {
            if (message != null) {
                this.f27683b.mo28067d(message);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService$d */
    public static final class HandlerC5757d extends AbstractHandlerC7427b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int[] f27684a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ RGBaseLogicService<C> f27685b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HandlerC5757d(int[] iArr, RGBaseLogicService<C> rGBaseLogicService, String str) {
            super(str);
            this.f27684a = iArr;
            this.f27685b = rGBaseLogicService;
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(this.f27684a);
        }

        @Override // com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b
        public void onMessage(Message message) {
            if (message != null) {
                this.f27685b.mo28067d(message);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGBaseLogicService(C c10) {
        super(c10);
        c10.getClass();
    }

    /* JADX INFO: renamed from: a */
    private final void m28062a(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            return;
        }
        if (this.f27673l == null) {
            if (m28070w()) {
                this.f27673l = new HandlerC5756c(iArr, this);
            } else {
                this.f27673l = new HandlerC5757d(iArr, this, this.f22318g);
            }
        }
        C7439b.m39156a(this.f27673l);
    }

    /* JADX INFO: renamed from: e */
    private final void m28063e(Message message) {
        int i10 = message.arg1;
        if (i10 != 12) {
            switch (i10) {
                case 1:
                    AbstractC4563b abstractC4563b = this.f27676o;
                    if (abstractC4563b != null) {
                        abstractC4563b.mo20182d(message);
                    }
                    break;
                case 2:
                    AbstractC4563b abstractC4563b2 = this.f27676o;
                    if (abstractC4563b2 != null) {
                        abstractC4563b2.mo20186h(message);
                    }
                    break;
                case 3:
                    AbstractC4563b abstractC4563b3 = this.f27676o;
                    if (abstractC4563b3 != null) {
                        abstractC4563b3.mo20180b(message);
                    }
                    break;
                case 4:
                    AbstractC4563b abstractC4563b4 = this.f27676o;
                    if (abstractC4563b4 != null) {
                        abstractC4563b4.mo20183e(message);
                    }
                    break;
                case 5:
                    AbstractC4563b abstractC4563b5 = this.f27676o;
                    if (abstractC4563b5 != null) {
                        abstractC4563b5.mo20181c(message);
                    }
                    break;
                case 6:
                    EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
                    if (enumC7268i.m38111a()) {
                        enumC7268i.m38104a("From enginee: receive end guide command:msg.what = " + message.what + ", nMsgType=" + message.arg1);
                    }
                    AbstractC4563b abstractC4563b6 = this.f27676o;
                    if (abstractC4563b6 != null) {
                        abstractC4563b6.mo20179a(message);
                    }
                    break;
            }
        } else {
            AbstractC4563b abstractC4563b7 = this.f27676o;
            if (abstractC4563b7 != null) {
                abstractC4563b7.mo20184f(message);
            }
        }
        AbstractC4563b abstractC4563b8 = this.f27676o;
        if (abstractC4563b8 != null) {
            abstractC4563b8.mo20187i(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final void m28064f(Message message) {
        AbstractC4563b abstractC4563b;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleSubStatusMsg:" + message.what + ',' + message.arg1 + ',' + message.arg2 + ',' + message.obj);
        }
        int i10 = message.what;
        if (i10 == 4098) {
            m28063e(message);
        } else if (i10 == 4474 && (abstractC4563b = this.f27676o) != null) {
            abstractC4563b.mo20185g(message);
        }
    }

    /* JADX INFO: renamed from: y */
    private final void m28065y() {
        List listM97728o = C20803r.m97728o(4098, 4474);
        if (this.f27677p == null) {
            if (m28070w()) {
                this.f27677p = new HandlerC5754a(listM97728o, this);
            } else {
                this.f27677p = new HandlerC5755b(listM97728o, this, this.f22318g);
            }
        }
        C7439b.m39156a(this.f27677p);
    }

    /* JADX INFO: renamed from: c */
    public final Bundle m28066c(Message message) {
        if (message == null) {
            return null;
        }
        Object obj = message.obj;
        if (obj instanceof Bundle) {
            return (Bundle) obj;
        }
        return null;
    }

    @Override // com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        EnumC7268i enumC7268i = EnumC7268i.F_BASE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onCreate");
        }
        m28062a(mo28068t());
        AbstractC4584a abstractC4584aMo27654v = mo27654v();
        this.f27674m = abstractC4584aMo27654v;
        if (abstractC4584aMo27654v != null) {
            BNRoutePlaner.getInstance().m20481a(this.f27674m, true);
        }
        AbstractC5759b abstractC5759bMo28069u = mo28069u();
        this.f27675n = abstractC5759bMo28069u;
        if (abstractC5759bMo28069u != null) {
            String strMo19430m = mo19430m();
            strMo19430m.getClass();
            this.f27676o = new C5760c(abstractC5759bMo28069u, strMo19430m);
            m28065y();
        }
    }

    /* JADX INFO: renamed from: t */
    public int[] mo28068t() {
        return null;
    }

    /* JADX INFO: renamed from: u */
    public AbstractC5759b mo28069u() {
        return null;
    }

    /* JADX INFO: renamed from: v */
    public AbstractC4584a mo27654v() {
        return null;
    }

    /* JADX INFO: renamed from: w */
    public boolean m28070w() {
        return true;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m28071x() {
        return m21129l().m28083q();
    }

    /* JADX INFO: renamed from: d */
    public void mo28067d(Message message) {
        message.getClass();
        EnumC7268i enumC7268i = EnumC7268i.F_BASE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleRouteGuideMsg:" + message.what + ',' + message.arg1 + ',' + message.arg2 + ',' + message.obj);
        }
    }

    @Override // com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        EnumC7268i enumC7268i = EnumC7268i.F_BASE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onDestroy");
        }
        AbstractHandlerC4544d abstractHandlerC4544d = this.f27673l;
        if (abstractHandlerC4544d != null) {
            C7439b.m39159b(abstractHandlerC4544d);
            AbstractHandlerC4544d abstractHandlerC4544d2 = this.f27673l;
            if (abstractHandlerC4544d2 != null) {
                abstractHandlerC4544d2.removeCallbacksAndMessages(null);
            }
        }
        if (this.f27674m != null) {
            BNRoutePlaner.getInstance().m20490b(this.f27674m);
        }
        AbstractHandlerC4544d abstractHandlerC4544d3 = this.f27677p;
        if (abstractHandlerC4544d3 != null) {
            C7439b.m39159b(abstractHandlerC4544d3);
            abstractHandlerC4544d3.removeCallbacksAndMessages(null);
        }
    }
}
