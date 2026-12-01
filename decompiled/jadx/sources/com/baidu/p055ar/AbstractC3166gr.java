package com.baidu.p055ar;

import com.baidu.p055ar.callback.ICallbackWith;
import com.baidu.p055ar.callback.IError;

/* JADX INFO: renamed from: com.baidu.ar.gr */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3166gr<InT, OutT> implements InterfaceC3167gs<InT, OutT> {
    private int mErrCode;
    private String mErrMsg;

    /* JADX INFO: renamed from: rz */
    private boolean f15039rz;

    /* JADX INFO: renamed from: vj */
    private AbstractC3166gr<OutT, ?> f15040vj;

    /* JADX INFO: renamed from: vk */
    private OutT f15041vk;

    /* JADX INFO: renamed from: vl */
    private boolean f15042vl;

    /* JADX INFO: renamed from: vm */
    private boolean f15043vm;

    /* JADX INFO: renamed from: vn */
    private boolean f15044vn;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m13895c(int i10, String str) {
        this.f15044vn = true;
        this.mErrCode = i10;
        this.mErrMsg = str;
    }

    /* JADX INFO: renamed from: eP */
    private void m13896eP() {
        AbstractC3166gr<OutT, ?> abstractC3166gr;
        if (this.f15039rz || !this.f15042vl || (abstractC3166gr = this.f15040vj) == null) {
            return;
        }
        if (this.f15044vn) {
            abstractC3166gr.m13898d(this.mErrCode, this.mErrMsg);
        } else {
            if (this.f15043vm) {
                return;
            }
            abstractC3166gr.m13899d(this.f15041vk);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo13372a(int i10, String str, IError iError) {
        if (iError != null) {
            iError.onError(i10, str, null);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo13373a(InT r10, ICallbackWith<OutT> iCallbackWith, IError iError);

    /* JADX INFO: renamed from: cK */
    public abstract void mo13374cK();

    @Override // com.baidu.p055ar.callback.ICancellable
    public void cancel() {
        this.f15039rz = true;
        mo13374cK();
    }

    /* JADX INFO: renamed from: d */
    public final void m13899d(InT r10) {
        if (this.f15039rz) {
            return;
        }
        mo13373a(r10, new ICallbackWith<OutT>() { // from class: com.baidu.ar.gr.1
            @Override // com.baidu.p055ar.callback.ICallbackWith
            public void run(OutT outt) {
                AbstractC3166gr.this.f15042vl = true;
                AbstractC3166gr.this.f15041vk = outt;
                if (AbstractC3166gr.this.f15039rz || AbstractC3166gr.this.f15040vj == null) {
                    return;
                }
                AbstractC3166gr.this.f15040vj.m13899d(outt);
            }
        }, new IError() { // from class: com.baidu.ar.gr.2
            @Override // com.baidu.p055ar.callback.IError
            public void onError(int i10, String str, Exception exc) {
                AbstractC3166gr.this.m13898d(i10, str);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public <T> InterfaceC3167gs<OutT, T> m13897a(AbstractC3166gr<OutT, T> abstractC3166gr) {
        this.f15040vj = abstractC3166gr;
        m13896eP();
        return abstractC3166gr;
    }

    /* JADX INFO: renamed from: d */
    public final void m13898d(int i10, String str) {
        this.f15042vl = true;
        this.f15043vm = true;
        mo13372a(i10, str, new IError() { // from class: com.baidu.ar.gr.3
            @Override // com.baidu.p055ar.callback.IError
            public void onError(int i11, String str2, Exception exc) {
                AbstractC3166gr.this.m13895c(i11, str2);
                if (AbstractC3166gr.this.f15039rz || AbstractC3166gr.this.f15040vj == null) {
                    return;
                }
                AbstractC3166gr.this.f15040vj.m13898d(i11, str2);
            }
        });
    }
}
