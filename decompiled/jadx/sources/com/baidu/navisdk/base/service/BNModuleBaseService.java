package com.baidu.navisdk.base.service;

import android.os.Message;
import com.baidu.navisdk.base.msg.AbstractHandlerC4459b;
import com.baidu.navisdk.comapi.base.AbstractHandlerC4544d;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.pageframe.logic.C5397a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b;

/* JADX INFO: loaded from: classes2.dex */
public class BNModuleBaseService<C extends C5397a> extends ModuleService<C> {

    /* JADX INFO: renamed from: l */
    private AbstractHandlerC4544d f21538l;

    /* JADX INFO: renamed from: com.baidu.navisdk.base.service.BNModuleBaseService$a */
    public static final class HandlerC4460a extends AbstractHandlerC4459b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int[] f21539a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ BNModuleBaseService<C> f21540b;

        public HandlerC4460a(int[] iArr, BNModuleBaseService<C> bNModuleBaseService) {
            this.f21539a = iArr;
            this.f21540b = bNModuleBaseService;
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(this.f21539a);
        }

        @Override // com.baidu.navisdk.base.msg.AbstractHandlerC4459b
        public void onMessage(Message message) {
            if (message != null) {
                this.f21540b.mo19738c(message);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.base.service.BNModuleBaseService$b */
    public static final class HandlerC4461b extends AbstractHandlerC7427b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int[] f21541a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ BNModuleBaseService<C> f21542b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HandlerC4461b(int[] iArr, BNModuleBaseService<C> bNModuleBaseService, String str) {
            super(str);
            this.f21541a = iArr;
            this.f21542b = bNModuleBaseService;
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(this.f21541a);
        }

        @Override // com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b
        public void onMessage(Message message) {
            if (message != null) {
                this.f21542b.mo19738c(message);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m19737a(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            return;
        }
        if (this.f21538l == null) {
            if (m19740u()) {
                this.f21538l = new HandlerC4460a(iArr, this);
            } else {
                this.f21538l = new HandlerC4461b(iArr, this, this.f22318g);
            }
        }
        C7439b.m39156a(this.f21538l);
    }

    /* JADX INFO: renamed from: c */
    public void mo19738c(Message message) {
        message.getClass();
        EnumC7268i enumC7268i = EnumC7268i.TRAFFIC_LIGHT_CRUISE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleRouteGuideMsg:" + message.what + ',' + message.arg1 + ',' + message.arg2 + ',' + message.obj);
        }
    }

    @Override // com.baidu.navisdk.base.service.ModuleService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        EnumC7268i enumC7268i = EnumC7268i.TRAFFIC_LIGHT_CRUISE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onCreate");
        }
        m19737a(mo19739t());
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "BNModuleBaseService";
    }

    /* JADX INFO: renamed from: t */
    public int[] mo19739t() {
        return null;
    }

    /* JADX INFO: renamed from: u */
    public boolean m19740u() {
        return true;
    }
}
