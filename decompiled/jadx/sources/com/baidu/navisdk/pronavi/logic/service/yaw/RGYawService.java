package com.baidu.navisdk.pronavi.logic.service.yaw;

import android.os.Bundle;
import android.os.Message;
import androidx.lifecycle.C1065y;
import com.baidu.entity.p068pb.CloudDataBase;
import com.baidu.entity.p068pb.CloudDataCom;
import com.baidu.entity.p068pb.NaviRpCloudData;
import com.baidu.entity.p068pb.OnRouteData;
import com.baidu.entity.p068pb.TransCloudExplainInfo;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.jni.nativecontrol.DefaultJniNavControl;
import com.baidu.navisdk.jni.nativeif.JNICloudDataInterface;
import com.baidu.navisdk.pronavi.data.model.C5485z;
import com.baidu.navisdk.pronavi.logic.base.AbstractC5759b;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.platform.comjni.tools.ProtobufUtils;
import com.google.protobuf.micro.ByteStringMicro;
import com.google.protobuf.micro.MessageMicro;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;
import p765yn.C20803r;

/* JADX INFO: loaded from: classes2.dex */
public final class RGYawService<C extends C5758a> extends RGBaseLogicService<C> {

    /* JADX INFO: renamed from: q */
    private C5485z f28011q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC20227i f28012r;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.yaw.RGYawService$a */
    public static final class C5879a extends AbstractC4584a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGYawService<C> f28013a;

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.yaw.RGYawService$a$a */
        public static final class a extends AbstractRunnableC7425b {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ RGYawService<C> f28014a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(RGYawService<C> rGYawService, String str) {
                super(str);
                this.f28014a = rGYawService;
            }

