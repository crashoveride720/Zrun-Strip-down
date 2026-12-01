package com.baidu.navisdk.pronavi.p154ui.bucket.factory;

import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.pronavi.newenergy.p151ui.bucket.C5902a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6008a;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6016b;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6017c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6018d;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6019e;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6020f;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6024g;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6025h;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6026i;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6039j;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6040k;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6041l;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6042m;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6046n;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6047o;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6048p;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6054r;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6055s;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.ViewOnClickListenerC6053q;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.ViewOnClickListenerC6062t;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.ace.C6009a;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.ace.C6010b;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.fullview.C6021a;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.fullview.C6022b;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.fullview.C6023c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.intervalspeed.C6027a;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.intervalspeed.C6028b;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.mab.C6043a;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.mab.C6045c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.parktip.C6049a;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.parktip.C6050b;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.speed.C6056a;
import com.baidu.navisdk.pronavi.smallscreen.bucket.item.C5924a;
import com.baidu.navisdk.pronavi.smallscreen.bucket.item.C5925b;
import com.baidu.navisdk.pronavi.smallscreen.bucket.item.C5926c;
import com.baidu.navisdk.pronavi.truck.p153ui.bucket.item.C5971a;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.factory.b */
/* JADX INFO: loaded from: classes2.dex */
public class C6004b implements InterfaceC6003a {
    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.factory.InterfaceC6003a
    /* JADX INFO: renamed from: a */
    public AbstractC6005a mo29244a(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        int i10 = c6002c.f28258a;
        if (i10 == 28) {
            return new C6020f(c5978b, c6002c, lifecycleOwner);
        }
        if (i10 == 29) {
            return new C6019e(c5978b, c6002c, lifecycleOwner);
        }
        if (i10 == 38) {
            return new C6010b(c5978b, c6002c, lifecycleOwner);
        }
        if (i10 == 40) {
            return new C6017c(c5978b, c6002c, lifecycleOwner);
        }
        if (i10 == 41) {
            return new C6016b(c5978b, c6002c, lifecycleOwner);
        }
        if (i10 == 110) {
            return new C5971a(c5978b, c6002c, lifecycleOwner);
        }
        if (i10 == 111) {
            return new C6018d(c5978b, c6002c, lifecycleOwner);
        }
        switch (i10) {
            case 2:
                return new C6056a(c5978b, c6002c, lifecycleOwner);
            case 3:
                return new C6028b(c5978b, c6002c, lifecycleOwner);
            case 4:
                return new C6045c(c5978b, c6002c, lifecycleOwner);
            case 5:
                return new C6043a(c5978b, c6002c, lifecycleOwner);
            case 6:
                return new C6024g(c5978b, c6002c, lifecycleOwner);
            case 7:
                return new C6047o(c5978b, c6002c);
            case 8:
                return new C6048p(c5978b, c6002c);
            case 9:
                return new C6008a(c5978b, c6002c, lifecycleOwner);
            case 10:
                return new C6040k(c5978b, c6002c, lifecycleOwner);
            case 11:
                return new C6046n(c5978b, c6002c);
            case 12:
                return new ViewOnClickListenerC6053q(c5978b, c6002c, lifecycleOwner);
            default:
                switch (i10) {
                    case 14:
                        return new C6039j(c5978b, c6002c, lifecycleOwner);
                    case 15:
                        return new C6026i(c5978b, c6002c, lifecycleOwner);
                    case 16:
                        return new ViewOnClickListenerC6062t(c5978b, c6002c, lifecycleOwner);
                    case 17:
                        return new C6025h(c5978b, c6002c, lifecycleOwner);
                    case 18:
                        return new C6055s(c5978b, c6002c, lifecycleOwner);
                    case 19:
                        return new C6041l(c5978b, c6002c, lifecycleOwner);
                    default:
                        switch (i10) {
                            case 21:
                                return new C6054r(c5978b, c6002c, lifecycleOwner);
                            case 22:
                                return new C6021a(c5978b, c6002c, lifecycleOwner);
                            case 23:
                                return new C6023c(c5978b, c6002c, lifecycleOwner);
                            case 24:
                                return new C6022b(c5978b, c6002c, lifecycleOwner);
                            default:
                                switch (i10) {
                                    case 46:
                                        return new C6049a(c5978b, c6002c, lifecycleOwner);
                                    case 47:
                                        return new C5902a(c5978b, c6002c, lifecycleOwner);
                                    case 48:
                                        return new C6027a(c5978b, c6002c, lifecycleOwner);
                                    case 49:
                                        return new C6009a(c5978b, c6002c, lifecycleOwner);
                                    case 50:
                                        return new C6050b(c5978b, c6002c, lifecycleOwner);
                                    case 51:
                                        return new C6042m(c5978b, c6002c, lifecycleOwner);
                                    case 52:
                                        return new C5926c(c5978b, c6002c, lifecycleOwner);
                                    case 53:
                                        return new C5924a(c5978b, c6002c, lifecycleOwner);
                                    case 54:
                                        return new C5925b(c5978b, c6002c, lifecycleOwner);
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }
}
