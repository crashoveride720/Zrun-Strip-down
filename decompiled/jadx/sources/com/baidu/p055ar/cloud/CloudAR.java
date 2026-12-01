package com.baidu.p055ar.cloud;

import com.baidu.p055ar.AbstractC3049d;
import com.baidu.p055ar.C3033cl;
import com.baidu.p055ar.C3037co;
import com.baidu.p055ar.InterfaceC3061df;
import com.baidu.p055ar.statistic.StatisticApi;
import com.baidu.p055ar.statistic.StatisticConstants;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class CloudAR extends AbstractC3049d implements CloudCallback, ICloudIR {

    /* JADX INFO: renamed from: nn */
    private C3033cl f14523nn;

    /* JADX INFO: renamed from: no */
    private ICloudIRStateChangedListener f14524no;

    @Override // com.baidu.p055ar.cloud.CloudCallback
    public void onRecognizeResult(int i10, String str, String str2, String str3) {
        ICloudIRStateChangedListener iCloudIRStateChangedListener;
        CloudIRState cloudIRState;
        if (this.f14524no != null) {
            C3037co c3037co = new C3037co();
            c3037co.f14536nB = i10 == 0;
            if (i10 == 0) {
                StatisticApi.onEvent(StatisticConstants.CLOUD_SEARCH_SUCCESS);
                c3037co.arKey = str2;
                c3037co.arType = Integer.parseInt(str3);
                iCloudIRStateChangedListener = this.f14524no;
                cloudIRState = CloudIRState.SUCCESS;
            } else {
                c3037co.f14537nC = str;
                iCloudIRStateChangedListener = this.f14524no;
                cloudIRState = CloudIRState.ERROR;
            }
            iCloudIRStateChangedListener.onStateChanged(cloudIRState, c3037co);
        }
    }

    @Override // com.baidu.p055ar.cloud.CloudCallback
    public void onStart() {
        ICloudIRStateChangedListener iCloudIRStateChangedListener = this.f14524no;
        if (iCloudIRStateChangedListener != null) {
            iCloudIRStateChangedListener.onStateChanged(CloudIRState.START, null);
        }
    }

    @Override // com.baidu.p055ar.AbstractC3049d, com.baidu.p055ar.cloud.ICloudIR
    public void pause() {
        super.pause();
        C3033cl c3033cl = this.f14523nn;
        if (c3033cl != null) {
            c3033cl.onPause();
        }
    }

    @Override // com.baidu.p055ar.AbstractC3049d
    public void release() {
        this.f14524no = null;
        C3033cl c3033cl = this.f14523nn;
        if (c3033cl != null) {
            c3033cl.m13340cD();
            m13383a(this.f14523nn);
        }
        super.release();
    }

    @Override // com.baidu.p055ar.AbstractC3049d, com.baidu.p055ar.cloud.ICloudIR
    public void resume() {
        super.resume();
        C3033cl c3033cl = this.f14523nn;
        if (c3033cl != null) {
            c3033cl.onResume();
        }
    }

    public void setProcessFlag(int i10) {
        C3033cl c3033cl = this.f14523nn;
        if (c3033cl != null) {
            c3033cl.setProcessFlag(i10);
        }
    }

    @Override // com.baidu.p055ar.cloud.ICloudIR
    public void setStateChangedListener(ICloudIRStateChangedListener iCloudIRStateChangedListener) {
        this.f14524no = iCloudIRStateChangedListener;
    }

    @Override // com.baidu.p055ar.AbstractC3049d
    public void setup(HashMap<String, Object> map) {
        super.setup(map);
        C3033cl c3033cl = new C3033cl(getContext());
        this.f14523nn = c3033cl;
        c3033cl.m13336a(this);
        m13384a(this.f14523nn, (InterfaceC3061df) null);
    }
}
