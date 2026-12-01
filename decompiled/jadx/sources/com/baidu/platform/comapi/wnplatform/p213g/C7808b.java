package com.baidu.platform.comapi.wnplatform.p213g;

import android.app.Activity;
import android.os.Bundle;
import android.os.Message;
import com.baidu.bikenavi.C3594R;
import com.baidu.mapapi.PermissionUtils;
import com.baidu.mapapi.bikenavi.adapter.IBRouteGuidanceListener;
import com.baidu.mapapi.bikenavi.model.BikeSimpleMapInfo;
import com.baidu.mapapi.bikenavi.model.IBRouteIconInfo;
import com.baidu.mapapi.walknavi.adapter.IWRouteGuidanceListener;
import com.baidu.mapapi.walknavi.model.IWRouteIconInfo;
import com.baidu.mapapi.walknavi.model.RouteGuideKind;
import com.baidu.mapapi.walknavi.model.WalkSimpleMapInfo;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.platform.comapi.bikenavi.p172ui.BNavR;
import com.baidu.platform.comapi.bikenavi.setting.BWNaviConst;
import com.baidu.platform.comapi.walknavi.AbstractC7698a;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.walknavi.p199k.p201e.C7762a;
import com.baidu.platform.comapi.walknavi.p199k.p201e.C7764c;
import com.baidu.platform.comapi.wnplatform.WorkModeConfig;
import com.baidu.platform.comapi.wnplatform.p208c.InterfaceC7795a;
import com.baidu.platform.comapi.wnplatform.p209d.C7799a;
import com.baidu.platform.comapi.wnplatform.p215i.C7814d;
import com.baidu.platform.comapi.wnplatform.p215i.C7815e;
import com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a;
import com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c;
import com.baidu.platform.comapi.wnplatform.p223p.C7856g;
import com.baidu.platform.comapi.wnplatform.p223p.p224p.C7865a;
import com.baidu.platform.comjni.jninative.vibrate.IVibrateListener;
import com.baidu.platform.comjni.jninative.vibrate.VibrateHelper;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.g.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7808b extends AbstractC7698a implements InterfaceC7811a, InterfaceC7813c, InterfaceC7795a, IVibrateListener {

    /* JADX INFO: renamed from: a */
    private IWRouteGuidanceListener f38074a = null;

    /* JADX INFO: renamed from: b */
    private IBRouteGuidanceListener f38075b = null;

    /* JADX INFO: renamed from: c */
    private Activity f38076c;

    public C7808b(Activity activity) {
        this.f38076c = activity;
    }

    /* JADX INFO: renamed from: a */
    public void m42053a(IWRouteGuidanceListener iWRouteGuidanceListener) {
        this.f38074a = iWRouteGuidanceListener;
        if (iWRouteGuidanceListener != null) {
            C7699b.m41013m().m41123y().m42077a((InterfaceC7811a) this);
            C7699b.m41013m().m41123y().m42079a((InterfaceC7813c) this);
            C7699b.m41013m().m41114p().m42001a(this);
            VibrateHelper.addVibrateListener(this);
            return;
        }
        C7699b.m41013m().m41123y().m42080b((InterfaceC7811a) this);
        C7699b.m41013m().m41123y().m42082b((InterfaceC7813c) this);
        C7699b.m41013m().m41114p().m42005b(this);
        VibrateHelper.removeVibrateListener(this);
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c
    /* JADX INFO: renamed from: b */
    public void mo40264b(Message message) {
        Activity activity = this.f38076c;
        if (activity == null) {
            return;
        }
        if (this.f38075b != null) {
            if (BWNaviConst.f36419a) {
                this.f38075b.onRouteFarAway(C7865a.m42388e().getString(C3594R.string.wsdk_string_rg_faraway), C7865a.m42371a(this.f38076c, C3594R.drawable.wn_faraway_route));
                return;
            } else {
                this.f38075b.onRouteFarAway(activity.getResources().getString(C3594R.string.wsdk_string_rg_faraway), this.f38076c.getResources().getDrawable(C3594R.drawable.wn_faraway_route));
                return;
            }
        }
        if (this.f38074a != null) {
            if (BWNaviConst.f36419a) {
                this.f38074a.onRouteFarAway(C7865a.m42388e().getString(C3594R.string.wsdk_string_rg_faraway), C7865a.m42371a(this.f38076c, C3594R.drawable.wn_faraway_route));
            } else {
                this.f38074a.onRouteFarAway(activity.getResources().getString(C3594R.string.wsdk_string_rg_faraway), this.f38076c.getResources().getDrawable(C3594R.drawable.wn_faraway_route));
            }
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c
    /* JADX INFO: renamed from: c */
    public void mo40267c(Message message) {
        Activity activity = this.f38076c;
        if (activity == null) {
            return;
        }
        if (this.f38075b != null) {
            if (BWNaviConst.f36419a) {
                this.f38075b.onRoutePlanYawing(C7865a.m42388e().getString(C3594R.string.wsdk_string_rg_recalcing), C7865a.m42371a(this.f38076c, C3594R.drawable.wn_reroute));
                return;
            } else {
                this.f38075b.onRoutePlanYawing(activity.getResources().getString(C3594R.string.wsdk_string_rg_recalcing), this.f38076c.getResources().getDrawable(C3594R.drawable.wn_reroute));
                return;
            }
        }
        if (this.f38074a != null) {
            if (BWNaviConst.f36419a) {
                this.f38074a.onRoutePlanYawing(C7865a.m42388e().getString(C3594R.string.wsdk_string_rg_recalcing), C7865a.m42371a(this.f38076c, C3594R.drawable.wn_reroute));
            } else {
                this.f38074a.onRoutePlanYawing(activity.getResources().getString(C3594R.string.wsdk_string_rg_recalcing), this.f38076c.getResources().getDrawable(C3594R.drawable.wn_reroute));
            }
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p208c.InterfaceC7795a
    /* JADX INFO: renamed from: d */
    public void mo40269d(Message message) {
        Activity activity = this.f38076c;
        if (activity == null) {
            return;
        }
        IBRouteGuidanceListener iBRouteGuidanceListener = this.f38075b;
        if (iBRouteGuidanceListener != null && message.arg1 == 0) {
            if (BWNaviConst.f36419a) {
                iBRouteGuidanceListener.onGpsStatusChange(C7865a.m42388e().getString(C3594R.string.wsdk_string_rg_search_gps), C7865a.m42371a(this.f38076c, C3594R.drawable.wn_gps));
                return;
            } else {
                iBRouteGuidanceListener.onGpsStatusChange(activity.getResources().getString(C3594R.string.wsdk_string_rg_search_gps), this.f38076c.getResources().getDrawable(C3594R.drawable.wn_gps));
                return;
            }
        }
        IWRouteGuidanceListener iWRouteGuidanceListener = this.f38074a;
        if (iWRouteGuidanceListener == null || message.arg1 != 0) {
            return;
        }
        if (BWNaviConst.f36419a) {
            iWRouteGuidanceListener.onGpsStatusChange(C7865a.m42388e().getString(C3594R.string.wsdk_string_rg_search_gps), C7865a.m42371a(this.f38076c, C3594R.drawable.wn_gps));
        } else {
            iWRouteGuidanceListener.onGpsStatusChange(activity.getResources().getString(C3594R.string.wsdk_string_rg_search_gps), this.f38076c.getResources().getDrawable(C3594R.drawable.wn_gps));
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    /* JADX INFO: renamed from: e */
    public void mo16558e(Bundle bundle) {
        String strM42063b;
        int iM41672c;
        String strM41669a;
        int i10;
        if (this.f38076c == null) {
            return;
        }
        C7799a.m42019c("OuterWalkGuideInfo", "OutWalkGuide mIBRouteGuidanceListener:" + this.f38075b);
        int i11 = bundle.getInt("simpleUpdateType");
        C7799a.m42019c("OuterWalkGuideInfo", "OutWalkGuide updateType:" + i11 + "  data:" + bundle);
        if (i11 == C7815e.f38088a || i11 == C7815e.f38090c) {
            return;
        }
        if (PermissionUtils.getInstance().isBWNaviInfoAuthorized()) {
            int i12 = bundle.getInt("nParagraphLength", -1);
            int i13 = bundle.getInt("nDistance2GP", -1);
            boolean z10 = bundle.getInt("nextStepTurnMsg", 0) == 1;
            String string = bundle.getString("nextRouteName", "");
            if (this.f38075b != null && WorkModeConfig.m41893b().m41901e()) {
                BikeSimpleMapInfo bikeSimpleMapInfo = new BikeSimpleMapInfo();
                bikeSimpleMapInfo.setParagraphLength(i12);
                bikeSimpleMapInfo.setDistToNextGP(i13);
                bikeSimpleMapInfo.setNextStepTurnMsg(z10);
                bikeSimpleMapInfo.setNextRouteName(string);
                this.f38075b.onSimpleMapInfoUpdate(bikeSimpleMapInfo);
            } else if (this.f38074a != null && WorkModeConfig.m41893b().m41906j()) {
                WalkSimpleMapInfo walkSimpleMapInfo = new WalkSimpleMapInfo();
                walkSimpleMapInfo.setParagraphLength(i12);
                walkSimpleMapInfo.setDistToNextGP(i13);
                walkSimpleMapInfo.setNextStepTurnMsg(z10);
                walkSimpleMapInfo.setNextRouteName(string);
                this.f38074a.onSimpleMapInfoUpdate(walkSimpleMapInfo);
            }
        }
        if (bundle.containsKey("maneuverKind") && PermissionUtils.getInstance().isBWNaviInfoAuthorized() && (i10 = bundle.getInt("maneuverKind")) < RouteGuideKind.values().length) {
            IBRouteGuidanceListener iBRouteGuidanceListener = this.f38075b;
            if (iBRouteGuidanceListener != null) {
                iBRouteGuidanceListener.onRouteGuideKind(RouteGuideKind.values()[i10]);
            } else {
                IWRouteGuidanceListener iWRouteGuidanceListener = this.f38074a;
                if (iWRouteGuidanceListener != null) {
                    iWRouteGuidanceListener.onRouteGuideKind(RouteGuideKind.values()[i10]);
                }
            }
        }
        C7762a.m41666a(bundle, 1, bundle.getInt("nRemainDist"), bundle.getInt("nStartDist"));
        if (bundle.containsKey("maneuverKind")) {
            int i14 = bundle.getInt("maneuverKind");
            if (WorkModeConfig.m41893b().m41901e()) {
                strM42063b = C7814d.m42062a(RouteGuideKind.values()[i14]);
            } else {
                strM42063b = WorkModeConfig.m41893b().m41906j() ? C7814d.m42063b(RouteGuideKind.values()[i14]) : "";
            }
            if (WorkModeConfig.m41893b().m41901e()) {
                iM41672c = BNavR.m40232a(strM42063b);
            } else {
                iM41672c = WorkModeConfig.m41893b().m41906j() ? C7764c.m41672c(strM42063b) : 0;
            }
            if (WorkModeConfig.m41893b().m41901e()) {
                strM41669a = BNavR.m40233b(strM42063b);
            } else {
                strM41669a = WorkModeConfig.m41893b().m41906j() ? C7764c.m41669a(strM42063b) : null;
            }
            if (PermissionUtils.getInstance().isBWNaviInfoAuthorized()) {
                boolean z11 = BWNaviConst.f36419a;
                IBRouteGuidanceListener iBRouteGuidanceListener2 = this.f38075b;
                if (z11) {
                    if (iBRouteGuidanceListener2 != null) {
                        iBRouteGuidanceListener2.onRouteGuideIconUpdate(C7865a.m42371a(this.f38076c, iM41672c));
                        this.f38075b.onRouteGuideIconInfoUpdate(new IBRouteIconInfo(C7865a.m42371a(this.f38076c, iM41672c), strM41669a));
                    } else {
                        IWRouteGuidanceListener iWRouteGuidanceListener2 = this.f38074a;
                        if (iWRouteGuidanceListener2 != null) {
                            iWRouteGuidanceListener2.onRouteGuideIconUpdate(C7865a.m42371a(this.f38076c, iM41672c));
                            this.f38074a.onRouteGuideIconInfoUpdate(new IWRouteIconInfo(C7865a.m42371a(this.f38076c, iM41672c), strM41669a));
                        }
                    }
                } else if (iBRouteGuidanceListener2 != null) {
                    iBRouteGuidanceListener2.onRouteGuideIconUpdate(C7865a.m42371a(this.f38076c, iM41672c));
                    this.f38075b.onRouteGuideIconInfoUpdate(new IBRouteIconInfo(C7865a.m42371a(this.f38076c, iM41672c), strM41669a));
                } else {
                    IWRouteGuidanceListener iWRouteGuidanceListener3 = this.f38074a;
                    if (iWRouteGuidanceListener3 != null) {
                        iWRouteGuidanceListener3.onRouteGuideIconUpdate(C7865a.m42371a(this.f38076c, iM41672c));
                        this.f38074a.onRouteGuideIconInfoUpdate(new IWRouteIconInfo(C7865a.m42371a(this.f38076c, iM41672c), strM41669a));
                    }
                }
            }
            C7799a.m42019c("OuterWalkGuideInfo", "OutWalkGuide getResources ID:" + iM41672c);
        }
        if (bundle.containsKey("nRemainDist")) {
            String string2 = bundle.getString("usGuideText");
            int[] intArray = bundle.getIntArray("unIdx");
            bundle.getIntArray("unWordCnt");
            int[] intArray2 = bundle.getIntArray("unLineNo");
            bundle.getBooleanArray("bHighLight");
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            if (string2.contains("@")) {
                string2 = string2.replace("@", "...");
            }
            if (intArray.length == 0) {
                return;
            }
            int i15 = intArray2[0];
            int i16 = 0;
            while (i16 < intArray.length) {
                int i17 = intArray2[i16];
                if (i17 != i15) {
                    i15 = i16;
                    break;
                } else {
                    i16++;
                    i15 = i17;
                }
            }
            sb2.append((CharSequence) string2, 0, intArray[i15]);
            sb3.append((CharSequence) string2, intArray[i15], string2.length());
            sb3.append("");
            C7799a.m42019c("OuterWalkGuideInfo", "OutWalkGuide onRoadGuideTextUpdate:" + ((Object) sb2));
            if (PermissionUtils.getInstance().isBWNaviInfoAuthorized()) {
                IBRouteGuidanceListener iBRouteGuidanceListener3 = this.f38075b;
                if (iBRouteGuidanceListener3 != null) {
                    iBRouteGuidanceListener3.onRoadGuideTextUpdate(sb2.toString(), sb3.toString());
                    return;
                }
                IWRouteGuidanceListener iWRouteGuidanceListener4 = this.f38074a;
                if (iWRouteGuidanceListener4 != null) {
                    iWRouteGuidanceListener4.onRoadGuideTextUpdate(sb2.toString(), sb3.toString());
                }
            }
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    /* JADX INFO: renamed from: f */
    public void mo16559f(Bundle bundle) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c
    public void onFinalEnd(Message message) {
        IBRouteGuidanceListener iBRouteGuidanceListener = this.f38075b;
        if (iBRouteGuidanceListener != null) {
            iBRouteGuidanceListener.onArriveDest();
            return;
        }
        IWRouteGuidanceListener iWRouteGuidanceListener = this.f38074a;
        if (iWRouteGuidanceListener != null) {
            iWRouteGuidanceListener.onFinalEnd(message);
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c
    public void onIndoorEnd(Message message) {
        IWRouteGuidanceListener iWRouteGuidanceListener = this.f38074a;
        if (iWRouteGuidanceListener != null) {
            iWRouteGuidanceListener.onIndoorEnd(message);
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    public void onNaviLocationUpdate() {
        IWRouteGuidanceListener iWRouteGuidanceListener = this.f38074a;
        if (iWRouteGuidanceListener != null) {
            iWRouteGuidanceListener.onNaviLocationUpdate();
        }
        IBRouteGuidanceListener iBRouteGuidanceListener = this.f38075b;
        if (iBRouteGuidanceListener != null) {
            iBRouteGuidanceListener.onNaviLocationUpdate();
        }
    }

    @Override // com.baidu.platform.comjni.jninative.vibrate.IVibrateListener
    public void onVibrate() {
        IBRouteGuidanceListener iBRouteGuidanceListener = this.f38075b;
        if (iBRouteGuidanceListener != null) {
            iBRouteGuidanceListener.onVibrate();
            return;
        }
        IWRouteGuidanceListener iWRouteGuidanceListener = this.f38074a;
        if (iWRouteGuidanceListener != null) {
            iWRouteGuidanceListener.onVibrate();
        }
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public boolean ready() {
        return true;
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public void release() {
        this.f38074a = null;
        this.f38075b = null;
        if (this.f38076c != null) {
            this.f38076c = null;
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    /* JADX INFO: renamed from: a */
    public void mo16554a(byte[] bArr) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c
    /* JADX INFO: renamed from: a */
    public void mo40256a(Message message) {
        IBRouteGuidanceListener iBRouteGuidanceListener = this.f38075b;
        if (iBRouteGuidanceListener != null) {
            iBRouteGuidanceListener.onReRouteComplete();
            return;
        }
        IWRouteGuidanceListener iWRouteGuidanceListener = this.f38074a;
        if (iWRouteGuidanceListener != null) {
            iWRouteGuidanceListener.onReRouteComplete();
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    /* JADX INFO: renamed from: a */
    public void mo16553a(Bundle bundle) {
    }

    /* JADX INFO: renamed from: a */
    public void m42052a(IBRouteGuidanceListener iBRouteGuidanceListener) {
        this.f38075b = iBRouteGuidanceListener;
        if (iBRouteGuidanceListener != null) {
            C7699b.m41013m().m41123y().m42077a((InterfaceC7811a) this);
            C7699b.m41013m().m41123y().m42079a((InterfaceC7813c) this);
            C7699b.m41013m().m41114p().m42001a(this);
            VibrateHelper.addVibrateListener(this);
            return;
        }
        C7699b.m41013m().m41123y().m42080b((InterfaceC7811a) this);
        C7699b.m41013m().m41123y().m42082b((InterfaceC7813c) this);
        C7699b.m41013m().m41114p().m42005b(this);
        VibrateHelper.removeVibrateListener(this);
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    /* JADX INFO: renamed from: b */
    public void mo16555b(Bundle bundle) {
        int i10 = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalDist);
        int i11 = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalTime);
        StringBuffer stringBuffer = new StringBuffer();
        C7856g.m42323a(i10, C7856g.a.ZH, stringBuffer);
        IBRouteGuidanceListener iBRouteGuidanceListener = this.f38075b;
        if (iBRouteGuidanceListener != null) {
            iBRouteGuidanceListener.onRemainDistanceUpdate(stringBuffer.toString());
            this.f38075b.onRemainTimeUpdate(C7856g.m42319a(i11, 2));
            this.f38075b.onRemainDistanceUpdate(i10);
            this.f38075b.onRemainTimeUpdate(i11);
            return;
        }
        IWRouteGuidanceListener iWRouteGuidanceListener = this.f38074a;
        if (iWRouteGuidanceListener != null) {
            iWRouteGuidanceListener.onRemainDistanceUpdate(stringBuffer.toString());
            this.f38074a.onRemainTimeUpdate(C7856g.m42319a(i11, 2));
            this.f38074a.onRemainDistanceUpdate(i10);
            this.f38074a.onRemainTimeUpdate(i11);
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    /* JADX INFO: renamed from: c */
    public void mo16556c(Bundle bundle) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    /* JADX INFO: renamed from: d */
    public void mo16557d(Bundle bundle) {
        IBRouteGuidanceListener iBRouteGuidanceListener = this.f38075b;
        if (iBRouteGuidanceListener != null) {
            iBRouteGuidanceListener.onGetRouteDetailInfo(C7807a.m42051a(bundle));
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p208c.InterfaceC7795a
    /* JADX INFO: renamed from: b */
    public void mo40263b(int i10) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c
    /* JADX INFO: renamed from: e */
    public void mo40272e(Message message) {
        IBRouteGuidanceListener iBRouteGuidanceListener = this.f38075b;
        if (iBRouteGuidanceListener != null) {
            iBRouteGuidanceListener.onArriveDest();
            return;
        }
        IWRouteGuidanceListener iWRouteGuidanceListener = this.f38074a;
        if (iWRouteGuidanceListener != null) {
            iWRouteGuidanceListener.onArriveDest();
        }
    }
}
