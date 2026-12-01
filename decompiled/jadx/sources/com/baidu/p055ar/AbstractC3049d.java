package com.baidu.p055ar;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import com.baidu.p055ar.arplay.core.pixel.PixelReadParams;
import com.baidu.p055ar.arplay.core.pixel.PixelRotation;
import com.baidu.p055ar.arrender.IARRenderer;
import com.baidu.p055ar.lua.LuaMsgListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3049d implements C2980bb.a {

    /* JADX INFO: renamed from: E */
    private C3151gc f14567E;

    /* JADX INFO: renamed from: F */
    private C3140fs f14568F;

    /* JADX INFO: renamed from: G */
    private C2980bb f14569G;

    /* JADX INFO: renamed from: H */
    private C3063dh f14570H;

    /* JADX INFO: renamed from: I */
    private InterfaceC3125fe f14571I;

    /* JADX INFO: renamed from: ab */
    private C3101ej f14572ab;

    /* JADX INFO: renamed from: ac */
    private a f14573ac;

    /* JADX INFO: renamed from: al */
    private String f14574al;

    /* JADX INFO: renamed from: am */
    private JSONObject f14575am;

    /* JADX INFO: renamed from: an */
    private HashMap<String, InterfaceC3061df> f14576an;

    /* JADX INFO: renamed from: ar */
    private C2980bb.b f14580ar;

    /* JADX INFO: renamed from: as */
    protected int f14581as;
    private Context mContext;
    private Handler mHandler;
    protected int mInputHeight;
    protected int mInputWidth;
    protected int mOutputHeight;
    protected int mOutputWidth;

    /* JADX INFO: renamed from: ao */
    private List<InterfaceC3068dj> f14577ao = new ArrayList();

    /* JADX INFO: renamed from: ap */
    private boolean f14578ap = false;

    /* JADX INFO: renamed from: aq */
    private List<String> f14579aq = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: at */
    protected boolean f14582at = true;
    protected boolean mIsFrontCamera = true;

    /* JADX INFO: renamed from: au */
    private boolean f14583au = true;

    /* JADX INFO: renamed from: com.baidu.ar.d$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo13285a(String str, InterfaceC3061df interfaceC3061df);
    }

    /* JADX INFO: renamed from: u */
    private boolean m13379u() {
        C2980bb c2980bb = this.f14569G;
        if (c2980bb == null || c2980bb.m13122bp() == null) {
            return false;
        }
        return this.f14569G.m13122bp().isSyncInputContent();
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x004f, code lost:
    
        if (r2 != 270) goto L33;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m13384a(InterfaceC3068dj interfaceC3068dj, InterfaceC3061df interfaceC3061df) {
        PixelRotation pixelRotation;
        if (interfaceC3068dj == null) {
            C3264kf.m14458b("AbstractAR", "addDetector error!!! detector is null!!!");
            return;
        }
        if ((interfaceC3068dj instanceof AbstractC3064di) && this.f14569G != null) {
            this.f14577ao.add(interfaceC3068dj);
            AbstractC3064di abstractC3064di = (AbstractC3064di) interfaceC3068dj;
            abstractC3064di.m13484a(this.mHandler);
            abstractC3064di.m13488s(this.f14578ap);
            PixelReadParams pixelReadParamsMo13486cT = abstractC3064di.mo13486cT();
            if (this.f14582at && pixelReadParamsMo13486cT.getIsPortrait()) {
                pixelRotation = this.mIsFrontCamera ? PixelRotation.RotateRightFlipHorizontal : PixelRotation.RotateRight;
                pixelReadParamsMo13486cT.setPixelRotate(pixelRotation);
            } else if (!this.f14582at) {
                int i10 = this.f14581as;
                if (i10 == 0) {
                    pixelRotation = PixelRotation.FlipVertical;
                } else if (i10 == 90) {
                    pixelRotation = PixelRotation.RotateRightFlipVertical;
                } else if (i10 == 180) {
                    pixelRotation = PixelRotation.FlipHorizontal;
                }
                pixelReadParamsMo13486cT.setPixelRotate(pixelRotation);
            }
            this.f14569G.createPixelReader(pixelReadParamsMo13486cT, abstractC3064di);
        }
        C3063dh c3063dh = this.f14570H;
        if (c3063dh != null) {
            c3063dh.m13481a(interfaceC3068dj, interfaceC3061df);
        }
    }

    public void adjust(HashMap<String, Object> map) {
        boolean z10;
        if (map == null) {
            return;
        }
        String str = (String) map.get("detect_sync");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if ("sync".equals(str)) {
            z10 = true;
        } else {
            "async".equals(str);
            z10 = false;
        }
        boolean z11 = m13379u() ? true : z10;
        if (z11 != this.f14578ap) {
            this.f14578ap = z11;
            for (InterfaceC3068dj interfaceC3068dj : this.f14577ao) {
                if (interfaceC3068dj != null && (interfaceC3068dj instanceof AbstractC3064di)) {
                    ((AbstractC3064di) interfaceC3068dj).m13488s(this.f14578ap);
                }
                C3063dh c3063dh = this.f14570H;
                if (c3063dh != null) {
                    c3063dh.m13479a((AbstractC3064di) interfaceC3068dj);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m13397b(boolean z10) {
        this.mIsFrontCamera = z10;
        for (InterfaceC3068dj interfaceC3068dj : this.f14577ao) {
            if ((interfaceC3068dj instanceof AbstractC3064di) && this.f14569G != null) {
                PixelReadParams pixelReadParamsMo13486cT = ((AbstractC3064di) interfaceC3068dj).mo13486cT();
                if (this.f14582at && pixelReadParamsMo13486cT.getIsPortrait()) {
                    PixelRotation pixelRotation = z10 ? PixelRotation.RotateRightFlipHorizontal : PixelRotation.RotateRight;
                    pixelReadParamsMo13486cT.setPixelRotate(pixelRotation);
                    this.f14569G.updatePixelReader(pixelReadParamsMo13486cT, pixelRotation);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m13398c(String str, InterfaceC3061df interfaceC3061df) {
        if (this.f14577ao == null || TextUtils.isEmpty(str) || interfaceC3061df == null) {
            return;
        }
        for (InterfaceC3068dj interfaceC3068dj : this.f14577ao) {
            if (interfaceC3068dj != null && str.equals(interfaceC3068dj.getName()) && (interfaceC3068dj instanceof AbstractC3057db)) {
                ((AbstractC3057db) interfaceC3068dj).m13423c(interfaceC3061df);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m13399d(HashMap<String, Object> map) {
        C3140fs c3140fs = this.f14568F;
        if (c3140fs != null) {
            c3140fs.m13745b(1902, map);
        }
    }

    public final Context getContext() {
        return this.mContext;
    }

    public String getFaceModelPath() {
        return this.f14574al;
    }

    public SparseArray<C3150gb> getMdlConfigs() {
        C3151gc c3151gc = this.f14567E;
        if (c3151gc != null) {
            return c3151gc.m13826ev();
        }
        C3264kf.m14458b("AbstractAR", "mMdlConfigParams is null.");
        return new SparseArray<>();
    }

    /* JADX INFO: renamed from: k */
    public void m13400k(String str) {
        List<String> list = this.f14579aq;
        if (list == null || list.contains(str)) {
            return;
        }
        this.f14579aq.add(str);
    }

    /* JADX INFO: renamed from: l */
    public void m13401l(String str) {
        List<String> list = this.f14579aq;
        if (list != null) {
            list.remove(str);
        }
    }

    public void onCaseCreate(String str) {
    }

    public void onCaseDestroy() {
    }

    @Override // com.baidu.p055ar.C2980bb.a
    public void onInputSizeChange(int i10, int i11) {
        C2980bb c2980bb = this.f14569G;
        if (c2980bb == null) {
            return;
        }
        this.mInputWidth = c2980bb.m13122bp().getInputWidth();
        this.mInputHeight = this.f14569G.m13122bp().getInputHeight();
    }

    public void pause() {
    }

    /* JADX INFO: renamed from: r */
    public void m13402r() {
        List<String> list = this.f14579aq;
        if (list != null) {
            list.clear();
        }
    }

    public void release() {
        HashMap<String, InterfaceC3061df> map = this.f14576an;
        if (map != null) {
            for (Map.Entry<String, InterfaceC3061df> entry : map.entrySet()) {
                m13392a(entry.getKey(), entry.getValue());
            }
            this.f14576an.clear();
            this.f14576an = null;
        }
        int size = this.f14577ao.size();
        InterfaceC3068dj[] interfaceC3068djArr = new InterfaceC3068dj[size];
        this.f14577ao.toArray(interfaceC3068djArr);
        for (int i10 = 0; i10 < size; i10++) {
            m13383a(interfaceC3068djArr[i10]);
        }
        this.f14577ao.clear();
        this.f14577ao = null;
        this.f14570H = null;
        this.f14571I = null;
        this.f14569G = null;
        this.f14572ab = null;
        this.f14568F = null;
        this.f14575am = null;
        this.mHandler = null;
        this.mContext = null;
    }

    public void resume() {
    }

    /* JADX INFO: renamed from: s */
    public boolean m13403s() {
        List<String> list = this.f14579aq;
        if (list != null && list.size() > 0) {
            return false;
        }
        for (InterfaceC3068dj interfaceC3068dj : this.f14577ao) {
            if (interfaceC3068dj != null && (interfaceC3068dj instanceof AbstractC3057db) && ((AbstractC3057db) interfaceC3068dj).m13424cM()) {
                return false;
            }
        }
        return true;
    }

    public void setFaceModelPath(String str) {
        this.f14574al = str;
    }

    public void setMdlConfigParams(C3151gc c3151gc) {
        this.f14567E = c3151gc;
    }

    public void setup(HashMap<String, Object> map) {
        if (map == null) {
            return;
        }
        String str = (String) map.get("detect_sync");
        if (!TextUtils.isEmpty(str) && "sync".equals(str)) {
            this.f14578ap = true;
        }
        if (m13379u()) {
            this.f14578ap = true;
        }
    }

    /* JADX INFO: renamed from: t */
    public final IARRenderer m13404t() {
        return this.f14569G;
    }

    /* JADX INFO: renamed from: b */
    public final void m13394b(InterfaceC3141ft interfaceC3141ft) {
        C3140fs c3140fs = this.f14568F;
        if (c3140fs != null) {
            c3140fs.m13747d(interfaceC3141ft);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m13395b(String str, InterfaceC3061df interfaceC3061df) {
        if (this.f14577ao == null || TextUtils.isEmpty(str) || interfaceC3061df == null) {
            return;
        }
        for (InterfaceC3068dj interfaceC3068dj : this.f14577ao) {
            if (interfaceC3068dj != null && str.equals(interfaceC3068dj.getName()) && (interfaceC3068dj instanceof AbstractC3057db)) {
                ((AbstractC3057db) interfaceC3068dj).m13422b(interfaceC3061df);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m13396b(List<String> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (String str : list) {
            List<String> list2 = this.f14579aq;
            if (list2 != null && !list2.contains(str)) {
                this.f14579aq.add(str);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m13393b(int i10, HashMap<String, Object> map) {
        C3140fs c3140fs = this.f14568F;
        if (c3140fs != null) {
            c3140fs.m13745b(i10, map);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m13381a(a aVar) {
        this.f14573ac = aVar;
    }

    /* JADX INFO: renamed from: a */
    public void m13382a(C3063dh c3063dh, C2980bb c2980bb, C3101ej c3101ej) {
        this.f14570H = c3063dh;
        this.f14569G = c2980bb;
        this.f14572ab = c3101ej;
        this.mInputWidth = c2980bb.m13122bp().getInputWidth();
        this.mInputHeight = c2980bb.m13122bp().getInputHeight();
        this.mOutputWidth = c2980bb.m13123bq().getOutputWidth();
        this.mOutputHeight = c2980bb.m13123bq().getOutputHeight();
        this.f14581as = c2980bb.m13122bp().getInputDegree();
        this.f14582at = c2980bb.m13122bp().isCameraInput();
        this.mIsFrontCamera = c2980bb.m13122bp().isFrontCamera();
        C2980bb.b bVar = new C2980bb.b() { // from class: com.baidu.ar.d.1
            @Override // com.baidu.p055ar.C2980bb.b
            /* JADX INFO: renamed from: a */
            public void mo13132a(int i10, int i11) {
                AbstractC3049d abstractC3049d = AbstractC3049d.this;
                abstractC3049d.mOutputWidth = i10;
                abstractC3049d.mOutputHeight = i11;
            }
        };
        this.f14580ar = bVar;
        c2980bb.m13116a(bVar);
        c2980bb.m13115a(this);
        if (m13379u()) {
            this.f14578ap = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m13383a(InterfaceC3068dj interfaceC3068dj) {
        C2980bb c2980bb;
        if (interfaceC3068dj == null) {
            C3264kf.m14458b("AbstractAR", "removeDetector error!!! detector is null!!!");
            return;
        }
        if ((interfaceC3068dj instanceof AbstractC3064di) && (c2980bb = this.f14569G) != null) {
            AbstractC3064di abstractC3064di = (AbstractC3064di) interfaceC3068dj;
            c2980bb.destroyPixelReader(abstractC3064di.mo13486cT(), abstractC3064di);
        }
        C3063dh c3063dh = this.f14570H;
        if (c3063dh != null) {
            c3063dh.m13480a(interfaceC3068dj);
        }
        List<InterfaceC3068dj> list = this.f14577ao;
        if (list != null) {
            list.remove(interfaceC3068dj);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m13380a(Context context, Looper looper) {
        this.mContext = context;
        this.mHandler = new Handler(looper);
    }

    /* JADX INFO: renamed from: a */
    public void m13385a(InterfaceC3125fe interfaceC3125fe) {
        this.f14571I = interfaceC3125fe;
    }

    /* JADX INFO: renamed from: a */
    public final void m13386a(InterfaceC3129fi interfaceC3129fi) {
        InterfaceC3125fe interfaceC3125fe = this.f14571I;
        if (interfaceC3125fe != null) {
            interfaceC3125fe.stop(interfaceC3129fi);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m13387a(C3140fs c3140fs) {
        this.f14568F = c3140fs;
    }

    /* JADX INFO: renamed from: a */
    public final void m13388a(InterfaceC3141ft interfaceC3141ft) {
        C3140fs c3140fs = this.f14568F;
        if (c3140fs != null) {
            c3140fs.m13746c(interfaceC3141ft);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m13389a(LuaMsgListener luaMsgListener) {
        C3140fs c3140fs = this.f14568F;
        if (c3140fs == null || c3140fs.m13748ei() == null) {
            return;
        }
        this.f14568F.m13748ei().addLuaMsgListener(luaMsgListener);
    }

    /* JADX INFO: renamed from: a */
    public void m13390a(JSONObject jSONObject) {
        this.f14575am = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m13391a(C3132fk c3132fk, InterfaceC3129fi interfaceC3129fi) {
        InterfaceC3125fe interfaceC3125fe = this.f14571I;
        if (interfaceC3125fe != null) {
            return interfaceC3125fe.start(c3132fk, interfaceC3129fi);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m13392a(String str, InterfaceC3061df interfaceC3061df) {
        if (this.f14573ac == null || TextUtils.isEmpty(str) || interfaceC3061df == null) {
            return false;
        }
        HashMap<String, InterfaceC3061df> map = this.f14576an;
        if (map != null) {
            map.remove(str);
        }
        return this.f14573ac.mo13285a(str, interfaceC3061df);
    }
}
