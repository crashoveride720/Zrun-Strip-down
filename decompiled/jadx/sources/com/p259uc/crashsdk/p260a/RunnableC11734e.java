package com.p259uc.crashsdk.p260a;

import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.p057b.p058a.C3531m;
import com.p259uc.crashsdk.C11729a;
import com.p259uc.crashsdk.C11739b;
import com.p259uc.crashsdk.C11742e;
import com.p259uc.crashsdk.C11743f;

/* JADX INFO: renamed from: com.uc.crashsdk.a.e */
/* JADX INFO: loaded from: classes3.dex */
public class RunnableC11734e implements Runnable {

    /* JADX INFO: renamed from: a */
    static final /* synthetic */ boolean f66492a = true;

    /* JADX INFO: renamed from: b */
    private final int f66493b;

    /* JADX INFO: renamed from: c */
    private final Object[] f66494c;

    public RunnableC11734e(int i10) {
        this.f66493b = i10;
        this.f66494c = null;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m63999a() {
        int i10 = this.f66493b;
        if (i10 == 451 || i10 == 452) {
            return C11742e.m64250b(i10, this.f66494c);
        }
        switch (i10) {
            case 351:
            case 352:
            case 353:
            case 354:
                return C11737h.m64067b(i10, this.f66494c);
            default:
                switch (i10) {
                    case 751:
                    case 752:
                    case 753:
                    case 754:
                    case 755:
                    case 756:
                        return C11743f.m64333a(i10, this.f66494c);
                    default:
                        C11730a.m63971d("crashsdk", "Unknown sync runnable: " + toString());
                        if (f66492a) {
                            return false;
                        }
                        C3531m.m15300a();
                        return false;
                }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i10 = this.f66493b;
        if (i10 == 10) {
            C11735f.m64002a(i10, this.f66494c);
            return;
        }
        if (i10 == 500) {
            C11733d.m63991a(i10);
            return;
        }
        if (i10 == 700) {
            C11743f.m64340b(i10);
            return;
        }
        if (i10 == 800) {
            C11736g.m64014a(i10);
            return;
        }
        if (i10 == 201 || i10 == 202) {
            C11729a.m63936a(i10);
            return;
        }
        switch (i10) {
            case 100:
            case 101:
            case 102:
            case 103:
            case 104:
                C11739b.m64124a(i10);
                break;
            default:
                switch (i10) {
                    case 301:
                    case 302:
                    case 303:
                        C11737h.m64051a(i10, this.f66494c);
                        break;
                    default:
                        switch (i10) {
                            case ARPMessageType.MSG_SWITCH_APP_TYPE /* 401 */:
                            case 402:
                            case 403:
                                break;
                            default:
                                switch (i10) {
                                    case 405:
                                    case 406:
                                    case 407:
                                    case 408:
                                    case 409:
                                    case 410:
                                    case 411:
                                    case 412:
                                    case 413:
                                    case 414:
                                    case 415:
                                    case 416:
                                        break;
                                    default:
                                        C11730a.m63971d("crashsdk", "Unknown async runnable: " + toString());
                                        if (!f66492a) {
                                            C3531m.m15300a();
                                            break;
                                        }
                                        break;
                                }
                                break;
                        }
                        C11742e.m64216a(i10, this.f66494c);
                        break;
                }
                break;
        }
    }

    public String toString() {
        return super.toString() + "@action_" + this.f66493b;
    }

    public RunnableC11734e(int i10, Object[] objArr) {
        this.f66493b = i10;
        this.f66494c = objArr;
    }
}
