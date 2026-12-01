package com.baidu.navisdk.comapi.routeplan;

import com.baidu.entity.p068pb.Cars;
import com.baidu.entity.p068pb.PoiResult;
import com.baidu.entity.p068pb.TrafficPois;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.pbanaliysis.C7381b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.google.protobuf.micro.MessageMicro;
import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.routeplan.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4582f {

    /* JADX INFO: renamed from: a */
    private static volatile boolean f21860a;

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.routeplan.f$a */
    public class a extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f21861a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C4587d f21862b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, int i10, C4587d c4587d) {
            super(str, str2);
            this.f21861a = i10;
            this.f21862b = c4587d;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            int i10;
            byte[] bArrM20361m;
            boolean unused = C4582f.f21860a = false;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(AbstractCallableC7422g.TAG, "parseCarsDataAfterSuccess --> start!!! resultType = " + this.f21861a);
            }
            C4587d c4587d = this.f21862b;
            if (c4587d == null || c4587d.m20449e() == null) {
                i10 = 4;
            } else {
                i10 = this.f21862b.m20449e().f21873f;
                LogUtil.m37974e(AbstractCallableC7422g.TAG, "parseCarsDataAfterSuccess --> entry=" + i10 + ", outH=" + this.f21862b.m20449e().f21884q);
            }
            int i11 = this.f21861a;
            if (i11 == 2) {
                C4582f.m20412b();
                bArrM20361m = BNRoutePlaner.getInstance().m20361m(C4582f.m20410b(i10));
            } else if (i11 == 18) {
                bArrM20361m = BNRoutePlaner.getInstance().m20361m(2);
            } else if (i11 == 49 || i11 == 65 || i11 == 67) {
                bArrM20361m = BNRoutePlaner.getInstance().m20376w();
            } else {
                bArrM20361m = i11 != 177 ? null : BNRoutePlaner.getInstance().m20361m(0);
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(AbstractCallableC7422g.TAG, "parseCarsDataAfterSuccess --> get pb success!!! cost time is " + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
            ((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22488a(bArrM20361m);
            if (bArrM20361m == null || bArrM20361m.length == 0) {
                LogUtil.m37974e(AbstractCallableC7422g.TAG, "parseCarsDataAfterSuccess --> pb is empty!!! resultType = " + this.f21861a);
                C4582f.m20413b(this.f21862b, this.f21861a);
                return null;
            }
            C4582f.m20414b(this.f21862b, bArrM20361m, this.f21861a);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(AbstractCallableC7422g.TAG, "parseCarsDataAfterSuccess --> end!!! cost time is " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m20403a(C4587d c4587d, Cars cars, int i10) {
        Cars carsM22499d;
        if (cars == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LogUtil.m37974e("BNRoutePlanResultResolver", "setCarsResultData --> deal cars start!!! resultType = " + i10);
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        if (i10 == 18) {
            carsM22499d = c4927f != null ? c4927f.m22499d() : null;
            if (carsM22499d == null) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BNRoutePlanResultResolver", "setCarsResultData --> deal second piece failed, old cars is null!!! resultType = " + i10);
                    return;
                }
                return;
            }
            m20401a(cars, carsM22499d);
            c4927f.m22483a(carsM22499d);
            C4666b.m21026b(34, carsM22499d);
        } else if (i10 != 177) {
            carsM22499d = c4927f != null ? c4927f.m22499d() : null;
            if (cars.getContent() == null || cars.getContent().getRoutesCount() <= 0 || cars.getContent().getStepsCount() <= 0) {
                LogUtil.m37974e("BNRoutePlanResultResolver", "setCarsResultData --> resultType = " + i10 + ", parseMCarObject enter2 ");
                if (cars.getContent() != null) {
                    int trafficsCount = cars.getContent().getTrafficsCount();
                    if (carsM22499d != null && carsM22499d.getContent() != null && cars.getContent().getSteptsCount() > 0 && cars.getContent().getSteptsCount() == carsM22499d.getContent().getStepsCount() && trafficsCount > 0 && trafficsCount == carsM22499d.getContent().getTrafficsCount()) {
                        carsM22499d.getContent().clearStepts();
                        carsM22499d.getContent().clearTraffics();
                        for (int i11 = 0; i11 < cars.getContent().getSteptsCount(); i11++) {
                            carsM22499d.getContent().addStepts(cars.getContent().getStepts(i11));
                        }
                        for (int i12 = 0; i12 < trafficsCount; i12++) {
                            carsM22499d.getContent().addTraffics(cars.getContent().getTraffics(i12));
                        }
                        c4927f.m22483a(carsM22499d);
                        C4666b.m21026b(18, carsM22499d);
                    }
                }
            } else {
                LogUtil.m37974e("BNRoutePlanResultResolver", "setCarsResultData --> resultType = " + i10 + ", parseMCarObject parseMCarObject 11111 ");
                if (c4927f != null) {
                    c4927f.m22483a(cars);
                }
                C4666b.m21026b(18, cars);
            }
        } else if (c4927f != null) {
            c4927f.m22494b(cars);
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNRoutePlanResultResolver", "setCarsResultData --> deal cars end!!! cost time is " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            LogUtil.m37974e("BNRoutePlanResultResolver", "setCarsResultData --> resultType = " + i10 + ", set cars success!!! notify listener!!!");
        }
        if (f21860a) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNRoutePlanResultResolver", "setCarsResultData --> force interrupt parse pb data!!!");
                return;
            }
            return;
        }
        if (i10 == 2) {
            BNRoutePlaner.getInstance().m20486a(c4587d, 4097, 18);
            return;
        }
        if (i10 == 18) {
            BNRoutePlaner.getInstance().m20486a(c4587d, 4099, 34);
            return;
        }
        if (i10 == 49) {
            BNRoutePlaner.getInstance().m20486a(c4587d, 4107, 18);
            return;
        }
        if (i10 == 65) {
            BNRoutePlaner.getInstance().m20486a(c4587d, 4101, 18);
        } else if (i10 == 67) {
            BNRoutePlaner.getInstance().m20486a(c4587d, 4103, 18);
        } else {
            if (i10 != 177) {
                return;
            }
            BNRoutePlaner.getInstance().m20486a(c4587d, 4109, 18);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m20414b(C4587d c4587d, byte[] bArr, int i10) {
        LogUtil.m37974e("BNRoutePlanResultResolver", "parsePbData --> start parse!!! resultType = " + i10);
        List<MessageMicro> listM20400a = m20400a(bArr);
        if (listM20400a != null && listM20400a.size() > 1 && listM20400a.get(1) != null) {
            LogUtil.m37974e("BNRoutePlanResultResolver", "parsePbData --> parse success!!! resultType = " + i10);
            m20406a(c4587d, listM20400a, i10);
            return;
        }
        if (listM20400a == null || listM20400a.size() <= 0 || listM20400a.get(0) == null) {
            LogUtil.m37974e("BNRoutePlanResultResolver", "parsePbData --> parse error!!! resultType = " + i10);
            m20413b(c4587d, i10);
            return;
        }
        LogUtil.m37974e("BNRoutePlanResultResolver", "parsePbData --> parse abnormal!!! resultType = " + i10);
        m20406a(c4587d, listM20400a, i10);
    }

    /* JADX INFO: renamed from: c */
    public static void m20417c(C4587d c4587d, int i10) {
        LogUtil.m37974e("BNRoutePlanResultResolver", i10 + "---");
        C7418c.m39119a().mo39126c(new a("BNRoutePlanResultResolver - parsePbDataAfterSuccess", null, i10, c4587d), new C7420e(1, 0));
    }

    /* JADX INFO: renamed from: c */
    private static TrafficPois m20416c(List<MessageMicro> list) {
        if (list != null && !list.isEmpty()) {
            for (MessageMicro messageMicro : list) {
                if (messageMicro instanceof TrafficPois) {
                    return (TrafficPois) messageMicro;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static PoiResult m20411b(List<MessageMicro> list) {
        if (list != null && !list.isEmpty()) {
            for (MessageMicro messageMicro : list) {
                if (messageMicro instanceof PoiResult) {
                    return (PoiResult) messageMicro;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m20413b(C4587d c4587d, int i10) {
        LogUtil.m37974e("BNRoutePlanResultResolver", "notifyError --> parse pb error!!! resultType = " + i10);
        if (f21860a) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNRoutePlanResultResolver", "notifyError --> force interrupt parse pb data!!!");
            }
        } else if (i10 == 2) {
            BNRoutePlaner.getInstance().m20486a(c4587d, 4098, 0);
        } else if (i10 == 49) {
            BNRoutePlaner.getInstance().m20486a(c4587d, 4108, 0);
        } else {
            if (i10 != 65) {
                return;
            }
            BNRoutePlaner.getInstance().m20486a(c4587d, 4102, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x0024  */
    /* JADX INFO: renamed from: b */
    public static int m20410b(int i10) {
        int i11;
        if (i10 == 30 || i10 == 32 || i10 == 37 || i10 == 55 || i10 == 103) {
            i11 = 1;
        } else if (i10 == 107) {
            i11 = 7;
        } else if (m20397a() == 2) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        LogUtil.m37974e("BNRoutePlanResultResolver", "entryToCarsDataType() entry=" + i10 + ", type=" + i11);
        return i11;
    }

    /* JADX INFO: renamed from: b */
    public static void m20415b(boolean z10) {
        f21860a = z10;
    }

    /* JADX INFO: renamed from: b */
    public static void m20412b() {
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        if (c4927f != null) {
            c4927f.m22483a((Cars) null);
            c4927f.m22494b((Cars) null);
            c4927f.m22488a((byte[]) null);
        }
        C4666b.m21026b(18, (Object) null);
        C4666b.m21026b(34, (Object) null);
    }

    /* JADX INFO: renamed from: a */
    private static List<MessageMicro> m20400a(byte[] bArr) {
        List<MessageMicro> listM38862a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNRoutePlanResultResolver", "getPbListData --> start parse pb to car!!!");
        }
        if (bArr != null) {
            try {
                listM38862a = C7381b.m38862a(bArr);
            } catch (IOException e10) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BNRoutePlanResultResolver", "getPbListData --> e = " + e10);
                }
                listM38862a = null;
            }
        } else {
            listM38862a = null;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNRoutePlanResultResolver", "getPbListData --> end parse pb to car!!! cost time is " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        }
        return listM38862a;
    }

    /* JADX INFO: renamed from: a */
    private static void m20406a(C4587d c4587d, List<MessageMicro> list, int i10) {
        List<MessageMicro> listM20400a;
        PoiResult poiResultM20411b = m20411b(list);
        TrafficPois trafficPoisM20416c = m20416c(list);
        Cars carsM20399a = m20399a(list);
        if (m20408a(carsM20399a, i10) && (listM20400a = m20400a(BNRoutePlaner.getInstance().m20361m(2))) != null && !listM20400a.isEmpty()) {
            m20401a(m20399a(listM20400a), carsM20399a);
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNRoutePlanResultResolver", "setResultData --> resultType = " + i10 + ", poiResult: " + poiResultM20411b);
            LogUtil.m37974e("BNRoutePlanResultResolver", "setResultData --> resultType = " + i10 + ", trafficPois: " + trafficPoisM20416c);
            LogUtil.m37974e("BNRoutePlanResultResolver", "setResultData --> resultType = " + i10 + ", cars: " + carsM20399a);
        }
        if (poiResultM20411b != null) {
            m20404a(c4587d, poiResultM20411b, i10);
        }
        if (trafficPoisM20416c != null) {
            m20405a(c4587d, trafficPoisM20416c, i10);
        }
        if (carsM20399a != null) {
            m20403a(c4587d, carsM20399a, i10);
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m20408a(Cars cars, int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNRoutePlanResultResolver", "isShouldAddLongDistanceData --> cars = " + cars + ", resultType = " + i10);
        }
        if (cars == null) {
            return false;
        }
        return i10 == 65 || i10 == 67;
    }

    /* JADX INFO: renamed from: a */
    private static Cars m20399a(List<MessageMicro> list) {
        if (list != null && !list.isEmpty()) {
            for (MessageMicro messageMicro : list) {
                if (messageMicro instanceof Cars) {
                    return (Cars) messageMicro;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static void m20401a(Cars cars, Cars cars2) {
        int longDistanceInfoCount;
        if (cars == null || cars2 == null || cars.getContent() == null || cars2.getContent() == null || (longDistanceInfoCount = cars.getContent().getLongDistanceInfoCount()) <= 0) {
            return;
        }
        cars2.getContent().clearLongDistanceInfo();
        for (int i10 = 0; i10 < longDistanceInfoCount; i10++) {
            Cars.Content.LongDistanceInfo longDistanceInfo = cars.getContent().getLongDistanceInfo(i10);
            if (longDistanceInfo != null) {
                cars2.getContent().addLongDistanceInfo(longDistanceInfo);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m20404a(C4587d c4587d, PoiResult poiResult, int i10) {
        if (poiResult == null) {
            return;
        }
        LogUtil.m37974e("BNRoutePlanResultResolver", "setPoiResult --> deal poi start!!! resultType = " + i10);
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        if (c4927f != null) {
            c4927f.m22484a(poiResult);
        }
        C4666b.m21026b(1, poiResult);
        if (f21860a) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNRoutePlanResultResolver", "setPoiResult --> force interrupt parse pb data!!!");
                return;
            }
            return;
        }
        if (i10 == 2) {
            BNRoutePlaner.getInstance().m20486a(c4587d, 4097, 1);
            return;
        }
        if (i10 == 18) {
            BNRoutePlaner.getInstance().m20486a(c4587d, 4099, 1);
            return;
        }
        if (i10 == 49) {
            BNRoutePlaner.getInstance().m20486a(c4587d, 4107, 1);
        } else if (i10 == 65) {
            BNRoutePlaner.getInstance().m20486a(c4587d, 4101, 1);
        } else {
            if (i10 != 67) {
                return;
            }
            BNRoutePlaner.getInstance().m20486a(c4587d, 4103, 1);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m20405a(C4587d c4587d, TrafficPois trafficPois, int i10) {
        if (trafficPois == null) {
            return;
        }
        LogUtil.m37974e("BNRoutePlanResultResolver", "setTrafficResult --> deal traffic start!!! resultType = " + i10);
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        if (c4927f != null) {
            c4927f.m22485a(trafficPois);
        }
        C4666b.m21026b(3, trafficPois);
        if (f21860a) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNRoutePlanResultResolver", "setTrafficResult --> force interrupt parse pb data!!!");
                return;
            }
            return;
        }
        if (i10 == 2) {
            BNRoutePlaner.getInstance().m20486a(c4587d, 4097, 3);
            return;
        }
        if (i10 == 18) {
            BNRoutePlaner.getInstance().m20486a(c4587d, 4099, 3);
            return;
        }
        if (i10 == 49) {
            BNRoutePlaner.getInstance().m20486a(c4587d, 4107, 3);
        } else if (i10 == 65) {
            BNRoutePlaner.getInstance().m20486a(c4587d, 4101, 3);
        } else {
            if (i10 != 67) {
                return;
            }
            BNRoutePlaner.getInstance().m20486a(c4587d, 4103, 3);
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m20397a() {
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        if (c4927f != null) {
            return c4927f.m22505f();
        }
        return 0;
    }
}
