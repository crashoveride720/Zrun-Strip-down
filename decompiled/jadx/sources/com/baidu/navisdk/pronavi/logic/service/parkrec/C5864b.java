package com.baidu.navisdk.pronavi.logic.service.parkrec;

import android.os.Bundle;
import com.baidu.entity.p068pb.DestDrivingRecInfo;
import com.baidu.entity.p068pb.InetlligentDestDrivingResponse;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.jni.nativeif.JNIIdssControl;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.datastruct.destrec.C4888d;
import com.baidu.navisdk.model.modelfactory.AbstractC4922a;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.pronavi.data.model.C5476q;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.logic.C7359a;
import com.baidu.p057b.C3582i;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.baidu.platform.comjni.tools.ProtobufUtils;
import com.google.protobuf.micro.ByteStringMicro;
import com.google.protobuf.micro.MessageMicro;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.parkrec.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5864b<C extends C5758a> {

    /* JADX INFO: renamed from: a */
    private final C f27985a;

    static {
        new a(null);
    }

    public C5864b(C c10, C5476q c5476q) {
        c10.getClass();
        c5476q.getClass();
        this.f27985a = c10;
    }

    /* JADX INFO: renamed from: a */
    public final void m28562a(RGRoutePlanFunc<C> rGRoutePlanFunc) {
        String strM28260y;
        String strM28258w;
        rGRoutePlanFunc.getClass();
        Bundle bundle = new Bundle();
        RoutePlanNode routePlanNodeM28078l = this.f27985a.m28078l();
        if (routePlanNodeM28078l != null) {
            double longitudeE6 = routePlanNodeM28078l.getLongitudeE6();
            double d10 = ComplexPt.TEN_THOUSAND;
            bundle.putDouble("end_ptx", longitudeE6 / d10);
            bundle.putDouble("end_pty", ((double) routePlanNodeM28078l.getLatitudeE6()) / d10);
            String uid = routePlanNodeM28078l.getUID();
            if (uid != null && uid.length() != 0) {
                bundle.putString("end_uid", routePlanNodeM28078l.getUID());
            }
        }
        RoutePlanNode routePlanNodeM38698b = C7359a.m38638j().m38698b();
        if (routePlanNodeM38698b != null) {
            double longitudeE7 = routePlanNodeM38698b.getLongitudeE6();
            double d11 = ComplexPt.TEN_THOUSAND;
            bundle.putDouble("cur_ptx", longitudeE7 / d11);
            bundle.putDouble("cur_pty", ((double) routePlanNodeM38698b.getLatitudeE6()) / d11);
        }
        RoutePlanNode routePlanNodeM28259x = rGRoutePlanFunc.m28259x();
        String uid2 = routePlanNodeM28259x != null ? routePlanNodeM28259x.getUID() : null;
        if (uid2 != null && uid2.length() != 0) {
            bundle.putString("first_uid", uid2);
        }
        AbstractC4922a abstractC4922aM22466a = C4924c.m22463a().m22466a("RoutePlanModel");
        if (abstractC4922aM22466a == null) {
            C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.model.modelfactory.RoutePlanModel");
            return;
        }
        RoutePlanNode routePlanNodeM22508g = ((C4927f) abstractC4922aM22466a).m22508g();
        String uid3 = routePlanNodeM22508g != null ? routePlanNodeM22508g.getUID() : null;
        if (rGRoutePlanFunc.m28261z() == 2 && (strM28258w = rGRoutePlanFunc.m28258w()) != null && strM28258w.length() != 0) {
            uid3 = rGRoutePlanFunc.m28258w();
        }
        if (uid3 != null && uid3.length() != 0) {
            bundle.putString("route_uid", uid3);
        }
        String strM20377x = BNRoutePlaner.getInstance().m20377x();
        if (rGRoutePlanFunc.m28261z() == 2 && (strM28260y = rGRoutePlanFunc.m28260y()) != null && strM28260y.length() != 0) {
            strM20377x = rGRoutePlanFunc.m28260y();
        }
        if (strM20377x != null && strM20377x.length() != 0) {
            bundle.putString("session_id", strM20377x);
        }
        bundle.putBoolean("parking_guide", RouteGuideFSM.getInstance().isTopState(RGFSMTable.FsmState.IndoorPark));
        bundle.putBoolean("second_rec", rGRoutePlanFunc.m28261z() == 2);
        String strM21059g = C4666b.m21059g();
        if (strM21059g != null) {
            bundle.putString("bduss", strM21059g);
        }
        bundle.putInt("trip_mode", C5369b.m25766i().mo21370c());
        bundle.putBoolean("novice_mode", BNCommSettingManager.getInstance().isNoviceMode());
        bundle.putString("data_monitor_sub_key", "34634a87dd3a3206");
        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGParkRecRepository", "requestIdss --> extraParams = " + bundle);
        }
        JNIIdssControl.getInstance().request(3, 0, bundle);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.parkrec.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final C4888d m28561a(byte[] bArr) {
        ByteStringMicro destRecInfo;
        byte[] byteArray;
        MessageMicro messageMicro = null;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        MessageMicro messageLite = ProtobufUtils.getMessageLite(InetlligentDestDrivingResponse.class.getSimpleName(), bArr);
        InetlligentDestDrivingResponse inetlligentDestDrivingResponse = messageLite instanceof InetlligentDestDrivingResponse ? (InetlligentDestDrivingResponse) messageLite : null;
        if (inetlligentDestDrivingResponse != null && (destRecInfo = inetlligentDestDrivingResponse.getDestRecInfo()) != null && (byteArray = destRecInfo.toByteArray()) != null) {
            MessageMicro messageLite2 = ProtobufUtils.getMessageLite(DestDrivingRecInfo.class.getSimpleName(), byteArray);
            if (messageLite2 instanceof DestDrivingRecInfo) {
                messageMicro = messageLite2;
            }
        }
        return C4888d.f23233j.m22287a((DestDrivingRecInfo) messageMicro, 5);
    }
}
