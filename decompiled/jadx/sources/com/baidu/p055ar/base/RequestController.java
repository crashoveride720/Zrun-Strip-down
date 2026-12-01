package com.baidu.p055ar.base;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.p055ar.ARController;
import com.baidu.p055ar.C3275kq;
import com.baidu.p055ar.DuMixSource;
import com.baidu.p055ar.baidumap.MapDuMix;
import com.baidu.p055ar.bean.ARConfig;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class RequestController {

    /* JADX INFO: renamed from: h */
    private DuMixSource f14217h;

    /* JADX INFO: renamed from: l */
    private MapDuMix f14218l;

    /* JADX INFO: renamed from: lW */
    private WeakReference<ARController> f14219lW;
    private Context mContext;

    public RequestController(Context context, ARController aRController, DuMixSource duMixSource) {
        this.mContext = context;
        this.f14219lW = new WeakReference<>(aRController);
        this.f14217h = duMixSource;
        if (this.f14218l == null && aRController != null) {
            this.f14218l = aRController.getMapDuMix();
        }
        DuMixSource duMixSource2 = this.f14217h;
        if (duMixSource2 != null) {
            ARConfig.setARKey(duMixSource2.getArKey());
        }
    }

    public void start() {
        ARController aRController;
        boolean zIsEmpty = TextUtils.isEmpty(ARConfig.getARKey());
        int i10 = MsgField.MSG_NO_NETWORK_FOR_START_QUERY_RES;
        if (!zIsEmpty) {
            if (C3275kq.m14510p(this.mContext)) {
                if (C3275kq.m14511q(this.mContext)) {
                    startRequest();
                    return;
                } else {
                    if (!C3275kq.m14513s(this.mContext) || this.f14219lW.get() == null) {
                        return;
                    }
                    aRController = this.f14219lW.get();
                    i10 = MsgField.MSG_MOBILE_NETWORK_FOR_START_QUERY_RES;
                }
            } else if (this.f14219lW.get() == null) {
                return;
            }
            aRController.outputStateMessage(i10, this);
        }
        if (this.f14219lW.get() == null) {
            return;
        }
        aRController = this.f14219lW.get();
        aRController.outputStateMessage(i10, this);
    }

    public void startRequest() {
        this.f14218l.loadCase(this.f14217h.getArKey());
    }
}
