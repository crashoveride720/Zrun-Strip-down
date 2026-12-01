package com.baidu.navisdk.comapi.routeguide;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.android.mltcode.paycertification.utils.Constant;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.module.pronavi.InterfaceC5234b;
import com.baidu.navisdk.module.pronavi.message.InterfaceC5241d;
import com.baidu.navisdk.module.pronavi.message.model.C5244c;
import com.baidu.navisdk.module.pronavi.msg.InterfaceC5258b;
import com.baidu.navisdk.p159ui.routeguide.model.C6946q;
import com.baidu.navisdk.p159ui.routeguide.model.RGLaneInfoModel;
import com.baidu.navisdk.p159ui.routeguide.model.RGLineItem;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.statistic.C7394g;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.voicesquare.interfaces.VoiceInterfaceImplProxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class BNRouteGuider {
    public static final int REMOVE_LOCATION = 1;
    public static final int START_LOCATION = 0;
    private static final String TAG = "RoutePlan";
    private static volatile BNRouteGuider mInstance;
    private final HandlerC7426a mGpsHandler;
    private InterfaceC4564c mGpsStatusListener;
    private JNIGuidanceControl mGuidanceControl;
    private InterfaceC5258b mMessageDispatcher;
    private final AbstractHandlerC7427b mMsgHandler;
    private final Collection<InterfaceC5241d> mNaviListeners;
    private InterfaceC5234b mNaviSubStatus;
    private final Map<InterfaceC4566e, C4565d> mRGInfoAdapterMap;
    private final Vector<InterfaceC4569h> mRGInfoListeners;
    private InterfaceC4569h mRGInfoLister;
    private InterfaceC4567f mRGSubStatusListener;
    private final Vector<InterfaceC4561c> mSubStatusListeners;
    private Bundle mViaListRemainInfo;
    private boolean mbIsNavigating = false;
    private int mOtherRequestId = -1;
    private boolean isOpenHdLaneMapMode = false;
    private boolean hasTriggerStartLocationData = false;

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.routeguide.BNRouteGuider$a */
    public class HandlerC4559a extends AbstractHandlerC7427b {
        public HandlerC4559a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(4479);
            observe(4098);
            observe(4100);
            observe(4101);
            observe(4102);
            observe(4103);
            observe(4109);
            observe(4110);
            observe(4111);
            observe(4608);
            observe(4609);
            observe(4610);
            observe(4104);
            observe(4105);
            observe(4106);
            observe(4107);
            observe(4108);
            observe(4112);
            observe(4113);
            observe(4114);
            observe(4117);
            observe(4116);
            observe(4115);
            observe(4146);
            observe(4147);
            observe(4148);
            observe(4406);
            observe(4407);
            observe(4408);
            observe(4409);
            observe(4410);
            observe(4411);
            observe(4152);
            observe(4153);
            observe(4203);
            observe(4162);
            observe(4169);
            observe(4172);
            observe(4171);
            observe(4179);
            observe(4180);
            observe(4181);
            observe(4182);
            observe(Constant.RESULT_CODE_4204);
            observe(4192);
            observe(4211);
            observe(4212);
            observe(4213);
            observe(4214);
            observe(4215);
            observe(4217);
            observe(4614);
            observe(4615);
            observe(4617);
            observe(4618);
            observe(4619);
            observe(4396);
            observe(4397);
            observe(4399);
            observe(4398);
            observe(4404);
            observe(4386);
            observe(4387);
            observe(4405);
            observe(4219);
            observe(4388);
            observe(4389);
            observe(4390);
            observe(4391);
            observe(4413);
            observe(4414);
            observe(4415);
            observe(4416);
            observe(4417);
            observe(4419);
            observe(4420);
            observe(4383);
            observe(4384);
            observe(4385);
            observe(4425);
            observe(4426);
            observe(4428);
            observe(4429);
            observe(4431);
            observe(4432);
            observe(4434);
            observe(4435);
            observe(4437);
            observe(4438);
            observe(4439);
            observe(4440);
            observe(4441);
            observe(4442);
            observe(4443);
            observe(4445);
            observe(4448);
            observe(4446);
            observe(4450);
            observe(4451);
            observe(4457);
            observe(4458);
            observe(4459);
            observe(4464);
            observe(4465);
            observe(4466);
            observe(4467);
            observe(4470);
            observe(4474);
            observe(4473);
            observe(4469);
            observe(4475);
            observe(4481);
            observe(4482);
            observe(4485);
            observe(4484);
            observe(4496);
            observe(4498);
            observe(4499);
            observe(4500);
            observe(4501);
            observe(4502);
            observe(4503);
            observe(4504);
            observe(4528);
            observe(4539);
        }

        /* JADX WARN: Code duplicated, block: B:275:0x0623 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:276:0x0625  */
        /* JADX WARN: Code duplicated, block: B:279:0x0634  */
        /* JADX WARN: Code duplicated, block: B:283:0x0652 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:284:0x0654  */
        /* JADX WARN: Code duplicated, block: B:287:0x0663  */
        /* JADX WARN: Code duplicated, block: B:723:0x1066 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:724:0x1068  */
        /* JADX WARN: Code duplicated, block: B:727:0x1078  */
        /* JADX WARN: Code duplicated, block: B:729:0x1086  */
        /* JADX WARN: Code duplicated, block: B:730:0x1090  */
        /* JADX WARN: Code duplicated, block: B:741:0x10c6 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:742:0x10c8  */
        /* JADX WARN: Code duplicated, block: B:745:0x10d8  */
        /* JADX WARN: Code duplicated, block: B:747:0x10e6  */
        /* JADX WARN: Code duplicated, block: B:748:0x10f0  */
        /* JADX WARN: Code duplicated, block: B:908:0x064c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:909:0x0642 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:914:0x067b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:916:0x0671 A[SYNTHETIC] */
        @Override // com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b
        public void onMessage(Message message) {
            int size;
            InterfaceC4569h interfaceC4569h;
            int size2;
            InterfaceC4569h interfaceC4569h2;
            InterfaceC4704l interfaceC4704lM21161k;
            InterfaceC4569h interfaceC4569h3;
            InterfaceC4569h interfaceC4569h4;
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g(BNRouteGuider.TAG, "msg.what:" + message.what + "，arg1：" + message.arg1 + ", arg2:" + message.arg2);
            }
            InterfaceC4569h interfaceC4569h5 = BNRouteGuider.this.mRGInfoLister;
            InterfaceC4567f interfaceC4567f = BNRouteGuider.this.mRGSubStatusListener;
            InterfaceC4564c interfaceC4564c = BNRouteGuider.this.mGpsStatusListener;
            int i10 = message.what;
            int i11 = 0;
            if (i10 == 4116) {
                if (interfaceC4564c != null) {
                    interfaceC4564c.mo20192a(message);
                }
                while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                    InterfaceC4569h interfaceC4569h6 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                    if (interfaceC4569h6 == null) {
                        BNRouteGuider.this.mRGInfoListeners.remove(i11);
                    } else {
                        interfaceC4569h6.mo20217Z(message);
                        i11++;
                    }
                }
            } else if (i10 == 4117) {
                enumC7268i.m38122e(BNRouteGuider.TAG, "peng MSG_NAVI_GPS_TRACK_PLAN_RESULT");
            } else if (i10 == 4152 || i10 == 4153) {
                if (interfaceC4569h5 != null) {
                    interfaceC4569h5.mo20217Z(message);
                }
                for (size = BNRouteGuider.this.mRGInfoListeners.size() - 1; size >= 0; size--) {
                    interfaceC4569h = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(size);
                    if (interfaceC4569h == null) {
                        BNRouteGuider.this.mRGInfoListeners.remove(size);
                    } else {
                        interfaceC4569h.mo20217Z(message);
                    }
                }
            } else if (i10 == 4171) {
                if (interfaceC4569h5 != null) {
                    interfaceC4569h5.mo20217Z(message);
                }
                for (int size3 = BNRouteGuider.this.mRGInfoListeners.size() - 1; size3 >= 0; size3--) {
                    InterfaceC4569h interfaceC4569h7 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(size3);
                    if (interfaceC4569h7 == null) {
                        BNRouteGuider.this.mRGInfoListeners.remove(size3);
                    } else {
                        interfaceC4569h7.mo20217Z(message);
                    }
                }
            } else if (i10 != 4172) {
                switch (i10) {
                    case 4098:
                        BNRouteGuider.this.notifyNaviStatusChange(message);
                        break;
                    case 4100:
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20260v(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h8 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h8 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h8.mo20260v(message);
                                i11++;
                            }
                        }
                        break;
                    case 4101:
                        if (enumC7268i.m38123e()) {
                            enumC7268i.m38127g("onMessage: 放大图(raster) --> MSG_NAVI_RASTER_EXP_MAP_SHOW");
                        }
                        if (enumC7268i.m38114b()) {
                            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "放大图(raster): show");
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20257t(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h9 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h9 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h9.mo20257t(message);
                                i11++;
                            }
                        }
                        break;
                    case 4102:
                        if (enumC7268i.m38123e()) {
                            enumC7268i.m38127g("onMessage: 放大图(raster) --> MSG_NAVI_RASTER_EXP_MAP_UPDATE");
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20244m(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h10 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h10 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h10.mo20244m(message);
                                i11++;
                            }
                        }
                        break;
                    case 4103:
                        if (enumC7268i.m38123e()) {
                            enumC7268i.m38128g(BNRouteGuider.TAG, "onMessage: 放大图(raster) --> MSG_NAVI_RASTER_EXP_MAP_HIDE");
                        }
                        if (enumC7268i.m38114b()) {
                            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "放大图(raster): hide");
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20219a(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h11 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h11 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h11.mo20219a(message);
                                i11++;
                            }
                        }
                        break;
                    case 4104:
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20193A(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h12 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h12 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h12.mo20193A(message);
                                i11++;
                            }
                        }
                        break;
                    case 4105:
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20234h(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h13 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h13 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h13.mo20234h(message);
                                i11++;
                            }
                        }
                        break;
                    case 4106:
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20242l(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h14 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h14 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h14.mo20242l(message);
                                i11++;
                            }
                        }
                        break;
                    case 4107:
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20206O(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h15 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h15 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h15.mo20206O(message);
                                i11++;
                            }
                        }
                        break;
                    case 4108:
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20224c(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h16 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h16 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h16.mo20224c(message);
                                i11++;
                            }
                        }
                        break;
                    case 4109:
                        if (enumC7268i.m38123e()) {
                            enumC7268i.m38128g(BNRouteGuider.TAG, "onMessage: 放大图(direct_board) --> MSG_NAVI_DIRECT_BOARD_SHOW");
                        }
                        if (enumC7268i.m38114b()) {
                            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "放大图(direct_board): show");
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20238j(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h17 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h17 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h17.mo20238j(message);
                                i11++;
                            }
                        }
                        break;
                    case 4110:
                        if (enumC7268i.m38123e()) {
                            enumC7268i.m38128g(BNRouteGuider.TAG, "onMessage: 放大图(direct_board) --> MSG_NAVI_DIRECT_BOARD_UPDATE");
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20252q(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h18 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h18 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h18.mo20252q(message);
                                i11++;
                            }
                        }
                        break;
                    case 4111:
                        if (enumC7268i.m38123e()) {
                            enumC7268i.m38128g(BNRouteGuider.TAG, "onMessage: 放大图(direct_board) --> MSG_NAVI_DIRECT_BOARD_HIDE");
                        }
                        if (enumC7268i.m38114b()) {
                            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "放大图(direct_board): hide");
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20246n(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h19 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h19 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h19.mo20246n(message);
                                i11++;
                            }
                        }
                        break;
                    case 4112:
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20200H(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h20 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h20 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h20.mo20200H(message);
                                i11++;
                            }
                        }
                        break;
                    case 4113:
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20199G(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h21 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h21 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h21.mo20199G(message);
                                i11++;
                            }
                        }
                        break;
                    case 4114:
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20262w(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h22 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h22 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h22.mo20262w(message);
                                i11++;
                            }
                        }
                        break;
                    case 4162:
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20217Z(message);
                        }
                        for (int size4 = BNRouteGuider.this.mRGInfoListeners.size() - 1; size4 >= 0; size4--) {
                            InterfaceC4569h interfaceC4569h23 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(size4);
                            if (interfaceC4569h23 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(size4);
                            } else {
                                interfaceC4569h23.mo20217Z(message);
                            }
                        }
                        break;
                    case 4169:
                    case 4451:
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20217Z(message);
                        }
                        for (size2 = BNRouteGuider.this.mRGInfoListeners.size() - 1; size2 >= 0; size2--) {
                            interfaceC4569h2 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(size2);
                            if (interfaceC4569h2 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(size2);
                            } else {
                                interfaceC4569h2.mo20217Z(message);
                            }
                        }
                        break;
                    case 4192:
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20217Z(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h24 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h24 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h24.mo20217Z(message);
                                i11++;
                            }
                        }
                        break;
                    case Constant.RESULT_CODE_4204 /* 4204 */:
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20228e(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h25 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h25 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h25.mo20228e(message);
                                i11++;
                            }
                        }
                        break;
                    case 4217:
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20217Z(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h26 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h26 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h26.mo20217Z(message);
                                i11++;
                            }
                        }
                        break;
                    case 4219:
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20217Z(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h27 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h27 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h27.mo20217Z(message);
                                i11++;
                            }
                        }
                        break;
                    case 4413:
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20235h0(message);
                        }
                        for (int size5 = BNRouteGuider.this.mRGInfoListeners.size() - 1; size5 >= 0; size5--) {
                            InterfaceC4569h interfaceC4569h28 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(size5);
                            if (interfaceC4569h28 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(size5);
                            } else {
                                interfaceC4569h28.mo20235h0(message);
                            }
                        }
                        break;
                    case 4414:
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20217Z(message);
                        }
                        for (int size6 = BNRouteGuider.this.mRGInfoListeners.size() - 1; size6 >= 0; size6--) {
                            InterfaceC4569h interfaceC4569h29 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(size6);
                            if (interfaceC4569h29 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(size6);
                            } else {
                                interfaceC4569h29.mo20217Z(message);
                            }
                        }
                        break;
                    case 4415:
                        if (LogUtil.LOGGABLE) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: MSG_NAVI_RC_Change --> bChange2Congest: " + message.arg1);
                        }
                        if (message.arg1 == 2 && (interfaceC4704lM21161k = C4678c.m21147p().m21161k()) != null) {
                            interfaceC4704lM21161k.mo20024q();
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20205N(message);
                        }
                        break;
                    case 4416:
                        if (LogUtil.LOGGABLE) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: MSG_NAVI_ABNORMAL_RC_Change --> bChange2Congest: " + message.arg1);
                            TipTool.onCreateDebugToast(C4665a.m20958c().m20959a(), "ugc拥堵面板消息: ".concat(message.arg1 == 1 ? "进入" : "退出"));
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20239j0(message);
                        }
                        break;
                    case 4417:
                        enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: MSG_NAVI_ROUTE_COMMON_INFO --> " + message.arg1 + ", " + message.arg2);
                        if (LogUtil.LOGGABLE) {
                            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "路线消息: " + message.arg1 + ", " + message.arg2);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20217Z(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h30 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h30 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h30.mo20217Z(message);
                                i11++;
                            }
                        }
                        break;
                    case 4419:
                        enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: MSG_NAVI_UINotifyToast --> ");
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20213V(message);
                        }
                        break;
                    case 4420:
                        if (LogUtil.LOGGABLE) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: MSG_NAVI_UgcEvent: " + message);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20226d(message);
                        }
                        break;
                    case 4425:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e("RoutePlan VIA_ETA", "handleMessage: MSG_NAVI_ViaRemain_Info_Update, msg.arg1 =" + message.arg1 + ", msg.arg2 = " + message.arg2);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20189r0(message);
                        }
                        break;
                    case 4426:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e("RoutePlan VIA_ETA", "handleMessage: MSG_NAVI_ViaRemain_Info_Hide");
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20251p0(message);
                        }
                        break;
                    case 4428:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e("RoutePlan VDR", "handleMessage: MSG_NAVI_Type_VDRControl, msg.arg1 =" + message.arg1);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20211T(message);
                        }
                        break;
                    case 4429:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: MSG_NAVI_Type_SpeedValue_Hide, msg.arg1 =" + message.arg1 + "msg.arg2 =" + message.arg2);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20237i0(message);
                        }
                        break;
                    case 4431:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "ServiceArea-handleMessage: MSG_NAVI_Type_UpdateSubscribeListData, msg.arg1 =" + message.arg1 + "msg.arg2 =" + message.arg2);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20258t0(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h31 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h31 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h31.mo20258t0(message);
                                i11++;
                            }
                        }
                        break;
                    case 4432:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "ServiceArea-handleMessage: MSG_NAVI_Type_DrivingRouteChange, msg.arg1 =" + message.arg1 + "msg.arg2 =" + message.arg2);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20209R(message);
                        }
                        break;
                    case 4434:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: MSG_NAVI_Type_MainRouteShapeMd5Changed, msg.arg1 =" + message.arg1 + "msg.arg2 =" + message.arg2);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20243l0(message);
                        }
                        break;
                    case 4435:
                        if (LogUtil.LOGGABLE) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: MSG_NAVI_Type_FirstRerouteFail");
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20207P(message);
                        }
                        break;
                    case 4437:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: MSG_NAVI_Type_RemainLightsUpdate:" + message);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20204M(message);
                        }
                        break;
                    case 4438:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessgae: Message_Type_VoiceData_NewVoiceInfo");
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20233g0(message);
                        }
                        break;
                    case 4439:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: Message_Type_TrafficLight_Event");
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20245m0(message);
                        }
                        break;
                    case 4440:
                        if (LogUtil.LOGGABLE) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: Message_Type_PavementUgcShow:" + message);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20225c0(message);
                        }
                        break;
                    case 4441:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: Message_Type_ExitDirectionBoardShow:" + message);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20210S(message);
                        }
                        break;
                    case 4442:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: Message_Type_ExitDirectionBoardUpdate:" + message);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20247n0(message);
                        }
                        break;
                    case 4443:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: Message_Type_ExitDirectionBoardHide:" + message);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20212U(message);
                        }
                        break;
                    case 4445:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: Message_Type_VDRGuideForLostGps:" + message);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20249o0(message);
                        }
                        break;
                    case 4446:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: Message_Type_SessionInvalid:" + message);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20215X(message);
                        }
                        break;
                    case 4448:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: Message_Type_WifiSwitch_Open:" + message);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20220a0(message);
                        }
                        break;
                    case 4450:
                        if (LogUtil.LOGGABLE) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: MSG_NAVI_Type_VDRAbtest_StaticsInfo:" + message);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20196D(message);
                        }
                        break;
                    case 4457:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: Message_Type_Truck_TrafficSign_Show:" + message);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20203L(message);
                        }
                        break;
                    case 4458:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: Message_Type_Truck_TrafficSign_Update:" + message);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20256s0(message);
                        }
                        break;
                    case 4459:
                        if (LogUtil.LOGGABLE) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: Message_Type_Truck_TrafficSign_Hide:" + message);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20265x0(message);
                        }
                        break;
                    case 4464:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: Message_Type_Switch2OtherNaviMode:" + message);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20202K(message);
                        }
                        break;
                    case 4465:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: Message_Type_IndoorFloorChange_Update:" + message);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20208Q(message);
                        }
                        break;
                    case 4466:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "IndoorPark handleMessage: Message_Type_IndoorRouteInfo_Update:" + message);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20253q0(message);
                        }
                        break;
                    case 4467:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "IndoorPark handleMessage: Message_Type_RouteGuide_Error:" + message);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20214W(message);
                        }
                        break;
                    case 4469:
                        if (RouteGuideParams.getRouteGuideMode() == 1) {
                            C4666b.m21044d(new Bundle());
                        }
                        break;
                    case 4470:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: Message_Type_ETCFeeAccurateFeedBack:" + message);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20216Y(message);
                        }
                        break;
                    case 4473:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "TunnelVdrMode :" + message);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20263w0(message);
                        }
                        break;
                    case 4474:
                        if (interfaceC4567f != null) {
                            interfaceC4567f.mo20303g(message);
                        }
                        while (true) {
                            int size7 = BNRouteGuider.this.mSubStatusListeners.size();
                            BNRouteGuider bNRouteGuider = BNRouteGuider.this;
                            if (i11 >= size7) {
                                InterfaceC5234b interfaceC5234b = bNRouteGuider.mNaviSubStatus;
                                if (interfaceC5234b != null) {
                                    interfaceC5234b.mo24812b(message);
                                }
                                break;
                            } else {
                                InterfaceC4561c interfaceC4561c = (InterfaceC4561c) bNRouteGuider.mSubStatusListeners.get(i11);
                                if (interfaceC4561c == null) {
                                    BNRouteGuider.this.mSubStatusListeners.remove(i11);
                                } else {
                                    interfaceC4561c.mo20185g(message);
                                    i11++;
                                }
                            }
                        }
                        break;
                    case 4475:
                        BNRouteGuider.this.refreshViaListRemainInfo();
                        if (LogUtil.LOGGABLE) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "IndoorPark handleMessage: Message_Type_ViaListRemain_Info_Update:" + message);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20222b(message);
                        }
                        break;
                    case 4479:
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20217Z(message);
                        }
                        while (size >= 0) {
                            interfaceC4569h = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(size);
                            if (interfaceC4569h == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(size);
                            } else {
                                interfaceC4569h.mo20217Z(message);
                            }
                        }
                        break;
                    case 4481:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "Message_Type_NaviMode_Switch: " + message);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20241k0(message);
                        }
                        break;
                    case 4482:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "Message_Type_Pop_ChatRoomBarrage: " + message);
                        }
                        if (interfaceC4569h5 != null) {
                            int i12 = message.arg2;
                            if (i12 == 0) {
                                interfaceC4569h5.mo20229e0(message);
                            } else if (i12 == 1) {
                                interfaceC4569h5.mo20261v0(message);
                            }
                        }
                        break;
                    case 4484:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "MESSAGE_TYPE_NAVIDUVOICE_HELPER: " + message);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20231f0(message);
                        }
                        break;
                    case 4485:
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20217Z(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            interfaceC4569h3 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h3 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h3.mo20217Z(message);
                                i11++;
                            }
                        }
                        break;
                    case 4496:
                    case 4498:
                    case 4499:
                    case 4504:
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20217Z(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            interfaceC4569h4 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h4 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h4.mo20217Z(message);
                                i11++;
                            }
                        }
                        break;
                    case 4528:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "MESSAGE_TYPE_RESTART_DEVICE: " + message);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20190u0(message);
                        }
                        break;
                    case 4539:
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "MSG_NAVI_TYPE_UPDATE_HUAWEI_COCKPIT_DATA: " + message);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20188I(message);
                        }
                        break;
                    case 4608:
                        if (LogUtil.LOGGABLE) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "onMessage: 放大图(Vector) --> MSG_NAVI_VECTOR_EXPAND_MAP_SHOW");
                            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "放大图(Vector): Show");
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20195C(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h32 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h32 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h32.mo20195C(message);
                                i11++;
                            }
                        }
                        break;
                    case 4609:
                        if (LogUtil.LOGGABLE) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "onMessage: 放大图(Vector) --> MSG_NAVI_VECTOR_EXPAND_MAP_UPDATE");
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20236i(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h33 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h33 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h33.mo20236i(message);
                                i11++;
                            }
                        }
                        break;
                    case 4610:
                        if (LogUtil.LOGGABLE) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "onMessage: 放大图(Vector) --> MSG_NAVI_VECTOR_EXPAND_MAP_HIDE");
                            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "放大图(Vector): Hide");
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20198F(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h34 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h34 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h34.mo20198F(message);
                                i11++;
                            }
                        }
                        break;
                    case 4614:
                    case 4615:
                        if (LogUtil.LOGGABLE) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "onMessage: 放大图(Collada) --> " + message.what);
                            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "放大图(Collada): " + message.what);
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20217Z(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h35 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h35 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h35.mo20217Z(message);
                                i11++;
                            }
                        }
                        break;
                    case 4617:
                        if (LogUtil.LOGGABLE) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "onMessage: 放大图(Dynamic) --> MSG_NAVI_TYPE_COMMON_WINDOW_SHOW");
                            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "放大图(Dynamic): Show");
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20255s(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h36 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h36 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h36.mo20255s(message);
                                i11++;
                            }
                        }
                        break;
                    case 4618:
                        if (LogUtil.LOGGABLE) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "onMessage: 放大图(Dynamic) --> MSG_NAVI_TYPE_COMMON_WINDOW_UPDATE");
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20264x(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h37 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h37 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h37.mo20264x(message);
                                i11++;
                            }
                        }
                        break;
                    case 4619:
                        if (LogUtil.LOGGABLE) {
                            enumC7268i.m38122e(BNRouteGuider.TAG, "onMessage: 放大图(Dynamic) --> MSG_NAVI_TYPE_COMMON_WINDOW_HIDE");
                            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "放大图(Dynamic): Hide");
                        }
                        if (interfaceC4569h5 != null) {
                            interfaceC4569h5.mo20232g(message);
                        }
                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                            InterfaceC4569h interfaceC4569h38 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                            if (interfaceC4569h38 == null) {
                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                            } else {
                                interfaceC4569h38.mo20232g(message);
                                i11++;
                            }
                        }
                        break;
                    default:
                        switch (i10) {
                            case 4146:
                                enumC7268i.m38122e(BNRouteGuider.TAG, "MSG_NAVI_HIGHWAYINFO_SHOW");
                                if (interfaceC4569h5 != null) {
                                    interfaceC4569h5.mo20230f(message);
                                }
                                for (int size8 = BNRouteGuider.this.mRGInfoListeners.size() - 1; size8 >= 0; size8--) {
                                    InterfaceC4569h interfaceC4569h39 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(size8);
                                    if (interfaceC4569h39 == null) {
                                        BNRouteGuider.this.mRGInfoListeners.remove(size8);
                                    } else {
                                        interfaceC4569h39.mo20230f(message);
                                    }
                                }
                                break;
                            case 4147:
                                if (interfaceC4569h5 != null) {
                                    interfaceC4569h5.mo20194B(message);
                                }
                                for (int size9 = BNRouteGuider.this.mRGInfoListeners.size() - 1; size9 >= 0; size9--) {
                                    InterfaceC4569h interfaceC4569h40 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(size9);
                                    if (interfaceC4569h40 == null) {
                                        BNRouteGuider.this.mRGInfoListeners.remove(size9);
                                    } else {
                                        interfaceC4569h40.mo20194B(message);
                                    }
                                }
                                break;
                            case 4148:
                                enumC7268i.m38122e(BNRouteGuider.TAG, "MSG_NAVI_HIGHWAYINFO_HIDE");
                                if (interfaceC4569h5 != null) {
                                    interfaceC4569h5.mo20267z(message);
                                }
                                for (int size10 = BNRouteGuider.this.mRGInfoListeners.size() - 1; size10 >= 0; size10--) {
                                    InterfaceC4569h interfaceC4569h41 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(size10);
                                    if (interfaceC4569h41 == null) {
                                        BNRouteGuider.this.mRGInfoListeners.remove(size10);
                                    } else {
                                        interfaceC4569h41.mo20267z(message);
                                    }
                                }
                                break;
                            default:
                                switch (i10) {
                                    case 4179:
                                        if (LogUtil.LOGGABLE) {
                                            enumC7268i.m38122e(BNRouteGuider.TAG, "onMessage: 放大图(street) --> MSG_NAVI_DEST_STREET_VIEW_SHOW");
                                            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "放大图(street): Show");
                                        }
                                        if (interfaceC4569h5 != null) {
                                            interfaceC4569h5.mo20254r(message);
                                        }
                                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                                            InterfaceC4569h interfaceC4569h42 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                                            if (interfaceC4569h42 == null) {
                                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                                            } else {
                                                interfaceC4569h42.mo20254r(message);
                                                i11++;
                                            }
                                        }
                                        break;
                                    case 4180:
                                        if (LogUtil.LOGGABLE) {
                                            enumC7268i.m38122e(BNRouteGuider.TAG, "onMessage: 放大图(street) --> MSG_NAVI_DEST_STREET_VIEW_UPDATE");
                                        }
                                        if (interfaceC4569h5 != null) {
                                            interfaceC4569h5.mo20250p(message);
                                        }
                                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                                            InterfaceC4569h interfaceC4569h43 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                                            if (interfaceC4569h43 == null) {
                                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                                            } else {
                                                interfaceC4569h43.mo20250p(message);
                                                i11++;
                                            }
                                        }
                                        break;
                                    case 4181:
                                        if (LogUtil.LOGGABLE) {
                                            enumC7268i.m38122e(BNRouteGuider.TAG, "onMessage: 放大图(street) --> MSG_NAVI_DEST_STREET_VIEW_HIDE");
                                            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "放大图(street): hide");
                                        }
                                        if (interfaceC4569h5 != null) {
                                            interfaceC4569h5.mo20259u(message);
                                        }
                                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                                            InterfaceC4569h interfaceC4569h44 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                                            if (interfaceC4569h44 == null) {
                                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                                            } else {
                                                interfaceC4569h44.mo20259u(message);
                                                i11++;
                                            }
                                        }
                                        break;
                                    case 4182:
                                        if (interfaceC4569h5 != null) {
                                            interfaceC4569h5.mo20197E(message);
                                        }
                                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                                            InterfaceC4569h interfaceC4569h45 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                                            if (interfaceC4569h45 == null) {
                                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                                            } else {
                                                interfaceC4569h45.mo20197E(message);
                                                i11++;
                                            }
                                        }
                                        break;
                                    default:
                                        switch (i10) {
                                            case 4213:
                                                if (interfaceC4569h5 != null) {
                                                    interfaceC4569h5.mo20217Z(message);
                                                }
                                                while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                                                    InterfaceC4569h interfaceC4569h46 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                                                    if (interfaceC4569h46 == null) {
                                                        BNRouteGuider.this.mRGInfoListeners.remove(i11);
                                                    } else {
                                                        interfaceC4569h46.mo20217Z(message);
                                                        i11++;
                                                    }
                                                }
                                                break;
                                            case 4214:
                                                if (interfaceC4569h5 != null) {
                                                    interfaceC4569h5.mo20217Z(message);
                                                }
                                                while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                                                    InterfaceC4569h interfaceC4569h47 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                                                    if (interfaceC4569h47 == null) {
                                                        BNRouteGuider.this.mRGInfoListeners.remove(i11);
                                                    } else {
                                                        interfaceC4569h47.mo20217Z(message);
                                                        i11++;
                                                    }
                                                }
                                                break;
                                            case 4215:
                                                if (interfaceC4569h5 != null) {
                                                    interfaceC4569h5.mo20217Z(message);
                                                }
                                                while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                                                    InterfaceC4569h interfaceC4569h48 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                                                    if (interfaceC4569h48 == null) {
                                                        BNRouteGuider.this.mRGInfoListeners.remove(i11);
                                                    } else {
                                                        interfaceC4569h48.mo20217Z(message);
                                                        i11++;
                                                    }
                                                }
                                                break;
                                            default:
                                                switch (i10) {
                                                    case 4383:
                                                        enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: MSG_NAVI_TYPE_INTERVAL_CAMERA_OUT_MAP_SHOW");
                                                        if (interfaceC4569h5 != null) {
                                                            interfaceC4569h5.mo20248o(message);
                                                        }
                                                        break;
                                                    case 4384:
                                                        enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: MSG_NAVI_TYPE_INTERVAL_CAMERA_OUT_MAP_UPDATE");
                                                        if (interfaceC4569h5 != null) {
                                                            interfaceC4569h5.mo20240k(message);
                                                        }
                                                        break;
                                                    case 4385:
                                                        enumC7268i.m38122e(BNRouteGuider.TAG, "handleMessage: MSG_NAVI_TYPE_INTERVAL_CAMERA_OUT_MAP_HIDE");
                                                        if (interfaceC4569h5 != null) {
                                                            interfaceC4569h5.mo20266y(message);
                                                        }
                                                        break;
                                                    case 4386:
                                                    case 4387:
                                                        if (interfaceC4569h5 != null) {
                                                            interfaceC4569h5.mo20217Z(message);
                                                        }
                                                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                                                            InterfaceC4569h interfaceC4569h49 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                                                            if (interfaceC4569h49 == null) {
                                                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                                                            } else {
                                                                interfaceC4569h49.mo20217Z(message);
                                                                i11++;
                                                            }
                                                        }
                                                        break;
                                                    case 4388:
                                                    case 4389:
                                                        if (interfaceC4569h5 != null) {
                                                            interfaceC4569h5.mo20217Z(message);
                                                        }
                                                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                                                            InterfaceC4569h interfaceC4569h50 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                                                            if (interfaceC4569h50 == null) {
                                                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                                                            } else {
                                                                interfaceC4569h50.mo20217Z(message);
                                                                i11++;
                                                            }
                                                        }
                                                        break;
                                                    case 4390:
                                                        if (interfaceC4569h5 != null) {
                                                            interfaceC4569h5.mo20221b();
                                                        }
                                                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                                                            InterfaceC4569h interfaceC4569h51 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                                                            if (interfaceC4569h51 == null) {
                                                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                                                            } else {
                                                                interfaceC4569h51.mo20221b();
                                                                i11++;
                                                            }
                                                        }
                                                        break;
                                                    case 4391:
                                                        if (interfaceC4569h5 != null) {
                                                            interfaceC4569h5.mo20218a();
                                                        }
                                                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                                                            InterfaceC4569h interfaceC4569h52 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                                                            if (interfaceC4569h52 == null) {
                                                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                                                            } else {
                                                                interfaceC4569h52.mo20218a();
                                                                i11++;
                                                            }
                                                        }
                                                        break;
                                                    default:
                                                        switch (i10) {
                                                            case 4396:
                                                            case 4397:
                                                            case 4398:
                                                            case 4399:
                                                                if (interfaceC4569h5 != null) {
                                                                    interfaceC4569h5.mo20217Z(message);
                                                                }
                                                                while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                                                                    interfaceC4569h4 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                                                                    if (interfaceC4569h4 == null) {
                                                                        BNRouteGuider.this.mRGInfoListeners.remove(i11);
                                                                    } else {
                                                                        interfaceC4569h4.mo20217Z(message);
                                                                        i11++;
                                                                    }
                                                                }
                                                                break;
                                                            default:
                                                                switch (i10) {
                                                                    case 4404:
                                                                        if (interfaceC4569h5 != null) {
                                                                            interfaceC4569h5.mo20217Z(message);
                                                                        }
                                                                        while (size2 >= 0) {
                                                                            interfaceC4569h2 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(size2);
                                                                            if (interfaceC4569h2 == null) {
                                                                                BNRouteGuider.this.mRGInfoListeners.remove(size2);
                                                                            } else {
                                                                                interfaceC4569h2.mo20217Z(message);
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 4405:
                                                                        if (interfaceC4569h5 != null) {
                                                                            interfaceC4569h5.mo20217Z(message);
                                                                        }
                                                                        while (i11 < BNRouteGuider.this.mRGInfoListeners.size()) {
                                                                            interfaceC4569h3 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(i11);
                                                                            if (interfaceC4569h3 == null) {
                                                                                BNRouteGuider.this.mRGInfoListeners.remove(i11);
                                                                            } else {
                                                                                interfaceC4569h3.mo20217Z(message);
                                                                                i11++;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 4406:
                                                                    case 4409:
                                                                        if (interfaceC4569h5 != null) {
                                                                            interfaceC4569h5.mo20227d0(message);
                                                                        }
                                                                        for (int size11 = BNRouteGuider.this.mRGInfoListeners.size() - 1; size11 >= 0; size11--) {
                                                                            InterfaceC4569h interfaceC4569h53 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(size11);
                                                                            if (interfaceC4569h53 == null) {
                                                                                BNRouteGuider.this.mRGInfoListeners.remove(size11);
                                                                            } else {
                                                                                interfaceC4569h53.mo20227d0(message);
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 4407:
                                                                    case 4410:
                                                                        if (interfaceC4569h5 != null) {
                                                                            interfaceC4569h5.mo20223b0(message);
                                                                        }
                                                                        for (int size12 = BNRouteGuider.this.mRGInfoListeners.size() - 1; size12 >= 0; size12--) {
                                                                            InterfaceC4569h interfaceC4569h54 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(size12);
                                                                            if (interfaceC4569h54 == null) {
                                                                                BNRouteGuider.this.mRGInfoListeners.remove(size12);
                                                                            } else {
                                                                                interfaceC4569h54.mo20223b0(message);
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 4408:
                                                                    case 4411:
                                                                        if (interfaceC4569h5 != null) {
                                                                            interfaceC4569h5.mo20201J(message);
                                                                        }
                                                                        for (int size13 = BNRouteGuider.this.mRGInfoListeners.size() - 1; size13 >= 0; size13--) {
                                                                            InterfaceC4569h interfaceC4569h55 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(size13);
                                                                            if (interfaceC4569h55 == null) {
                                                                                BNRouteGuider.this.mRGInfoListeners.remove(size13);
                                                                            } else {
                                                                                interfaceC4569h55.mo20201J(message);
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                if (interfaceC4569h5 != null) {
                    interfaceC4569h5.mo20217Z(message);
                }
                while (size2 >= 0) {
                    interfaceC4569h2 = (InterfaceC4569h) BNRouteGuider.this.mRGInfoListeners.get(size2);
                    if (interfaceC4569h2 == null) {
                        BNRouteGuider.this.mRGInfoListeners.remove(size2);
                    } else {
                        interfaceC4569h2.mo20217Z(message);
                    }
                }
            }
            InterfaceC5258b interfaceC5258b = BNRouteGuider.this.mMessageDispatcher;
            if (interfaceC5258b != null) {
                interfaceC5258b.mo25020a(message);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.routeguide.BNRouteGuider$b */
    public class HandlerC4560b extends HandlerC7426a {
        public HandlerC4560b(BNRouteGuider bNRouteGuider, String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
            InterfaceC4724i interfaceC4724iMo21247B = abstractC4714bM21157g != null ? abstractC4714bM21157g.mo21247B() : null;
            int i10 = message.what;
            if (i10 == 0) {
                if (interfaceC4724iMo21247B != null) {
                    interfaceC4724iMo21247B.mo21302l();
                }
            } else {
                if (i10 != 1 || interfaceC4724iMo21247B == null) {
                    return;
                }
                interfaceC4724iMo21247B.mo21305o();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.routeguide.BNRouteGuider$c */
    public interface InterfaceC4561c {
        /* JADX INFO: renamed from: a */
        void mo20179a(Message message);

        /* JADX INFO: renamed from: b */
        void mo20180b(Message message);

        /* JADX INFO: renamed from: c */
        void mo20181c(Message message);

        /* JADX INFO: renamed from: d */
        void mo20182d(Message message);

        /* JADX INFO: renamed from: e */
        void mo20183e(Message message);

        /* JADX INFO: renamed from: f */
        void mo20184f(Message message);

        /* JADX INFO: renamed from: g */
        void mo20185g(Message message);

        /* JADX INFO: renamed from: h */
        void mo20186h(Message message);

        /* JADX INFO: renamed from: i */
        void mo20187i(Message message);
    }

    private BNRouteGuider() {
        this.mGuidanceControl = null;
        HandlerC4559a handlerC4559a = new HandlerC4559a("RG");
        this.mMsgHandler = handlerC4559a;
        this.mRGInfoListeners = new Vector<>(0);
        this.mRGInfoAdapterMap = new HashMap();
        this.mSubStatusListeners = new Vector<>(0);
        this.mNaviListeners = new ArrayList();
        this.mGpsHandler = new HandlerC4560b(this, "RG-2");
        this.mViaListRemainInfo = new Bundle();
        if (this.mGuidanceControl == null) {
            this.mGuidanceControl = JNIGuidanceControl.getInstance();
        }
        C7439b.m39156a(handlerC4559a);
    }

    public static void destory() {
        if (mInstance != null) {
            synchronized (BNRouteGuider.class) {
                try {
                    if (mInstance != null) {
                        mInstance.dispose();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        mInstance = null;
    }

    private void dispose() {
        this.mGuidanceControl = null;
        C7439b.m39159b(this.mMsgHandler);
    }

    private String generateToStr(float f10) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("gpsBias", f10);
            return jSONObject.toString();
        } catch (JSONException e10) {
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
            if (!enumC7268i.m38120d()) {
                return "";
            }
            enumC7268i.m38108a("triggerStartLocationData generate json exception!", e10);
            return "";
        }
    }

    public static BNRouteGuider getInstance() {
        if (mInstance == null) {
            synchronized (BNRouteGuider.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new BNRouteGuider();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return mInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyNaviStatusChange(Message message) {
        InterfaceC4567f interfaceC4567f = this.mRGSubStatusListener;
        int i10 = message.arg1;
        if (i10 != 12) {
            switch (i10) {
                case 1:
                    if (interfaceC4567f != null) {
                        interfaceC4567f.mo20300d(message);
                    }
                    int i11 = 0;
                    while (i11 < this.mSubStatusListeners.size()) {
                        InterfaceC4561c interfaceC4561c = this.mSubStatusListeners.get(i11);
                        if (interfaceC4561c == null) {
                            this.mSubStatusListeners.remove(i11);
                        } else {
                            interfaceC4561c.mo20182d(message);
                            i11++;
                        }
                    }
                    break;
                case 2:
                    if (interfaceC4567f != null) {
                        interfaceC4567f.mo20304h(message);
                    }
                    int i12 = 0;
                    while (i12 < this.mSubStatusListeners.size()) {
                        InterfaceC4561c interfaceC4561c2 = this.mSubStatusListeners.get(i12);
                        if (interfaceC4561c2 == null) {
                            this.mSubStatusListeners.remove(i12);
                        } else {
                            interfaceC4561c2.mo20186h(message);
                            i12++;
                        }
                    }
                    break;
                case 3:
                    if (interfaceC4567f != null) {
                        interfaceC4567f.mo20298b(message);
                    }
                    int i13 = 0;
                    while (i13 < this.mSubStatusListeners.size()) {
                        InterfaceC4561c interfaceC4561c3 = this.mSubStatusListeners.get(i13);
                        if (interfaceC4561c3 == null) {
                            this.mSubStatusListeners.remove(i13);
                        } else {
                            interfaceC4561c3.mo20180b(message);
                            i13++;
                        }
                    }
                    break;
                case 4:
                    if (interfaceC4567f != null) {
                        interfaceC4567f.mo20301e(message);
                    }
                    int i14 = 0;
                    while (i14 < this.mSubStatusListeners.size()) {
                        InterfaceC4561c interfaceC4561c4 = this.mSubStatusListeners.get(i14);
                        if (interfaceC4561c4 == null) {
                            this.mSubStatusListeners.remove(i14);
                        } else {
                            interfaceC4561c4.mo20183e(message);
                            i14++;
                        }
                    }
                    break;
                case 5:
                    if (interfaceC4567f != null) {
                        interfaceC4567f.mo20299c(message);
                    }
                    int i15 = 0;
                    while (i15 < this.mSubStatusListeners.size()) {
                        InterfaceC4561c interfaceC4561c5 = this.mSubStatusListeners.get(i15);
                        if (interfaceC4561c5 == null) {
                            this.mSubStatusListeners.remove(i15);
                        } else {
                            interfaceC4561c5.mo20181c(message);
                            i15++;
                        }
                    }
                    break;
                case 6:
                    EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
                    if (enumC7268i.m38111a()) {
                        enumC7268i.m38104a("From enginee: receive end guide command:msg.what = " + message.what + ", nMsgType=" + i10);
                    }
                    JNITrajectoryControl.sInstance.clearSdkId();
                    if (interfaceC4567f != null) {
                        interfaceC4567f.mo20297a(message);
                    }
                    int i16 = 0;
                    while (i16 < this.mSubStatusListeners.size()) {
                        InterfaceC4561c interfaceC4561c6 = this.mSubStatusListeners.get(i16);
                        if (interfaceC4561c6 == null) {
                            this.mSubStatusListeners.remove(i16);
                        } else {
                            interfaceC4561c6.mo20179a(message);
                            i16++;
                        }
                    }
                    break;
            }
        } else {
            if (interfaceC4567f != null) {
                interfaceC4567f.mo20302f(message);
            }
            int i17 = 0;
            while (i17 < this.mSubStatusListeners.size()) {
                InterfaceC4561c interfaceC4561c7 = this.mSubStatusListeners.get(i17);
                if (interfaceC4561c7 == null) {
                    this.mSubStatusListeners.remove(i17);
                } else {
                    interfaceC4561c7.mo20184f(message);
                    i17++;
                }
            }
        }
        if (interfaceC4567f != null) {
            interfaceC4567f.mo20305i(message);
        }
        for (int i18 = 0; i18 < this.mSubStatusListeners.size(); i18++) {
            InterfaceC4561c interfaceC4561c8 = this.mSubStatusListeners.get(i18);
            if (interfaceC4561c8 != null) {
                interfaceC4561c8.mo20187i(message);
            }
        }
        InterfaceC5234b interfaceC5234b = this.mNaviSubStatus;
        if (interfaceC5234b != null) {
            interfaceC5234b.mo24812b(message);
        }
    }

    private void startNaviLocate() {
        EnumC7268i.ROUTE_GUIDE.m38122e(TAG, "startNaviLocate");
        this.mGpsHandler.sendEmptyMessage(0);
    }

    private void stopNaviLocate() {
        EnumC7268i.ROUTE_GUIDE.m38122e(TAG, "stopNaviLocate");
        this.mGpsHandler.sendEmptyMessage(1);
    }

    public void EnableRoadCondition(boolean z10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return;
        }
        this.mGuidanceControl.enableRoadCondition(z10);
    }

    public double GetCarRotateAngle() {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return -1.0d;
        }
        return this.mGuidanceControl.getCarRotateAngle();
    }

    public ArrayList<Bundle> GetTruckRouteUgcInfo() {
        if (this.mGuidanceControl != null && C5098a.m23421a()) {
            try {
                return this.mGuidanceControl.getTruckRouteUgcInfo();
            } catch (OutOfMemoryError unused) {
            }
        }
        return null;
    }

    public boolean SetCruiseSetting(Bundle bundle) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("SetCruiseSetting() --> bundle=" + bundle.toString());
        }
        return this.mGuidanceControl.setCruiseSetting(bundle);
    }

    @Deprecated
    public void SetOtherCameraSpeak(boolean z10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return;
        }
        this.mGuidanceControl.setOtherCameraSpeak(z10);
    }

    @Deprecated
    public void SetOverspeedSpeak(boolean z10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return;
        }
        this.mGuidanceControl.setOverspeedSpeak(z10);
    }

    @Deprecated
    public void SetStraightSpeak(boolean z10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return;
        }
        this.mGuidanceControl.setStraightSpeak(z10);
    }

    public void SetTrackData(Bundle bundle) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return;
        }
        this.mGuidanceControl.setTrackData(bundle);
    }

    public void UpdateSensor(double d10, double d11, double d12, double d13, double d14, double d15) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return;
        }
        this.mGuidanceControl.updateSensor(d10, d11, d12, d13, d14, d15);
    }

    public void addNaviListener(InterfaceC5241d interfaceC5241d) {
        if (interfaceC5241d == null || this.mNaviListeners.contains(interfaceC5241d)) {
            return;
        }
        this.mNaviListeners.add(interfaceC5241d);
    }

    public void addRGInfoListeners(InterfaceC4566e interfaceC4566e) {
        if (interfaceC4566e == null || this.mRGInfoAdapterMap.containsKey(interfaceC4566e)) {
            return;
        }
        C4565d c4565d = new C4565d(interfaceC4566e);
        this.mRGInfoAdapterMap.put(interfaceC4566e, c4565d);
        this.mRGInfoListeners.add(c4565d);
    }

    public void addRGSubStatusListener(InterfaceC4561c interfaceC4561c) {
        if (interfaceC4561c == null) {
            return;
        }
        this.mSubStatusListeners.add(interfaceC4561c);
    }

    public int calcOtherRoute(String str, int i10, int i11, int i12, int i13, String str2, Bundle bundle) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return -1;
        }
        if (str == null) {
            str = "";
        }
        String str3 = str;
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "calcOtherRoute placeName: " + str2);
        }
        int iCalcOtherRouteNew = this.mGuidanceControl.calcOtherRouteNew(str3, i10, i11, i12, i13, str2, bundle);
        this.mOtherRequestId = iCalcOtherRouteNew;
        return iCalcOtherRouteNew;
    }

    public boolean cancelOffline2OnlineRoute() {
        if (LogUtil.LOGGABLE) {
            EnumC7268i.ROUTE_GUIDE.m38122e(TAG, "cancelOffline2OnlineRoute --> mGuidanceControl = " + this.mGuidanceControl);
        }
        if (this.mGuidanceControl != null && C5098a.m23421a()) {
            try {
                return this.mGuidanceControl.cancelCalcRoute(this.mOtherRequestId, false, 1);
            } catch (Throwable th2) {
                if (LogUtil.LOGGABLE) {
                    EnumC7268i.ROUTE_GUIDE.m38122e(TAG, "cancelOffline2OnlineRoute --> e = " + th2);
                }
            }
        }
        return false;
    }

    public boolean cancelOtherRoute() {
        if (LogUtil.LOGGABLE) {
            EnumC7268i.ROUTE_GUIDE.m38122e(TAG, "cancelOtherRoute --> mGuidanceControl = " + this.mGuidanceControl);
        }
        if (this.mGuidanceControl != null && C5098a.m23421a()) {
            try {
                return this.mGuidanceControl.cancelCalcRoute(this.mOtherRequestId, false, 0);
            } catch (Throwable th2) {
                if (LogUtil.LOGGABLE) {
                    EnumC7268i.ROUTE_GUIDE.m38122e(TAG, "cancelOtherRoute --> e = " + th2);
                }
            }
        }
        return false;
    }

    public boolean checkUgcEvent(String str, Bundle bundle) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.checkUgcEvent(str, bundle);
    }

    public int convertToMapRouteIndex(int i10) {
        int offsetRouteIndex = JNIGuidanceControl.getInstance().getOffsetRouteIndex(i10, true);
        int i11 = offsetRouteIndex >= 0 ? offsetRouteIndex : i10;
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("convertToMapRouteIndex() --> tabIndex = " + i10 + ", tempIndex = " + offsetRouteIndex + ", mapRouteIndex = " + i11);
        }
        return i11;
    }

    public int convertToTabIndex(int i10) {
        int offsetRouteIndex = JNIGuidanceControl.getInstance().getOffsetRouteIndex(i10, false);
        int i11 = offsetRouteIndex >= 0 ? offsetRouteIndex : i10;
        if (LogUtil.LOGGABLE) {
            EnumC7268i.ROUTE_GUIDE.m38122e(TAG, "convertToTabIndex() --> mapRouteIndex = " + i10 + ", tempIndex = " + offsetRouteIndex + ", tabIndex = " + i11);
        }
        return i11;
    }

    public void enableExpandmapDownload(boolean z10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return;
        }
        this.mGuidanceControl.enableExpandmapDownload(z10);
    }

    public int getACEABTag() {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return 0;
        }
        return this.mGuidanceControl.getACEABTag();
    }

    public boolean getActivityMode(int i10) {
        JNIGuidanceControl jNIGuidanceControl = this.mGuidanceControl;
        boolean activityMode = jNIGuidanceControl != null ? jNIGuidanceControl.getActivityMode(i10) : false;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "getActivityMode: " + i10 + ", isEnable: " + activityMode);
        }
        return activityMode;
    }

    public int getAddDist() {
        Bundle bundle = new Bundle();
        getVehicleInfo(bundle);
        return bundle.getInt("vehicle_angle_add_dist");
    }

    public Bundle getAssistRemainDist() {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return null;
        }
        Bundle bundle = new Bundle();
        this.mGuidanceControl.getAssistRemainDist(bundle);
        return bundle;
    }

    public boolean getAttentionResult(int i10, Bundle bundle) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        boolean attentionResult = this.mGuidanceControl.getAttentionResult(i10, bundle);
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("getAttentionResult() --> reqId=" + i10 + ",bundleOut = " + bundle);
        }
        return attentionResult;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    public boolean getCarInfoForAnim(GeoPoint geoPoint, double[] dArr) {
        if (LogUtil.LOGGABLE) {
            EnumC7268i.ROUTE_GUIDE.m38122e(TAG, "getCarInfoForAnim --> carGeoPt = " + geoPoint + ", angle =" + Arrays.toString(dArr) + ", mGuidanceControl = " + this.mGuidanceControl);
        }
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        double[] dArr2 = {0.0d, 0.0d, 0.0d};
        if (this.mGuidanceControl.getCarInfoForAnimation(dArr2)) {
            double d10 = dArr2[0];
            if (d10 == 0.0d || dArr2[1] == 0.0d) {
                EnumC7268i.ROUTE_GUIDE.m38122e(TAG, "getCarInfoForAnimation ret false");
                geoPoint.setLongitudeE6(0);
                geoPoint.setLatitudeE6(0);
            } else {
                geoPoint.setLongitudeE6((int) d10);
                geoPoint.setLatitudeE6((int) dArr2[1]);
            }
        } else {
            EnumC7268i.ROUTE_GUIDE.m38122e(TAG, "getCarInfoForAnimation ret false");
            geoPoint.setLongitudeE6(0);
            geoPoint.setLatitudeE6(0);
        }
        dArr[0] = dArr2[2];
        return geoPoint.isValid();
    }

    public boolean getCarPoint(int[] iArr, int[] iArr2) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.getCarPoint(iArr, iArr2);
    }

    public float getCarProgress() {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return -1.0f;
        }
        return this.mGuidanceControl.getCarProgress();
    }

    public List<Bundle> getCityPavementUgc() {
        if (this.mGuidanceControl != null && C5098a.m23421a()) {
            try {
                return this.mGuidanceControl.getCityPavementUgc();
            } catch (OutOfMemoryError unused) {
            }
        }
        return null;
    }

    public String getCurRoadConditionText() {
        JNIGuidanceControl jNIGuidanceControl = this.mGuidanceControl;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.getCurRoadConditionText();
        }
        return null;
    }

    public boolean getCurRoadName(Bundle bundle) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.getCurRoadName(bundle);
    }

    public long getCurrentRouteDrvieDistance() {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return -1L;
        }
        return this.mGuidanceControl.getCurrentRouteDrvieDistance();
    }

    public int getCurrentRouteGPCnt() {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return -1;
        }
        return this.mGuidanceControl.getCurrentRouteGPCnt();
    }

    public List<Bundle> getDemonstrationAreaInfo() {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return null;
        }
        return this.mGuidanceControl.getDemonstrationAreaInfo();
    }

    public Bundle getDestRecommendInfo() {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return null;
        }
        Bundle bundle = new Bundle();
        this.mGuidanceControl.getDestRecommendPoi(bundle);
        return bundle;
    }

    public boolean getDestStreetViewInfo(Bundle bundle) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.getDestStreetViewInfo(bundle);
    }

    public boolean getDirectBoardInfo(Bundle bundle) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.getDirectBoardInfo(bundle);
    }

    public boolean getEndPageReportResult(Bundle bundle) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.getEndPageReportResult(bundle);
    }

    public boolean getExitDirectionBoardInfo(Bundle bundle) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.getExitDirectionBoardInfo(bundle);
    }

    public boolean getExitFastway(Bundle bundle) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.getExitFastway(bundle);
    }

    public boolean getGuideEndReportResult(Bundle bundle) {
        JNIGuidanceControl jNIGuidanceControl = this.mGuidanceControl;
        if (jNIGuidanceControl == null) {
            return false;
        }
        return jNIGuidanceControl.getGuideEndReportResult(bundle);
    }

    public boolean getHUDData(Bundle bundle) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.getHUDData(bundle);
    }

    public boolean getHdLaneDataInfo(Bundle bundle) {
        JNIGuidanceControl jNIGuidanceControl;
        if (bundle == null || (jNIGuidanceControl = this.mGuidanceControl) == null) {
            return false;
        }
        return jNIGuidanceControl.getHdLaneDataInfo(bundle);
    }

    public boolean getHdMapData(Bundle bundle) {
        JNIGuidanceControl jNIGuidanceControl = this.mGuidanceControl;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.getHdMapData(bundle);
        }
        return false;
    }

    public boolean getHighWayInfo(Bundle bundle) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.getHighWayInfo(bundle);
    }

    public boolean getInHighWay(Bundle bundle) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.getInHighWay(bundle);
    }

    public boolean getIsCrossRoadGreenWave() {
        JNIGuidanceControl jNIGuidanceControl = this.mGuidanceControl;
        boolean isCrossRoadGreenWave = jNIGuidanceControl != null ? jNIGuidanceControl.getIsCrossRoadGreenWave() : false;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "getIsCrossRoadGreenWave: " + isCrossRoadGreenWave);
        }
        return isCrossRoadGreenWave;
    }

    public C6946q getLaneInfo() {
        if (this.mGuidanceControl == null) {
            return null;
        }
        RGLaneInfoModel rGLaneInfoModel = new RGLaneInfoModel();
        rGLaneInfoModel.cloneData(this.mGuidanceControl.getLaneInfo(rGLaneInfoModel));
        return C6946q.f33757l.m36760a(rGLaneInfoModel);
    }

    public String getLastTtsSpeech() {
        JNIGuidanceControl jNIGuidanceControl = this.mGuidanceControl;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.getLastGuideBroadcast();
        }
        return null;
    }

    public List<Bundle> getLeftRoadEventForYaw() {
        if (this.mGuidanceControl != null && C5098a.m23421a()) {
            try {
                return this.mGuidanceControl.getLeftRoadEventForYaw();
            } catch (OutOfMemoryError unused) {
            }
        }
        return null;
    }

    public int getLocateMode() {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return -1;
        }
        return this.mGuidanceControl.getLocateMode();
    }

    public Object getNaviListenerMessage(int i10, int i11, int i12, Object obj) {
        int[] iArrMo24815a;
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("getNaviListenerMessage messageCode = ");
            sb2.append(i10);
            sb2.append(" object1 = ");
            sb2.append(obj != null ? obj : "null");
            enumC7268i.m38121e(sb2.toString());
        }
        Collection<InterfaceC5241d> collection = this.mNaviListeners;
        if (collection != null && collection.size() != 0) {
            for (InterfaceC5241d interfaceC5241d : this.mNaviListeners) {
                if (interfaceC5241d != null && (iArrMo24815a = interfaceC5241d.mo24815a()) != null && iArrMo24815a.length > 0) {
                    for (int i13 : iArrMo24815a) {
                        if (i13 == i10) {
                            return interfaceC5241d.mo24816b(new C5244c(i10, i11, i12, obj));
                        }
                    }
                }
            }
        }
        return null;
    }

    public boolean getNaviResultFeedbackData(Bundle bundle) {
        JNIGuidanceControl jNIGuidanceControl = this.mGuidanceControl;
        if (jNIGuidanceControl == null || bundle == null) {
            return false;
        }
        return jNIGuidanceControl.getNaviResultFeedbackData(bundle);
    }

    public String getNextManeuverSpeech() {
        JNIGuidanceControl jNIGuidanceControl = this.mGuidanceControl;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.getNextTurnPoint();
        }
        return null;
    }

    public int getOtherRequestId() {
        return this.mOtherRequestId;
    }

    public int getRREventType(String str, int i10) {
        if (this.mGuidanceControl == null) {
            return -1;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("road_no", i10);
        if (this.mGuidanceControl.checkUgcEvent(str, bundle)) {
            return bundle.getInt("eventType");
        }
        return -1;
    }

    public byte[] getRasterExpandMapImage(String str, int i10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return null;
        }
        return this.mGuidanceControl.getRasterExpandMapImage(str, i10);
    }

    public boolean getRasterExpandMapInfo(Bundle bundle) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.getRasterExpandMapInfo(bundle);
    }

    public int getRemainDist() {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return 0;
        }
        Bundle bundle = new Bundle();
        this.mGuidanceControl.getRemainRouteInfo(bundle);
        return bundle.getInt("remainDis");
    }

    public boolean getRoadConditionAndJamInfo(Bundle bundle) {
        if (this.mGuidanceControl != null && C5098a.m23421a()) {
            try {
                return this.mGuidanceControl.getRoadConditionAndJamInfo(bundle);
            } catch (Error e10) {
                EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
                if (enumC7268i.m38117c()) {
                    enumC7268i.m38115c("getRoadConditionAndJamInfo error:" + e10.getMessage());
                }
            }
        }
        return false;
    }

    public Bundle getRoadConditionText4LightGuide() {
        Bundle bundle = new Bundle();
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return null;
        }
        this.mGuidanceControl.getRoadConditionText4LightGuide(bundle);
        return bundle;
    }

    public boolean getRouteDrivingInfo(Bundle bundle) {
        JNIGuidanceControl jNIGuidanceControl;
        if (bundle == null || (jNIGuidanceControl = this.mGuidanceControl) == null) {
            return false;
        }
        return jNIGuidanceControl.getCurrentRouteDriveData(bundle);
    }

    public ArrayList<Bundle> getRouteGuideInfo(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("getRouteGuideInfo routeIndex:" + i10);
        }
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return null;
        }
        return this.mGuidanceControl.getRouteGuideInfo(i10);
    }

    public boolean getRouteInfoInUniform(int i10, int i11, Bundle bundle) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.getRouteInfoInUniform(i10, i11, bundle);
    }

    public boolean getSimpleMapInfo(Bundle bundle) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.getSimpleMapInfo(bundle);
    }

    public String getTruckSDKYawStamp() {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return null;
        }
        String truckSDKYawStamp = this.mGuidanceControl.getTruckSDKYawStamp();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "getTruckSDKYawStamp() --> stamp=" + truckSDKYawStamp);
        }
        return truckSDKYawStamp;
    }

    public String getTunnelDataForVdr(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("getTunnelDataForVdr roadType:" + i10);
        }
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return null;
        }
        return this.mGuidanceControl.getTunnelDataForVdr(i10);
    }

    public boolean getUgcInfoById(long j10, Bundle bundle) {
        JNIGuidanceControl jNIGuidanceControl = this.mGuidanceControl;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.getUgcInfoById(j10, bundle);
        }
        return false;
    }

    public boolean getVectorExpandMapInfo(Bundle bundle) {
        if (this.mGuidanceControl != null && C5098a.m23421a()) {
            try {
                return this.mGuidanceControl.getVectorExpandMapInfo(bundle);
            } catch (OutOfMemoryError unused) {
            }
        }
        return false;
    }

    public boolean getVehicleInfo(Bundle bundle) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.getVehicleInfo(bundle);
    }

    public boolean getViaListRemainInfo(Bundle bundle) {
        bundle.putAll(this.mViaListRemainInfo);
        return true;
    }

    public boolean hasTriggerStartLocationData() {
        return this.hasTriggerStartLocationData;
    }

    public boolean isBrowseStatus() {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.isBrowseStatus();
    }

    public boolean isCurDriveRouteOnline() {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        boolean zIsCurDriveRouteOnline = this.mGuidanceControl.isCurDriveRouteOnline();
        if (LogUtil.LOGGABLE) {
            EnumC7268i.ROUTE_GUIDE.m38122e(TAG, "isCurDriveRouteOnline --> isCurDriveRouteOnline = " + zIsCurDriveRouteOnline);
        }
        return zIsCurDriveRouteOnline;
    }

    public boolean isDestHitWanDa(boolean z10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.isDestHitWanDa(z10);
    }

    public boolean isNavigating() {
        return this.mbIsNavigating;
    }

    public boolean isOpenHdLaneMapMode() {
        return this.isOpenHdLaneMapMode;
    }

    public boolean makeParkingSpeak(String str, int i10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.makeParkingSpeak(str, i10);
    }

    public void messageCallback(int i10, int i11, int i12, Object obj, Object obj2) {
        int[] iArrMo24815a;
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("NaviListener callback messageCode ");
            sb2.append(i10);
            sb2.append(" object1 = ");
            sb2.append(obj != null ? obj : "null");
            sb2.append(" object2 = ");
            sb2.append(obj2 != null ? obj2 : "null");
            enumC7268i.m38121e(sb2.toString());
        }
        Collection<InterfaceC5241d> collection = this.mNaviListeners;
        if (collection == null || collection.size() == 0) {
            return;
        }
        for (InterfaceC5241d interfaceC5241d : this.mNaviListeners) {
            if (interfaceC5241d != null && (iArrMo24815a = interfaceC5241d.mo24815a()) != null && iArrMo24815a.length > 0) {
                for (int i13 : iArrMo24815a) {
                    if (i13 == i10) {
                        interfaceC5241d.mo24814a(new C5244c(i10, i11, i12, obj, obj2));
                        break;
                    }
                }
            }
        }
    }

    public int naviSwitchingCalcRoute(int i10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return 0;
        }
        EnumC7268i.ROUTE_GUIDE.m38122e("RouteGuide", "naviSwitchingCalcRoute() type=" + i10);
        return this.mGuidanceControl.naviSwitchingCalcRoute(i10);
    }

    public boolean notifyEndRouteGuide() {
        JNIGuidanceControl jNIGuidanceControl = this.mGuidanceControl;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.setUserCarNaviStatus(false);
        }
        return false;
    }

    public boolean notifyStartRouteGuide() {
        JNIGuidanceControl jNIGuidanceControl = this.mGuidanceControl;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.setUserCarNaviStatus(true);
        }
        return false;
    }

    public boolean onlineChangeRoute(int i10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.onlineChangeRoute(i10);
    }

    public boolean pauseRouteGuide() {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.pauseRouteGuide();
    }

    public boolean payAttentionRoute(boolean z10, String str, int i10) {
        String strM20973K = C4666b.m20973K();
        Bundle bundle = new Bundle();
        if (LogUtil.LOGGABLE) {
            EnumC7268i.ROUTE_GUIDE.m38122e(TAG, "payAttentionRoute,baiduId:" + strM20973K + ",uniqueId:" + str + ",routeIndex:" + i10 + ",payAttention:" + z10);
        }
        bundle.putString("baiduId", strM20973K);
        bundle.putInt("routeIndex", i10);
        bundle.putString("uniqueId", str);
        return setInfoInUniform(4, z10 ? 1 : 2, bundle);
    }

    public boolean praiseNavTrajectory(String str, boolean z10) {
        String strM20973K = C4666b.m20973K();
        Bundle bundle = new Bundle();
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        bundle.putString("uuid", str);
        if (!TextUtils.isEmpty(strM20973K)) {
            bundle.putString("baiduId", strM20973K);
        }
        return setInfoInUniform(3, z10 ? 1 : 2, bundle);
    }

    public boolean refreshRoute(int i10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.refreshRoute(i10);
    }

    public boolean refreshViaListRemainInfo() {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.getViaListRemainInfo(this.mViaListRemainInfo);
    }

    public void removeNaviListener(InterfaceC5241d interfaceC5241d) {
        if (interfaceC5241d != null) {
            this.mNaviListeners.remove(interfaceC5241d);
        }
    }

    public void removeRGInfoListeners(InterfaceC4566e interfaceC4566e) {
        C4565d c4565d;
        if (interfaceC4566e == null || !this.mRGInfoAdapterMap.containsKey(interfaceC4566e) || (c4565d = this.mRGInfoAdapterMap.get(interfaceC4566e)) == null) {
            return;
        }
        this.mRGInfoListeners.remove(c4565d);
        this.mRGInfoAdapterMap.remove(interfaceC4566e);
    }

    public void removeRGSubStatusListener(InterfaceC4561c interfaceC4561c) {
        if (interfaceC4561c == null) {
            return;
        }
        this.mSubStatusListeners.remove(interfaceC4561c);
    }

    public boolean removeRoute(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38127g("removeRoute --> mGuidanceControl = " + this.mGuidanceControl + ", type = " + i10 + ", calcRouteId = " + i11);
            enumC7268i.m38125f("removeRoute!");
        }
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        C7411b.m39083r().m39089b("4.0.15.2");
        return this.mGuidanceControl.removeRoute(i10, i11);
    }

    public void resetTriggerStartLocationData() {
        this.hasTriggerStartLocationData = false;
    }

    public boolean resumeRouteGuide() {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.resumeRouteGuide();
    }

    public boolean setActivityMode(int i10, boolean z10) {
        JNIGuidanceControl jNIGuidanceControl = this.mGuidanceControl;
        boolean activityMode = jNIGuidanceControl != null ? jNIGuidanceControl.setActivityMode(i10, z10) : false;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "setActivityMode: " + i10 + ", isEnable: " + z10 + ", ret: " + activityMode);
        }
        return activityMode;
    }

    public void setBlueToothStatus(boolean z10, int i10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return;
        }
        if (LogUtil.LOGGABLE) {
            EnumC7268i.ROUTE_GUIDE.m38122e(TAG, "isConnected:" + z10 + ",sampleLevel:" + i10);
        }
        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
        if (voiceInterfaceImplProxyM21165o != null) {
            voiceInterfaceImplProxyM21165o.setBlueToothStatus(z10, i10);
        }
    }

    public boolean setBrowseStatus(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38127g("setBrowseStatus " + z10);
        }
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.setBrowseStatus(z10);
    }

    public boolean setCommonRoadHDLaneBoardEnabled(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "setCommonRoadHDLaneBoardEnabled: " + z10);
        }
        JNIGuidanceControl jNIGuidanceControl = this.mGuidanceControl;
        return jNIGuidanceControl != null && jNIGuidanceControl.setCommonRoadHDLaneBoardEnabled(z10);
    }

    public boolean setCommonRoadHDLaneMapMode(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "setCommonRoadHDLaneMapMode: " + z10);
        }
        JNIGuidanceControl jNIGuidanceControl = this.mGuidanceControl;
        return jNIGuidanceControl != null && jNIGuidanceControl.setCommonRoadHDLaneMapMode(z10);
    }

    public boolean setCommuteVoiceMode(int i10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        if (LogUtil.LOGGABLE) {
            EnumC7268i.ROUTE_GUIDE.m38122e(TAG, "setCommuteVoiceMode,flag:" + i10 + ",hexStr:" + Integer.toHexString(i10));
        }
        this.mGuidanceControl.setCommuteVoiceMode(i10);
        return true;
    }

    public boolean setElecCameraSpeak(boolean z10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        this.mGuidanceControl.setElecCameraSpeak(z10);
        return true;
    }

    public boolean setExpandHideType(int i10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        boolean expandMapHideType = this.mGuidanceControl.setExpandMapHideType(i10);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "setExpandHideType() --> hideType=" + i10);
        }
        return expandMapHideType;
    }

    public boolean setExpandMapStatics(boolean z10, int i10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        boolean expandMapStatics = this.mGuidanceControl.setExpandMapStatics(z10, i10);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "setExpandMapStatics() --> show=" + z10 + ", statisitcsType=" + i10 + ", succeed = " + expandMapStatics);
        }
        return expandMapStatics;
    }

    public void setFullViewState(boolean z10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "SetFullViewState: " + z10);
        }
        this.mGuidanceControl.setFullViewState(z10);
    }

    public void setGpsStatusListener(InterfaceC4564c interfaceC4564c) {
        this.mGpsStatusListener = interfaceC4564c;
    }

    public boolean setGpsTrackFile(String str) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.setGpsTrackFile(str);
    }

    public void setGuideEndType(int i10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return;
        }
        this.mGuidanceControl.setGuideEndType(i10);
    }

    public void setHUDEnabled(boolean z10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return;
        }
        this.mGuidanceControl.sethudenabled(z10);
    }

    public boolean setHdLaneMapMode(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "setHdLaneMapMode: " + z10);
        }
        this.isOpenHdLaneMapMode = z10;
        JNIGuidanceControl jNIGuidanceControl = this.mGuidanceControl;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.setHdLaneMapMode(z10);
        }
        return false;
    }

    public boolean setHdLaneMapScreenMode(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "setHdLaneMapScreenMode: " + i10);
        }
        JNIGuidanceControl jNIGuidanceControl = this.mGuidanceControl;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.setHdLaneMapScreenMode(i10);
        }
        return false;
    }

    public boolean setInfoInUniform(int i10, int i11, Bundle bundle) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.setInfoInUniform(i10, i11, bundle);
    }

    public void setJMode(boolean z10, boolean z11, int i10, String str) {
        EnumC7268i.PRO_NAV.m38105a(TAG, "setJMode jNav = " + z10 + " supportJ = " + z11 + " style = " + i10 + " call = " + str);
        JNIGuidanceControl jNIGuidanceControl = this.mGuidanceControl;
        if (jNIGuidanceControl != null) {
            jNIGuidanceControl.setJMode(z10, z11, i10, str);
        }
    }

    public boolean setLightMossPreferMode(int i10) {
        JNIGuidanceControl jNIGuidanceControl = this.mGuidanceControl;
        boolean lightMossPreferMode = jNIGuidanceControl != null ? jNIGuidanceControl.setLightMossPreferMode(i10) : false;
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("setLightMossPreferMode --> mode=" + i10 + ",ret:" + lightMossPreferMode);
        }
        return lightMossPreferMode;
    }

    public boolean setLocateMode(int i10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.setLocateMode(i10);
    }

    public void setMessageDispatcher(InterfaceC5258b interfaceC5258b) {
        this.mMessageDispatcher = interfaceC5258b;
    }

    public boolean setNaviMode(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38104a("setNaviMode --> naviMode = " + i10 + ", subNaviMode = " + i11);
        }
        JNIGuidanceControl jNIGuidanceControl = this.mGuidanceControl;
        if (jNIGuidanceControl != null && jNIGuidanceControl.setNaviMode(i10, i11)) {
            RouteGuideParams.setRouteGuideMode(i10);
            return true;
        }
        if (!enumC7268i.m38111a()) {
            return false;
        }
        enumC7268i.m38104a("setNaviMode Fail");
        return false;
    }

    public void setOnRGInfoListener(InterfaceC4569h interfaceC4569h) {
        this.mRGInfoLister = interfaceC4569h;
    }

    public void setRGNaviSubStatus(InterfaceC5234b interfaceC5234b) {
        this.mNaviSubStatus = interfaceC5234b;
    }

    public void setRGSubStatusListener(InterfaceC4567f interfaceC4567f) {
        this.mRGSubStatusListener = interfaceC4567f;
    }

    public boolean setRasterExpandMapInfoStatus(int i10, int i11) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.setRasterExpandMapInfoStatus(i10, i11);
    }

    public boolean setRoadConditionSpeak(boolean z10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        this.mGuidanceControl.setRoadConditionSpeak(z10);
        return true;
    }

    public boolean setRotateMode(int i10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.setRotateMode(i10);
    }

    public void setRouteDemoSpeed(int i10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return;
        }
        this.mGuidanceControl.setRouteDemoSpeed(i10);
    }

    @Deprecated
    public void setRouteGuideInfoListener(InterfaceC4566e interfaceC4566e) {
        this.mRGInfoLister = new C4565d(interfaceC4566e);
    }

    public boolean setSaftyDriveSpeak(boolean z10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        this.mGuidanceControl.setSaftyDriveSpeak(z10);
        return true;
    }

    public boolean setSpeedCameraSpeak(boolean z10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        this.mGuidanceControl.setSpeedCameraSpeak(z10);
        return true;
    }

    public boolean setStraightDirectSpeak(boolean z10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        this.mGuidanceControl.setStraightDirectSpeak(z10);
        return true;
    }

    public boolean setUserChooseRouteBit(int i10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.setUserChooseRouteBit(i10);
    }

    public boolean setUserMapScale(int i10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.setUserMapScale(i10);
    }

    public boolean setViewSegmentStatus(boolean z10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.setViewSegmentStatus(z10);
    }

    public void setVoiceMode(int i10, long j10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return;
        }
        if (LogUtil.LOGGABLE) {
            EnumC7268i.ROUTE_GUIDE.m38122e(TAG, "setVoiceMode custom diyModeValue :" + j10 + ", " + i10);
        }
        this.mGuidanceControl.setVoiceMode(i10, j10);
    }

    public boolean startRouteCruise() {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.startRouteCruise();
    }

    public boolean startRouteGuide(boolean z10, int i10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        C7394g.m38980d().m38985c();
        this.mbIsNavigating = true;
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38104a("startRouteGuide:" + z10 + SystemInfoUtil.COMMA + i10);
        }
        return this.mGuidanceControl.startRouteGuide(z10, i10);
    }

    public boolean stopRouteCruise() {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.stopRouteCruise();
    }

    public boolean stopRouteGuide() {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38104a("stopRouteGuide");
        }
        this.mbIsNavigating = false;
        return this.mGuidanceControl.stopRouteGuide();
    }

    public boolean switchingToAvoidRoute(Boolean bool, int i10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.switchingToAvoidRoute(bool, i10);
    }

    public boolean triggerDataMiningPoiReq(String str) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        JNIGuidanceControl jNIGuidanceControl = this.mGuidanceControl;
        if (str == null) {
            str = "";
        }
        return jNIGuidanceControl.triggerDataMiningPoiReq(str);
    }

    public boolean triggerGPSDataChange(int i10, int i11, float f10, float f11, float f12, float f13, int i12, int i13, long j10, int i14, int i15, String str) {
        int i16;
        int i17;
        float f14;
        float f15;
        int i18;
        int i19;
        int i20;
        int i21;
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        EnumC7268i enumC7268i = EnumC7268i.GPS;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("triggerGPSDataChange longitude:");
            i16 = i10;
            sb2.append(i16);
            sb2.append(", latitude:");
            i17 = i11;
            sb2.append(i17);
            sb2.append(", speed");
            f14 = f10;
            sb2.append(f14);
            sb2.append(", accuracy:");
            f15 = f12;
            sb2.append(f15);
            sb2.append(" , locType :");
            i19 = i13;
            sb2.append(i19);
            sb2.append(", satellitesNum:");
            i18 = i12;
            sb2.append(i18);
            sb2.append(", coordinateType:");
            i20 = i14;
            sb2.append(i20);
            sb2.append(", gpsType:");
            i21 = i15;
            sb2.append(i21);
            sb2.append(", jsonData:");
            sb2.append(str);
            enumC7268i.m38121e(sb2.toString());
        } else {
            i16 = i10;
            i17 = i11;
            f14 = f10;
            f15 = f12;
            i18 = i12;
            i19 = i13;
            i20 = i14;
            i21 = i15;
        }
        return this.mGuidanceControl.triggerGPSDataChange(i16, i17, f14, f11, f15, f13, i18, i19, j10, i20, i21, str);
    }

    public boolean triggerGPSDataChangeGCJ(int i10, int i11, float f10, float f11, float f12, float f13, int i12, int i13, long j10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.triggerGPSDataChangeGCJ(i10, i11, f10, f11, f12, f13, i12, i13, j10);
    }

    public boolean triggerGPSStarInfoChange(int i10, int i11, ArrayList<Bundle> arrayList) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        EnumC7268i.ROUTE_GUIDE.m38122e("RouteGuide", "triggerRecordSensorData() starVisibleCount=" + i10 + ", starUsedCount=" + i11);
        return this.mGuidanceControl.triggerGPSStarInfoChange(i10, i11, arrayList);
    }

    public boolean triggerRecordSensorData(float f10, float f11, float f12, int i10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.triggerRecordSensorData(f10, f11, f12, i10);
    }

    public boolean triggerStartLocationData(int i10, int i11, float f10, float f11, float f12, float f13, float f14, int i12, int i13, long j10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        String strGenerateToStr = generateToStr(f14);
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "triggerStartLocationData --> jsonStr = " + strGenerateToStr);
        }
        this.hasTriggerStartLocationData = true;
        return this.mGuidanceControl.triggerStartLocationData(i10, i11, f10, f11, f12, f13, i12, i13, j10, strGenerateToStr);
    }

    public boolean triggerStartLocationDataGCJ(int i10, int i11, float f10, float f11, float f12, float f13, float f14, int i12, int i13, long j10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        String strGenerateToStr = generateToStr(f14);
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "triggerStartLocationData --> jsonStr = " + strGenerateToStr);
        }
        return this.mGuidanceControl.triggerStartLocationDataGCJ(i10, i11, f10, f11, f12, f13, i12, i13, j10, strGenerateToStr);
    }

    public void turnOffEnlargeRoadMap() {
        AbstractHandlerC7427b abstractHandlerC7427b = this.mMsgHandler;
        if (abstractHandlerC7427b != null) {
            abstractHandlerC7427b.ignore(4101);
            this.mMsgHandler.ignore(4102);
            this.mMsgHandler.ignore(4103);
            this.mMsgHandler.ignore(4109);
            this.mMsgHandler.ignore(4110);
            this.mMsgHandler.ignore(4111);
            this.mMsgHandler.ignore(4608);
            this.mMsgHandler.ignore(4609);
            this.mMsgHandler.ignore(4610);
            this.mMsgHandler.ignore(4179);
            this.mMsgHandler.ignore(4180);
            this.mMsgHandler.ignore(4181);
            this.mMsgHandler.ignore(4182);
            this.mMsgHandler.ignore(Constant.RESULT_CODE_4204);
            this.mMsgHandler.ignore(4617);
            this.mMsgHandler.ignore(4618);
            this.mMsgHandler.ignore(4619);
        }
    }

    public void turnOnEnlargeRoadMap() {
        AbstractHandlerC7427b abstractHandlerC7427b = this.mMsgHandler;
        if (abstractHandlerC7427b != null) {
            abstractHandlerC7427b.observe(4101);
            this.mMsgHandler.observe(4102);
            this.mMsgHandler.observe(4103);
            this.mMsgHandler.observe(4109);
            this.mMsgHandler.observe(4110);
            this.mMsgHandler.observe(4111);
            this.mMsgHandler.observe(4608);
            this.mMsgHandler.observe(4609);
            this.mMsgHandler.observe(4610);
            this.mMsgHandler.observe(4179);
            this.mMsgHandler.observe(4180);
            this.mMsgHandler.observe(4181);
            this.mMsgHandler.observe(4182);
            this.mMsgHandler.observe(Constant.RESULT_CODE_4204);
            this.mMsgHandler.observe(4617);
            this.mMsgHandler.observe(4618);
            this.mMsgHandler.observe(4619);
        }
    }

    public void updateInstantConfigParams(boolean z10, int[] iArr, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "updateInstantConfigParams --> isCloseInstant = " + z10 + ", pstLabelDis = " + Arrays.toString(iArr) + ", lastMile = " + i10);
            enumC7268i.m38125f("updateInstantConfigParams");
        }
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return;
        }
        this.mGuidanceControl.setFuncConfigParams(z10, iArr, i10);
    }

    public boolean updateSpecVoiceText(String str, boolean z10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return false;
        }
        return this.mGuidanceControl.updateSpecVoiceText(str, z10);
    }

    public boolean zoomToFullView(Rect rect, boolean z10) {
        if (this.mGuidanceControl == null) {
            return false;
        }
        return this.mGuidanceControl.zoomToFullViewFromCurrent(rect, z10, ScreenUtil.getInstance().getWidthPixels(), ScreenUtil.getInstance().getHeightPixels());
    }

    public boolean getRouteInfoInUniform(int i10, Bundle bundle) {
        return getRouteInfoInUniform(i10, 0, bundle);
    }

    public void addRGInfoListeners(InterfaceC4569h interfaceC4569h) {
        if (interfaceC4569h == null || this.mRGInfoListeners.contains(interfaceC4569h)) {
            return;
        }
        this.mRGInfoListeners.add(interfaceC4569h);
    }

    public RGLineItem[] getLaneInfo(RGLaneInfoModel rGLaneInfoModel) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return null;
        }
        return this.mGuidanceControl.getLaneInfo(rGLaneInfoModel);
    }

    public void zoomToFullView(int i10) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return;
        }
        this.mGuidanceControl.zoomToFullView(i10);
    }

    public void removeRGInfoListeners(InterfaceC4569h interfaceC4569h) {
        if (interfaceC4569h != null) {
            this.mRGInfoListeners.remove(interfaceC4569h);
        }
    }

    public void setVoiceMode(int i10) {
        setVoiceMode(i10, 0L);
    }

    public int calcOtherRoute(int i10) {
        return calcOtherRoute(null, i10, 2, 0, 0, null, null);
    }

    public int calcOtherRoute(String str, int i10, int i11) {
        return calcOtherRoute(str, i10, i11, 0, 0, null, null);
    }

    public boolean setNaviMode(int i10) {
        return setNaviMode(i10, 0);
    }

    public int calcOtherRoute(String str, int i10, int i11, Bundle bundle) {
        return calcOtherRoute(str, i10, i11, 0, 0, null, bundle);
    }

    public int calcOtherRoute(int i10, int i11) {
        if (this.mGuidanceControl == null || !C5098a.m23421a()) {
            return -1;
        }
        int iCalcOtherRoute = this.mGuidanceControl.calcOtherRoute(i10, i11);
        this.mOtherRequestId = iCalcOtherRoute;
        return iCalcOtherRoute;
    }

    public boolean removeRoute(int i10) {
        return removeRoute(i10, 0);
    }

    public void messageCallback(int i10, int i11, int i12, Object obj) {
        int[] iArrMo24815a;
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("NaviListener callback messageCode ");
            sb2.append(i10);
            sb2.append(" object1 = ");
            sb2.append(obj != null ? obj : "null");
            enumC7268i.m38121e(sb2.toString());
        }
        Collection<InterfaceC5241d> collection = this.mNaviListeners;
        if (collection == null || collection.size() == 0) {
            return;
        }
        for (InterfaceC5241d interfaceC5241d : new ArrayList(this.mNaviListeners)) {
            if (interfaceC5241d != null && (iArrMo24815a = interfaceC5241d.mo24815a()) != null && iArrMo24815a.length > 0) {
                for (int i13 : iArrMo24815a) {
                    if (i13 == i10) {
                        interfaceC5241d.mo24814a(new C5244c(i10, i11, i12, obj));
                        break;
                    }
                }
            }
        }
    }
}
