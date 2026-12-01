package com.baidu.navisdk;

import android.R;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.baidu.navisdk.adapter.IBNUIController;
import com.baidu.navisdk.adapter.IBNaviListener;
import com.baidu.navisdk.adapter.impl.C4294h;
import com.baidu.navisdk.adapter.impl.base.EnumC4285a;
import com.baidu.navisdk.adapter.p122sl.BNCarPoolManager;
import com.baidu.navisdk.adapter.p122sl.BNShareLocationManager;
import com.baidu.navisdk.adapter.struct.BNHighwayInfo;
import com.baidu.navisdk.adapter.struct.BNHighwayPanelInfo;
import com.baidu.navisdk.adapter.struct.BNHighwayPanelModel;
import com.baidu.navisdk.adapter.struct.BNRoadCondition;
import com.baidu.navisdk.adapter.struct.BNavLineItem;
import com.baidu.navisdk.adapter.struct.BNaviInfo;
import com.baidu.navisdk.adapter.struct.BNaviLocation;
import com.baidu.navisdk.adapter.struct.GuidePanelMessage;
import com.baidu.navisdk.comapi.base.C4543c;
import com.baidu.navisdk.comapi.commontool.C4547a;
import com.baidu.navisdk.comapi.commontool.InterfaceC4548b;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.C4912r;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.C6882g;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.C6885j;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.model.C6942m;
import com.baidu.navisdk.pronavi.data.model.C5477r;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4363b extends IBNaviListener {

    /* JADX INFO: renamed from: h */
    private static final String f21373h = "b";

    /* JADX INFO: renamed from: a */
    private int f21374a;

    /* JADX INFO: renamed from: b */
    private int f21375b;

    /* JADX INFO: renamed from: c */
    private BNaviLocation f21376c;

    /* JADX INFO: renamed from: d */
    private ImageView f21377d;

    /* JADX INFO: renamed from: e */
    private d f21378e;

    /* JADX INFO: renamed from: f */
    private IBNUIController f21379f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC4548b f21380g;

    /* JADX INFO: renamed from: com.baidu.navisdk.b$a */
    public class a implements InterfaceC4548b {
        public a() {
        }

        @Override // com.baidu.navisdk.comapi.base.InterfaceC4542b
        public void update(C4543c c4543c, int i10, int i11, Object obj) {
            if (i10 == 1) {
                if (i11 == 2 || i11 == 4) {
                    C4363b.this.onDayNightChanged(IBNaviListener.DayNightMode.DAY);
                } else if (i11 == 3 || i11 == 5) {
                    C4363b.this.onDayNightChanged(IBNaviListener.DayNightMode.NIGHT);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b$b */
    public class b extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ BNaviInfo f21382a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2, BNaviInfo bNaviInfo) {
            super(str, str2);
            this.f21382a = bNaviInfo;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C4363b.this.onGuideInfoUpdate(this.f21382a, C6851a.m35113X1().m35356v());
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        private static final C4363b f21384a = new C4363b(null);
    }

    private C4363b() {
        this.f21375b = -1;
        this.f21378e = new d(this, null);
        this.f21379f = null;
        this.f21380g = new a();
    }

    /* JADX INFO: renamed from: i */
    public static C4363b m19402i() {
        return c.f21384a;
    }

    /* JADX INFO: renamed from: a */
    public void m19405a(Activity activity, String str, Bundle bundle, IBNaviListener.Action action) {
        if (bundle == null || IBNaviListener.Action.HIDE.equals(action)) {
            m19415e();
            return;
        }
        int i10 = bundle.getInt(RouteGuideParams.RGKey.ExpandMap.TotalDist);
        int i11 = bundle.getInt(RouteGuideParams.RGKey.ExpandMap.RemainDist);
        String string = bundle.getString("road_name");
        int i12 = 100;
        if (i11 > 0 && i10 > 0) {
            i12 = ((i10 - i11) * 100) / i10;
        }
        int i13 = i12;
        Bitmap bitmap = ((BitmapDrawable) C6929b0.m36405D().m36426d(C6929b0.m36405D().m36435g().getString("icon_name"))).getBitmap();
        LogUtil.out(f21373h, "enlargeMapType=" + str + "action=" + action + ", remainedDistance=" + i11 + ",totalDistance=" + i10 + ", progress=" + i13);
        if (this.f21377d == null) {
            ImageView imageView = new ImageView(activity);
            this.f21377d = imageView;
            imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.f21377d.setScaleType(ImageView.ScaleType.FIT_XY);
        }
        if ("Raster".equals(str)) {
            this.f21377d.setBackgroundDrawable(new BitmapDrawable(C6938i.m36542u().m36558c()));
            this.f21377d.setImageBitmap(C6938i.m36542u().m36553b());
        } else {
            boolean zEquals = "Street".equals(str);
            ImageView imageView2 = this.f21377d;
            if (zEquals) {
                imageView2.setImageBitmap(C6938i.m36542u().m36558c());
                this.f21377d.setBackgroundResource(R.color.transparent);
            } else {
                imageView2.setImageDrawable(new BitmapDrawable(C6938i.m36542u().m36560d()));
            }
        }
        m19402i().onEnlargeMapUpdate(action, this.f21377d, i11 + "", i13, string, bitmap, C6851a.m35113X1().m35349t());
    }

    /* JADX INFO: renamed from: b */
    public BNHighwayPanelModel m19411b() {
        C5249e c5249eM36639r = C6942m.m36610w().m36639r();
        C5249e c5249eM36619b = C6942m.m36610w().m36619b();
        return new BNHighwayPanelModel(c5249eM36639r != null ? m19399a(c5249eM36639r) : null, c5249eM36619b != null ? m19399a(c5249eM36619b) : null);
    }

    /* JADX INFO: renamed from: c */
    public List<BNRoadCondition> m19413c() {
        C5477r c5477r;
        List<C4912r> value;
        ArrayList arrayList = new ArrayList();
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null && (c5477r = (C5477r) c5978bM34245v.m25968b(C5477r.class)) != null && c5477r.m26597f().getValue() != null && (value = c5477r.m26597f().getValue()) != null && !value.isEmpty()) {
            for (C4912r c4912r : value) {
                BNRoadCondition bNRoadCondition = new BNRoadCondition();
                bNRoadCondition.setIndex(c4912r.f23439a);
                bNRoadCondition.setType(c4912r.f23440b);
                bNRoadCondition.setEndAddDist(c4912r.f23441c);
                arrayList.add(bNRoadCondition);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public IBNUIController m19414d() {
        if (this.f21379f == null) {
            this.f21379f = new C4294h();
        }
        return this.f21379f;
    }

    /* JADX INFO: renamed from: e */
    public void m19415e() {
        LogUtil.out(f21373h, "hideEnlargeView");
        ImageView imageView = this.f21377d;
        if (imageView != null && imageView.getParent() != null) {
            try {
                ((ViewGroup) this.f21377d.getParent()).removeView(this.f21377d);
            } catch (Exception unused) {
            }
            this.f21377d = null;
        }
        m19402i().onEnlargeMapUpdate(IBNaviListener.Action.HIDE, null, "", 0, "", null, null);
    }

    /* JADX INFO: renamed from: f */
    public void m19416f() {
        if (BNRoutePlaner.getInstance().m20373t() >= 1) {
            Bundle bundle = new Bundle();
            int i10 = bundle.getInt("totaldistance");
            int i11 = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalTime);
            int i12 = bundle.getInt("tollfees");
            int i13 = bundle.getInt("trafficlightcnt");
            int i14 = bundle.getInt("gasmoney");
            Bundle bundle2 = new Bundle();
            bundle2.putInt("distance", i10);
            bundle2.putInt("time", i11);
            bundle2.putInt("toll_fees", i12);
            bundle2.putInt("lights_count", i13);
            bundle2.putInt("gas_money", i14);
            EnumC4285a.INSTANCE.m18867a(27, 0, 0, bundle2);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m19417g() {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.m19420a();
            this.f21378e = null;
        }
        C4547a.getInstance().deleteObserver(this.f21380g);
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onArriveDestination() {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onArriveDestination();
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onArrivedWayPoint(int i10) {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onArrivedWayPoint(i10);
        }
        BNCarPoolManager.getInstance().onCommonMessageCallback(38, Integer.valueOf(i10), 0, null);
        BNShareLocationManager.getInstance().onCommonMessageCallback(38, Integer.valueOf(i10), 0, null);
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onAutoScaleChanged(boolean z10) {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onAutoScaleChanged(z10);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onCarLogoToEndRedLineChanged(boolean z10) {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onCarLogoToEndRedLineChanged(z10);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onDayNightChanged(IBNaviListener.DayNightMode dayNightMode) {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onDayNightChanged(dayNightMode);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onDiyVoiceModeChanged(int i10) {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onDiyVoiceModeChanged(i10);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onEnlargeMapUpdate(IBNaviListener.Action action, View view, String str, int i10, String str2, Bitmap bitmap, SpannableStringBuilder spannableStringBuilder) {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onEnlargeMapUpdate(action, view, str, i10, str2, bitmap, spannableStringBuilder);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onFastExitWayInfoUpdate(IBNaviListener.Action action, String str, int i10, String str2) {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onFastExitWayInfoUpdate(action, str, i10, str2);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onFullViewModeChanged(int i10) {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onFullViewModeChanged(i10);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onGuideInfoUpdate(BNaviInfo bNaviInfo, GuidePanelMessage guidePanelMessage) {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onGuideInfoUpdate(bNaviInfo, guidePanelMessage);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onGuideModeChanged(int i10) {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onGuideModeChanged(i10);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onGuideViewModeChanged(int i10) {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onGuideViewModeChanged(i10);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onHeavyTraffic() {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onHeavyTraffic();
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onHighWayInfoUpdate(IBNaviListener.Action action, BNHighwayInfo bNHighwayInfo) {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onHighWayInfoUpdate(action, bNHighwayInfo);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onHighWayPanelUpdate(IBNaviListener.Action action, BNHighwayPanelModel bNHighwayPanelModel) {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onHighWayPanelUpdate(action, bNHighwayPanelModel);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onLaneInfoUpdate(IBNaviListener.Action action, List<BNavLineItem> list) {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onLaneInfoUpdate(action, list);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onLocationChange(BNaviLocation bNaviLocation) {
        this.f21376c = bNaviLocation;
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onLocationChange(bNaviLocation);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onMainRouteChange(int i10) {
        if (LogUtil.OUT_LOGGABLE) {
            LogUtil.out(f21373h, "onMainRouteChange");
        }
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onMainRouteChange(i10);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onMainSideBridgeUpdate(int i10) {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onMainSideBridgeUpdate(i10);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onMapStateChange(IBNaviListener.MapStateMode mapStateMode) {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onMapStateChange(mapStateMode);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onNaviGuideEnd() {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onNaviGuideEnd();
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onNotificationShow(String str) {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onNotificationShow(str);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onOverSpeed(int i10, int i11) {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onOverSpeed(i10, i11);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onPreferChanged(int i10) {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onPreferChanged(i10);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onRemainInfoUpdate(int i10, int i11) {
        EnumC4285a.INSTANCE.m18867a(36, i10, i11, null);
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onRemainInfoUpdate(i10, i11);
        }
        this.f21374a = i10;
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onRemainLightsUpdate(int i10, int i11) {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onRemainLightsUpdate(i10, i11);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onRoadConditionInfoUpdate(double d10, List<BNRoadCondition> list) {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onRoadConditionInfoUpdate(d10, list);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onRoadEnlargeViewChanged(boolean z10) {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onRoadEnlargeViewChanged(z10);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onRoadNameUpdate(String str) {
        new Bundle().putString("current_road_name", str);
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onRoadNameUpdate(str);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onSpeedUpdate(int i10, int i11) {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onSpeedUpdate(i10, i11);
        }
        if (i11 != -1 && i10 > i11) {
            int i12 = this.f21375b;
            if (i12 == -1 || i12 - this.f21374a > 1000) {
                this.f21375b = this.f21374a;
                onOverSpeed(i10, i11);
            }
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onStartYawing(String str) {
        this.f21375b = -1;
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onStartYawing(str);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onViaListRemainInfoUpdate(int[] iArr, int[] iArr2) {
        EnumC4285a.INSTANCE.m18867a(37, 0, 0, null);
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onViaListRemainInfoUpdate(iArr, iArr2);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onVoiceModeChanged(int i10) {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onVoiceModeChanged(i10);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onYawingArriveViaPoint(int i10) {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onYawingArriveViaPoint(i10);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviListener
    public void onYawingSuccess() {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onYawingSuccess();
        }
        m19415e();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b$d */
    public class d extends IBNaviListener {

        /* JADX INFO: renamed from: a */
        private List<IBNaviListener> f21385a;

        private d(C4363b c4363b) {
            this.f21385a = new ArrayList();
        }

        /* JADX INFO: renamed from: a */
        public void m19421a(IBNaviListener iBNaviListener) {
            if (iBNaviListener != null) {
                synchronized (this.f21385a) {
                    try {
                        LogUtil.out(C4363b.f21373h, "NaviListenerController registerListener");
                        if (!this.f21385a.contains(iBNaviListener)) {
                            this.f21385a.add(iBNaviListener);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void m19422b(IBNaviListener iBNaviListener) {
            if (iBNaviListener != null) {
                synchronized (this.f21385a) {
                    LogUtil.out(C4363b.f21373h, "NaviListenerController unregisterListener");
                    this.f21385a.remove(iBNaviListener);
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onArriveDestination() {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onArriveDestination();
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onArrivedWayPoint(int i10) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onArrivedWayPoint(i10);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onAutoScaleChanged(boolean z10) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onAutoScaleChanged(z10);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onCarLogoToEndRedLineChanged(boolean z10) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onCarLogoToEndRedLineChanged(z10);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onDayNightChanged(IBNaviListener.DayNightMode dayNightMode) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onDayNightChanged(dayNightMode);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onDiyVoiceModeChanged(int i10) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onDiyVoiceModeChanged(i10);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onEnlargeMapUpdate(IBNaviListener.Action action, View view, String str, int i10, String str2, Bitmap bitmap, SpannableStringBuilder spannableStringBuilder) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onEnlargeMapUpdate(action, view, str, i10, str2, bitmap, spannableStringBuilder);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onFastExitWayInfoUpdate(IBNaviListener.Action action, String str, int i10, String str2) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onFastExitWayInfoUpdate(action, str, i10, str2);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onFullViewModeChanged(int i10) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onFullViewModeChanged(i10);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onGuideInfoUpdate(BNaviInfo bNaviInfo, GuidePanelMessage guidePanelMessage) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onGuideInfoUpdate(bNaviInfo, guidePanelMessage);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onGuideModeChanged(int i10) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onGuideModeChanged(i10);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onGuideViewModeChanged(int i10) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onGuideViewModeChanged(i10);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onHeavyTraffic() {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onHeavyTraffic();
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onHighWayInfoUpdate(IBNaviListener.Action action, BNHighwayInfo bNHighwayInfo) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onHighWayInfoUpdate(action, bNHighwayInfo);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onHighWayPanelUpdate(IBNaviListener.Action action, BNHighwayPanelModel bNHighwayPanelModel) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onHighWayPanelUpdate(action, bNHighwayPanelModel);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onLaneInfoUpdate(IBNaviListener.Action action, List<BNavLineItem> list) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onLaneInfoUpdate(action, list);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onLocationChange(BNaviLocation bNaviLocation) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onLocationChange(bNaviLocation);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onMainRouteChange(int i10) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onMainRouteChange(i10);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onMainSideBridgeUpdate(int i10) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onMainSideBridgeUpdate(i10);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onMapStateChange(IBNaviListener.MapStateMode mapStateMode) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onMapStateChange(mapStateMode);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onNaviGuideEnd() {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onNaviGuideEnd();
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onNotificationShow(String str) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onNotificationShow(str);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onOverSpeed(int i10, int i11) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onOverSpeed(i10, i11);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onPreferChanged(int i10) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onPreferChanged(i10);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onRemainInfoUpdate(int i10, int i11) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onRemainInfoUpdate(i10, i11);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onRemainLightsUpdate(int i10, int i11) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onRemainLightsUpdate(i10, i11);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onRoadConditionInfoUpdate(double d10, List<BNRoadCondition> list) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onRoadConditionInfoUpdate(d10, list);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onRoadEnlargeViewChanged(boolean z10) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                it.next().onRoadEnlargeViewChanged(z10);
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onRoadNameUpdate(String str) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onRoadNameUpdate(str);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onRouteForceSwitch(String str, long j10, int i10, BNaviLocation bNaviLocation) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                String str2 = str;
                long j11 = j10;
                int i11 = i10;
                BNaviLocation bNaviLocation2 = bNaviLocation;
                try {
                    it.next().onRouteForceSwitch(str2, j11, i11, bNaviLocation2);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
                str = str2;
                j10 = j11;
                i10 = i11;
                bNaviLocation = bNaviLocation2;
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onSpeedUpdate(int i10, int i11) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onSpeedUpdate(i10, i11);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onStartYawing(String str) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onStartYawing(str);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onViaListRemainInfoUpdate(int[] iArr, int[] iArr2) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onViaListRemainInfoUpdate(iArr, iArr2);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onVoiceModeChanged(int i10) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onVoiceModeChanged(i10);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onYawingArriveViaPoint(int i10) {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onYawingArriveViaPoint(i10);
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNaviListener
        public void onYawingSuccess() {
            Iterator<IBNaviListener> it = m19419b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onYawingSuccess();
                } catch (Exception e10) {
                    LogUtil.out(C4363b.f21373h, Thread.currentThread().getStackTrace()[1].getMethodName() + SystemInfoUtil.COLON + e10.getMessage());
                }
            }
        }

        public /* synthetic */ d(C4363b c4363b, a aVar) {
            this(c4363b);
        }

        /* JADX INFO: renamed from: b */
        private List<IBNaviListener> m19419b() {
            ArrayList arrayList;
            synchronized (this.f21385a) {
                arrayList = new ArrayList(this.f21385a);
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: a */
        public void m19420a() {
            synchronized (this.f21385a) {
                LogUtil.out(C4363b.f21373h, "NaviListenerController clear");
                this.f21385a.clear();
            }
        }
    }

    public /* synthetic */ C4363b(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: b */
    public void m19412b(IBNaviListener iBNaviListener) {
        if (this.f21378e == null) {
            this.f21378e = new d(this, null);
        }
        this.f21378e.m19421a(iBNaviListener);
        C4547a.getInstance().addObserver(this.f21380g);
    }

    /* JADX INFO: renamed from: b */
    private int m19400b(int i10) {
        return C6885j.m35714a(i10, C6784b.m34169g0().m34181K() ? C6885j.f32890b : C6885j.f32889a);
    }

    /* JADX INFO: renamed from: a */
    public void m19407a(String str) {
        d dVar = this.f21378e;
        if (dVar != null) {
            dVar.onRouteForceSwitch(str, System.currentTimeMillis(), this.f21374a, this.f21376c);
        }
        m19415e();
    }

    /* JADX INFO: renamed from: a */
    public void m19404a(int i10) {
        onMainRouteChange(i10);
        this.f21375b = -1;
        Bundle bundle = new Bundle();
        BNRoutePlaner.getInstance().m20357d(bundle);
        bundle.putInt("BNRouteChangeType", i10);
        EnumC4285a.INSTANCE.m18867a(35, 0, 0, bundle);
        m19415e();
    }

    /* JADX INFO: renamed from: a */
    public void m19406a(IBNaviListener iBNaviListener) {
        d dVar = this.f21378e;
        if (dVar == null) {
            return;
        }
        dVar.m19422b(iBNaviListener);
    }

    /* JADX INFO: renamed from: a */
    public BNHighwayInfo m19403a() {
        BNHighwayInfo bNHighwayInfo = new BNHighwayInfo();
        bNHighwayInfo.directionText = C6942m.m36610w().m36613a();
        bNHighwayInfo.exitRemainDist = C6942m.m36610w().m36630i();
        bNHighwayInfo.exitCode = C6942m.m36610w().m36626e();
        bNHighwayInfo.exitName = C6942m.m36610w().m36629h();
        bNHighwayInfo.gateName = C6942m.m36610w().m36632k();
        bNHighwayInfo.gateRemainDist = C6942m.m36610w().m36633l();
        bNHighwayInfo.serviceName = C6942m.m36610w().m36637p();
        bNHighwayInfo.service2Name = C6942m.m36610w().m36635n();
        bNHighwayInfo.serviceRemainDist = C6942m.m36610w().m36638q();
        bNHighwayInfo.service2RemainDist = C6942m.m36610w().m36636o();
        bNHighwayInfo.highWayName = C6942m.m36610w().m36625d();
        return bNHighwayInfo;
    }

    /* JADX INFO: renamed from: a */
    private BNHighwayPanelInfo m19399a(C5249e c5249e) {
        C6882g.b cVar;
        BNHighwayPanelInfo bNHighwayPanelInfo = new BNHighwayPanelInfo();
        bNHighwayPanelInfo.setName(c5249e.m24880j());
        bNHighwayPanelInfo.setType(c5249e.m24889s());
        bNHighwayPanelInfo.setServiceAreaType(c5249e.m24887q());
        bNHighwayPanelInfo.setRemainDistStr(c5249e.m24885o());
        bNHighwayPanelInfo.setRemainDistUnitKm(c5249e.m24886p());
        if (bNHighwayPanelInfo.getType() == 1) {
            bNHighwayPanelInfo.setIconArray(Arrays.asList(Integer.valueOf(m19398a(bNHighwayPanelInfo))));
            return bNHighwayPanelInfo;
        }
        if (bNHighwayPanelInfo.getType() != 3 && bNHighwayPanelInfo.getType() != 2 && bNHighwayPanelInfo.getType() != 5 && bNHighwayPanelInfo.getType() != 1000 && bNHighwayPanelInfo.getType() != 6) {
            if (bNHighwayPanelInfo.getServiceAreaType().size() > 1) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList(bNHighwayPanelInfo.getServiceAreaType());
                if (C6784b.m34169g0().m34181K()) {
                    cVar = new C6882g.e();
                } else {
                    cVar = new C6882g.c();
                }
                for (C6882g.d dVar : cVar.mo35702a()) {
                    if (dVar != null) {
                        if (arrayList2.contains(Integer.valueOf(dVar.m35705c()))) {
                            arrayList.add(Integer.valueOf(dVar.m35703a()));
                        } else {
                            arrayList.add(Integer.valueOf(dVar.m35704b()));
                        }
                    }
                }
                bNHighwayPanelInfo.setIconArray(arrayList);
                return bNHighwayPanelInfo;
            }
            bNHighwayPanelInfo.setIconArray(Arrays.asList(Integer.valueOf(m19398a(bNHighwayPanelInfo))));
        }
        return bNHighwayPanelInfo;
    }

    /* JADX INFO: renamed from: a */
    private int m19398a(BNHighwayPanelInfo bNHighwayPanelInfo) {
        if (bNHighwayPanelInfo.getType() == 1) {
            return C4662R.drawable.nsdk_drawable_rg_hw_service_toll_station;
        }
        int iM19400b = !bNHighwayPanelInfo.getServiceAreaType().isEmpty() ? m19400b(bNHighwayPanelInfo.getServiceAreaType().get(0).intValue()) : -1;
        return iM19400b == -1 ? C4662R.drawable.nsdk_drawable_rg_hw_service_park : iM19400b;
    }

    /* JADX INFO: renamed from: a */
    public void m19408a(String str, int i10, String str2) {
        BNaviInfo bNaviInfo = new BNaviInfo();
        bNaviInfo.roadName = str;
        bNaviInfo.distance = i10;
        bNaviInfo.turnIconName = str2;
        if (C6929b0.m36405D().m36455x()) {
            bNaviInfo.turnIconName = "turn_front.png";
        }
        Drawable drawableM36426d = C6929b0.m36405D().m36426d(str2);
        if (drawableM36426d != null) {
            bNaviInfo.turnIcon = ((BitmapDrawable) drawableM36426d).getBitmap();
        }
        C7418c.m39119a().mo39126c(new b("updateGuideInfo", null, bNaviInfo), new C7420e(2, 0));
    }

    /* JADX INFO: renamed from: a */
    public void m19409a(String str, int i10, String str2, int i11) {
        Bundle bundle = new Bundle();
        bundle.putString("first_service_name", str);
        bundle.putInt("first_service_distance", i10);
        bundle.putString("second_service_name", str2);
        bundle.putInt("second_service_distance", i11);
        EnumC4285a.INSTANCE.m18867a(31, 0, 0, bundle);
        LogUtil.m37974e(f21373h, "onServiceAreaUpdate " + str + SystemInfoUtil.COMMA + i10);
    }

    /* JADX INFO: renamed from: a */
    public void m19410a(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_along", z10);
        EnumC4285a.INSTANCE.m18867a(33, 0, 0, bundle);
    }
}
