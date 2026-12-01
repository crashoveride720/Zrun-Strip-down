package com.baidu.navisdk.pronavi.impl;

import android.R;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.baidu.navisdk.adapter.struct.BNHighwayInfo;
import com.baidu.navisdk.adapter.struct.BNRoadCondition;
import com.baidu.navisdk.adapter.struct.BNavLineItem;
import com.baidu.navisdk.adapter.struct.BNaviInfo;
import com.baidu.navisdk.adapter.struct.BNaviLocation;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.model.datastruct.AbstractC4903i;
import com.baidu.navisdk.model.datastruct.C4874b0;
import com.baidu.navisdk.model.datastruct.C4875c;
import com.baidu.navisdk.model.datastruct.C4901g;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.module.pronavi.message.EnumC5238a;
import com.baidu.navisdk.module.pronavi.message.EnumC5240c;
import com.baidu.navisdk.module.pronavi.model.C5245a;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.model.RGLineItem;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.map.C7532f;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.impl.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5681b extends C5680a {

    /* JADX INFO: renamed from: b */
    private ImageView f27411b;

    /* JADX INFO: renamed from: c */
    private C7532f f27412c;

    /* JADX INFO: renamed from: d */
    private InterfaceC4704l.a f27413d = new a();

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.impl.b$a */
    public class a implements InterfaceC4704l.a {
        public a() {
        }

        @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l.a
        /* JADX INFO: renamed from: a */
        public void mo18823a(ArrayList<C4918x> arrayList) {
            BNRouteGuider.getInstance().messageCallback(1000, 1, 0, arrayList);
            if (C5681b.super.mo20022o0() != null) {
                C5681b.super.mo20022o0().mo18823a(arrayList);
            }
        }

        @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l.a
        public void onSearchExit() {
            BNRouteGuider.getInstance().messageCallback(1000, 0, 0, null);
            if (C5681b.super.mo20022o0() != null) {
                C5681b.super.mo20022o0().onSearchExit();
            }
        }

        @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l.a
        public void onSearchFailed() {
            BNRouteGuider.getInstance().messageCallback(1000, -1, 0, null);
            if (C5681b.super.mo20022o0() != null) {
                C5681b.super.mo20022o0().onSearchFailed();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m27695a(Activity activity, String str, Bundle bundle, EnumC5238a enumC5238a) {
        int i10 = bundle.getInt(RouteGuideParams.RGKey.ExpandMap.TotalDist);
        int i11 = bundle.getInt(RouteGuideParams.RGKey.ExpandMap.RemainDist);
        String string = bundle.getString("road_name");
        int i12 = 100;
        if (i11 > 0 && i10 > 0) {
            i12 = ((i10 - i11) * 100) / i10;
        }
        int i13 = i12;
        Bitmap bitmap = ((BitmapDrawable) C6929b0.m36405D().m36426d(C6929b0.m36405D().m36435g().getString("icon_name"))).getBitmap();
        LogUtil.m37974e("BNavMapInterfaceImpl", "enlargeMapType=" + str + "action=" + enumC5238a + ", remainedDistance=" + i11 + ",totalDistance=" + i10 + ", progress=" + i13);
        if ("Raster".equals(str) || "Street".equals(str)) {
            if (this.f27411b == null) {
                ImageView imageView = new ImageView(activity);
                this.f27411b = imageView;
                imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                this.f27411b.setScaleType(ImageView.ScaleType.FIT_XY);
            }
            boolean zEquals = "Raster".equals(str);
            ImageView imageView2 = this.f27411b;
            if (zEquals) {
                imageView2.setBackgroundDrawable(new BitmapDrawable(C6938i.m36542u().m36558c()));
                this.f27411b.setImageBitmap(C6938i.m36542u().m36553b());
            } else {
                imageView2.setImageBitmap(C6938i.m36542u().m36558c());
                this.f27411b.setBackgroundResource(R.color.transparent);
            }
            try {
                m27702a(enumC5238a, this.f27411b, i11 + "", i13, string, bitmap);
                return;
            } catch (Exception e10) {
                e10.printStackTrace();
                return;
            }
        }
        if (!"Dynamic".equals(str)) {
            return;
        }
        if (this.f27412c == null) {
            this.f27412c = new C7532f(activity);
        }
        try {
            try {
                m27702a(enumC5238a, this.f27412c, i11 + "", i13, string, bitmap);
            } catch (Exception e11) {
                e = e11;
                e.printStackTrace();
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: C */
    public void mo19949C() {
        BNRouteGuider.getInstance().messageCallback(29, 0, 0, null);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: G */
    public void mo19953G() {
        BNRouteGuider.getInstance().messageCallback(20, 0, 0, EnumC5240c.BROWSE);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: H */
    public void mo19954H() {
        BNRouteGuider.getInstance().messageCallback(17, 0, 0, null);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: b */
    public long[] mo19986b(boolean z10) {
        try {
            return (long[]) BNRouteGuider.getInstance().getNaviListenerMessage(4, 0, 0, Boolean.valueOf(z10));
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: c */
    public void mo19991c(ArrayList<C5245a> arrayList) {
        BNRouteGuider.getInstance().messageCallback(32, 0, 0, arrayList);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: d */
    public void mo19993d(String str) {
        BNRouteGuider.getInstance().messageCallback(21, 0, 0, str);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: e */
    public void mo19996e(ArrayList<C4901g> arrayList) {
        BNRouteGuider.getInstance().messageCallback(34, 0, 0, arrayList);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: e0 */
    public Rect mo19998e0() {
        try {
            return (Rect) BNRouteGuider.getInstance().getNaviListenerMessage(3, 0, 0, null);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: f */
    public void mo19999f(ArrayList<C5249e> arrayList) {
        BNRouteGuider.getInstance().messageCallback(30, 0, 0, arrayList);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: g */
    public void mo20002g(int i10) {
        BNRouteGuider.getInstance().messageCallback(18, i10, 0, null);
    }

    @Override // com.baidu.navisdk.pronavi.impl.C5680a, com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: k0 */
    public void mo20012k0() {
        super.mo20012k0();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: m */
    public void mo20016m(int i10) {
        BNRouteGuider.getInstance().messageCallback(23, i10, 0, null);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: o */
    public void mo20021o(int i10) {
        BNRouteGuider.getInstance().messageCallback(14, i10, 0, null);
    }

    @Override // com.baidu.navisdk.pronavi.impl.C5680a, com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: o0 */
    public InterfaceC4704l.a mo20022o0() {
        return this.f27413d;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    public void onLocationChange(C4906l c4906l) {
        BNaviLocation bNaviLocation = new BNaviLocation();
        bNaviLocation.accuracy = c4906l.f23363f;
        bNaviLocation.altitude = c4906l.f23365h;
        bNaviLocation.direction = c4906l.f23362e;
        bNaviLocation.latitude = c4906l.f23358a;
        bNaviLocation.speed = c4906l.f23360c;
        bNaviLocation.time = c4906l.f23367j;
        bNaviLocation.longitude = c4906l.f23359b;
        BNRouteGuider.getInstance().messageCallback(19, 0, 0, bNaviLocation);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    public void onRemainInfoUpdate(int i10, int i11) {
        BNRouteGuider.getInstance().messageCallback(6, i10, i11, null);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    public void onRoadNameUpdate(String str) {
        BNRouteGuider.getInstance().messageCallback(5, 0, 0, str);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: q */
    public void mo20024q() {
        BNRouteGuider.getInstance().messageCallback(25, 0, 0, null);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: s0 */
    public void mo20029s0() {
        BNRouteGuider.getInstance().messageCallback(20, 0, 0, EnumC5240c.NAVING);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: x */
    public void mo20037x() {
        BNRouteGuider.getInstance().messageCallback(22, 0, 0, null);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: z */
    public void mo20039z() {
        BNRouteGuider.getInstance().messageCallback(15, 0, 0, EnumC5238a.HIDE, null);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: c */
    public void mo19989c(Activity activity, String str, Bundle bundle) {
        m27695a(activity, str, bundle, EnumC5238a.SHOW);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: c */
    public void mo19990c(String str) {
        BNRouteGuider.getInstance().messageCallback(24, 0, 0, str);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: b */
    public void mo19983b(Message message) {
        BNRouteGuider.getInstance().messageCallback(7, 0, 0, message);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: b */
    public void mo19985b(ArrayList<AbstractC4903i> arrayList) {
        BNRouteGuider.getInstance().messageCallback(31, 0, 0, arrayList);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: b */
    public void mo19982b(Activity activity, String str, Bundle bundle) {
        m27695a(activity, str, bundle, EnumC5238a.HIDE);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: b */
    public void mo19981b(int i10) {
        BNRouteGuider.getInstance().messageCallback(36, i10, 0, null);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: a */
    public void mo19977a(String str, int i10, String str2) {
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
        BNRouteGuider.getInstance().messageCallback(8, 0, 0, bNaviInfo);
    }

    /* JADX INFO: renamed from: a */
    public void m27703a(EnumC5238a enumC5238a, BNHighwayInfo bNHighwayInfo) {
        BNRouteGuider.getInstance().messageCallback(9, 0, 0, enumC5238a, bNHighwayInfo);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: a */
    public void mo19970a(Activity activity, String str, Bundle bundle) {
        m27695a(activity, str, bundle, EnumC5238a.UPDATE);
    }

    /* JADX INFO: renamed from: a */
    public void m27702a(EnumC5238a enumC5238a, View view, String str, int i10, String str2, Bitmap bitmap) {
        Bundle bundle = new Bundle();
        bundle.putInt("infoAction", enumC5238a.ordinal());
        bundle.putString("remainDistance", str);
        bundle.putInt("progress", i10);
        bundle.putString("roadName", str2);
        bundle.putParcelable("turnIcon", bitmap);
        BNRouteGuider.getInstance().messageCallback(11, 0, 0, view, bundle);
    }

    /* JADX INFO: renamed from: a */
    public void m27701a(double d10, List<BNRoadCondition> list) {
        BNRouteGuider.getInstance().messageCallback(13, 0, 0, Double.valueOf(d10), list);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: a */
    public void mo19980a(List<RGLineItem> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            arrayList.add(new BNavLineItem(list.get(i10)));
        }
        BNRouteGuider.getInstance().messageCallback(15, 0, 0, EnumC5238a.SHOW, arrayList);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: a */
    public void mo19976a(String str, int i10) {
        int i11;
        try {
            i11 = Integer.parseInt(str);
        } catch (NumberFormatException e10) {
            if (EnumC7268i.OPEN_SDK.m38117c()) {
                EnumC7268i.OPEN_SDK.m38116c("BNavMapInterfaceImpl", e10.toString());
            }
            i11 = -1;
        }
        BNRouteGuider.getInstance().messageCallback(16, i11, i10, null);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: a */
    public void mo19966a() {
        BNRouteGuider.getInstance().messageCallback(26, 0, 0, null);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: a */
    public void mo19974a(C4875c c4875c) {
        BNRouteGuider.getInstance().messageCallback(33, 0, 0, c4875c);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: a */
    public void mo19979a(ArrayList<C4874b0> arrayList) {
        BNRouteGuider.getInstance().messageCallback(35, 0, 0, arrayList);
    }

    @Override // com.baidu.navisdk.pronavi.impl.C5680a, com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: a */
    public void mo19971a(InterfaceC4704l.a aVar) {
        super.mo19971a(aVar);
    }

    /* JADX INFO: renamed from: a */
    public void m27704a(String str, int i10, String str2, Drawable drawable) {
        BNaviInfo bNaviInfo = new BNaviInfo();
        bNaviInfo.roadName = str;
        bNaviInfo.distance = i10;
        bNaviInfo.turnIcon = ((BitmapDrawable) drawable).getBitmap();
        bNaviInfo.turnIconName = str2;
        BNRouteGuider.getInstance().messageCallback(8, 0, 0, bNaviInfo);
    }
}
