package com.baidu.navisdk.b4nav.func.idss;

import com.android.mltcode.paycertification.utils.Constant;
import com.baidu.navisdk.b4nav.framework.func.CoreFunc;
import com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a;
import com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4455b;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.jni.nativeif.JNIIdssControl;
import com.baidu.navisdk.jni.nativeif.JNIIdssInterface;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;

/* JADX INFO: loaded from: classes2.dex */
public class IdssFunc extends CoreFunc<Object> {

    /* JADX INFO: renamed from: m */
    private final JNIIdssInterface.IdssResponseCallback f21435m;

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.idss.IdssFunc$a */
    public class C4387a extends AbstractC4454a {
        public C4387a() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) IdssFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.idss.IdssFunc$b */
    public class C4388b extends AbstractC4454a {
        public C4388b() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) IdssFunc.this).f22318g;
        }
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc
    /* JADX INFO: renamed from: c */
    public void mo19500c(boolean z10) {
        super.mo19500c(z10);
        if (C5098a.m23421a()) {
            JNIIdssControl.getInstance().unRegisterCallback(0);
        }
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m19480a(1000, new C4387a());
        m19480a(ARPMessageType.MSG_TYPE_MUSIC_RESET_RES, new C4388b());
        m19481a(4001, new C4389c());
        m19481a(1002, new C4390d());
        m19481a(1014, new C4391e());
        m19481a(Constant.RESULT_CODE_4007, new C4392f());
    }

    @Override // com.baidu.navisdk.b4nav.framework.func.CoreFunc, com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: h */
    public void mo19428h() {
        super.mo19428h();
        this.f21398l.m19454n();
        throw null;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "IdssFunc";
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc
    /* JADX INFO: renamed from: p */
    public void mo19544p() {
        super.mo19544p();
        JNIIdssControl.getInstance().registerCallback(0, this.f21435m);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.idss.IdssFunc$c */
    public class C4389c extends AbstractC4455b {
        public C4389c() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4455b
        /* JADX INFO: renamed from: a */
        public String mo19546a() {
            return ((Func) IdssFunc.this).f22318g;
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4455b
        /* JADX INFO: renamed from: a */
        public int mo19545a(int i10) {
            return 1;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.idss.IdssFunc$d */
    public class C4390d extends AbstractC4455b {
        public C4390d() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4455b
        /* JADX INFO: renamed from: a */
        public String mo19546a() {
            return ((Func) IdssFunc.this).f22318g;
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4455b
        /* JADX INFO: renamed from: a */
        public int mo19545a(int i10) {
            return 1;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.idss.IdssFunc$e */
    public class C4391e extends AbstractC4455b {
        public C4391e() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4455b
        /* JADX INFO: renamed from: a */
        public String mo19546a() {
            return ((Func) IdssFunc.this).f22318g;
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4455b
        /* JADX INFO: renamed from: a */
        public int mo19545a(int i10) {
            return 1;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.idss.IdssFunc$f */
    public class C4392f extends AbstractC4455b {
        public C4392f() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4455b
        /* JADX INFO: renamed from: a */
        public String mo19546a() {
            return ((Func) IdssFunc.this).f22318g;
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4455b
        /* JADX INFO: renamed from: a */
        public int mo19545a(int i10) {
            return 1;
        }
    }
}
