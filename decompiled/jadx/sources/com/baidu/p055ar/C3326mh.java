package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.mh */
/* JADX INFO: loaded from: classes.dex */
public class C3326mh implements InterfaceC3333mo {

    /* JADX INFO: renamed from: FC */
    protected InterfaceC3324mf f15725FC;

    /* JADX INFO: renamed from: FD */
    protected InterfaceC3336mr f15726FD;

    /* JADX INFO: renamed from: Fr */
    protected int f15727Fr;

    /* JADX INFO: renamed from: Fx */
    protected boolean f15728Fx;

    /* JADX INFO: renamed from: Fy */
    protected InterfaceC3332mn f15729Fy;
    protected String tag;

    /* JADX INFO: renamed from: Fz */
    protected float[] f15730Fz = new float[16];

    /* JADX INFO: renamed from: FA */
    protected float[] f15723FA = new float[16];

    /* JADX INFO: renamed from: FB */
    protected float[] f15724FB = new float[16];

    public C3326mh(String str, int i10) {
        this.f15727Fr = i10;
        this.tag = str;
    }

    /* JADX INFO: renamed from: a */
    public void m14700a(InterfaceC3324mf interfaceC3324mf) {
        this.f15725FC = interfaceC3324mf;
    }

    @Override // com.baidu.p055ar.InterfaceC3335mq
    /* JADX INFO: renamed from: ir */
    public int mo14699ir() {
        return this.f15727Fr;
    }

    @Override // com.baidu.p055ar.InterfaceC3333mo
    /* JADX INFO: renamed from: is */
    public boolean mo14702is() {
        return this.f15728Fx;
    }

    @Override // com.baidu.p055ar.InterfaceC3333mo
    /* JADX INFO: renamed from: it */
    public float[] mo14703it() {
        InterfaceC3332mn interfaceC3332mn = this.f15729Fy;
        float[] fArr = this.f15724FB;
        return interfaceC3332mn != null ? interfaceC3332mn.mo14718w(fArr) : fArr;
    }

    @Override // com.baidu.p055ar.InterfaceC3333mo
    /* JADX INFO: renamed from: p */
    public void mo14704p(float[] fArr) {
        if (this.f15729Fy == null) {
            this.f15729Fy = new C3339mu();
        }
        this.f15729Fy.mo14716b(C3359nn.m14813e(fArr, this.f15724FB), C3359nn.m14807H(fArr).toArray(), C3359nn.m14807H(this.f15724FB).toArray());
    }

    public void reset() {
        this.f15728Fx = false;
    }

    /* JADX INFO: renamed from: a */
    public void m14701a(InterfaceC3336mr interfaceC3336mr) {
        this.f15726FD = interfaceC3336mr;
    }
}