            @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
            public void run() {
                C5485z c5485z = ((RGYawService) this.f28014a).f28011q;
                C1065y<Integer> c1065yM26683c = c5485z != null ? c5485z.m26683c() : null;
                if (c1065yM26683c == null) {
                    return;
                }
                c1065yM26683c.setValue(65);
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.yaw.RGYawService$a$b */
        public static final class b extends AbstractRunnableC7425b {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ RGYawService<C> f28015a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(RGYawService<C> rGYawService, String str) {
                super(str);
                this.f28015a = rGYawService;
            }

            @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
            public void run() {
                C5485z c5485z = ((RGYawService) this.f28015a).f28011q;
                C1065y<Integer> c1065yM26683c = c5485z != null ? c5485z.m26683c() : null;
                if (c1065yM26683c == null) {
                    return;
                }
                c1065yM26683c.setValue(66);
            }
        }

        public C5879a(RGYawService<C> rGYawService) {
            this.f28013a = rGYawService;
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public String getName() {
            String str = ((Func) this.f28013a).f22318g;
            str.getClass();
            return str;
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public void onRoutePlan(int i10, int i11, C4587d c4587d, Bundle bundle) {
            if (i10 != 65) {
                if (i10 != 66) {
                    return;
                }
                C7424a.m39137c(new b(this.f28013a, "BNWorkerCenter-YAWING_FAILED"));
            } else {
                if (i11 == 1) {
                    return;
                }
                C7424a.m39137c(new a(this.f28013a, "BNWorkerCenter-YAWING_SUCCESS"));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.yaw.RGYawService$b */
    public static final class C5880b extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGYawService<C> f28016a;

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.yaw.RGYawService$b$a */
        public static final class a extends AbstractC5759b {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ RGYawService<C> f28017a;

            public a(RGYawService<C> rGYawService) {
                this.f28017a = rGYawService;
            }

            @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
            /* JADX INFO: renamed from: b */
            public void mo20180b(Message message) {
                super.mo20180b(message);
                boolean zM20332B = BNRoutePlaner.getInstance().m20332B();
                RGYawService<C> rGYawService = this.f28017a;
                if (zM20332B) {
                    rGYawService.m28607z();
                } else {
                    rGYawService.m28599A();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5880b(RGYawService<C> rGYawService) {
            super(0);
            this.f28016a = rGYawService;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(this.f28016a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGYawService(C c10) {
        super(c10);
        c10.getClass();
        this.f28012r = C20228j.m95603a(new C5880b(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public final void m28599A() {
        CloudDataBase base;
        CloudDataBase base2;
        JNICloudDataInterface cloudDataInterface = DefaultJniNavControl.sInstance.getCloudDataInterface();
        byte[] cloudDataPB = cloudDataInterface != null ? cloudDataInterface.getCloudDataPB(JNICloudDataInterface.CloudDataDataId.DYNAMIC_NAVI_PANEL_UI) : null;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str = this.f22318g;
            StringBuilder sb2 = new StringBuilder("onRoutePlan: YAWING_SUCCESS-> pb size = ");
            sb2.append(cloudDataPB != null ? Integer.valueOf(cloudDataPB.length) : null);
            enumC7268i.m38122e(str, sb2.toString());
        }
        NaviRpCloudData naviRpCloudDataM28600a = m28600a(cloudDataPB);
        if (naviRpCloudDataM28600a != null) {
            EnumC7268i enumC7268i2 = EnumC7268i.ROUTE_RESULT;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(this.f22318g, "requestData --> rpCloudData = " + naviRpCloudDataM28600a + ", outRouteData = " + naviRpCloudDataM28600a.getOutRouteData() + ", onRouteDataListSize = " + naviRpCloudDataM28600a.getOnRouteDataCount());
            }
            List<OnRouteData> onRouteDataList = naviRpCloudDataM28600a.getOnRouteDataList();
            if (onRouteDataList != null) {
                int i10 = 0;
                for (Object obj : onRouteDataList) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        C20803r.m97734u();
                    }
                    OnRouteData onRouteData = (OnRouteData) obj;
                    EnumC7268i enumC7268i3 = EnumC7268i.ROUTE_RESULT;
                    if (enumC7268i3.m38120d()) {
                        enumC7268i3.m38122e(this.f22318g, "requestData --> onRouteData 第" + i10 + "条路线, routeMd5 = " + onRouteData.getMd5() + ", dataCount = " + onRouteData.getDataCount());
                    }
                    List<CloudDataCom> dataList = onRouteData.getDataList();
                    if (dataList != null) {
                        int i12 = 0;
                        for (Object obj2 : dataList) {
                            int i13 = i12 + 1;
                            if (i12 < 0) {
                                C20803r.m97734u();
                            }
                            CloudDataCom cloudDataCom = (CloudDataCom) obj2;
                            EnumC7268i enumC7268i4 = EnumC7268i.ROUTE_RESULT;
                            if (enumC7268i4.m38120d()) {
                                String str2 = this.f22318g;
                                StringBuilder sb3 = new StringBuilder("requestData --> onRouteData 第");
                                sb3.append(i10);
                                sb3.append("条路线, 第");
                                sb3.append(i12);
                                sb3.append("个数据, dataId = ");
                                sb3.append((cloudDataCom == null || (base2 = cloudDataCom.getBase()) == null) ? null : Long.valueOf(base2.getDataId()));
                                sb3.append(", detail pb size ");
                                ByteStringMicro detail = cloudDataCom.getDetail();
                                sb3.append(detail != null ? Integer.valueOf(detail.size()) : null);
                                enumC7268i4.m38122e(str2, sb3.toString());
                            }
                            if (cloudDataCom != null && (base = cloudDataCom.getBase()) != null && base.getDataId() == JNICloudDataInterface.CloudDataDataId.DYNAMIC_NAVI_PANEL_UI) {
                                ByteStringMicro detail2 = cloudDataCom.getDetail();
                                TransCloudExplainInfo transCloudExplainInfoM28602b = m28602b(detail2 != null ? detail2.toByteArray() : null);
                                if (transCloudExplainInfoM28602b != null) {
                                    C5485z c5485z = this.f28011q;
                                    C4750d<TransCloudExplainInfo> c4750dM26682b = c5485z != null ? c5485z.m26682b() : null;
                                    if (c4750dM26682b != null) {
                                        c4750dM26682b.setValue(transCloudExplainInfoM28602b);
                                    }
                                    JNICloudDataInterface cloudDataInterface2 = DefaultJniNavControl.sInstance.getCloudDataInterface();
                                    if (cloudDataInterface2 == null) {
                                        break;
                                    }
                                    cloudDataInterface2.clearCloudDataById(JNICloudDataInterface.CloudDataDataId.DYNAMIC_NAVI_PANEL_UI);
                                    break;
                                }
                                break;
                            }
                            i12 = i13;
                        }
                    }
                    i10 = i11;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final NaviRpCloudData m28600a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            MessageMicro messageLite = ProtobufUtils.getMessageLite(NaviRpCloudData.class.getSimpleName(), bArr);
            if (messageLite instanceof NaviRpCloudData) {
                return (NaviRpCloudData) messageLite;
            }
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.B4NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38116c(this.f22318g, "parseNaviRpCloudData --> e = " + e10.getMessage());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private final TransCloudExplainInfo m28602b(byte[] bArr) {
        if (bArr == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38111a()) {
                enumC7268i.m38105a(this.f22318g, "RouteResult core log, parseYawPanelRpCloudData --> pb is null, create default card data!!!");
            }
            return null;
        }
        try {
            MessageMicro messageLite = ProtobufUtils.getMessageLite(TransCloudExplainInfo.class.getSimpleName(), bArr);
            if (messageLite instanceof TransCloudExplainInfo) {
                return (TransCloudExplainInfo) messageLite;
            }
        } catch (Exception e10) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38116c(this.f22318g, "parseYawPanelRpCloudData --> e = " + e10.getMessage());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    private final AbstractC5759b m28606y() {
        return (AbstractC5759b) this.f28012r.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public final void m28607z() {
        TransCloudExplainInfo transCloudExplainInfo = new TransCloudExplainInfo();
        C5485z c5485z = this.f28011q;
        C4750d<TransCloudExplainInfo> c4750dM26682b = c5485z != null ? c5485z.m26682b() : null;
        if (c4750dM26682b == null) {
            return;
        }
        c4750dM26682b.setValue(transCloudExplainInfo);
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        this.f28011q = (C5485z) ((C5758a) this.f22320i).m25951b(C5485z.class);
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGYawService";
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: u */
    public AbstractC5759b mo28069u() {
        return m28606y();
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: v */
    public AbstractC4584a mo27654v() {
        return new C5879a(this);
    }
}
