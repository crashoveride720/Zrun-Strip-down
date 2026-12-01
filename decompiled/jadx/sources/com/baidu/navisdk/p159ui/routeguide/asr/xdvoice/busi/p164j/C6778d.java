package com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.p164j;

import com.baidu.entity.pb.AsrInfo;
import com.baidu.entity.pb.JCloudDataCom;
import com.baidu.entity.pb.ShowPoiInfo;
import com.baidu.entity.pb.ShowRouteInfo;
import com.baidu.entity.pb.UiAction;
import com.baidu.entity.pb.UiControlInfo;
import com.baidu.entity.pb.VoiceEngineResponse;
import com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.p164j.model.C6782b;
import com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.p164j.model.C6783c;
import com.baidu.platform.comjni.tools.ProtobufUtils;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.j.d */
/* JADX INFO: loaded from: classes3.dex */
public class C6778d {
    /* JADX INFO: renamed from: b */
    private UiControlInfo m34145b(List<UiControlInfo> list, int i10) {
        if (list == null) {
            return null;
        }
        for (UiControlInfo uiControlInfo : list) {
            if (uiControlInfo.getType() == i10) {
                return uiControlInfo;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public C6783c m34146a(byte[] bArr) {
        UiControlInfo uiControlInfoM34145b;
        UiAction messageLite;
        C6783c c6783c = new C6783c();
        try {
            VoiceEngineResponse messageLite2 = ProtobufUtils.getMessageLite(VoiceEngineResponse.class.getSimpleName(), bArr);
            JCloudDataCom jCloudDataComM34144a = m34144a(messageLite2.getCloudDataList(), 5000);
            UiControlInfo uiControlInfo = null;
            AsrInfo asrInfo = jCloudDataComM34144a != null ? (AsrInfo) ProtobufUtils.getMessageLite(AsrInfo.class.getSimpleName(), jCloudDataComM34144a.getDataDetail().toByteArray()) : null;
            JCloudDataCom jCloudDataComM34144a2 = m34144a(messageLite2.getCloudDataList(), 5001);
            if (jCloudDataComM34144a2 == null || (messageLite = ProtobufUtils.getMessageLite(UiAction.class.getSimpleName(), jCloudDataComM34144a2.getDataDetail().toByteArray())) == null) {
                uiControlInfoM34145b = null;
            } else {
                List<UiControlInfo> controlList = messageLite.getControlList();
                UiControlInfo uiControlInfoM34145b2 = m34145b(controlList, 1);
                uiControlInfoM34145b = m34145b(controlList, 2);
                uiControlInfo = uiControlInfoM34145b2;
            }
            c6783c.f32139b = messageLite2;
            c6783c.f32142e = asrInfo;
            if (uiControlInfo != null) {
                ShowPoiInfo messageLite3 = ProtobufUtils.getMessageLite(ShowPoiInfo.class.getSimpleName(), uiControlInfo.getActionDetails().toByteArray());
                C6782b c6782bM34167a = C6782b.m34167a(m34144a(messageLite2.getCloudDataList(), 5002).getDataDetail().toStringUtf8());
                c6783c.f32138a = 0;
                c6783c.f32140c = messageLite3;
                c6783c.f32141d = c6782bM34167a;
                return c6783c;
            }
            if (uiControlInfoM34145b == null) {
                if (asrInfo != null) {
                    c6783c.f32138a = 2;
                }
                return c6783c;
            }
            ShowRouteInfo messageLite4 = ProtobufUtils.getMessageLite(ShowRouteInfo.class.getSimpleName(), uiControlInfoM34145b.getActionDetails().toByteArray());
            JCloudDataCom jCloudDataComM34144a3 = m34144a(messageLite2.getCloudDataList(), 5003);
            c6783c.f32138a = 1;
            c6783c.f32143f = messageLite4;
            c6783c.f32144g = jCloudDataComM34144a3.getDataDetail().toByteArray();
            return c6783c;
        } catch (Exception e10) {
            e10.printStackTrace();
            return c6783c;
        }
    }

    /* JADX INFO: renamed from: a */
    private JCloudDataCom m34144a(List<JCloudDataCom> list, int i10) {
        if (list == null) {
            return null;
        }
        for (JCloudDataCom jCloudDataCom : list) {
            if (jCloudDataCom.getDataBase().getDataid() == i10) {
                return jCloudDataCom;
            }
        }
        return null;
    }
}
