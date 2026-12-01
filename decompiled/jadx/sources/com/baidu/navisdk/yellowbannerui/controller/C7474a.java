package com.baidu.navisdk.yellowbannerui.controller;

import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.yellowtipdata.model.C7490c;

/* JADX INFO: renamed from: com.baidu.navisdk.yellowbannerui.controller.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7474a {

    /* JADX INFO: renamed from: a */
    private static C7474a f35800a;

    /* JADX INFO: renamed from: b */
    private static final int[] f35801b;

    static {
        int i10 = C4662R.drawable.nsdk_yellow_banner_moren_icon;
        f35801b = new int[]{i10, C4662R.drawable.nsdk_yellow_banner_green, C4662R.drawable.nsdk_yellow_banner_xian, C4662R.drawable.nsdk_yellow_banner_jtgz, C4662R.drawable.nsdk_yellow_banner_fl, C4662R.drawable.nsdk_yellow_banner_dlsg, C4662R.drawable.nsdk_yellow_banner_dlxq, C4662R.drawable.nsdk_yellow_banner_dlqw, C4662R.drawable.nsdk_yellow_banner_dljb, C4662R.drawable.nsdk_yellow_banner_dljs, i10, C4662R.drawable.nsdk_yellow_banner_jj, C4662R.drawable.nsdk_yellow_banner_lxld, C4662R.drawable.nsdk_yellow_banner_jtyd, C4662R.drawable.nsdk_yellow_banner_eltq, C4662R.drawable.nsdk_yellow_banner_fwq, i10, C4662R.drawable.nsdk_yellow_banner_sg, C4662R.drawable.nsdk_yellow_banner_xiaolaba, C4662R.drawable.nsdk_yellow_banner_shijian, C4662R.drawable.nsdk_yellow_banner_daolufengbi_wu, C4662R.drawable.nsdk_yellow_banner_daolushigong, C4662R.drawable.nsdk_yellow_banner_daoluxianqing, C4662R.drawable.nsdk_yellow_banner_jiaotongguanzhi, C4662R.drawable.nsdk_yellow_banner_jiebing, C4662R.drawable.nsdk_yellow_banner_jishui, C4662R.drawable.nsdk_yellow_banner_fenglu, C4662R.drawable.nsdk_yellow_banner_yongdu_1, C4662R.drawable.nsdk_yellow_banner_guanfangshijian, C4662R.drawable.nsdk_yellow_banner_elietianqi, C4662R.drawable.nsdk_yellow_banner_bendihuayiguibi, C4662R.drawable.nsdk_yellow_banner_shigong, C4662R.drawable.nsdk_yellow_banner_acci, C4662R.drawable.nsdk_yellow_banner_lundutishi, C4662R.drawable.nsdk_yellow_banner_xianqing, C4662R.drawable.nsdk_yellow_banner_buzougaosu_yellow, C4662R.drawable.nsdk_yellow_banner_buzougaosu, C4662R.drawable.nsdk_yellow_banner_gaosuyouxian_yellow, C4662R.drawable.nsdk_yellow_banner_gaosuyouxian, C4662R.drawable.nsdk_yellow_banner_shijian_white, C4662R.drawable.nsdk_yellow_banner_weilaichuxing, C4662R.drawable.nsdk_yellow_banner_du, C4662R.drawable.nsdk_yellow_banner_tingchechang, C4662R.drawable.nsdk_yellow_banner_luxianshoucang, C4662R.drawable.nsdk_yellow_banner_lukuangyuce, C4662R.drawable.nsdk_yellow_banner_jiduantianqi, i10, i10, C4662R.drawable.nsdk_yellow_banner_xianxing_1, i10, i10, C4662R.drawable.nsdk_yellow_banner_xianxing_red, C4662R.drawable.nsdk_yellow_banner_xiangao, C4662R.drawable.nsdk_yellow_banner_xiankuan, C4662R.drawable.nsdk_yellow_banner_xianzhong, C4662R.drawable.nsdk_yellow_banner_jinxing, C4662R.drawable.nsdk_yellow_banner_jiancha};
    }

    /* JADX INFO: renamed from: c */
    public static C7474a m39392c() {
        if (f35800a == null) {
            f35800a = new C7474a();
        }
        return f35800a;
    }

    /* JADX INFO: renamed from: a */
    public int m39393a(int i10) {
        if (i10 < 0) {
            return -1;
        }
        if (i10 >= 256) {
            switch (i10) {
                case BNMapObserver.EventMapView.EVENT_MAP_NETWORKING_CHANGED /* 258 */:
                    return C4662R.drawable.nsdk_yellow_banner_lxld;
                case BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN /* 259 */:
                    return C4662R.drawable.nsdk_yellow_banner_elietianqi;
                case BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN_BUFFER /* 260 */:
                    return C4662R.drawable.nsdk_yellow_banner_fwq;
                default:
                    return -1;
            }
        }
        int[] iArr = f35801b;
        if (iArr == null || i10 >= iArr.length) {
            return -1;
        }
        return iArr[i10];
    }

    /* JADX INFO: renamed from: b */
    public int m39395b() {
        if (C7490c.m39542c().f35901a > 0) {
            return C7490c.m39542c().f35901a;
        }
        return 10;
    }

    /* JADX INFO: renamed from: a */
    public int[] m39394a() {
        return f35801b;
    }
}
