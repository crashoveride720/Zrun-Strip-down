package com.baidu.navisdk.pronavi.logic.service.p147hd;

import android.os.Message;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGHDService<C extends C5758a> extends RGBaseLogicService<C> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGHDService(C c10) {
        super(c10);
        c10.getClass();
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: d */
    public void mo28067d(Message message) {
        message.getClass();
        if (message.what == 4524) {
            if (!C5032a.m23099b().m23110b("navi_use_local_hd_service", false)) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(this.f22318g, "handleRouteGuideMsg: this mobile phone does not support this service!");
                    return;
                }
                return;
            }
            byte[] highPrecisionDataArray = JNIGuidanceControl.getInstance().getHighPrecisionDataArray();
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                String str = this.f22318g;
                StringBuilder sb2 = new StringBuilder("handleRouteGuideMsg: highPrecisionDataArray = ");
                sb2.append(highPrecisionDataArray != null ? Integer.valueOf(highPrecisionDataArray.length) : null);
                sb2.append(",\n");
                sb2.append(highPrecisionDataArray);
                enumC7268i2.m38122e(str, sb2.toString());
            }
            if (highPrecisionDataArray != null) {
                if (highPrecisionDataArray.length == 0) {
                    return;
                }
                C4666b.m21002a(2, highPrecisionDataArray);
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        if (C5032a.m23099b().m23110b("navi_use_local_hd_service", false)) {
            C4666b.m21002a(1, (byte[]) null);
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onDestroy: this mobile phone does not support this service!");
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "HDService";
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: t */
    public int[] mo28068t() {
        return new int[]{4524};
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        if (C5032a.m23099b().m23110b("navi_use_local_hd_service", false)) {
            C4666b.m21002a(0, (byte[]) null);
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onCreate: this mobile phone does not support this service!");
        }
    }
}
