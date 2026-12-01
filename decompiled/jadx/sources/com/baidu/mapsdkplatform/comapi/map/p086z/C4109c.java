package com.baidu.mapsdkplatform.comapi.map.p086z;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import com.baidu.mapapi.map.BM3DModelOptions;
import com.baidu.mapapi.map.track.TraceAnimationListener;
import com.baidu.mapapi.map.track.TraceOptions;
import com.baidu.mapapi.map.track.TraceOverlay;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapsdkplatform.comapi.map.C4083b;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.platform.comapi.UIMsg;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.C7642a0;
import com.baidu.platform.comapi.map.C7672q;
import com.baidu.platform.comapi.map.C7681z;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.baidu.platform.comapi.map.MapTextureView;
import com.baidu.platform.comapi.util.AbstractHandlerC7696i;
import com.baidu.platform.comapi.util.MapTaskManager;
import com.baidu.platform.comjni.engine.MessageProxy;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.map.z.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4109c {

    /* JADX INFO: renamed from: a */
    private C4107a f20548a;

    /* JADX INFO: renamed from: b */
    private C4083b f20549b;

    /* JADX INFO: renamed from: c */
    private int f20550c;

    /* JADX INFO: renamed from: d */
    private TraceAnimationListener f20551d;

    /* JADX INFO: renamed from: f */
    private InterfaceC4108b f20553f;

    /* JADX INFO: renamed from: g */
    private MapSurfaceView f20554g;

    /* JADX INFO: renamed from: h */
    private MapTextureView f20555h;

    /* JADX INFO: renamed from: e */
    private e f20552e = new e();

    /* JADX INFO: renamed from: i */
    private volatile boolean f20556i = false;

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.map.z.c$a */
    public class a implements InterfaceC4108b {
        public a() {
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.p086z.InterfaceC4108b
        /* JADX INFO: renamed from: a */
        public void mo17802a(TraceOverlay traceOverlay) {
            C4109c.this.m17817e(traceOverlay);
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.p086z.InterfaceC4108b
        /* JADX INFO: renamed from: b */
        public void mo17803b(TraceOverlay traceOverlay) {
            C4109c.this.m17819a();
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.p086z.InterfaceC4108b
        /* JADX INFO: renamed from: c */
        public void mo17804c(TraceOverlay traceOverlay) {
            C4109c.this.m17815c(traceOverlay);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.map.z.c$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TraceOverlay f20558a;

        public b(TraceOverlay traceOverlay) {
            this.f20558a = traceOverlay;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C4109c.this.f20548a == null || C4109c.this.f20549b == null) {
                return;
            }
            C4109c.this.m17816d(this.f20558a);
            C4109c.this.f20548a.m17794a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.map.z.c$c */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C4109c.this.f20548a.m17794a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.map.z.c$d */
    public class d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TraceOverlay f20561a;

        public d(TraceOverlay traceOverlay) {
            this.f20561a = traceOverlay;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4109c.this.m17816d(this.f20561a);
            C4109c.this.f20548a.m17794a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.map.z.c$e */
    @SuppressLint({"HandlerLeak"})
    public class e extends AbstractHandlerC7696i {
        public e() {
            super(Looper.getMainLooper());
        }

        @Override // com.baidu.platform.comapi.util.AbstractHandlerC7696i
        /* JADX INFO: renamed from: a */
        public void mo16916a(Message message) {
            int i10 = message.what;
            if (i10 != 65302) {
                if (i10 != 65303 || C4109c.this.f20551d == null) {
                    return;
                }
                C4109c.this.f20551d.onTraceUpdatePosition(CoordUtil.mc2ll(new GeoPoint(message.arg2 / 100.0f, message.arg1 / 100.0f)));
                return;
            }
            int i11 = message.arg1;
            if (i11 > 0 && i11 <= 1000 && C4109c.this.f20551d != null) {
                C4109c.this.f20551d.onTraceAnimationUpdate(message.arg1 / 10.0f);
            }
            if (message.arg2 != 1 || C4109c.this.f20551d == null) {
                return;
            }
            C4109c.this.f20551d.onTraceAnimationFinish();
        }
    }

    public C4109c(MapTextureView mapTextureView) {
        this.f20550c = 1;
        if (mapTextureView == null) {
            return;
        }
        this.f20548a = new C4107a();
        this.f20555h = mapTextureView;
        this.f20549b = mapTextureView.getBaseMap();
        mapTextureView.addOverlay(this.f20548a);
        this.f20548a.SetOverlayShow(true);
        this.f20550c = 2;
    }

    /* JADX INFO: renamed from: a */
    private Bundle m17806a(BM3DModelOptions bM3DModelOptions) {
        if (bM3DModelOptions == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("icon_3D", 1);
        bundle.putInt("modelType", bM3DModelOptions.getBM3DModelType().ordinal());
        bundle.putString("modelPath", bM3DModelOptions.getModelPath());
        bundle.putString("modelName", bM3DModelOptions.getModelName());
        bundle.putFloat("scale", bM3DModelOptions.getScale());
        bundle.putBoolean("zoomFixed", bM3DModelOptions.isZoomFixed());
        bundle.putInt("yawAxis", bM3DModelOptions.getYawAxis());
        bundle.putFloat("rotateX", bM3DModelOptions.getRotateX());
        bundle.putFloat("rotateY", bM3DModelOptions.getRotateY());
        bundle.putFloat("rotateZ", bM3DModelOptions.getRotateZ());
        bundle.putFloat("offsetX", bM3DModelOptions.getOffsetX());
        bundle.putFloat("offsetY", bM3DModelOptions.getOffsetY());
        bundle.putFloat("offsetZ", bM3DModelOptions.getOffsetZ());
        if (bM3DModelOptions.isSkeletonAnimationEnable()) {
            bundle.putInt("animationIndex", bM3DModelOptions.getAnimationIndex());
            bundle.putBoolean("animationIsEnable", bM3DModelOptions.isSkeletonAnimationEnable());
            bundle.putInt("animationRepeatCount", bM3DModelOptions.getAnimationRepeatCount());
            bundle.putFloat("animationSpeed", bM3DModelOptions.getAnimationSpeed());
        }
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    private List<GeoPoint> m17811b(TraceOverlay traceOverlay) {
        if (traceOverlay == null || traceOverlay.getPoints() == null) {
            return null;
        }
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        ArrayList arrayList = new ArrayList();
        for (LatLng latLng : traceOverlay.getPoints()) {
            arrayList.add(CoordUtil.ll2mc(latLng));
            builder.include(latLng);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m17816d(TraceOverlay traceOverlay) {
        if (this.f20548a == null || traceOverlay == null) {
            return;
        }
        boolean zIsAnimate = traceOverlay.isAnimate();
        this.f20548a.m17796a(zIsAnimate, traceOverlay.getAnimationTime(), traceOverlay.getAnimationDuration(), traceOverlay.getAnimationType());
        this.f20548a.m17798b(traceOverlay.isRotateWhenTrack());
        C7672q c7672q = new C7672q(new C7681z().m40932a(-15794282).m40934b(14));
        c7672q.m40921a(m17811b(traceOverlay));
        if (traceOverlay.isUseColorArray()) {
            c7672q.m40922a(traceOverlay.isUseColorArray());
            int[] iArrM17809a = m17809a(traceOverlay);
            for (int i10 = 0; i10 < iArrM17809a.length; i10++) {
                int i11 = iArrM17809a[i10];
                iArrM17809a[i10] = ((i11 >> 16) & 255) | ((-16777216) & i11) | ((i11 & 255) << 16) | (65280 & i11);
            }
            c7672q.m40923a(iArrM17809a);
        }
        c7672q.m40920a(new C7642a0().m40783d(-1).m40932a(traceOverlay.getColor()).m40934b(traceOverlay.getWidth()));
        c7672q.f37139c = traceOverlay.isTrackMove();
        c7672q.f37140d = traceOverlay.isPointMove();
        c7672q.f37141e = !traceOverlay.isDataReduction();
        c7672q.f37142f = !traceOverlay.isDataSmooth();
        c7672q.f37146j = traceOverlay.isTrackBloom();
        c7672q.f37147k = traceOverlay.getBloomSpeed();
        c7672q.m40896a(zIsAnimate, traceOverlay.getAnimationTime(), traceOverlay.getAnimationType());
        if (traceOverlay.getIcon() != null) {
            c7672q.f37144h = false;
            this.f20548a.setParam(m17805a(traceOverlay.getIcon().getBitmap()));
        }
        BM3DModelOptions icon3D = traceOverlay.getIcon3D();
        if (icon3D != null) {
            c7672q.f37144h = true;
            this.f20548a.setParam(m17806a(icon3D));
        }
        this.f20548a.m17797a(c7672q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m17817e(TraceOverlay traceOverlay) {
        if (traceOverlay == null || this.f20548a == null) {
            return;
        }
        boolean zIsStatusChanged = traceOverlay.isStatusChanged();
        C4107a c4107a = this.f20548a;
        if (!zIsStatusChanged) {
            c4107a.clear();
            MapTaskManager.getDefaultThreadPool().execute(new d(traceOverlay));
        } else {
            c4107a.m17795a(traceOverlay.isOnPause());
            this.f20548a.m17800c(true);
            MapTaskManager.getDefaultThreadPool().execute(new c());
        }
    }

    /* JADX INFO: renamed from: c */
    public void m17822c() {
        this.f20553f = new a();
        MessageProxy.registerMessageHandler(UIMsg.MsgDefine.V_WM_TRACK_MOVE_PROGRESS, this.f20552e);
        MessageProxy.registerMessageHandler(UIMsg.MsgDefine.V_WM_TRACK_MOVE_POSITION, this.f20552e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public boolean m17815c(TraceOverlay traceOverlay) {
        if (traceOverlay != null && this.f20548a != null) {
            m17824e();
        }
        return false;
    }

    public C4109c(MapSurfaceView mapSurfaceView) {
        this.f20550c = 1;
        if (mapSurfaceView == null) {
            return;
        }
        this.f20548a = new C4107a();
        this.f20554g = mapSurfaceView;
        this.f20549b = mapSurfaceView.getBaseMap();
        mapSurfaceView.addOverlay(this.f20548a);
        this.f20548a.SetOverlayShow(true);
        this.f20550c = 1;
    }

    /* JADX INFO: renamed from: b */
    public C4107a m17821b() {
        return this.f20548a;
    }

    /* JADX INFO: renamed from: e */
    public void m17824e() {
        MapTextureView mapTextureView;
        MapSurfaceView mapSurfaceView;
        MessageProxy.unRegisterMessageHandler(UIMsg.MsgDefine.V_WM_TRACK_MOVE_PROGRESS, this.f20552e);
        MessageProxy.unRegisterMessageHandler(UIMsg.MsgDefine.V_WM_TRACK_MOVE_POSITION, this.f20552e);
        int i10 = this.f20550c;
        if (i10 == 1 && (mapSurfaceView = this.f20554g) != null) {
            mapSurfaceView.removeOverlay(this.f20548a);
        } else if (i10 == 2 && (mapTextureView = this.f20555h) != null) {
            mapTextureView.removeOverlay(this.f20548a);
        }
        if (this.f20551d != null) {
            this.f20551d = null;
        }
        this.f20556i = true;
    }

    /* JADX INFO: renamed from: a */
    public TraceOverlay m17818a(TraceOptions traceOptions) {
        if (traceOptions == null) {
            return null;
        }
        TraceOverlay overlay = traceOptions.getOverlay();
        overlay.mListener = this.f20553f;
        MapTaskManager.getDefaultThreadPool().execute(new b(overlay));
        return overlay;
    }

    /* JADX INFO: renamed from: a */
    public void m17819a() {
        C4107a c4107a = this.f20548a;
        if (c4107a == null) {
            return;
        }
        c4107a.clear();
        this.f20548a.m17794a();
    }

    /* JADX INFO: renamed from: a */
    private int[] m17809a(TraceOverlay traceOverlay) {
        if (traceOverlay == null || traceOverlay.getColors() == null) {
            return null;
        }
        return traceOverlay.getColors();
    }

    /* JADX INFO: renamed from: a */
    public void m17820a(TraceAnimationListener traceAnimationListener) {
        this.f20551d = traceAnimationListener;
    }

    /* JADX INFO: renamed from: a */
    private Bundle m17805a(Bitmap bitmap) {
        MessageDigest messageDigest = null;
        if (bitmap == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putInt(RouteGuideParams.RGKey.ExpandMap.ImageWidth, bitmap.getWidth());
        bundle.putInt(RouteGuideParams.RGKey.ExpandMap.ImageHeight, bitmap.getHeight());
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getWidth() * bitmap.getHeight() * 4);
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        bundle.putByteArray("image_data", bArrArray);
        try {
            messageDigest = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e10) {
            e10.printStackTrace();
        }
        if (messageDigest != null) {
            messageDigest.update(bArrArray, 0, bArrArray.length);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder("");
            for (byte b10 : bArrDigest) {
                sb2.append(Integer.toString((b10 & 255) + 256, 16).substring(1));
            }
            bundle.putString("image_hashcode", sb2.toString());
        }
        return bundle;
    }

    /* JADX INFO: renamed from: d */
    public boolean m17823d() {
        return this.f20556i;
    }
}
