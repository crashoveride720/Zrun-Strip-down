package com.baidu.p055ar;

import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLSurfaceView;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.baidu.p055ar.baidumap.MapDuMix;
import com.baidu.p055ar.baidumap.MapDuMixParams;
import com.baidu.p055ar.bean.ARConfig;
import com.baidu.p055ar.camera.CameraHandlerThread;
import com.baidu.p055ar.camera.CameraManager;
import com.baidu.p055ar.camera.DuMixRenderer;
import com.baidu.p055ar.statistic.StatisticApi;
import com.baidu.p055ar.statistic.StatisticConstants;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.ar.i */
/* JADX INFO: loaded from: classes.dex */
public class C3202i implements SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: ax */
    private DuMixInput f15167ax;

    /* JADX INFO: renamed from: ay */
    private DuMixOutput f15168ay;

    /* JADX INFO: renamed from: cA */
    private DuMixRenderer f15169cA;

    /* JADX INFO: renamed from: cD */
    private boolean f15172cD;

    /* JADX INFO: renamed from: cE */
    private String f15173cE;

    /* JADX INFO: renamed from: cF */
    private a f15174cF;

    /* JADX INFO: renamed from: cG */
    private IMockFrameAvailable f15175cG;

    /* JADX INFO: renamed from: cw */
    private NavigationController f15176cw;

    /* JADX INFO: renamed from: cx */
    private SurfaceTexture f15177cx;

    /* JADX INFO: renamed from: cy */
    private CameraHandlerThread f15178cy;

    /* JADX INFO: renamed from: d */
    private GLSurfaceView f15180d;

    /* JADX INFO: renamed from: l */
    private MapDuMix f15181l;
    private Context mContext;

    /* JADX INFO: renamed from: cz */
    private boolean f15179cz = false;

    /* JADX INFO: renamed from: cB */
    private int f15170cB = 1280;

    /* JADX INFO: renamed from: cC */
    private int f15171cC = CameraManager.DEFAULTHEIGHT;

    /* JADX INFO: renamed from: p */
    private MapDuMixParams f15182p = null;
    private boolean isDebug = false;

    /* JADX INFO: renamed from: com.baidu.ar.i$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo12806a(MapDuMix mapDuMix);
    }

    public C3202i(Context context, MapDuMix mapDuMix, NavigationController navigationController) {
        this.f15176cw = navigationController;
        this.f15181l = mapDuMix;
        this.mContext = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: a */
    public void m14087a(SurfaceTexture surfaceTexture, boolean z10) throws Throwable {
        boolean z11 = this.isDebug;
        CameraHandlerThread cameraHandlerThread = this.f15178cy;
        if (z11) {
            if (cameraHandlerThread != null) {
                cameraHandlerThread.stopPreview();
                this.f15178cy.releaseCamera();
                this.f15178cy.destoryThread();
            }
            this.f15175cG.onSurfaceTextureCreated(surfaceTexture, this.f15170cB, this.f15171cC);
            return;
        }
        if (cameraHandlerThread == null) {
            this.f15178cy = new CameraHandlerThread();
        }
        this.f15178cy.stopPreview();
        int rotation = ((Activity) this.mContext).getWindowManager().getDefaultDisplay().getRotation();
        CameraHandlerThread cameraHandlerThread2 = this.f15178cy;
        if (z10) {
            boolean z12 = this.f15179cz;
            cameraHandlerThread2.switchCamera(z12 ? 1 : 0, this.f15170cB, this.f15171cC);
        } else {
            boolean z13 = this.f15179cz;
            cameraHandlerThread2.openCamera(z13 ? 1 : 0, this.f15170cB, this.f15171cC, rotation);
        }
        this.f15178cy.setPreviewSurface(surfaceTexture);
        this.f15178cy.startPreview();
    }

    /* JADX INFO: renamed from: aa */
    private void m14090aa() {
        MapDuMix mapDuMix = this.f15181l;
        if (mapDuMix != null) {
            mapDuMix.release();
            this.f15181l = null;
        }
    }

    /* JADX INFO: renamed from: ab */
    private DuMixRenderer.InterfaceC3022a m14091ab() {
        return new DuMixRenderer.InterfaceC3022a() { // from class: com.baidu.ar.i.2
            @Override // com.baidu.p055ar.camera.DuMixRenderer.InterfaceC3022a
            /* JADX INFO: renamed from: a */
            public void mo13319a(SurfaceTexture surfaceTexture, SurfaceTexture surfaceTexture2) throws Throwable {
                C3202i.this.m14087a(surfaceTexture, false);
                C3202i.this.f15177cx = surfaceTexture;
                C3202i c3202i = C3202i.this;
                c3202i.f15167ax = new DuMixInput(surfaceTexture, c3202i.f15170cB, C3202i.this.f15171cC);
                C3202i.this.f15167ax.setFrontCamera(C3202i.this.f15179cz);
                C3202i c3202i2 = C3202i.this;
                c3202i2.f15168ay = new DuMixOutput(surfaceTexture2, c3202i2.f15170cB, C3202i.this.f15171cC);
                surfaceTexture2.setOnFrameAvailableListener(C3202i.this);
            }

            @Override // com.baidu.p055ar.camera.DuMixRenderer.InterfaceC3022a
            public void onSurfaceChanged(int i10, int i11) {
                if (C3202i.this.f15182p == null || C3202i.this.f15168ay == null) {
                    return;
                }
                C3202i.this.f15168ay.setOutputWidth(i10);
                C3202i.this.f15168ay.setOutputHeight(i11);
                C3202i.this.f15182p.setShareContext(null);
                C3202i.this.f15182p.setUseTextureIO(false);
                C3202i.this.f15182p.setHeight(C3202i.this.f15171cC);
                C3202i.this.f15182p.setWidth(C3202i.this.f15170cB);
                C3202i c3202i = C3202i.this;
                c3202i.f15181l = c3202i.m14103ac();
                if (C3202i.this.f15174cF != null && !C3202i.this.f15172cD) {
                    C3202i.this.f15174cF.mo12806a(C3202i.this.f15181l);
                    C3202i.this.f15181l.setup(C3202i.this.f15167ax, C3202i.this.f15168ay, C3202i.this.f15176cw.createMapDuMixCallback());
                    C3202i.this.f15172cD = true;
                }
                C3202i.this.f15181l.changeOutputSize(i10, i11);
            }
        };
    }

    /* JADX INFO: renamed from: Z */
    public void m14101Z() {
        CameraHandlerThread cameraHandlerThread = this.f15178cy;
        if (cameraHandlerThread != null) {
            cameraHandlerThread.stopPreview();
            this.f15178cy.releaseCamera();
            this.f15178cy.destoryThread();
            this.f15178cy = null;
        }
        DuMixRenderer duMixRenderer = this.f15169cA;
        if (duMixRenderer != null) {
            duMixRenderer.release();
            this.f15169cA = null;
        }
        SurfaceTexture surfaceTexture = this.f15177cx;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.f15177cx = null;
        }
        m14090aa();
    }

    /* JADX INFO: renamed from: ac */
    public MapDuMix m14103ac() {
        if (this.f15181l == null) {
            MapDuMix mapDuMix = MapDuMix.getInstance(this.mContext, this.f15182p);
            this.f15181l = mapDuMix;
            mapDuMix.addLuaMsgListener(this.f15176cw);
        }
        return this.f15181l;
    }

    /* JADX INFO: renamed from: b */
    public void m14105b(String str, boolean z10) {
        this.f15173cE = str;
        if (this.f15181l != null) {
            this.f15181l.loadCase(!TextUtils.isEmpty(str) ? this.f15173cE : ARConfig.getNavigation3DofARKey());
        }
        if (z10) {
            HashMap map = new HashMap();
            map.put("type", "3DOF-NPC");
            map.put("cuid", ARConfig.getCUID());
            StatisticApi.onEvent(StatisticConstants.NAVIGATION_START_SUCCESS, map);
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        GLSurfaceView gLSurfaceView = this.f15180d;
        if (gLSurfaceView != null) {
            gLSurfaceView.requestRender();
        }
    }

    public void onPause() {
        CameraHandlerThread cameraHandlerThread = this.f15178cy;
        if (cameraHandlerThread != null) {
            cameraHandlerThread.stopPreview();
            this.f15178cy.releaseCamera();
        }
    }

    public void onResume() {
        SurfaceTexture surfaceTexture = this.f15177cx;
        if (surfaceTexture != null) {
            m14087a(surfaceTexture, false);
        }
    }

    public void setDebug(boolean z10) {
        this.isDebug = z10;
    }

    public void setFrameAvailableListener(IMockFrameAvailable iMockFrameAvailable) {
        this.f15175cG = iMockFrameAvailable;
    }

    /* JADX INFO: renamed from: b */
    public void m14104b(int i10, int i11) {
        this.f15170cB = i10;
        this.f15171cC = i11;
    }

    /* JADX INFO: renamed from: a */
    public void m14102a(GLSurfaceView gLSurfaceView, MapDuMixParams mapDuMixParams, a aVar) {
        this.f15182p = mapDuMixParams;
        this.f15174cF = aVar;
        this.f15180d = gLSurfaceView;
        DuMixRenderer duMixRenderer = new DuMixRenderer(m14091ab());
        this.f15169cA = duMixRenderer;
        this.f15180d.setRenderer(duMixRenderer);
        this.f15180d.setRenderMode(0);
        this.f15180d.setOnTouchListener(new View.OnTouchListener() { // from class: com.baidu.ar.i.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (C3202i.this.f15181l != null) {
                    return C3202i.this.f15181l.onTouch(view, motionEvent);
                }
                return false;
            }
        });
    }
}
