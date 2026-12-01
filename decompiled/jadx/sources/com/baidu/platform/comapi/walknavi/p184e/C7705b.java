package com.baidu.platform.comapi.walknavi.p184e;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.baidu.bikenavi.C3594R;
import com.baidu.mapapi.map.MapLanguage;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.platform.comapi.walknavi.AbstractC7698a;
import com.baidu.platform.comapi.wnplatform.option.EngineOptions;
import com.baidu.platform.comapi.wnplatform.p209d.C7799a;
import com.baidu.platform.comapi.wnplatform.p223p.p224p.C7865a;
import com.baidu.platform.comapi.wnplatform.p223p.p225q.C7867b;
import com.baidu.platform.comjni.bikenavi.JNIEngineManager;
import com.baidu.platform.comjni.jninative.EngineCommonConfig;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.e.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7705b extends AbstractC7698a {

    /* JADX INFO: renamed from: f */
    private EngineOptions f37376f;

    /* JADX INFO: renamed from: a */
    private JNIEngineManager f37371a = null;

    /* JADX INFO: renamed from: b */
    private long f37372b = 0;

    /* JADX INFO: renamed from: c */
    private long f37373c = 0;

    /* JADX INFO: renamed from: d */
    private long f37374d = 0;

    /* JADX INFO: renamed from: e */
    private InterfaceC7704a f37375e = null;

    /* JADX INFO: renamed from: g */
    private int f37377g = 0;

    /* JADX INFO: renamed from: h */
    private Handler f37378h = new a();

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.e.b$a */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                if (C7705b.this.f37375e != null) {
                    C7705b.this.f37375e.engineInitFail();
                    C7705b.this.f37375e = null;
                    return;
                }
                return;
            }
            if (i10 == 16 || i10 == 32) {
                C7705b c7705b = C7705b.this;
                c7705b.f37377g = message.what | c7705b.f37377g;
                if (C7705b.this.f37375e == null || C7705b.this.f37377g != 48) {
                    return;
                }
                C7705b.this.f37375e.engineInitSuccess();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.e.b$b */
    public class b extends Thread {

        /* JADX INFO: renamed from: a */
        private EngineCommonConfig f37380a;

        /* JADX INFO: renamed from: b */
        private long f37381b;

        public b(long j10, EngineCommonConfig engineCommonConfig) {
            this.f37381b = j10;
            this.f37380a = engineCommonConfig;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            long[] jArr = {0};
            int iInitBaseManager = C7705b.this.f37371a.initBaseManager(this.f37380a, this.f37381b, jArr);
            Log.d("ret====", "ret：" + iInitBaseManager);
            C7705b c7705b = C7705b.this;
            if (iInitBaseManager != 0) {
                Message.obtain(c7705b.f37378h, 1).sendToTarget();
            } else {
                c7705b.f37372b = jArr[0];
                Message.obtain(C7705b.this.f37378h, 16).sendToTarget();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.e.b$c */
    public class c extends Thread {

        /* JADX INFO: renamed from: a */
        private Context f37383a;

        public c(Context context) {
            this.f37383a = context;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (C7865a.m42385c(this.f37383a)) {
                Message.obtain(C7705b.this.f37378h, 32).sendToTarget();
                return;
            }
            C7799a.m42014a("InitResourceThread  error");
            Log.d("InitResourceThread", "InitResourceThread  error");
            Message.obtain(C7705b.this.f37378h, 1).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: c */
    private long m41151c(int i10) {
        JNIEngineManager jNIEngineManager = this.f37371a;
        if (jNIEngineManager != null) {
            long j10 = this.f37372b;
            if (j10 != 0) {
                long[] jArr = {0};
                try {
                    jNIEngineManager.getSubSysHandle(j10, i10, jArr);
                } catch (Exception e10) {
                    C7799a.m42017b(e10.getMessage());
                }
                return jArr[0];
            }
        }
        return 0L;
    }

    /* JADX INFO: renamed from: g */
    private synchronized void m41154g() {
        JNIEngineManager jNIEngineManager = this.f37371a;
        if (jNIEngineManager != null) {
            this.f37376f = null;
            jNIEngineManager.uninitBaseManager(this.f37372b);
            this.f37373c = 0L;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m41155a(Context context, long j10, EngineOptions engineOptions, InterfaceC7704a interfaceC7704a) {
        this.f37375e = interfaceC7704a;
        this.f37376f = engineOptions;
        if (this.f37377g == 48) {
            if (interfaceC7704a != null) {
                interfaceC7704a.engineInitSuccess();
                return;
            }
            return;
        }
        EngineCommonConfig engineCommonConfig = new EngineCommonConfig();
        int iMin = Math.min(C7867b.m42392b().m42395d(), 800);
        engineCommonConfig.mStreetPicWidth = iMin;
        engineCommonConfig.mStreetPicHeight = (iMin * 3) / 5;
        engineCommonConfig.mStreetPicQuality = 80;
        engineCommonConfig.mNoExistSensor = false;
        if (engineOptions != null) {
            MapLanguage languageType = engineOptions.getLanguageType();
            if (languageType != null) {
                engineCommonConfig.enLanguageType = languageType.ordinal();
            }
            engineCommonConfig.routeCustomWidth = engineOptions.getRouteCustomWidth();
            Bundle bundleM41147a = m41147a(engineOptions.getCompassCustomBitmap());
            engineCommonConfig.compassCustomRes = bundleM41147a;
            if (bundleM41147a == null && MapLanguage.ENGLISH == languageType) {
                engineCommonConfig.compassCustomRes = m41147a(BitmapFactory.decodeResource(context.getResources(), C3594R.drawable.icon_compass_en));
            }
            Bundle bundleM41147a2 = m41147a(engineOptions.getEndPointCustomBitmap());
            engineCommonConfig.endPointCustomRes = bundleM41147a2;
            if (bundleM41147a2 == null && MapLanguage.ENGLISH == languageType) {
                engineCommonConfig.endPointCustomRes = m41147a(BitmapFactory.decodeResource(context.getResources(), C3594R.drawable.icon_arrive_en));
            }
            engineCommonConfig.routeNormalCustomRes = m41147a(engineOptions.getRouteNormalCustomBitmap());
            engineCommonConfig.routePassedCustomRes = m41147a(engineOptions.getRoutePassedCustomBitmap());
            Bundle bundleM41147a3 = m41147a(engineOptions.getFacilityForbiddenCustomBitmap());
            engineCommonConfig.facilityForbiddenCustomRes = bundleM41147a3;
            if (bundleM41147a3 == null && MapLanguage.ENGLISH == languageType) {
                engineCommonConfig.facilityForbiddenCustomRes = m41147a(BitmapFactory.decodeResource(context.getResources(), C3594R.drawable.icon_route_walk_type_forbidden_en));
            }
            Bundle bundleM41147a4 = m41147a(engineOptions.getFacilityRetrogradeCustomBitmap());
            engineCommonConfig.facilityRetrogradeCustomRes = bundleM41147a4;
            if (bundleM41147a4 == null && MapLanguage.ENGLISH == languageType) {
                engineCommonConfig.facilityRetrogradeCustomRes = m41147a(BitmapFactory.decodeResource(context.getResources(), C3594R.drawable.icon_route_walk_type_retrograde_en));
            }
            Bundle bundleM41147a5 = m41147a(engineOptions.getLightWaitCustomBitmap());
            engineCommonConfig.lightWaitCustomRes = bundleM41147a5;
            if (bundleM41147a5 == null && MapLanguage.ENGLISH == languageType) {
                engineCommonConfig.lightWaitCustomRes = m41147a(BitmapFactory.decodeResource(context.getResources(), C3594R.drawable.icon_light_wait_en));
            }
            Bundle bundleM41147a6 = m41147a(engineOptions.getLightAttentionCustomBitmap());
            engineCommonConfig.lightAttentionCustomRes = bundleM41147a6;
            if (bundleM41147a6 == null && MapLanguage.ENGLISH == languageType) {
                engineCommonConfig.lightAttentionCustomRes = m41147a(BitmapFactory.decodeResource(context.getResources(), C3594R.drawable.icon_light_notice_en));
            }
            Bundle bundleM41147a7 = m41147a(engineOptions.getLightPassCustomBitmap());
            engineCommonConfig.lightPassCustomBitmap = bundleM41147a7;
            if (bundleM41147a7 == null && MapLanguage.ENGLISH == languageType) {
                engineCommonConfig.lightPassCustomBitmap = m41147a(BitmapFactory.decodeResource(context.getResources(), C3594R.drawable.icon_light_pass_en));
            }
        }
        this.f37371a = new JNIEngineManager();
        new b(j10, engineCommonConfig).start();
        new c(context).start();
    }

    /* JADX INFO: renamed from: d */
    public long m41159d() {
        if (this.f37373c == 0) {
            this.f37373c = m41151c(0);
        }
        return this.f37373c;
    }

    /* JADX INFO: renamed from: e */
    public int m41160e() {
        return this.f37377g;
    }

    /* JADX INFO: renamed from: f */
    public void m41161f() {
        JNIEngineManager jNIEngineManager = this.f37371a;
        if (jNIEngineManager != null) {
            jNIEngineManager.unInitBaseAr(this.f37372b);
        }
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public boolean ready() {
        return true;
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public synchronized void release() {
        m41154g();
        this.f37371a = null;
        this.f37373c = 0L;
        this.f37374d = 0L;
        this.f37377g = 0;
        this.f37372b = 0L;
        this.f37375e = null;
        this.f37376f = null;
    }

    /* JADX INFO: renamed from: b */
    public EngineOptions m41157b() {
        return this.f37376f;
    }

    /* JADX INFO: renamed from: c */
    public long m41158c() {
        if (this.f37374d == 0) {
            this.f37374d = m41151c(1);
        }
        return this.f37374d;
    }

    /* JADX INFO: renamed from: a */
    public boolean m41156a(long j10) {
        return this.f37371a.initBaseAr(this.f37372b, j10) == 0;
    }

    /* JADX INFO: renamed from: a */
    private Bundle m41147a(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bundle bundle = new Bundle();
        bundle.putInt(RouteGuideParams.RGKey.ExpandMap.ImageWidth, width);
        bundle.putInt(RouteGuideParams.RGKey.ExpandMap.ImageHeight, height);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(width * height * 4);
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        bundle.putByteArray("image_data", byteBufferAllocate.array());
        return bundle;
    }
}
