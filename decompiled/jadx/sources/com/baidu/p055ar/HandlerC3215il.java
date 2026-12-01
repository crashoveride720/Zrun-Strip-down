package com.baidu.p055ar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.p159ui.routeguide.model.RGLaneInfoModel;
import com.baidu.p055ar.bean.ARConfig;
import com.baidu.p055ar.constants.ARConfigKey;
import com.baidu.p055ar.statistic.StatisticApiImpl;
import com.p259uc.crashsdk.export.ExitType;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.ar.il */
/* JADX INFO: loaded from: classes.dex */
public class HandlerC3215il extends Handler {

    /* JADX INFO: renamed from: yW */
    private C3214ik f15249yW;

    /* JADX INFO: renamed from: yX */
    private Map<String, String> f15250yX;

    public HandlerC3215il(Looper looper, C3214ik c3214ik) {
        super(looper);
        this.f15249yW = c3214ik;
        this.f15250yX = new HashMap();
    }

    /* JADX INFO: renamed from: b */
    public void m14181b(int i10, Object obj) {
        if (obj instanceof C3213ij) {
            C3213ij c3213ij = (C3213ij) obj;
            if (!TextUtils.isEmpty(ARConfig.getARKey())) {
                c3213ij.m14150a("ar_key", ARConfig.getARKey());
            }
            c3213ij.m14150a(ARConfigKey.AR_ID, ARConfig.getARId());
            c3213ij.m14150a(ARConfigKey.AR_FROM, ARConfig.getArFrom());
            c3213ij.m14150a("ar_type", String.valueOf(ARConfig.getARType()));
            if (!this.f15250yX.isEmpty()) {
                c3213ij.m14157c(this.f15250yX);
            }
        }
        Message messageObtainMessage = obtainMessage();
        messageObtainMessage.what = i10;
        messageObtainMessage.obj = obj;
        sendMessage(messageObtainMessage);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        int i10 = message.what;
        if (i10 == 20) {
            this.f15249yW.m14179j((C3213ij) message.obj);
            return;
        }
        if (i10 == 21) {
            this.f15249yW.m14177h((List<String>) message.obj);
            return;
        }
        switch (i10) {
            case 1:
                this.f15249yW.init();
                break;
            case 2:
                this.f15249yW.m14172c((C3213ij) message.obj);
                break;
            case 3:
                this.f15249yW.m14175g((C3213ij) message.obj);
                break;
            case 4:
                this.f15249yW.m14176h((C3213ij) message.obj);
                break;
            case 5:
                this.f15249yW.m14178i((C3213ij) message.obj);
                break;
            case 6:
                this.f15249yW.m14173e((C3213ij) message.obj);
                break;
            default:
                switch (i10) {
                    case ExitType.UNEXP_FOREGROUND_CRASH /* 97 */:
                        this.f15249yW.m14180n(((Long) message.obj).longValue());
                        break;
                    case ExitType.UNEXP_BACKGROUND_CRASH /* 98 */:
                        this.f15249yW.onResume(((Long) message.obj).longValue());
                        break;
                    case RGLaneInfoModel.DEFAULT_ERROR_ID /* 99 */:
                        this.f15249yW.m14174fW();
                        StatisticApiImpl statisticApiImpl = (StatisticApiImpl) message.obj;
                        if (statisticApiImpl != null) {
                            statisticApiImpl.doRelease();
                        }
                        message.obj = null;
                        break;
                }
                break;
        }
    }

    public void setPubParam(String str, String str2) {
        this.f15250yX.put(str, str2);
    }

    public void setPubParams(Map<String, String> map) {
        if (map != null) {
            this.f15250yX.putAll(map);
        }
    }
}
