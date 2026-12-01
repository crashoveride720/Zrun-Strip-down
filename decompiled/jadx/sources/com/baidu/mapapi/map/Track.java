package com.baidu.mapapi.map;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import com.baidu.mapapi.map.track.TraceAnimationListener;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.EnumC4085d;
import com.baidu.platform.comapi.UIMsg;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmGeoElement;
import com.baidu.platform.comapi.bmsdk.BmLayer;
import com.baidu.platform.comapi.bmsdk.BmTrack;
import com.baidu.platform.comapi.bmsdk.C7591b;
import com.baidu.platform.comapi.bmsdk.animation.BmAnimation;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import com.baidu.platform.comapi.bmsdk.style.BmTrackStyle;
import com.baidu.platform.comapi.util.AbstractHandlerC7696i;
import com.baidu.platform.comjni.engine.MessageProxy;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public class Track extends Overlay {

    /* JADX INFO: renamed from: C */
    TraceAnimationListener f19089C;

    /* JADX INFO: renamed from: D */
    private HandlerC3828c f19090D;

    /* JADX INFO: renamed from: g */
    private BmTrack f19091g;

    /* JADX INFO: renamed from: h */
    private BmGeoElement f19092h;

    /* JADX INFO: renamed from: i */
    private BmTrackStyle f19093i;

    /* JADX INFO: renamed from: m */
    List<Integer> f19097m;

    /* JADX INFO: renamed from: n */
    List<LatLng> f19098n;

    /* JADX INFO: renamed from: o */
    int[] f19099o;

    /* JADX INFO: renamed from: p */
    int[] f19100p;

    /* JADX INFO: renamed from: q */
    int f19101q;

    /* JADX INFO: renamed from: z */
    private boolean f19110z;

    /* JADX INFO: renamed from: j */
    private BmTrackAnimation.InterfaceC7589a f19094j = new C3826a();

    /* JADX INFO: renamed from: k */
    private BmAnimation.InterfaceC7588a f19095k = new C3827b();

    /* JADX INFO: renamed from: l */
    BmTrackAnimation f19096l = new BmTrackAnimation();

    /* JADX INFO: renamed from: r */
    int f19102r = 300;

    /* JADX INFO: renamed from: s */
    int f19103s = 0;

    /* JADX INFO: renamed from: t */
    float f19104t = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: u */
    int f19105u = 5;

    /* JADX INFO: renamed from: v */
    int f19106v = -1426128896;

    /* JADX INFO: renamed from: w */
    float f19107w = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: x */
    float f19108x = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: y */
    boolean f19109y = false;

    /* JADX INFO: renamed from: A */
    BitmapDescriptor f19087A = null;

    /* JADX INFO: renamed from: B */
    BitmapDescriptor f19088B = null;

    /* JADX INFO: renamed from: com.baidu.mapapi.map.Track$a */
    public class C3826a implements BmTrackAnimation.InterfaceC7589a {
        public C3826a() {
        }

        @Override // com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation.InterfaceC7589a
        /* JADX INFO: renamed from: a */
        public void mo16505a(C7591b c7591b, float f10, float f11) {
            if (Track.this.f19089C != null) {
                Track.this.f19089C.onTraceUpdatePosition(CoordUtil.mc2ll(new GeoPoint(c7591b.f36628b, c7591b.f36627a)));
                Track.this.f19089C.onTraceAnimationUpdate((float) (Math.round(((double) f11) * 1000.0d) / 10.0d));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.Track$b */
    public class C3827b implements BmAnimation.InterfaceC7588a {
        public C3827b() {
        }

        @Override // com.baidu.platform.comapi.bmsdk.animation.BmAnimation.InterfaceC7588a
        /* JADX INFO: renamed from: a */
        public void mo16502a(BmAnimation bmAnimation) {
        }

        @Override // com.baidu.platform.comapi.bmsdk.animation.BmAnimation.InterfaceC7588a
        /* JADX INFO: renamed from: b */
        public void mo16503b(BmAnimation bmAnimation) {
            TraceAnimationListener traceAnimationListener = Track.this.f19089C;
            if (traceAnimationListener != null) {
                traceAnimationListener.onTraceAnimationFinish();
            }
        }

        @Override // com.baidu.platform.comapi.bmsdk.animation.BmAnimation.InterfaceC7588a
        /* JADX INFO: renamed from: c */
        public void mo16504c(BmAnimation bmAnimation) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.Track$c */
    @SuppressLint({"HandlerLeak"})
    public class HandlerC3828c extends AbstractHandlerC7696i {
        public HandlerC3828c() {
            super(Looper.getMainLooper());
        }

        @Override // com.baidu.platform.comapi.util.AbstractHandlerC7696i
        /* JADX INFO: renamed from: a */
        public void mo16916a(Message message) {
            TraceAnimationListener traceAnimationListener;
            int i10 = message.what;
            if (i10 != 65302) {
                if (i10 != 65303 || Track.this.f19089C == null) {
                    return;
                }
                Track.this.f19089C.onTraceUpdatePosition(CoordUtil.mc2ll(new GeoPoint(message.arg2 / 100.0f, message.arg1 / 100.0f)));
                return;
            }
            int i11 = message.arg1;
            if (i11 >= 0 && i11 <= 1000) {
                Track track = Track.this;
                float f10 = i11;
                track.f19104t = f10 / 1000.0f;
                TraceAnimationListener traceAnimationListener2 = track.f19089C;
                if (traceAnimationListener2 != null) {
                    traceAnimationListener2.onTraceAnimationUpdate(f10 / 10.0f);
                }
            }
            if (message.arg2 != 1 || (traceAnimationListener = Track.this.f19089C) == null) {
                return;
            }
            traceAnimationListener.onTraceAnimationFinish();
        }
    }

    public Track() {
        HandlerC3828c handlerC3828c = new HandlerC3828c();
        this.f19090D = handlerC3828c;
        this.type = EnumC4085d.track;
        MessageProxy.registerMessageHandler(UIMsg.MsgDefine.V_WM_TRACK_MOVE_PROGRESS, handlerC3828c);
        MessageProxy.registerMessageHandler(UIMsg.MsgDefine.V_WM_TRACK_MOVE_POSITION, this.f19090D);
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* JADX INFO: renamed from: a */
    public Bundle mo16601a(Bundle bundle) {
        int i10;
        super.mo16601a(bundle);
        List<LatLng> list = this.f19098n;
        if (list == null || list.size() < 2) {
            C18248r0.m88772a("BDMapSDKException: when you add Track, you must at least supply 2 points");
            return null;
        }
        Bundle bundle2 = new Bundle();
        BitmapDescriptor bitmapDescriptor = this.f19087A;
        if (bitmapDescriptor != null) {
            bundle2.putBundle(String.format("texture_%d", 0), bitmapDescriptor.m16739a());
            i10 = 1;
        } else {
            i10 = 0;
        }
        BitmapDescriptor bitmapDescriptor2 = this.f19088B;
        if (bitmapDescriptor2 != null) {
            bundle2.putBundle(String.format("texture_%d", 1), bitmapDescriptor2.m16739a());
            i10++;
        }
        bundle2.putInt("total", i10);
        bundle.putBundle("image_info_list", bundle2);
        bundle.putFloat("opacity", this.f19107w);
        bundle.putFloat("paletteOpacity", this.f19108x);
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f19098n.get(0));
        bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
        bundle.putInt("track_type", this.f19101q);
        bundle.putFloat("animation_start_value", this.f19104t);
        bundle.putBoolean("onPause", this.f19109y);
        bundle.putInt("width", this.f19105u);
        Overlay.m16853c(this.f19098n, bundle);
        if (this.f19101q == 1) {
            bundle.putIntArray("color_array", this.f19100p);
        }
        bundle.putIntArray("height_array", this.f19099o);
        bundle.putInt("animation_time", this.f19102r);
        bundle.putInt("animation_type", this.f19103s);
        return bundle;
    }

    public void addTraceAnimationListener(TraceAnimationListener traceAnimationListener) {
        this.f19089C = traceAnimationListener;
    }

    public void pause() {
        this.f19109y = true;
        this.listener.mo16699c(this);
        this.f19096l.pause();
        BmLayer bmLayer = this.f18760f;
        if (bmLayer != null) {
            bmLayer.m40484b();
        }
    }

    public void resume() {
        if (this.f19109y) {
            this.f19109y = false;
            this.listener.mo16699c(this);
            this.f19096l.resume();
            BmLayer bmLayer = this.f18760f;
            if (bmLayer != null) {
                bmLayer.m40484b();
            }
        }
    }

    public void setAnimationListener(BmAnimation.InterfaceC7588a interfaceC7588a) {
        this.f19095k = interfaceC7588a;
    }

    public void setTrackMove(boolean z10) {
        this.f19110z = z10;
    }

    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem toDrawItem() {
        BmTrack bmTrack = new BmTrack();
        this.f19091g = bmTrack;
        bmTrack.m40538a(this);
        setDrawItem(this.f19091g);
        super.toDrawItem();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < this.f19098n.size(); i10++) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f19098n.get(i10));
            arrayList.add(new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6(), this.f19099o[i10]));
        }
        BmGeoElement bmGeoElement = new BmGeoElement(0);
        this.f19092h = bmGeoElement;
        bmGeoElement.m40461b(arrayList);
        BmTrackStyle bmTrackStyle = new BmTrackStyle();
        this.f19093i = bmTrackStyle;
        bmTrackStyle.m40568b(this.f19101q);
        if (this.f19101q == 6) {
            this.f19092h.m40456a(1, this.f19097m);
        }
        this.f19093i.m40570c(this.f19105u);
        this.f19093i.m40565a(this.f19106v);
        if (this.f19088B != null) {
            this.f19093i.m40566a(new BmBitmapResource(this.f19088B.getBitmap()));
        }
        this.f19093i.m40564a(this.f19107w);
        this.f19093i.m40567b(this.f19108x);
        if (this.f19087A != null) {
            this.f19093i.m40569b(new BmBitmapResource(this.f19087A.getBitmap()));
        }
        this.f19092h.m40459a(this.f19093i);
        this.f19091g.m40539a(this.f19092h);
        this.f19096l.setTrackPosRadio(LlmConfig.TEMPERATURE_MIN, 1.0f);
        this.f19096l.setDuration(this.f19102r);
        this.f19096l.setStartDelay(0L);
        this.f19096l.setRepeatCount(0);
        this.f19096l.setRepeatMode(1);
        this.f19096l.setTrackUpdateListener(this.f19094j);
        this.f19096l.setAnimationListener(this.f19095k);
        this.f19096l.start();
        this.f19096l.setSdkTrack(this.f19091g);
        this.f19091g.m40446a(this.f19096l);
        this.f19091g.m40540c(this.f19110z);
        return this.f19091g;
    }

    public void updateTrackZIndex(int i10) {
        BmLayer bmLayer;
        this.f18757c = i10;
        BmTrack bmTrack = this.f19091g;
        if (bmTrack == null || (bmLayer = this.f18760f) == null || bmLayer.m40476a(bmTrack.getName()) == null) {
            return;
        }
        this.f18760f.m40482a((BmDrawItem) this.f19091g, (short) i10);
        this.f18760f.m40484b();
    }
}
