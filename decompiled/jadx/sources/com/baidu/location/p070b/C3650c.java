package com.baidu.location.p070b;

import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.location.Jni;
import com.baidu.location.ServiceC3747f;
import com.baidu.location.p075e.AbstractC3744f;
import com.baidu.location.p075e.C3738b;
import com.baidu.location.p075e.C3742d;
import com.baidu.location.p075e.C3746h;
import com.baidu.navisdk.comapi.mapcontrol.MapParams;
import com.baidu.p055ar.auth.FeatureCodes;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.UIMsg;
import com.hjq.permissions.Permission;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.location.b.c */
/* JADX INFO: loaded from: classes2.dex */
public class C3650c extends AbstractC3744f {

    /* JADX INFO: renamed from: eu */
    private static C3650c f16783eu;

    /* JADX INFO: renamed from: A */
    public int f16784A;

    /* JADX INFO: renamed from: B */
    public float f16785B;

    /* JADX INFO: renamed from: C */
    public float f16786C;

    /* JADX INFO: renamed from: D */
    public int f16787D;

    /* JADX INFO: renamed from: E */
    public int f16788E;

    /* JADX INFO: renamed from: F */
    public int f16789F;

    /* JADX INFO: renamed from: G */
    public int f16790G;

    /* JADX INFO: renamed from: H */
    public int f16791H;

    /* JADX INFO: renamed from: I */
    public int f16792I;

    /* JADX INFO: renamed from: J */
    public int f16793J;

    /* JADX INFO: renamed from: K */
    public int f16794K;

    /* JADX INFO: renamed from: L */
    public int f16795L;

    /* JADX INFO: renamed from: M */
    public int f16796M;

    /* JADX INFO: renamed from: N */
    public int f16797N;

    /* JADX INFO: renamed from: O */
    public boolean f16798O;

    /* JADX INFO: renamed from: P */
    public boolean f16799P;

    /* JADX INFO: renamed from: Q */
    public boolean f16800Q;

    /* JADX INFO: renamed from: R */
    public boolean f16801R;

    /* JADX INFO: renamed from: S */
    public boolean f16802S;

    /* JADX INFO: renamed from: T */
    public int f16803T;

    /* JADX INFO: renamed from: U */
    public boolean f16804U;

    /* JADX INFO: renamed from: V */
    public boolean f16805V;

    /* JADX INFO: renamed from: W */
    public int f16806W;

    /* JADX INFO: renamed from: X */
    public float f16807X;

    /* JADX INFO: renamed from: Y */
    public float f16808Y;

    /* JADX INFO: renamed from: Z */
    public float f16809Z;

    /* JADX INFO: renamed from: a */
    public boolean f16810a;

    /* JADX INFO: renamed from: aA */
    public int f16811aA;

    /* JADX INFO: renamed from: aB */
    public float f16812aB;

    /* JADX INFO: renamed from: aC */
    public int f16813aC;

    /* JADX INFO: renamed from: aD */
    public int f16814aD;

    /* JADX INFO: renamed from: aE */
    public int f16815aE;

    /* JADX INFO: renamed from: aF */
    public int f16816aF;

    /* JADX INFO: renamed from: aG */
    public int f16817aG;

    /* JADX INFO: renamed from: aH */
    public int f16818aH;

    /* JADX INFO: renamed from: aI */
    public int f16819aI;

    /* JADX INFO: renamed from: aJ */
    public int f16820aJ;

    /* JADX INFO: renamed from: aK */
    public float f16821aK;

    /* JADX INFO: renamed from: aL */
    public int f16822aL;

    /* JADX INFO: renamed from: aM */
    public int f16823aM;

    /* JADX INFO: renamed from: aN */
    public int f16824aN;

    /* JADX INFO: renamed from: aO */
    public int f16825aO;

    /* JADX INFO: renamed from: aP */
    public int f16826aP;

    /* JADX INFO: renamed from: aQ */
    public int f16827aQ;

    /* JADX INFO: renamed from: aR */
    public int f16828aR;

    /* JADX INFO: renamed from: aS */
    public int f16829aS;

    /* JADX INFO: renamed from: aT */
    public int f16830aT;

    /* JADX INFO: renamed from: aU */
    public int f16831aU;

    /* JADX INFO: renamed from: aV */
    public int f16832aV;

    /* JADX INFO: renamed from: aW */
    public int f16833aW;

    /* JADX INFO: renamed from: aX */
    public int f16834aX;

    /* JADX INFO: renamed from: aY */
    public int f16835aY;

    /* JADX INFO: renamed from: aZ */
    public float f16836aZ;

    /* JADX INFO: renamed from: aa */
    public float f16837aa;

    /* JADX INFO: renamed from: ab */
    public float f16838ab;

    /* JADX INFO: renamed from: ac */
    public float f16839ac;

    /* JADX INFO: renamed from: ad */
    public float f16840ad;

    /* JADX INFO: renamed from: ae */
    public int f16841ae;

    /* JADX INFO: renamed from: af */
    public int f16842af;

    /* JADX INFO: renamed from: ag */
    public int f16843ag;

    /* JADX INFO: renamed from: ah */
    public int f16844ah;

    /* JADX INFO: renamed from: ai */
    public float f16845ai;

    /* JADX INFO: renamed from: aj */
    public float f16846aj;

    /* JADX INFO: renamed from: ak */
    public float f16847ak;

    /* JADX INFO: renamed from: al */
    public float f16848al;

    /* JADX INFO: renamed from: am */
    public float f16849am;

    /* JADX INFO: renamed from: an */
    public float f16850an;

    /* JADX INFO: renamed from: ao */
    public float f16851ao;

    /* JADX INFO: renamed from: ap */
    public float f16852ap;

    /* JADX INFO: renamed from: aq */
    public float f16853aq;

    /* JADX INFO: renamed from: ar */
    public boolean f16854ar;

    /* JADX INFO: renamed from: as */
    public int f16855as;

    /* JADX INFO: renamed from: at */
    public int f16856at;

    /* JADX INFO: renamed from: au */
    public int f16857au;

    /* JADX INFO: renamed from: av */
    public int f16858av;

    /* JADX INFO: renamed from: aw */
    public int f16859aw;

    /* JADX INFO: renamed from: ax */
    public int f16860ax;

    /* JADX INFO: renamed from: ay */
    public int f16861ay;

    /* JADX INFO: renamed from: az */
    public int f16862az;

    /* JADX INFO: renamed from: b */
    public boolean f16863b;

    /* JADX INFO: renamed from: bA */
    public boolean f16864bA;

    /* JADX INFO: renamed from: bB */
    public int f16865bB;

    /* JADX INFO: renamed from: bC */
    public String f16866bC;

    /* JADX INFO: renamed from: bD */
    public boolean f16867bD;

    /* JADX INFO: renamed from: bE */
    public boolean f16868bE;

    /* JADX INFO: renamed from: bF */
    public boolean f16869bF;

    /* JADX INFO: renamed from: bG */
    public boolean f16870bG;

    /* JADX INFO: renamed from: bH */
    public int f16871bH;

    /* JADX INFO: renamed from: bI */
    public String f16872bI;

    /* JADX INFO: renamed from: bJ */
    public double f16873bJ;

    /* JADX INFO: renamed from: bK */
    public boolean f16874bK;

    /* JADX INFO: renamed from: bL */
    public int f16875bL;

    /* JADX INFO: renamed from: bM */
    public double f16876bM;

    /* JADX INFO: renamed from: bN */
    public boolean f16877bN;

    /* JADX INFO: renamed from: bO */
    public int f16878bO;

    /* JADX INFO: renamed from: bP */
    public int f16879bP;

    /* JADX INFO: renamed from: bQ */
    public int f16880bQ;

    /* JADX INFO: renamed from: bR */
    public int f16881bR;

    /* JADX INFO: renamed from: bS */
    public int f16882bS;

    /* JADX INFO: renamed from: bT */
    public double f16883bT;

    /* JADX INFO: renamed from: bU */
    public double f16884bU;

    /* JADX INFO: renamed from: bV */
    public int f16885bV;

    /* JADX INFO: renamed from: bW */
    public int f16886bW;

    /* JADX INFO: renamed from: bX */
    public int f16887bX;

    /* JADX INFO: renamed from: bY */
    public String f16888bY;

    /* JADX INFO: renamed from: bZ */
    public int f16889bZ;

    /* JADX INFO: renamed from: ba */
    public float f16890ba;

    /* JADX INFO: renamed from: bb */
    public float f16891bb;

    /* JADX INFO: renamed from: bc */
    public int f16892bc;

    /* JADX INFO: renamed from: bd */
    public float f16893bd;

    /* JADX INFO: renamed from: be */
    public float f16894be;

    /* JADX INFO: renamed from: bf */
    public float[] f16895bf;

    /* JADX INFO: renamed from: bg */
    public float[] f16896bg;

    /* JADX INFO: renamed from: bh */
    public float[] f16897bh;

    /* JADX INFO: renamed from: bi */
    public float[] f16898bi;

    /* JADX INFO: renamed from: bj */
    public float[] f16899bj;

    /* JADX INFO: renamed from: bk */
    public float[] f16900bk;

    /* JADX INFO: renamed from: bl */
    public int f16901bl;

    /* JADX INFO: renamed from: bm */
    public int f16902bm;

    /* JADX INFO: renamed from: bn */
    public boolean f16903bn;

    /* JADX INFO: renamed from: bo */
    public int f16904bo;

    /* JADX INFO: renamed from: bp */
    public float f16905bp;

    /* JADX INFO: renamed from: bq */
    public int f16906bq;

    /* JADX INFO: renamed from: br */
    public float f16907br;

    /* JADX INFO: renamed from: bs */
    public float f16908bs;

    /* JADX INFO: renamed from: bt */
    public float f16909bt;

    /* JADX INFO: renamed from: bu */
    public boolean f16910bu;

    /* JADX INFO: renamed from: bv */
    public int f16911bv;

    /* JADX INFO: renamed from: bw */
    public int f16912bw;

    /* JADX INFO: renamed from: bx */
    public float f16913bx;

    /* JADX INFO: renamed from: by */
    public long f16914by;

    /* JADX INFO: renamed from: bz */
    public boolean f16915bz;

    /* JADX INFO: renamed from: c */
    public boolean f16916c;

    /* JADX INFO: renamed from: cA */
    public int f16917cA;

    /* JADX INFO: renamed from: cB */
    public int f16918cB;

    /* JADX INFO: renamed from: cC */
    public int f16919cC;

    /* JADX INFO: renamed from: cD */
    public int f16920cD;

    /* JADX INFO: renamed from: cE */
    public int f16921cE;

    /* JADX INFO: renamed from: cF */
    public int f16922cF;

    /* JADX INFO: renamed from: cG */
    public int f16923cG;

    /* JADX INFO: renamed from: cH */
    public int f16924cH;

    /* JADX INFO: renamed from: cI */
    public int f16925cI;

    /* JADX INFO: renamed from: cJ */
    public double f16926cJ;

    /* JADX INFO: renamed from: cK */
    public int f16927cK;

    /* JADX INFO: renamed from: cL */
    public long f16928cL;

    /* JADX INFO: renamed from: cM */
    public int f16929cM;

    /* JADX INFO: renamed from: cN */
    public int f16930cN;

    /* JADX INFO: renamed from: cO */
    public float f16931cO;

    /* JADX INFO: renamed from: cP */
    public float f16932cP;

    /* JADX INFO: renamed from: cQ */
    public int f16933cQ;

    /* JADX INFO: renamed from: cR */
    public int f16934cR;

    /* JADX INFO: renamed from: cS */
    public int f16935cS;

    /* JADX INFO: renamed from: cT */
    public int f16936cT;

    /* JADX INFO: renamed from: cU */
    public int f16937cU;

    /* JADX INFO: renamed from: cV */
    public int f16938cV;

    /* JADX INFO: renamed from: cW */
    public int f16939cW;

    /* JADX INFO: renamed from: cX */
    public int f16940cX;

    /* JADX INFO: renamed from: cY */
    public int f16941cY;

    /* JADX INFO: renamed from: cZ */
    public String f16942cZ;

    /* JADX INFO: renamed from: ca */
    public String f16943ca;

    /* JADX INFO: renamed from: cb */
    public int f16944cb;

    /* JADX INFO: renamed from: cc */
    public int f16945cc;

    /* JADX INFO: renamed from: cd */
    public int f16946cd;

    /* JADX INFO: renamed from: ce */
    public String f16947ce;

    /* JADX INFO: renamed from: cf */
    public int f16948cf;

    /* JADX INFO: renamed from: cg */
    public int f16949cg;

    /* JADX INFO: renamed from: ch */
    public int f16950ch;

    /* JADX INFO: renamed from: ci */
    public int f16951ci;

    /* JADX INFO: renamed from: cj */
    public int f16952cj;

    /* JADX INFO: renamed from: ck */
    public int f16953ck;

    /* JADX INFO: renamed from: cl */
    public String f16954cl;

    /* JADX INFO: renamed from: cm */
    public String f16955cm;

    /* JADX INFO: renamed from: cn */
    public String f16956cn;

    /* JADX INFO: renamed from: co */
    public String f16957co;

    /* JADX INFO: renamed from: cp */
    public int f16958cp;

    /* JADX INFO: renamed from: cq */
    public int f16959cq;

    /* JADX INFO: renamed from: cr */
    public int f16960cr;

    /* JADX INFO: renamed from: cs */
    public int f16961cs;

    /* JADX INFO: renamed from: ct */
    public int f16962ct;

    /* JADX INFO: renamed from: cu */
    public int f16963cu;

    /* JADX INFO: renamed from: cv */
    public int f16964cv;

    /* JADX INFO: renamed from: cw */
    public int f16965cw;

    /* JADX INFO: renamed from: cx */
    public String f16966cx;

    /* JADX INFO: renamed from: cy */
    public int f16967cy;

    /* JADX INFO: renamed from: cz */
    public int f16968cz;

    /* JADX INFO: renamed from: d */
    public boolean f16969d;

    /* JADX INFO: renamed from: dA */
    public String f16970dA;

    /* JADX INFO: renamed from: dB */
    public int f16971dB;

    /* JADX INFO: renamed from: dC */
    public int f16972dC;

    /* JADX INFO: renamed from: dD */
    public int f16973dD;

    /* JADX INFO: renamed from: dE */
    public int f16974dE;

    /* JADX INFO: renamed from: dF */
    public int f16975dF;

    /* JADX INFO: renamed from: dG */
    public int f16976dG;

    /* JADX INFO: renamed from: dH */
    public int f16977dH;

    /* JADX INFO: renamed from: dI */
    public int f16978dI;

    /* JADX INFO: renamed from: dJ */
    public int f16979dJ;

    /* JADX INFO: renamed from: dK */
    public int f16980dK;

    /* JADX INFO: renamed from: dL */
    public int f16981dL;

    /* JADX INFO: renamed from: dM */
    public int f16982dM;

    /* JADX INFO: renamed from: dN */
    public int f16983dN;

    /* JADX INFO: renamed from: dO */
    public int f16984dO;

    /* JADX INFO: renamed from: dP */
    public int f16985dP;

    /* JADX INFO: renamed from: dQ */
    public int f16986dQ;

    /* JADX INFO: renamed from: dR */
    public int f16987dR;

    /* JADX INFO: renamed from: dS */
    public int f16988dS;

    /* JADX INFO: renamed from: dT */
    public int f16989dT;

    /* JADX INFO: renamed from: dU */
    public int f16990dU;

    /* JADX INFO: renamed from: dV */
    public int f16991dV;

    /* JADX INFO: renamed from: dW */
    public int f16992dW;

    /* JADX INFO: renamed from: dX */
    public int f16993dX;

    /* JADX INFO: renamed from: dY */
    public int f16994dY;

    /* JADX INFO: renamed from: dZ */
    public int f16995dZ;

    /* JADX INFO: renamed from: da */
    public int f16996da;

    /* JADX INFO: renamed from: db */
    public int f16997db;

    /* JADX INFO: renamed from: dc */
    public int f16998dc;

    /* JADX INFO: renamed from: dd */
    public int f16999dd;

    /* JADX INFO: renamed from: de */
    public int f17000de;

    /* JADX INFO: renamed from: df */
    public int f17001df;

    /* JADX INFO: renamed from: dg */
    public int f17002dg;

    /* JADX INFO: renamed from: dh */
    public int f17003dh;

    /* JADX INFO: renamed from: di */
    public int f17004di;

    /* JADX INFO: renamed from: dj */
    public int f17005dj;

    /* JADX INFO: renamed from: dk */
    public int f17006dk;

    /* JADX INFO: renamed from: dl */
    public int f17007dl;

    /* JADX INFO: renamed from: dm */
    public int f17008dm;

    /* JADX INFO: renamed from: dn */
    public int f17009dn;

    /* JADX INFO: renamed from: do */
    public int f17010do;

    /* JADX INFO: renamed from: dp */
    public int f17011dp;

    /* JADX INFO: renamed from: dq */
    public int f17012dq;

    /* JADX INFO: renamed from: dr */
    public int f17013dr;

    /* JADX INFO: renamed from: ds */
    public int f17014ds;

    /* JADX INFO: renamed from: dt */
    public int f17015dt;

    /* JADX INFO: renamed from: du */
    public int f17016du;

    /* JADX INFO: renamed from: dv */
    public int f17017dv;

    /* JADX INFO: renamed from: dw */
    public int f17018dw;

    /* JADX INFO: renamed from: dx */
    public int f17019dx;

    /* JADX INFO: renamed from: dy */
    public int f17020dy;

    /* JADX INFO: renamed from: dz */
    public int f17021dz;

    /* JADX INFO: renamed from: e */
    public boolean f17022e;

    /* JADX INFO: renamed from: eA */
    private ArrayList<ArrayList<Float>> f17023eA;

    /* JADX INFO: renamed from: eB */
    private ArrayList<ArrayList<Double>> f17024eB;

    /* JADX INFO: renamed from: ea */
    public int f17025ea;

    /* JADX INFO: renamed from: eb */
    public int f17026eb;

    /* JADX INFO: renamed from: ec */
    public long f17027ec;

    /* JADX INFO: renamed from: ed */
    public int f17028ed;

    /* JADX INFO: renamed from: ee */
    public int f17029ee;

    /* JADX INFO: renamed from: ef */
    public int f17030ef;

    /* JADX INFO: renamed from: ev */
    private long f17031ev;

    /* JADX INFO: renamed from: ew */
    private Handler f17032ew;

    /* JADX INFO: renamed from: ex */
    private String f17033ex;

    /* JADX INFO: renamed from: ey */
    private double f17034ey;

    /* JADX INFO: renamed from: ez */
    private double f17035ez;

    /* JADX INFO: renamed from: f */
    public boolean f17036f;

    /* JADX INFO: renamed from: g */
    public boolean f17037g;

    /* JADX INFO: renamed from: h */
    public boolean f17038h;

    /* JADX INFO: renamed from: i */
    public int f17039i;

    /* JADX INFO: renamed from: j */
    public int f17040j;

    /* JADX INFO: renamed from: k */
    public int f17041k;

    /* JADX INFO: renamed from: l */
    public int f17042l;

    /* JADX INFO: renamed from: m */
    public int f17043m;

    /* JADX INFO: renamed from: n */
    public int f17044n;

    /* JADX INFO: renamed from: o */
    public int f17045o;

    /* JADX INFO: renamed from: p */
    public int f17046p;

    /* JADX INFO: renamed from: q */
    public int f17047q;

    /* JADX INFO: renamed from: r */
    public int f17048r;

    /* JADX INFO: renamed from: s */
    public int f17049s;

    /* JADX INFO: renamed from: t */
    public int f17050t;

    /* JADX INFO: renamed from: u */
    public int f17051u;

    /* JADX INFO: renamed from: v */
    public int f17052v;

    /* JADX INFO: renamed from: w */
    public int f17053w;

    /* JADX INFO: renamed from: x */
    public int f17054x;

    /* JADX INFO: renamed from: y */
    public int f17055y;

    /* JADX INFO: renamed from: z */
    public int[] f17056z;

    /* JADX INFO: renamed from: com.baidu.location.b.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C3650c f17059a = new C3650c();
    }

    private C3650c() {
        this.f16810a = false;
        this.f17031ev = 0L;
        this.f17032ew = null;
        this.f17033ex = null;
        this.f16863b = true;
        this.f16916c = true;
        this.f16969d = true;
        this.f17022e = true;
        this.f17036f = true;
        this.f17037g = true;
        this.f17038h = true;
        this.f17039i = FeatureCodes.HAIR_SEG;
        this.f17040j = 10;
        this.f17041k = UIMsg.MSG_MAP_PANO_DATA;
        this.f17042l = 1000;
        this.f17043m = UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE;
        this.f17044n = UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE;
        this.f17045o = 200;
        this.f17046p = UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE;
        this.f17047q = 1;
        this.f17048r = 2;
        this.f17049s = 10;
        this.f17050t = 30;
        this.f17051u = 25;
        this.f17052v = 50;
        this.f17053w = 40;
        this.f17054x = 200;
        this.f17055y = 0;
        this.f17056z = null;
        this.f16784A = 0;
        this.f16785B = 1.0f;
        this.f16786C = 0.1f;
        this.f16787D = 15;
        this.f16788E = 1000;
        this.f16789F = 100;
        this.f16790G = 40;
        this.f16791H = 30;
        this.f16792I = 20;
        this.f16793J = 50;
        this.f16794K = 60;
        this.f16795L = 200;
        this.f16796M = 0;
        this.f16797N = 500;
        this.f16798O = true;
        this.f16799P = false;
        this.f16800Q = false;
        this.f16801R = false;
        this.f16802S = true;
        this.f16803T = 300;
        this.f16804U = true;
        this.f16805V = true;
        this.f16806W = -1;
        this.f17034ey = 0.0d;
        this.f17035ez = 0.0d;
        this.f16807X = 30.0f;
        this.f16808Y = 100.0f;
        this.f16809Z = 1000.0f;
        this.f16837aa = 30.0f;
        this.f16838ab = 100.0f;
        this.f16839ac = 1000.0f;
        this.f16840ad = LlmConfig.TEMPERATURE_MIN;
        this.f16841ae = 30;
        this.f16842af = 200;
        this.f16843ag = 30;
        this.f16844ah = 30;
        this.f16845ai = 0.8f;
        this.f16846aj = 500.0f;
        this.f16847ak = 100.0f;
        this.f16848al = 1000.0f;
        this.f16849am = 500.0f;
        this.f16850an = 1000.0f;
        this.f16851ao = 500.0f;
        this.f16852ap = 1000.0f;
        this.f16853aq = 500.0f;
        this.f16854ar = false;
        this.f16855as = 1;
        this.f16856at = 1;
        this.f16857au = 3;
        this.f16858av = 300;
        this.f16859aw = 1000;
        this.f16860ax = 1;
        this.f16861ay = 30000;
        this.f16862az = 0;
        this.f16811aA = 0;
        this.f16812aB = 1.0f;
        this.f16813aC = 0;
        this.f16814aD = 0;
        this.f16815aE = 0;
        this.f16816aF = 0;
        this.f16817aG = 0;
        this.f16818aH = 0;
        this.f16819aI = 30;
        this.f16820aJ = 30;
        this.f16821aK = 1.0f;
        this.f16822aL = 30;
        this.f16823aM = 1;
        this.f16824aN = 1;
        this.f16825aO = 1;
        this.f16826aP = UMErrorCode.E_UM_BE_NOT_MAINPROCESS;
        this.f16827aQ = 0;
        this.f16828aR = 0;
        this.f16829aS = 0;
        this.f16830aT = 0;
        this.f16831aU = 0;
        this.f16832aV = 0;
        this.f16833aW = 0;
        this.f16834aX = 1;
        this.f16835aY = 3;
        this.f16836aZ = 0.4f;
        this.f16890ba = 0.01f;
        this.f16891bb = 0.4f;
        this.f16892bc = 5;
        this.f16893bd = LlmConfig.TEMPERATURE_MIN;
        this.f16894be = LlmConfig.TEMPERATURE_MIN;
        this.f16895bf = new float[]{LlmConfig.TEMPERATURE_MIN};
        this.f16896bg = new float[]{LlmConfig.TEMPERATURE_MIN};
        this.f16897bh = new float[]{LlmConfig.TEMPERATURE_MIN};
        this.f16898bi = new float[]{LlmConfig.TEMPERATURE_MIN};
        this.f16899bj = new float[]{LlmConfig.TEMPERATURE_MIN};
        this.f16900bk = new float[]{LlmConfig.TEMPERATURE_MIN};
        this.f16901bl = 0;
        this.f16902bm = 1;
        this.f16903bn = true;
        this.f16904bo = 1;
        this.f16905bp = 4.0f;
        this.f16906bq = 300;
        this.f16907br = 0.9f;
        this.f16908bs = 1000.0f;
        this.f16909bt = 4.0f;
        this.f16910bu = true;
        this.f16911bv = 1;
        this.f16912bw = 0;
        this.f16913bx = LlmConfig.TEMPERATURE_MIN;
        this.f16914by = 72L;
        this.f17023eA = null;
        this.f17024eB = null;
        this.f16915bz = false;
        this.f16864bA = false;
        this.f16865bB = 3;
        this.f16866bC = "";
        this.f16867bD = false;
        this.f16868bE = false;
        this.f16869bF = false;
        this.f16870bG = false;
        this.f16871bH = -1;
        this.f16872bI = "NULL";
        this.f16873bJ = 1.0d;
        this.f16874bK = false;
        this.f16875bL = 0;
        this.f16876bM = 1.0d;
        this.f16877bN = false;
        this.f16878bO = 0;
        this.f16879bP = 29;
        this.f16880bQ = 0;
        this.f16881bR = -1;
        this.f16882bS = 1;
        this.f16883bT = 2005.0d;
        this.f16884bU = 2021.0d;
        this.f16885bV = 0;
        this.f16886bW = 0;
        this.f16887bX = 0;
        this.f16888bY = "";
        this.f16889bZ = 0;
        this.f16943ca = "";
        this.f16944cb = 0;
        this.f16945cc = 10;
        this.f16946cd = 4000;
        this.f16947ce = "1,1,300,4,30,10,5,10";
        this.f16948cf = 1;
        this.f16949cg = 1;
        this.f16950ch = 1;
        this.f16951ci = 1;
        this.f16952cj = 1;
        this.f16953ck = 1;
        this.f16954cl = "";
        this.f16955cm = "";
        this.f16956cn = "";
        this.f16957co = "";
        this.f16958cp = 1;
        this.f16959cq = 1;
        this.f16960cr = 1;
        this.f16961cs = 5;
        this.f16962ct = 5;
        this.f16963cu = 0;
        this.f16964cv = 0;
        this.f16965cw = 300;
        this.f16966cx = "25,10,4";
        this.f16967cy = 1;
        this.f16968cz = 1;
        this.f16917cA = 100;
        this.f16918cB = 25;
        this.f16919cC = 10;
        this.f16920cD = 4;
        this.f16921cE = 15;
        this.f16922cF = 2;
        this.f16923cG = 1;
        this.f16924cH = 0;
        this.f16925cI = 0;
        this.f16926cJ = 3.3d;
        this.f16927cK = 1;
        this.f16928cL = 30000L;
        this.f16929cM = 0;
        this.f16930cN = 1;
        this.f16931cO = 0.8f;
        this.f16932cP = 0.2f;
        this.f16933cQ = 0;
        this.f16934cR = 0;
        this.f16935cS = 0;
        this.f16936cT = 1;
        this.f16937cU = 1;
        this.f16938cV = 0;
        this.f16939cW = 1;
        this.f16940cX = 500;
        this.f16941cY = 15;
        this.f16942cZ = null;
        this.f16996da = 1;
        this.f16997db = 0;
        this.f16998dc = 0;
        this.f16999dd = 2000;
        this.f17000de = 1;
        this.f17001df = 0;
        this.f17002dg = -1;
        this.f17003dh = 1;
        this.f17004di = 1;
        this.f17005dj = 1500;
        this.f17006dk = 1800000;
        this.f17007dl = 1;
        this.f17008dm = 30;
        this.f17009dn = 64;
        this.f17010do = 1;
        this.f17011dp = 0;
        this.f17012dq = 60000;
        this.f17013dr = 1;
        this.f17014ds = 0;
        this.f17015dt = 0;
        this.f17016du = 1;
        this.f17017dv = 200;
        this.f17018dw = 5;
        this.f17019dx = 5;
        this.f17020dy = 1;
        this.f17021dz = 1;
        this.f16970dA = "10|3|10|20|20";
        this.f16971dB = 2000;
        this.f16972dC = 2000;
        this.f16973dD = 5000;
        this.f16974dE = 200;
        this.f16975dF = 0;
        this.f16976dG = 1;
        this.f16977dH = 1;
        this.f16978dI = 0;
        this.f16979dJ = 10;
        this.f16980dK = 50;
        this.f16981dL = 1;
        this.f16982dM = 1;
        this.f16983dN = FeatureCodes.FACE;
        this.f16984dO = FeatureCodes.FACE;
        this.f16985dP = FeatureCodes.FACE;
        this.f16986dQ = 200;
        this.f16987dR = 80;
        this.f16988dS = 1000;
        this.f16989dT = 100;
        this.f16990dU = 20;
        this.f16991dV = 0;
        this.f16992dW = 1;
        this.f16993dX = 60;
        this.f16994dY = 28;
        this.f16995dZ = 1;
        this.f17025ea = 0;
        this.f17026eb = 1;
        this.f17027ec = 86400000L;
        this.f17028ed = 1;
        this.f17029ee = 30;
        this.f17030ef = 30;
        this.f17031ev = C3666s.m16034a().m16035a("vdrtt", 0L);
        this.f17033ex = C3666s.m16034a().m16036a("mapcity", (String) null);
    }

    /* JADX INFO: renamed from: d */
    private void m15808d() {
        String[] strArrSplit = "1|0|300|80|2|300|80|2|100|40|30|3|8|4050|5|5|0.1|1|1|0|0.325|0.15|3|0.5|1|6|15|10|0.05|10|10|1|5|10|10|30|5|5.5|1|0|1|40|0.5|120|180|20|200|300|600|2|10|2|4|1.02|2|0|20|10|60|2|100|2|10|1|20|0|0.2|0|0|0.5|0|1|1000|10|1|40|5|10|5|0.8|1|5.0|50|6.0|2.0|4.0|1|1|0|0|1|0.5|1|0.0|1|200|100|1|8|5|25|20|1|70.0|110.0|300|1|15|1.0".split("\\|");
        this.f16895bf = new float[strArrSplit.length];
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            try {
                this.f16895bf[i10] = Float.parseFloat(strArrSplit[i10]);
            } catch (NumberFormatException e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private void m15809e() {
        String[] strArrSplit = "1|0.05|60|45|2|300|80|2|100|40|30|3|8|4050|5|5|0.1|1|1|0|0.325|0|0|0.5|1|6|15|10|0.05|10|10|1|5|10|10|30|5|5.5|1|0|1|40|0.5|120|180|20|200|300|600|2|10|2|4|1.02|0|0|20|10|60|2|100|2|10|1|20|1|0.2|0|0|0.5|0|1|1000|10|1|40|5|10|5|0.8|1|5|50|6|2|4|1|1|0|0|1|0.5|1|0|1|200|100|1".split("\\|");
        this.f16896bg = new float[strArrSplit.length];
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            try {
                this.f16896bg[i10] = Float.parseFloat(strArrSplit[i10]);
            } catch (NumberFormatException e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m15810f() {
        String[] strArrSplit = "1|0.05|200|80|1|300|80|2|100|40|30|3|8|4050|5|30|0.1|1|1|0|0.325|0|0|0.5|1|5|15|10|0.05|10|10|1|5|10|10|30|5|5.5|1|0|1|40|0.5|120|180|20|200|300|600|2|10|2|4|1.02|0|0|20|10|60|2|100|2|10|1|20|0".split("\\|");
        this.f16897bh = new float[strArrSplit.length];
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            try {
                this.f16897bh[i10] = Float.parseFloat(strArrSplit[i10]);
            } catch (NumberFormatException e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private void m15811g() {
        String[] strArrSplit = "1|0.05|30|25|1|15|80|2|100|40|30|3|8|4050|10|7|0.1|1|1|0.1|0.325|0|0|0.5|1|6|15|10|0.05|10|10|1|5|10|10|30|5|5.5|1|0|1|40|0.5|120|180|20|200|300|600|2|10|2|4|1.02|0|0|20|10|60|2|100|2|10|1|20|0|1|1|0|1".split("\\|");
        this.f16898bi = new float[strArrSplit.length];
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            try {
                this.f16898bi[i10] = Float.parseFloat(strArrSplit[i10]);
            } catch (NumberFormatException e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private void m15812h() {
        String[] strArrSplit = "1|10000|90|5|3|3|85|87|5|10|15|8|5|5".split("\\|");
        this.f16899bj = new float[strArrSplit.length];
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            try {
                this.f16899bj[i10] = Float.parseFloat(strArrSplit[i10]);
            } catch (NumberFormatException e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private void m15813i() {
        String[] strArrSplit = "1|0.05|60|45|2|300|80|2|100|40|30|3|8|4050|5|5|0.1|1|1|0|0.325|0|0|0.5|1|6|15|10|0.05|10|10|1|5|10|10|30|5|5.5|1|0|1|40|0.5|120|180|20|200|300|600|2|10|2|4|1.02|0|0|20|10|60|2|100|2|10|1|20|1|0.2|0|0|0.5|0|1|1000|10|1|40|5|10|5|0.8|1|5|50|6|2|4|1|1|0|0|1|0.5|1|0|1|200|100|1".split("\\|");
        this.f16900bk = new float[strArrSplit.length];
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            try {
                this.f16900bk[i10] = Float.parseFloat(strArrSplit[i10]);
            } catch (NumberFormatException e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m15814j() {
        Handler handler = this.f17032ew;
        if (handler == null) {
            return;
        }
        handler.postDelayed(new Runnable() { // from class: com.baidu.location.b.c.2
            @Override // java.lang.Runnable
            public void run() {
                boolean zM16498i = C3746h.m16498i(ServiceC3747f.getServiceContext());
                C3650c c3650c = C3650c.this;
                if (zM16498i) {
                    c3650c.m15818c();
                } else {
                    c3650c.m15814j();
                }
            }
        }, 3000L);
    }

    @Override // com.baidu.location.p075e.AbstractC3744f
    /* JADX INFO: renamed from: a */
    public void mo15754a() {
        String str;
        StringBuffer stringBuffer = new StringBuffer("&sdk=9.643&stp=1");
        if (C3738b.m16430a().f17698c == null) {
            stringBuffer.append("&im=");
            str = C3738b.m16430a().f17696a;
        } else {
            stringBuffer.append("&cu=");
            str = C3738b.m16430a().f17698c;
        }
        stringBuffer.append(str);
        stringBuffer.append("&mb=");
        stringBuffer.append(Build.MODEL);
        stringBuffer.append("&abtest=1&fixa9=2&sv=");
        String strSubstring = Build.VERSION.RELEASE;
        if (strSubstring != null && strSubstring.length() > 10) {
            strSubstring = strSubstring.substring(0, 10);
        }
        stringBuffer.append(strSubstring);
        stringBuffer.append("&os=");
        stringBuffer.append(Build.VERSION.SDK_INT);
        stringBuffer.append("&pack=");
        stringBuffer.append(C3738b.f17688e);
        stringBuffer.append("&city=");
        stringBuffer.append(this.f17033ex);
        stringBuffer.append("&resid=12&locmode=");
        stringBuffer.append(C3746h.m16478b(ServiceC3747f.getServiceContext()));
        stringBuffer.append("&locper=");
        stringBuffer.append(C3746h.m16463a(ServiceC3747f.getServiceContext(), Permission.ACCESS_FINE_LOCATION));
        if (this.f17035ez > 0.10000000149011612d && this.f17034ey > 0.10000000149011612d) {
            stringBuffer.append("&x=");
            stringBuffer.append(this.f17035ez);
            stringBuffer.append("&y=");
            stringBuffer.append(this.f17034ey);
        }
        stringBuffer.append("&selftest=0&rpmmc=0&cnloc=");
        stringBuffer.append(C3659l.m15931a().m15936b());
        if (this.f17767el == null) {
            this.f17767el = new HashMap();
        }
        Map<String, Object> map = this.f17767el;
        if (map != null) {
            map.clear();
            this.f17767el.put("it", Jni.en1(stringBuffer.toString()));
            this.f17767el.put("qt", "vdr");
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x004b  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:530:0x0a4e A[Catch: Exception -> 0x006a, TryCatch #4 {Exception -> 0x006a, blocks: (B:16:0x0056, B:18:0x0061, B:20:0x0067, B:23:0x006d, B:24:0x0070, B:27:0x007c, B:29:0x008a, B:31:0x0096, B:33:0x009c, B:35:0x00a6, B:37:0x00bb, B:39:0x00c3, B:40:0x00cd, B:42:0x00d5, B:43:0x00de, B:45:0x00e6, B:46:0x00ef, B:48:0x00f7, B:49:0x0100, B:51:0x0108, B:52:0x0112, B:54:0x011a, B:55:0x0124, B:57:0x012c, B:58:0x0136, B:60:0x013e, B:61:0x0147, B:63:0x014f, B:64:0x0158, B:66:0x0160, B:67:0x016a, B:69:0x0173, B:70:0x017b, B:72:0x0183, B:73:0x018c, B:75:0x0194, B:76:0x019d, B:78:0x01a5, B:80:0x01ae, B:81:0x01b2, B:82:0x01b7, B:84:0x01bf, B:204:0x042b, B:206:0x0433, B:207:0x0438, B:209:0x0440, B:210:0x0445, B:212:0x044d, B:213:0x0452, B:215:0x045a, B:216:0x0462, B:218:0x046a, B:219:0x0472, B:221:0x047a, B:222:0x0482, B:224:0x048a, B:225:0x0492, B:227:0x049a, B:229:0x04a2, B:230:0x04a6, B:231:0x04a9, B:233:0x04b1, B:235:0x04b9, B:236:0x04bd, B:237:0x04c0, B:239:0x04c8, B:241:0x04d0, B:242:0x04d4, B:243:0x04d7, B:245:0x04df, B:247:0x04e7, B:248:0x04eb, B:249:0x04ee, B:251:0x04f6, B:253:0x04fe, B:254:0x0502, B:255:0x0505, B:257:0x050d, B:258:0x0518, B:260:0x0520, B:262:0x0528, B:263:0x052c, B:264:0x052f, B:266:0x0537, B:268:0x053f, B:269:0x0543, B:270:0x0546, B:272:0x054e, B:274:0x0556, B:275:0x055a, B:276:0x055d, B:278:0x0565, B:279:0x056d, B:281:0x0575, B:282:0x057d, B:284:0x0585, B:285:0x058e, B:287:0x0596, B:288:0x059e, B:290:0x05a6, B:291:0x05af, B:293:0x05b7, B:294:0x05c0, B:296:0x05c8, B:297:0x05d1, B:299:0x05d9, B:301:0x05e1, B:302:0x05e5, B:303:0x05e8, B:305:0x05f0, B:307:0x05f8, B:308:0x05fc, B:309:0x05ff, B:311:0x0607, B:313:0x060f, B:314:0x0613, B:315:0x0616, B:317:0x061e, B:319:0x0626, B:320:0x062a, B:321:0x062d, B:323:0x0635, B:325:0x063d, B:326:0x0641, B:327:0x0644, B:329:0x064c, B:331:0x0654, B:332:0x0658, B:333:0x065b, B:335:0x0663, B:337:0x066b, B:338:0x066f, B:339:0x0672, B:341:0x067a, B:342:0x0682, B:344:0x068a, B:345:0x0692, B:347:0x069a, B:348:0x06a2, B:350:0x06aa, B:351:0x06b2, B:353:0x06ba, B:354:0x06c2, B:356:0x06ca, B:357:0x06d3, B:359:0x06db, B:360:0x06e4, B:362:0x06ec, B:363:0x06f5, B:365:0x06fd, B:366:0x0706, B:368:0x070e, B:369:0x0717, B:371:0x071f, B:372:0x0728, B:374:0x0730, B:375:0x0739, B:377:0x0741, B:378:0x074a, B:380:0x0752, B:381:0x075b, B:383:0x0761, B:384:0x0767, B:386:0x076f, B:387:0x0778, B:389:0x0780, B:390:0x0789, B:392:0x078f, B:393:0x0795, B:395:0x079b, B:396:0x07a1, B:398:0x07a9, B:399:0x07b1, B:401:0x07b7, B:402:0x07bd, B:404:0x07c5, B:405:0x07cd, B:407:0x07d5, B:408:0x07dd, B:410:0x07e5, B:411:0x07ed, B:413:0x07f3, B:414:0x07f9, B:416:0x07ff, B:417:0x0805, B:419:0x080b, B:420:0x0811, B:422:0x0817, B:423:0x081d, B:425:0x0825, B:426:0x082b, B:428:0x0833, B:429:0x0839, B:431:0x0841, B:432:0x0849, B:434:0x0851, B:435:0x0859, B:437:0x0861, B:438:0x0869, B:440:0x0871, B:441:0x0879, B:443:0x0881, B:444:0x0889, B:446:0x0891, B:447:0x0899, B:449:0x08a1, B:450:0x08a9, B:452:0x08b1, B:453:0x08b9, B:455:0x08c1, B:457:0x08d3, B:459:0x08db, B:460:0x08e4, B:462:0x08ec, B:463:0x08f4, B:465:0x08fc, B:466:0x0904, B:468:0x090c, B:469:0x0914, B:471:0x091c, B:472:0x0924, B:474:0x092c, B:475:0x0935, B:477:0x093d, B:478:0x0946, B:480:0x094e, B:481:0x0957, B:483:0x095f, B:484:0x0967, B:486:0x096f, B:487:0x0977, B:489:0x097f, B:490:0x0987, B:492:0x098f, B:493:0x0997, B:496:0x09a8, B:499:0x09b9, B:502:0x09ca, B:505:0x09db, B:507:0x09e3, B:509:0x09f1, B:510:0x09f3, B:513:0x0a04, B:516:0x0a15, B:518:0x0a1d, B:520:0x0a29, B:522:0x0a2f, B:523:0x0a39, B:525:0x0a3c, B:529:0x0a4b, B:531:0x0a51, B:533:0x0a59, B:535:0x0a65, B:537:0x0a6b, B:538:0x0a75, B:540:0x0a78, B:544:0x0a87, B:546:0x0a8d, B:548:0x0a95, B:550:0x0aa1, B:552:0x0aa7, B:553:0x0ab1, B:555:0x0ab4, B:559:0x0ac3, B:561:0x0ac9, B:563:0x0ad1, B:565:0x0add, B:567:0x0ae3, B:568:0x0aed, B:570:0x0af0, B:574:0x0aff, B:576:0x0b05, B:578:0x0b0d, B:580:0x0b19, B:582:0x0b1f, B:583:0x0b29, B:585:0x0b2c, B:589:0x0b3b, B:591:0x0b41, B:593:0x0b49, B:595:0x0b55, B:597:0x0b5b, B:598:0x0b65, B:600:0x0b68, B:604:0x0b77, B:606:0x0b7d, B:608:0x0b85, B:610:0x0b8d, B:612:0x0b93, B:614:0x0ba1, B:618:0x0bc4, B:620:0x0bcc, B:622:0x0bd8, B:623:0x0bde, B:625:0x0be4, B:626:0x0bea, B:628:0x0bf0, B:629:0x0bf6, B:631:0x0bfc, B:632:0x0c02, B:634:0x0c08, B:635:0x0c0e, B:637:0x0c14, B:638:0x0c1a, B:640:0x0c20, B:641:0x0c26, B:643:0x0c2c, B:644:0x0c32, B:646:0x0c3a, B:647:0x0c40, B:649:0x0c48, B:650:0x0c4e, B:652:0x0c56, B:654:0x0c64, B:655:0x0c6d, B:657:0x0c75, B:658:0x0c7e, B:660:0x0c86, B:661:0x0c8f, B:663:0x0c97, B:664:0x0ca0, B:666:0x0ca8, B:667:0x0cb1, B:669:0x0cb9, B:670:0x0cc2, B:672:0x0cca, B:673:0x0cd3, B:675:0x0cdb, B:676:0x0ce3, B:678:0x0ceb, B:679:0x0cf3, B:693:0x0d5e, B:715:0x0deb, B:717:0x0df3, B:718:0x0dfb, B:720:0x0e03, B:721:0x0e0b, B:723:0x0e13, B:724:0x0e1b, B:726:0x0e23, B:727:0x0e2b, B:729:0x0e33, B:730:0x0e3b, B:732:0x0e43, B:733:0x0e4b, B:735:0x0e53, B:736:0x0e5b, B:738:0x0e63, B:739:0x0e6b, B:741:0x0e73, B:742:0x0e7b, B:744:0x0e83, B:745:0x0e8c, B:747:0x0e94, B:748:0x0e9c, B:750:0x0ea4, B:751:0x0eac, B:753:0x0eb4, B:754:0x0ebc, B:756:0x0ec4, B:757:0x0ecc, B:759:0x0ed4, B:760:0x0edc, B:762:0x0ee4, B:763:0x0eec, B:765:0x0ef4, B:766:0x0efc, B:768:0x0f04, B:769:0x0f0c, B:771:0x0f14, B:772:0x0f1d, B:774:0x0f25, B:775:0x0f2d, B:777:0x0f35, B:778:0x0f3d, B:780:0x0f45, B:781:0x0f4e, B:783:0x0f56, B:784:0x0f60, B:786:0x0f68, B:787:0x0f71, B:789:0x0f79, B:790:0x0f83, B:792:0x0f8b, B:793:0x0f95, B:795:0x0f9d, B:796:0x0fa5, B:798:0x0fad, B:799:0x0fb5, B:801:0x0fbd, B:802:0x0fc5, B:804:0x0fcd, B:805:0x0fd5, B:807:0x0fdd, B:808:0x0fe6, B:810:0x0fee, B:811:0x0ff8, B:813:0x1000, B:814:0x1009, B:816:0x1011, B:817:0x101a, B:819:0x1022, B:820:0x102b, B:822:0x1033, B:828:0x1072, B:830:0x107a, B:831:0x1086, B:833:0x108e, B:834:0x1096, B:836:0x109e, B:837:0x10a7, B:839:0x10af, B:840:0x10b9, B:842:0x10c1, B:843:0x10ca, B:845:0x10d2, B:846:0x10da, B:848:0x10e2, B:849:0x10eb, B:851:0x10f3, B:852:0x10fb, B:854:0x1103, B:855:0x110d, B:857:0x1115, B:858:0x111e, B:860:0x1126, B:861:0x112f, B:863:0x1137, B:864:0x1145, B:866:0x114d, B:867:0x115b, B:869:0x1163, B:870:0x116c, B:872:0x1174, B:873:0x117c, B:875:0x1184, B:876:0x118c, B:878:0x1194, B:879:0x119c, B:881:0x11a4, B:882:0x11ac, B:884:0x11b4, B:885:0x11bd, B:887:0x11c5, B:888:0x11ce, B:890:0x11d8, B:891:0x11e0, B:893:0x11e8, B:894:0x11f2, B:896:0x11fa, B:897:0x1203, B:899:0x120b, B:900:0x1214, B:902:0x121c, B:903:0x1227, B:905:0x122f, B:906:0x1237, B:908:0x123f, B:909:0x1247, B:911:0x124f, B:912:0x1257, B:914:0x125f, B:915:0x1267, B:917:0x126f, B:918:0x1277, B:920:0x127f, B:922:0x128b, B:924:0x1293, B:925:0x12a7, B:927:0x12af, B:928:0x12b7, B:930:0x12bf, B:931:0x12c7, B:933:0x12cf, B:934:0x12d7, B:936:0x12df, B:937:0x12e7, B:939:0x12ef, B:940:0x12f7, B:942:0x12ff, B:943:0x1307, B:945:0x130f, B:946:0x1317, B:948:0x131f, B:949:0x1327, B:951:0x132f, B:952:0x1338, B:954:0x1340, B:955:0x1348, B:957:0x1350, B:958:0x1358, B:960:0x1360, B:961:0x1368, B:963:0x1370, B:964:0x137e, B:966:0x1386, B:967:0x138f, B:969:0x1397, B:970:0x13a1, B:972:0x13a9, B:973:0x13b3, B:975:0x13bb, B:976:0x13c3, B:978:0x13cb, B:979:0x13d3, B:981:0x13db, B:982:0x13e3, B:984:0x13eb, B:985:0x13f3, B:987:0x13fb, B:988:0x1403, B:990:0x140b, B:991:0x1413, B:993:0x141b, B:994:0x1423, B:996:0x142b, B:997:0x1433, B:999:0x143b, B:1000:0x1443, B:1002:0x144b, B:1003:0x1453, B:1005:0x145b, B:1006:0x1463, B:1008:0x146b, B:1009:0x1473, B:1011:0x147b, B:1012:0x1483, B:1014:0x148b, B:1015:0x1493, B:1017:0x149b, B:1018:0x14a4, B:1020:0x14ac, B:1021:0x14b7, B:1023:0x14bf, B:1024:0x14c8, B:1026:0x14d0, B:1027:0x14d8, B:1029:0x14e0, B:714:0x0de8, B:692:0x0d5b, B:603:0x0b74, B:605:0x0b7a, B:588:0x0b38, B:590:0x0b3e, B:573:0x0afc, B:575:0x0b02, B:558:0x0ac0, B:560:0x0ac6, B:543:0x0a84, B:545:0x0a8a, B:528:0x0a48, B:530:0x0a4e, B:203:0x0428, B:681:0x0cfb, B:683:0x0d08, B:685:0x0d14, B:687:0x0d49, B:690:0x0d53, B:695:0x0d66, B:697:0x0d73, B:699:0x0d79, B:701:0x0d81, B:703:0x0d89, B:705:0x0d91, B:707:0x0d99, B:709:0x0dd6, B:712:0x0de0), top: B:1052:0x0056, inners: #1, #2, #7, #12, #13, #14, #15, #17 }] */
    /* JADX WARN: Code duplicated, block: B:545:0x0a8a A[Catch: Exception -> 0x006a, TryCatch #4 {Exception -> 0x006a, blocks: (B:16:0x0056, B:18:0x0061, B:20:0x0067, B:23:0x006d, B:24:0x0070, B:27:0x007c, B:29:0x008a, B:31:0x0096, B:33:0x009c, B:35:0x00a6, B:37:0x00bb, B:39:0x00c3, B:40:0x00cd, B:42:0x00d5, B:43:0x00de, B:45:0x00e6, B:46:0x00ef, B:48:0x00f7, B:49:0x0100, B:51:0x0108, B:52:0x0112, B:54:0x011a, B:55:0x0124, B:57:0x012c, B:58:0x0136, B:60:0x013e, B:61:0x0147, B:63:0x014f, B:64:0x0158, B:66:0x0160, B:67:0x016a, B:69:0x0173, B:70:0x017b, B:72:0x0183, B:73:0x018c, B:75:0x0194, B:76:0x019d, B:78:0x01a5, B:80:0x01ae, B:81:0x01b2, B:82:0x01b7, B:84:0x01bf, B:204:0x042b, B:206:0x0433, B:207:0x0438, B:209:0x0440, B:210:0x0445, B:212:0x044d, B:213:0x0452, B:215:0x045a, B:216:0x0462, B:218:0x046a, B:219:0x0472, B:221:0x047a, B:222:0x0482, B:224:0x048a, B:225:0x0492, B:227:0x049a, B:229:0x04a2, B:230:0x04a6, B:231:0x04a9, B:233:0x04b1, B:235:0x04b9, B:236:0x04bd, B:237:0x04c0, B:239:0x04c8, B:241:0x04d0, B:242:0x04d4, B:243:0x04d7, B:245:0x04df, B:247:0x04e7, B:248:0x04eb, B:249:0x04ee, B:251:0x04f6, B:253:0x04fe, B:254:0x0502, B:255:0x0505, B:257:0x050d, B:258:0x0518, B:260:0x0520, B:262:0x0528, B:263:0x052c, B:264:0x052f, B:266:0x0537, B:268:0x053f, B:269:0x0543, B:270:0x0546, B:272:0x054e, B:274:0x0556, B:275:0x055a, B:276:0x055d, B:278:0x0565, B:279:0x056d, B:281:0x0575, B:282:0x057d, B:284:0x0585, B:285:0x058e, B:287:0x0596, B:288:0x059e, B:290:0x05a6, B:291:0x05af, B:293:0x05b7, B:294:0x05c0, B:296:0x05c8, B:297:0x05d1, B:299:0x05d9, B:301:0x05e1, B:302:0x05e5, B:303:0x05e8, B:305:0x05f0, B:307:0x05f8, B:308:0x05fc, B:309:0x05ff, B:311:0x0607, B:313:0x060f, B:314:0x0613, B:315:0x0616, B:317:0x061e, B:319:0x0626, B:320:0x062a, B:321:0x062d, B:323:0x0635, B:325:0x063d, B:326:0x0641, B:327:0x0644, B:329:0x064c, B:331:0x0654, B:332:0x0658, B:333:0x065b, B:335:0x0663, B:337:0x066b, B:338:0x066f, B:339:0x0672, B:341:0x067a, B:342:0x0682, B:344:0x068a, B:345:0x0692, B:347:0x069a, B:348:0x06a2, B:350:0x06aa, B:351:0x06b2, B:353:0x06ba, B:354:0x06c2, B:356:0x06ca, B:357:0x06d3, B:359:0x06db, B:360:0x06e4, B:362:0x06ec, B:363:0x06f5, B:365:0x06fd, B:366:0x0706, B:368:0x070e, B:369:0x0717, B:371:0x071f, B:372:0x0728, B:374:0x0730, B:375:0x0739, B:377:0x0741, B:378:0x074a, B:380:0x0752, B:381:0x075b, B:383:0x0761, B:384:0x0767, B:386:0x076f, B:387:0x0778, B:389:0x0780, B:390:0x0789, B:392:0x078f, B:393:0x0795, B:395:0x079b, B:396:0x07a1, B:398:0x07a9, B:399:0x07b1, B:401:0x07b7, B:402:0x07bd, B:404:0x07c5, B:405:0x07cd, B:407:0x07d5, B:408:0x07dd, B:410:0x07e5, B:411:0x07ed, B:413:0x07f3, B:414:0x07f9, B:416:0x07ff, B:417:0x0805, B:419:0x080b, B:420:0x0811, B:422:0x0817, B:423:0x081d, B:425:0x0825, B:426:0x082b, B:428:0x0833, B:429:0x0839, B:431:0x0841, B:432:0x0849, B:434:0x0851, B:435:0x0859, B:437:0x0861, B:438:0x0869, B:440:0x0871, B:441:0x0879, B:443:0x0881, B:444:0x0889, B:446:0x0891, B:447:0x0899, B:449:0x08a1, B:450:0x08a9, B:452:0x08b1, B:453:0x08b9, B:455:0x08c1, B:457:0x08d3, B:459:0x08db, B:460:0x08e4, B:462:0x08ec, B:463:0x08f4, B:465:0x08fc, B:466:0x0904, B:468:0x090c, B:469:0x0914, B:471:0x091c, B:472:0x0924, B:474:0x092c, B:475:0x0935, B:477:0x093d, B:478:0x0946, B:480:0x094e, B:481:0x0957, B:483:0x095f, B:484:0x0967, B:486:0x096f, B:487:0x0977, B:489:0x097f, B:490:0x0987, B:492:0x098f, B:493:0x0997, B:496:0x09a8, B:499:0x09b9, B:502:0x09ca, B:505:0x09db, B:507:0x09e3, B:509:0x09f1, B:510:0x09f3, B:513:0x0a04, B:516:0x0a15, B:518:0x0a1d, B:520:0x0a29, B:522:0x0a2f, B:523:0x0a39, B:525:0x0a3c, B:529:0x0a4b, B:531:0x0a51, B:533:0x0a59, B:535:0x0a65, B:537:0x0a6b, B:538:0x0a75, B:540:0x0a78, B:544:0x0a87, B:546:0x0a8d, B:548:0x0a95, B:550:0x0aa1, B:552:0x0aa7, B:553:0x0ab1, B:555:0x0ab4, B:559:0x0ac3, B:561:0x0ac9, B:563:0x0ad1, B:565:0x0add, B:567:0x0ae3, B:568:0x0aed, B:570:0x0af0, B:574:0x0aff, B:576:0x0b05, B:578:0x0b0d, B:580:0x0b19, B:582:0x0b1f, B:583:0x0b29, B:585:0x0b2c, B:589:0x0b3b, B:591:0x0b41, B:593:0x0b49, B:595:0x0b55, B:597:0x0b5b, B:598:0x0b65, B:600:0x0b68, B:604:0x0b77, B:606:0x0b7d, B:608:0x0b85, B:610:0x0b8d, B:612:0x0b93, B:614:0x0ba1, B:618:0x0bc4, B:620:0x0bcc, B:622:0x0bd8, B:623:0x0bde, B:625:0x0be4, B:626:0x0bea, B:628:0x0bf0, B:629:0x0bf6, B:631:0x0bfc, B:632:0x0c02, B:634:0x0c08, B:635:0x0c0e, B:637:0x0c14, B:638:0x0c1a, B:640:0x0c20, B:641:0x0c26, B:643:0x0c2c, B:644:0x0c32, B:646:0x0c3a, B:647:0x0c40, B:649:0x0c48, B:650:0x0c4e, B:652:0x0c56, B:654:0x0c64, B:655:0x0c6d, B:657:0x0c75, B:658:0x0c7e, B:660:0x0c86, B:661:0x0c8f, B:663:0x0c97, B:664:0x0ca0, B:666:0x0ca8, B:667:0x0cb1, B:669:0x0cb9, B:670:0x0cc2, B:672:0x0cca, B:673:0x0cd3, B:675:0x0cdb, B:676:0x0ce3, B:678:0x0ceb, B:679:0x0cf3, B:693:0x0d5e, B:715:0x0deb, B:717:0x0df3, B:718:0x0dfb, B:720:0x0e03, B:721:0x0e0b, B:723:0x0e13, B:724:0x0e1b, B:726:0x0e23, B:727:0x0e2b, B:729:0x0e33, B:730:0x0e3b, B:732:0x0e43, B:733:0x0e4b, B:735:0x0e53, B:736:0x0e5b, B:738:0x0e63, B:739:0x0e6b, B:741:0x0e73, B:742:0x0e7b, B:744:0x0e83, B:745:0x0e8c, B:747:0x0e94, B:748:0x0e9c, B:750:0x0ea4, B:751:0x0eac, B:753:0x0eb4, B:754:0x0ebc, B:756:0x0ec4, B:757:0x0ecc, B:759:0x0ed4, B:760:0x0edc, B:762:0x0ee4, B:763:0x0eec, B:765:0x0ef4, B:766:0x0efc, B:768:0x0f04, B:769:0x0f0c, B:771:0x0f14, B:772:0x0f1d, B:774:0x0f25, B:775:0x0f2d, B:777:0x0f35, B:778:0x0f3d, B:780:0x0f45, B:781:0x0f4e, B:783:0x0f56, B:784:0x0f60, B:786:0x0f68, B:787:0x0f71, B:789:0x0f79, B:790:0x0f83, B:792:0x0f8b, B:793:0x0f95, B:795:0x0f9d, B:796:0x0fa5, B:798:0x0fad, B:799:0x0fb5, B:801:0x0fbd, B:802:0x0fc5, B:804:0x0fcd, B:805:0x0fd5, B:807:0x0fdd, B:808:0x0fe6, B:810:0x0fee, B:811:0x0ff8, B:813:0x1000, B:814:0x1009, B:816:0x1011, B:817:0x101a, B:819:0x1022, B:820:0x102b, B:822:0x1033, B:828:0x1072, B:830:0x107a, B:831:0x1086, B:833:0x108e, B:834:0x1096, B:836:0x109e, B:837:0x10a7, B:839:0x10af, B:840:0x10b9, B:842:0x10c1, B:843:0x10ca, B:845:0x10d2, B:846:0x10da, B:848:0x10e2, B:849:0x10eb, B:851:0x10f3, B:852:0x10fb, B:854:0x1103, B:855:0x110d, B:857:0x1115, B:858:0x111e, B:860:0x1126, B:861:0x112f, B:863:0x1137, B:864:0x1145, B:866:0x114d, B:867:0x115b, B:869:0x1163, B:870:0x116c, B:872:0x1174, B:873:0x117c, B:875:0x1184, B:876:0x118c, B:878:0x1194, B:879:0x119c, B:881:0x11a4, B:882:0x11ac, B:884:0x11b4, B:885:0x11bd, B:887:0x11c5, B:888:0x11ce, B:890:0x11d8, B:891:0x11e0, B:893:0x11e8, B:894:0x11f2, B:896:0x11fa, B:897:0x1203, B:899:0x120b, B:900:0x1214, B:902:0x121c, B:903:0x1227, B:905:0x122f, B:906:0x1237, B:908:0x123f, B:909:0x1247, B:911:0x124f, B:912:0x1257, B:914:0x125f, B:915:0x1267, B:917:0x126f, B:918:0x1277, B:920:0x127f, B:922:0x128b, B:924:0x1293, B:925:0x12a7, B:927:0x12af, B:928:0x12b7, B:930:0x12bf, B:931:0x12c7, B:933:0x12cf, B:934:0x12d7, B:936:0x12df, B:937:0x12e7, B:939:0x12ef, B:940:0x12f7, B:942:0x12ff, B:943:0x1307, B:945:0x130f, B:946:0x1317, B:948:0x131f, B:949:0x1327, B:951:0x132f, B:952:0x1338, B:954:0x1340, B:955:0x1348, B:957:0x1350, B:958:0x1358, B:960:0x1360, B:961:0x1368, B:963:0x1370, B:964:0x137e, B:966:0x1386, B:967:0x138f, B:969:0x1397, B:970:0x13a1, B:972:0x13a9, B:973:0x13b3, B:975:0x13bb, B:976:0x13c3, B:978:0x13cb, B:979:0x13d3, B:981:0x13db, B:982:0x13e3, B:984:0x13eb, B:985:0x13f3, B:987:0x13fb, B:988:0x1403, B:990:0x140b, B:991:0x1413, B:993:0x141b, B:994:0x1423, B:996:0x142b, B:997:0x1433, B:999:0x143b, B:1000:0x1443, B:1002:0x144b, B:1003:0x1453, B:1005:0x145b, B:1006:0x1463, B:1008:0x146b, B:1009:0x1473, B:1011:0x147b, B:1012:0x1483, B:1014:0x148b, B:1015:0x1493, B:1017:0x149b, B:1018:0x14a4, B:1020:0x14ac, B:1021:0x14b7, B:1023:0x14bf, B:1024:0x14c8, B:1026:0x14d0, B:1027:0x14d8, B:1029:0x14e0, B:714:0x0de8, B:692:0x0d5b, B:603:0x0b74, B:605:0x0b7a, B:588:0x0b38, B:590:0x0b3e, B:573:0x0afc, B:575:0x0b02, B:558:0x0ac0, B:560:0x0ac6, B:543:0x0a84, B:545:0x0a8a, B:528:0x0a48, B:530:0x0a4e, B:203:0x0428, B:681:0x0cfb, B:683:0x0d08, B:685:0x0d14, B:687:0x0d49, B:690:0x0d53, B:695:0x0d66, B:697:0x0d73, B:699:0x0d79, B:701:0x0d81, B:703:0x0d89, B:705:0x0d91, B:707:0x0d99, B:709:0x0dd6, B:712:0x0de0), top: B:1052:0x0056, inners: #1, #2, #7, #12, #13, #14, #15, #17 }] */
    /* JADX WARN: Code duplicated, block: B:560:0x0ac6 A[Catch: Exception -> 0x006a, TryCatch #4 {Exception -> 0x006a, blocks: (B:16:0x0056, B:18:0x0061, B:20:0x0067, B:23:0x006d, B:24:0x0070, B:27:0x007c, B:29:0x008a, B:31:0x0096, B:33:0x009c, B:35:0x00a6, B:37:0x00bb, B:39:0x00c3, B:40:0x00cd, B:42:0x00d5, B:43:0x00de, B:45:0x00e6, B:46:0x00ef, B:48:0x00f7, B:49:0x0100, B:51:0x0108, B:52:0x0112, B:54:0x011a, B:55:0x0124, B:57:0x012c, B:58:0x0136, B:60:0x013e, B:61:0x0147, B:63:0x014f, B:64:0x0158, B:66:0x0160, B:67:0x016a, B:69:0x0173, B:70:0x017b, B:72:0x0183, B:73:0x018c, B:75:0x0194, B:76:0x019d, B:78:0x01a5, B:80:0x01ae, B:81:0x01b2, B:82:0x01b7, B:84:0x01bf, B:204:0x042b, B:206:0x0433, B:207:0x0438, B:209:0x0440, B:210:0x0445, B:212:0x044d, B:213:0x0452, B:215:0x045a, B:216:0x0462, B:218:0x046a, B:219:0x0472, B:221:0x047a, B:222:0x0482, B:224:0x048a, B:225:0x0492, B:227:0x049a, B:229:0x04a2, B:230:0x04a6, B:231:0x04a9, B:233:0x04b1, B:235:0x04b9, B:236:0x04bd, B:237:0x04c0, B:239:0x04c8, B:241:0x04d0, B:242:0x04d4, B:243:0x04d7, B:245:0x04df, B:247:0x04e7, B:248:0x04eb, B:249:0x04ee, B:251:0x04f6, B:253:0x04fe, B:254:0x0502, B:255:0x0505, B:257:0x050d, B:258:0x0518, B:260:0x0520, B:262:0x0528, B:263:0x052c, B:264:0x052f, B:266:0x0537, B:268:0x053f, B:269:0x0543, B:270:0x0546, B:272:0x054e, B:274:0x0556, B:275:0x055a, B:276:0x055d, B:278:0x0565, B:279:0x056d, B:281:0x0575, B:282:0x057d, B:284:0x0585, B:285:0x058e, B:287:0x0596, B:288:0x059e, B:290:0x05a6, B:291:0x05af, B:293:0x05b7, B:294:0x05c0, B:296:0x05c8, B:297:0x05d1, B:299:0x05d9, B:301:0x05e1, B:302:0x05e5, B:303:0x05e8, B:305:0x05f0, B:307:0x05f8, B:308:0x05fc, B:309:0x05ff, B:311:0x0607, B:313:0x060f, B:314:0x0613, B:315:0x0616, B:317:0x061e, B:319:0x0626, B:320:0x062a, B:321:0x062d, B:323:0x0635, B:325:0x063d, B:326:0x0641, B:327:0x0644, B:329:0x064c, B:331:0x0654, B:332:0x0658, B:333:0x065b, B:335:0x0663, B:337:0x066b, B:338:0x066f, B:339:0x0672, B:341:0x067a, B:342:0x0682, B:344:0x068a, B:345:0x0692, B:347:0x069a, B:348:0x06a2, B:350:0x06aa, B:351:0x06b2, B:353:0x06ba, B:354:0x06c2, B:356:0x06ca, B:357:0x06d3, B:359:0x06db, B:360:0x06e4, B:362:0x06ec, B:363:0x06f5, B:365:0x06fd, B:366:0x0706, B:368:0x070e, B:369:0x0717, B:371:0x071f, B:372:0x0728, B:374:0x0730, B:375:0x0739, B:377:0x0741, B:378:0x074a, B:380:0x0752, B:381:0x075b, B:383:0x0761, B:384:0x0767, B:386:0x076f, B:387:0x0778, B:389:0x0780, B:390:0x0789, B:392:0x078f, B:393:0x0795, B:395:0x079b, B:396:0x07a1, B:398:0x07a9, B:399:0x07b1, B:401:0x07b7, B:402:0x07bd, B:404:0x07c5, B:405:0x07cd, B:407:0x07d5, B:408:0x07dd, B:410:0x07e5, B:411:0x07ed, B:413:0x07f3, B:414:0x07f9, B:416:0x07ff, B:417:0x0805, B:419:0x080b, B:420:0x0811, B:422:0x0817, B:423:0x081d, B:425:0x0825, B:426:0x082b, B:428:0x0833, B:429:0x0839, B:431:0x0841, B:432:0x0849, B:434:0x0851, B:435:0x0859, B:437:0x0861, B:438:0x0869, B:440:0x0871, B:441:0x0879, B:443:0x0881, B:444:0x0889, B:446:0x0891, B:447:0x0899, B:449:0x08a1, B:450:0x08a9, B:452:0x08b1, B:453:0x08b9, B:455:0x08c1, B:457:0x08d3, B:459:0x08db, B:460:0x08e4, B:462:0x08ec, B:463:0x08f4, B:465:0x08fc, B:466:0x0904, B:468:0x090c, B:469:0x0914, B:471:0x091c, B:472:0x0924, B:474:0x092c, B:475:0x0935, B:477:0x093d, B:478:0x0946, B:480:0x094e, B:481:0x0957, B:483:0x095f, B:484:0x0967, B:486:0x096f, B:487:0x0977, B:489:0x097f, B:490:0x0987, B:492:0x098f, B:493:0x0997, B:496:0x09a8, B:499:0x09b9, B:502:0x09ca, B:505:0x09db, B:507:0x09e3, B:509:0x09f1, B:510:0x09f3, B:513:0x0a04, B:516:0x0a15, B:518:0x0a1d, B:520:0x0a29, B:522:0x0a2f, B:523:0x0a39, B:525:0x0a3c, B:529:0x0a4b, B:531:0x0a51, B:533:0x0a59, B:535:0x0a65, B:537:0x0a6b, B:538:0x0a75, B:540:0x0a78, B:544:0x0a87, B:546:0x0a8d, B:548:0x0a95, B:550:0x0aa1, B:552:0x0aa7, B:553:0x0ab1, B:555:0x0ab4, B:559:0x0ac3, B:561:0x0ac9, B:563:0x0ad1, B:565:0x0add, B:567:0x0ae3, B:568:0x0aed, B:570:0x0af0, B:574:0x0aff, B:576:0x0b05, B:578:0x0b0d, B:580:0x0b19, B:582:0x0b1f, B:583:0x0b29, B:585:0x0b2c, B:589:0x0b3b, B:591:0x0b41, B:593:0x0b49, B:595:0x0b55, B:597:0x0b5b, B:598:0x0b65, B:600:0x0b68, B:604:0x0b77, B:606:0x0b7d, B:608:0x0b85, B:610:0x0b8d, B:612:0x0b93, B:614:0x0ba1, B:618:0x0bc4, B:620:0x0bcc, B:622:0x0bd8, B:623:0x0bde, B:625:0x0be4, B:626:0x0bea, B:628:0x0bf0, B:629:0x0bf6, B:631:0x0bfc, B:632:0x0c02, B:634:0x0c08, B:635:0x0c0e, B:637:0x0c14, B:638:0x0c1a, B:640:0x0c20, B:641:0x0c26, B:643:0x0c2c, B:644:0x0c32, B:646:0x0c3a, B:647:0x0c40, B:649:0x0c48, B:650:0x0c4e, B:652:0x0c56, B:654:0x0c64, B:655:0x0c6d, B:657:0x0c75, B:658:0x0c7e, B:660:0x0c86, B:661:0x0c8f, B:663:0x0c97, B:664:0x0ca0, B:666:0x0ca8, B:667:0x0cb1, B:669:0x0cb9, B:670:0x0cc2, B:672:0x0cca, B:673:0x0cd3, B:675:0x0cdb, B:676:0x0ce3, B:678:0x0ceb, B:679:0x0cf3, B:693:0x0d5e, B:715:0x0deb, B:717:0x0df3, B:718:0x0dfb, B:720:0x0e03, B:721:0x0e0b, B:723:0x0e13, B:724:0x0e1b, B:726:0x0e23, B:727:0x0e2b, B:729:0x0e33, B:730:0x0e3b, B:732:0x0e43, B:733:0x0e4b, B:735:0x0e53, B:736:0x0e5b, B:738:0x0e63, B:739:0x0e6b, B:741:0x0e73, B:742:0x0e7b, B:744:0x0e83, B:745:0x0e8c, B:747:0x0e94, B:748:0x0e9c, B:750:0x0ea4, B:751:0x0eac, B:753:0x0eb4, B:754:0x0ebc, B:756:0x0ec4, B:757:0x0ecc, B:759:0x0ed4, B:760:0x0edc, B:762:0x0ee4, B:763:0x0eec, B:765:0x0ef4, B:766:0x0efc, B:768:0x0f04, B:769:0x0f0c, B:771:0x0f14, B:772:0x0f1d, B:774:0x0f25, B:775:0x0f2d, B:777:0x0f35, B:778:0x0f3d, B:780:0x0f45, B:781:0x0f4e, B:783:0x0f56, B:784:0x0f60, B:786:0x0f68, B:787:0x0f71, B:789:0x0f79, B:790:0x0f83, B:792:0x0f8b, B:793:0x0f95, B:795:0x0f9d, B:796:0x0fa5, B:798:0x0fad, B:799:0x0fb5, B:801:0x0fbd, B:802:0x0fc5, B:804:0x0fcd, B:805:0x0fd5, B:807:0x0fdd, B:808:0x0fe6, B:810:0x0fee, B:811:0x0ff8, B:813:0x1000, B:814:0x1009, B:816:0x1011, B:817:0x101a, B:819:0x1022, B:820:0x102b, B:822:0x1033, B:828:0x1072, B:830:0x107a, B:831:0x1086, B:833:0x108e, B:834:0x1096, B:836:0x109e, B:837:0x10a7, B:839:0x10af, B:840:0x10b9, B:842:0x10c1, B:843:0x10ca, B:845:0x10d2, B:846:0x10da, B:848:0x10e2, B:849:0x10eb, B:851:0x10f3, B:852:0x10fb, B:854:0x1103, B:855:0x110d, B:857:0x1115, B:858:0x111e, B:860:0x1126, B:861:0x112f, B:863:0x1137, B:864:0x1145, B:866:0x114d, B:867:0x115b, B:869:0x1163, B:870:0x116c, B:872:0x1174, B:873:0x117c, B:875:0x1184, B:876:0x118c, B:878:0x1194, B:879:0x119c, B:881:0x11a4, B:882:0x11ac, B:884:0x11b4, B:885:0x11bd, B:887:0x11c5, B:888:0x11ce, B:890:0x11d8, B:891:0x11e0, B:893:0x11e8, B:894:0x11f2, B:896:0x11fa, B:897:0x1203, B:899:0x120b, B:900:0x1214, B:902:0x121c, B:903:0x1227, B:905:0x122f, B:906:0x1237, B:908:0x123f, B:909:0x1247, B:911:0x124f, B:912:0x1257, B:914:0x125f, B:915:0x1267, B:917:0x126f, B:918:0x1277, B:920:0x127f, B:922:0x128b, B:924:0x1293, B:925:0x12a7, B:927:0x12af, B:928:0x12b7, B:930:0x12bf, B:931:0x12c7, B:933:0x12cf, B:934:0x12d7, B:936:0x12df, B:937:0x12e7, B:939:0x12ef, B:940:0x12f7, B:942:0x12ff, B:943:0x1307, B:945:0x130f, B:946:0x1317, B:948:0x131f, B:949:0x1327, B:951:0x132f, B:952:0x1338, B:954:0x1340, B:955:0x1348, B:957:0x1350, B:958:0x1358, B:960:0x1360, B:961:0x1368, B:963:0x1370, B:964:0x137e, B:966:0x1386, B:967:0x138f, B:969:0x1397, B:970:0x13a1, B:972:0x13a9, B:973:0x13b3, B:975:0x13bb, B:976:0x13c3, B:978:0x13cb, B:979:0x13d3, B:981:0x13db, B:982:0x13e3, B:984:0x13eb, B:985:0x13f3, B:987:0x13fb, B:988:0x1403, B:990:0x140b, B:991:0x1413, B:993:0x141b, B:994:0x1423, B:996:0x142b, B:997:0x1433, B:999:0x143b, B:1000:0x1443, B:1002:0x144b, B:1003:0x1453, B:1005:0x145b, B:1006:0x1463, B:1008:0x146b, B:1009:0x1473, B:1011:0x147b, B:1012:0x1483, B:1014:0x148b, B:1015:0x1493, B:1017:0x149b, B:1018:0x14a4, B:1020:0x14ac, B:1021:0x14b7, B:1023:0x14bf, B:1024:0x14c8, B:1026:0x14d0, B:1027:0x14d8, B:1029:0x14e0, B:714:0x0de8, B:692:0x0d5b, B:603:0x0b74, B:605:0x0b7a, B:588:0x0b38, B:590:0x0b3e, B:573:0x0afc, B:575:0x0b02, B:558:0x0ac0, B:560:0x0ac6, B:543:0x0a84, B:545:0x0a8a, B:528:0x0a48, B:530:0x0a4e, B:203:0x0428, B:681:0x0cfb, B:683:0x0d08, B:685:0x0d14, B:687:0x0d49, B:690:0x0d53, B:695:0x0d66, B:697:0x0d73, B:699:0x0d79, B:701:0x0d81, B:703:0x0d89, B:705:0x0d91, B:707:0x0d99, B:709:0x0dd6, B:712:0x0de0), top: B:1052:0x0056, inners: #1, #2, #7, #12, #13, #14, #15, #17 }] */
    /* JADX WARN: Code duplicated, block: B:575:0x0b02 A[Catch: Exception -> 0x006a, TryCatch #4 {Exception -> 0x006a, blocks: (B:16:0x0056, B:18:0x0061, B:20:0x0067, B:23:0x006d, B:24:0x0070, B:27:0x007c, B:29:0x008a, B:31:0x0096, B:33:0x009c, B:35:0x00a6, B:37:0x00bb, B:39:0x00c3, B:40:0x00cd, B:42:0x00d5, B:43:0x00de, B:45:0x00e6, B:46:0x00ef, B:48:0x00f7, B:49:0x0100, B:51:0x0108, B:52:0x0112, B:54:0x011a, B:55:0x0124, B:57:0x012c, B:58:0x0136, B:60:0x013e, B:61:0x0147, B:63:0x014f, B:64:0x0158, B:66:0x0160, B:67:0x016a, B:69:0x0173, B:70:0x017b, B:72:0x0183, B:73:0x018c, B:75:0x0194, B:76:0x019d, B:78:0x01a5, B:80:0x01ae, B:81:0x01b2, B:82:0x01b7, B:84:0x01bf, B:204:0x042b, B:206:0x0433, B:207:0x0438, B:209:0x0440, B:210:0x0445, B:212:0x044d, B:213:0x0452, B:215:0x045a, B:216:0x0462, B:218:0x046a, B:219:0x0472, B:221:0x047a, B:222:0x0482, B:224:0x048a, B:225:0x0492, B:227:0x049a, B:229:0x04a2, B:230:0x04a6, B:231:0x04a9, B:233:0x04b1, B:235:0x04b9, B:236:0x04bd, B:237:0x04c0, B:239:0x04c8, B:241:0x04d0, B:242:0x04d4, B:243:0x04d7, B:245:0x04df, B:247:0x04e7, B:248:0x04eb, B:249:0x04ee, B:251:0x04f6, B:253:0x04fe, B:254:0x0502, B:255:0x0505, B:257:0x050d, B:258:0x0518, B:260:0x0520, B:262:0x0528, B:263:0x052c, B:264:0x052f, B:266:0x0537, B:268:0x053f, B:269:0x0543, B:270:0x0546, B:272:0x054e, B:274:0x0556, B:275:0x055a, B:276:0x055d, B:278:0x0565, B:279:0x056d, B:281:0x0575, B:282:0x057d, B:284:0x0585, B:285:0x058e, B:287:0x0596, B:288:0x059e, B:290:0x05a6, B:291:0x05af, B:293:0x05b7, B:294:0x05c0, B:296:0x05c8, B:297:0x05d1, B:299:0x05d9, B:301:0x05e1, B:302:0x05e5, B:303:0x05e8, B:305:0x05f0, B:307:0x05f8, B:308:0x05fc, B:309:0x05ff, B:311:0x0607, B:313:0x060f, B:314:0x0613, B:315:0x0616, B:317:0x061e, B:319:0x0626, B:320:0x062a, B:321:0x062d, B:323:0x0635, B:325:0x063d, B:326:0x0641, B:327:0x0644, B:329:0x064c, B:331:0x0654, B:332:0x0658, B:333:0x065b, B:335:0x0663, B:337:0x066b, B:338:0x066f, B:339:0x0672, B:341:0x067a, B:342:0x0682, B:344:0x068a, B:345:0x0692, B:347:0x069a, B:348:0x06a2, B:350:0x06aa, B:351:0x06b2, B:353:0x06ba, B:354:0x06c2, B:356:0x06ca, B:357:0x06d3, B:359:0x06db, B:360:0x06e4, B:362:0x06ec, B:363:0x06f5, B:365:0x06fd, B:366:0x0706, B:368:0x070e, B:369:0x0717, B:371:0x071f, B:372:0x0728, B:374:0x0730, B:375:0x0739, B:377:0x0741, B:378:0x074a, B:380:0x0752, B:381:0x075b, B:383:0x0761, B:384:0x0767, B:386:0x076f, B:387:0x0778, B:389:0x0780, B:390:0x0789, B:392:0x078f, B:393:0x0795, B:395:0x079b, B:396:0x07a1, B:398:0x07a9, B:399:0x07b1, B:401:0x07b7, B:402:0x07bd, B:404:0x07c5, B:405:0x07cd, B:407:0x07d5, B:408:0x07dd, B:410:0x07e5, B:411:0x07ed, B:413:0x07f3, B:414:0x07f9, B:416:0x07ff, B:417:0x0805, B:419:0x080b, B:420:0x0811, B:422:0x0817, B:423:0x081d, B:425:0x0825, B:426:0x082b, B:428:0x0833, B:429:0x0839, B:431:0x0841, B:432:0x0849, B:434:0x0851, B:435:0x0859, B:437:0x0861, B:438:0x0869, B:440:0x0871, B:441:0x0879, B:443:0x0881, B:444:0x0889, B:446:0x0891, B:447:0x0899, B:449:0x08a1, B:450:0x08a9, B:452:0x08b1, B:453:0x08b9, B:455:0x08c1, B:457:0x08d3, B:459:0x08db, B:460:0x08e4, B:462:0x08ec, B:463:0x08f4, B:465:0x08fc, B:466:0x0904, B:468:0x090c, B:469:0x0914, B:471:0x091c, B:472:0x0924, B:474:0x092c, B:475:0x0935, B:477:0x093d, B:478:0x0946, B:480:0x094e, B:481:0x0957, B:483:0x095f, B:484:0x0967, B:486:0x096f, B:487:0x0977, B:489:0x097f, B:490:0x0987, B:492:0x098f, B:493:0x0997, B:496:0x09a8, B:499:0x09b9, B:502:0x09ca, B:505:0x09db, B:507:0x09e3, B:509:0x09f1, B:510:0x09f3, B:513:0x0a04, B:516:0x0a15, B:518:0x0a1d, B:520:0x0a29, B:522:0x0a2f, B:523:0x0a39, B:525:0x0a3c, B:529:0x0a4b, B:531:0x0a51, B:533:0x0a59, B:535:0x0a65, B:537:0x0a6b, B:538:0x0a75, B:540:0x0a78, B:544:0x0a87, B:546:0x0a8d, B:548:0x0a95, B:550:0x0aa1, B:552:0x0aa7, B:553:0x0ab1, B:555:0x0ab4, B:559:0x0ac3, B:561:0x0ac9, B:563:0x0ad1, B:565:0x0add, B:567:0x0ae3, B:568:0x0aed, B:570:0x0af0, B:574:0x0aff, B:576:0x0b05, B:578:0x0b0d, B:580:0x0b19, B:582:0x0b1f, B:583:0x0b29, B:585:0x0b2c, B:589:0x0b3b, B:591:0x0b41, B:593:0x0b49, B:595:0x0b55, B:597:0x0b5b, B:598:0x0b65, B:600:0x0b68, B:604:0x0b77, B:606:0x0b7d, B:608:0x0b85, B:610:0x0b8d, B:612:0x0b93, B:614:0x0ba1, B:618:0x0bc4, B:620:0x0bcc, B:622:0x0bd8, B:623:0x0bde, B:625:0x0be4, B:626:0x0bea, B:628:0x0bf0, B:629:0x0bf6, B:631:0x0bfc, B:632:0x0c02, B:634:0x0c08, B:635:0x0c0e, B:637:0x0c14, B:638:0x0c1a, B:640:0x0c20, B:641:0x0c26, B:643:0x0c2c, B:644:0x0c32, B:646:0x0c3a, B:647:0x0c40, B:649:0x0c48, B:650:0x0c4e, B:652:0x0c56, B:654:0x0c64, B:655:0x0c6d, B:657:0x0c75, B:658:0x0c7e, B:660:0x0c86, B:661:0x0c8f, B:663:0x0c97, B:664:0x0ca0, B:666:0x0ca8, B:667:0x0cb1, B:669:0x0cb9, B:670:0x0cc2, B:672:0x0cca, B:673:0x0cd3, B:675:0x0cdb, B:676:0x0ce3, B:678:0x0ceb, B:679:0x0cf3, B:693:0x0d5e, B:715:0x0deb, B:717:0x0df3, B:718:0x0dfb, B:720:0x0e03, B:721:0x0e0b, B:723:0x0e13, B:724:0x0e1b, B:726:0x0e23, B:727:0x0e2b, B:729:0x0e33, B:730:0x0e3b, B:732:0x0e43, B:733:0x0e4b, B:735:0x0e53, B:736:0x0e5b, B:738:0x0e63, B:739:0x0e6b, B:741:0x0e73, B:742:0x0e7b, B:744:0x0e83, B:745:0x0e8c, B:747:0x0e94, B:748:0x0e9c, B:750:0x0ea4, B:751:0x0eac, B:753:0x0eb4, B:754:0x0ebc, B:756:0x0ec4, B:757:0x0ecc, B:759:0x0ed4, B:760:0x0edc, B:762:0x0ee4, B:763:0x0eec, B:765:0x0ef4, B:766:0x0efc, B:768:0x0f04, B:769:0x0f0c, B:771:0x0f14, B:772:0x0f1d, B:774:0x0f25, B:775:0x0f2d, B:777:0x0f35, B:778:0x0f3d, B:780:0x0f45, B:781:0x0f4e, B:783:0x0f56, B:784:0x0f60, B:786:0x0f68, B:787:0x0f71, B:789:0x0f79, B:790:0x0f83, B:792:0x0f8b, B:793:0x0f95, B:795:0x0f9d, B:796:0x0fa5, B:798:0x0fad, B:799:0x0fb5, B:801:0x0fbd, B:802:0x0fc5, B:804:0x0fcd, B:805:0x0fd5, B:807:0x0fdd, B:808:0x0fe6, B:810:0x0fee, B:811:0x0ff8, B:813:0x1000, B:814:0x1009, B:816:0x1011, B:817:0x101a, B:819:0x1022, B:820:0x102b, B:822:0x1033, B:828:0x1072, B:830:0x107a, B:831:0x1086, B:833:0x108e, B:834:0x1096, B:836:0x109e, B:837:0x10a7, B:839:0x10af, B:840:0x10b9, B:842:0x10c1, B:843:0x10ca, B:845:0x10d2, B:846:0x10da, B:848:0x10e2, B:849:0x10eb, B:851:0x10f3, B:852:0x10fb, B:854:0x1103, B:855:0x110d, B:857:0x1115, B:858:0x111e, B:860:0x1126, B:861:0x112f, B:863:0x1137, B:864:0x1145, B:866:0x114d, B:867:0x115b, B:869:0x1163, B:870:0x116c, B:872:0x1174, B:873:0x117c, B:875:0x1184, B:876:0x118c, B:878:0x1194, B:879:0x119c, B:881:0x11a4, B:882:0x11ac, B:884:0x11b4, B:885:0x11bd, B:887:0x11c5, B:888:0x11ce, B:890:0x11d8, B:891:0x11e0, B:893:0x11e8, B:894:0x11f2, B:896:0x11fa, B:897:0x1203, B:899:0x120b, B:900:0x1214, B:902:0x121c, B:903:0x1227, B:905:0x122f, B:906:0x1237, B:908:0x123f, B:909:0x1247, B:911:0x124f, B:912:0x1257, B:914:0x125f, B:915:0x1267, B:917:0x126f, B:918:0x1277, B:920:0x127f, B:922:0x128b, B:924:0x1293, B:925:0x12a7, B:927:0x12af, B:928:0x12b7, B:930:0x12bf, B:931:0x12c7, B:933:0x12cf, B:934:0x12d7, B:936:0x12df, B:937:0x12e7, B:939:0x12ef, B:940:0x12f7, B:942:0x12ff, B:943:0x1307, B:945:0x130f, B:946:0x1317, B:948:0x131f, B:949:0x1327, B:951:0x132f, B:952:0x1338, B:954:0x1340, B:955:0x1348, B:957:0x1350, B:958:0x1358, B:960:0x1360, B:961:0x1368, B:963:0x1370, B:964:0x137e, B:966:0x1386, B:967:0x138f, B:969:0x1397, B:970:0x13a1, B:972:0x13a9, B:973:0x13b3, B:975:0x13bb, B:976:0x13c3, B:978:0x13cb, B:979:0x13d3, B:981:0x13db, B:982:0x13e3, B:984:0x13eb, B:985:0x13f3, B:987:0x13fb, B:988:0x1403, B:990:0x140b, B:991:0x1413, B:993:0x141b, B:994:0x1423, B:996:0x142b, B:997:0x1433, B:999:0x143b, B:1000:0x1443, B:1002:0x144b, B:1003:0x1453, B:1005:0x145b, B:1006:0x1463, B:1008:0x146b, B:1009:0x1473, B:1011:0x147b, B:1012:0x1483, B:1014:0x148b, B:1015:0x1493, B:1017:0x149b, B:1018:0x14a4, B:1020:0x14ac, B:1021:0x14b7, B:1023:0x14bf, B:1024:0x14c8, B:1026:0x14d0, B:1027:0x14d8, B:1029:0x14e0, B:714:0x0de8, B:692:0x0d5b, B:603:0x0b74, B:605:0x0b7a, B:588:0x0b38, B:590:0x0b3e, B:573:0x0afc, B:575:0x0b02, B:558:0x0ac0, B:560:0x0ac6, B:543:0x0a84, B:545:0x0a8a, B:528:0x0a48, B:530:0x0a4e, B:203:0x0428, B:681:0x0cfb, B:683:0x0d08, B:685:0x0d14, B:687:0x0d49, B:690:0x0d53, B:695:0x0d66, B:697:0x0d73, B:699:0x0d79, B:701:0x0d81, B:703:0x0d89, B:705:0x0d91, B:707:0x0d99, B:709:0x0dd6, B:712:0x0de0), top: B:1052:0x0056, inners: #1, #2, #7, #12, #13, #14, #15, #17 }] */
    /* JADX WARN: Code duplicated, block: B:590:0x0b3e A[Catch: Exception -> 0x006a, TryCatch #4 {Exception -> 0x006a, blocks: (B:16:0x0056, B:18:0x0061, B:20:0x0067, B:23:0x006d, B:24:0x0070, B:27:0x007c, B:29:0x008a, B:31:0x0096, B:33:0x009c, B:35:0x00a6, B:37:0x00bb, B:39:0x00c3, B:40:0x00cd, B:42:0x00d5, B:43:0x00de, B:45:0x00e6, B:46:0x00ef, B:48:0x00f7, B:49:0x0100, B:51:0x0108, B:52:0x0112, B:54:0x011a, B:55:0x0124, B:57:0x012c, B:58:0x0136, B:60:0x013e, B:61:0x0147, B:63:0x014f, B:64:0x0158, B:66:0x0160, B:67:0x016a, B:69:0x0173, B:70:0x017b, B:72:0x0183, B:73:0x018c, B:75:0x0194, B:76:0x019d, B:78:0x01a5, B:80:0x01ae, B:81:0x01b2, B:82:0x01b7, B:84:0x01bf, B:204:0x042b, B:206:0x0433, B:207:0x0438, B:209:0x0440, B:210:0x0445, B:212:0x044d, B:213:0x0452, B:215:0x045a, B:216:0x0462, B:218:0x046a, B:219:0x0472, B:221:0x047a, B:222:0x0482, B:224:0x048a, B:225:0x0492, B:227:0x049a, B:229:0x04a2, B:230:0x04a6, B:231:0x04a9, B:233:0x04b1, B:235:0x04b9, B:236:0x04bd, B:237:0x04c0, B:239:0x04c8, B:241:0x04d0, B:242:0x04d4, B:243:0x04d7, B:245:0x04df, B:247:0x04e7, B:248:0x04eb, B:249:0x04ee, B:251:0x04f6, B:253:0x04fe, B:254:0x0502, B:255:0x0505, B:257:0x050d, B:258:0x0518, B:260:0x0520, B:262:0x0528, B:263:0x052c, B:264:0x052f, B:266:0x0537, B:268:0x053f, B:269:0x0543, B:270:0x0546, B:272:0x054e, B:274:0x0556, B:275:0x055a, B:276:0x055d, B:278:0x0565, B:279:0x056d, B:281:0x0575, B:282:0x057d, B:284:0x0585, B:285:0x058e, B:287:0x0596, B:288:0x059e, B:290:0x05a6, B:291:0x05af, B:293:0x05b7, B:294:0x05c0, B:296:0x05c8, B:297:0x05d1, B:299:0x05d9, B:301:0x05e1, B:302:0x05e5, B:303:0x05e8, B:305:0x05f0, B:307:0x05f8, B:308:0x05fc, B:309:0x05ff, B:311:0x0607, B:313:0x060f, B:314:0x0613, B:315:0x0616, B:317:0x061e, B:319:0x0626, B:320:0x062a, B:321:0x062d, B:323:0x0635, B:325:0x063d, B:326:0x0641, B:327:0x0644, B:329:0x064c, B:331:0x0654, B:332:0x0658, B:333:0x065b, B:335:0x0663, B:337:0x066b, B:338:0x066f, B:339:0x0672, B:341:0x067a, B:342:0x0682, B:344:0x068a, B:345:0x0692, B:347:0x069a, B:348:0x06a2, B:350:0x06aa, B:351:0x06b2, B:353:0x06ba, B:354:0x06c2, B:356:0x06ca, B:357:0x06d3, B:359:0x06db, B:360:0x06e4, B:362:0x06ec, B:363:0x06f5, B:365:0x06fd, B:366:0x0706, B:368:0x070e, B:369:0x0717, B:371:0x071f, B:372:0x0728, B:374:0x0730, B:375:0x0739, B:377:0x0741, B:378:0x074a, B:380:0x0752, B:381:0x075b, B:383:0x0761, B:384:0x0767, B:386:0x076f, B:387:0x0778, B:389:0x0780, B:390:0x0789, B:392:0x078f, B:393:0x0795, B:395:0x079b, B:396:0x07a1, B:398:0x07a9, B:399:0x07b1, B:401:0x07b7, B:402:0x07bd, B:404:0x07c5, B:405:0x07cd, B:407:0x07d5, B:408:0x07dd, B:410:0x07e5, B:411:0x07ed, B:413:0x07f3, B:414:0x07f9, B:416:0x07ff, B:417:0x0805, B:419:0x080b, B:420:0x0811, B:422:0x0817, B:423:0x081d, B:425:0x0825, B:426:0x082b, B:428:0x0833, B:429:0x0839, B:431:0x0841, B:432:0x0849, B:434:0x0851, B:435:0x0859, B:437:0x0861, B:438:0x0869, B:440:0x0871, B:441:0x0879, B:443:0x0881, B:444:0x0889, B:446:0x0891, B:447:0x0899, B:449:0x08a1, B:450:0x08a9, B:452:0x08b1, B:453:0x08b9, B:455:0x08c1, B:457:0x08d3, B:459:0x08db, B:460:0x08e4, B:462:0x08ec, B:463:0x08f4, B:465:0x08fc, B:466:0x0904, B:468:0x090c, B:469:0x0914, B:471:0x091c, B:472:0x0924, B:474:0x092c, B:475:0x0935, B:477:0x093d, B:478:0x0946, B:480:0x094e, B:481:0x0957, B:483:0x095f, B:484:0x0967, B:486:0x096f, B:487:0x0977, B:489:0x097f, B:490:0x0987, B:492:0x098f, B:493:0x0997, B:496:0x09a8, B:499:0x09b9, B:502:0x09ca, B:505:0x09db, B:507:0x09e3, B:509:0x09f1, B:510:0x09f3, B:513:0x0a04, B:516:0x0a15, B:518:0x0a1d, B:520:0x0a29, B:522:0x0a2f, B:523:0x0a39, B:525:0x0a3c, B:529:0x0a4b, B:531:0x0a51, B:533:0x0a59, B:535:0x0a65, B:537:0x0a6b, B:538:0x0a75, B:540:0x0a78, B:544:0x0a87, B:546:0x0a8d, B:548:0x0a95, B:550:0x0aa1, B:552:0x0aa7, B:553:0x0ab1, B:555:0x0ab4, B:559:0x0ac3, B:561:0x0ac9, B:563:0x0ad1, B:565:0x0add, B:567:0x0ae3, B:568:0x0aed, B:570:0x0af0, B:574:0x0aff, B:576:0x0b05, B:578:0x0b0d, B:580:0x0b19, B:582:0x0b1f, B:583:0x0b29, B:585:0x0b2c, B:589:0x0b3b, B:591:0x0b41, B:593:0x0b49, B:595:0x0b55, B:597:0x0b5b, B:598:0x0b65, B:600:0x0b68, B:604:0x0b77, B:606:0x0b7d, B:608:0x0b85, B:610:0x0b8d, B:612:0x0b93, B:614:0x0ba1, B:618:0x0bc4, B:620:0x0bcc, B:622:0x0bd8, B:623:0x0bde, B:625:0x0be4, B:626:0x0bea, B:628:0x0bf0, B:629:0x0bf6, B:631:0x0bfc, B:632:0x0c02, B:634:0x0c08, B:635:0x0c0e, B:637:0x0c14, B:638:0x0c1a, B:640:0x0c20, B:641:0x0c26, B:643:0x0c2c, B:644:0x0c32, B:646:0x0c3a, B:647:0x0c40, B:649:0x0c48, B:650:0x0c4e, B:652:0x0c56, B:654:0x0c64, B:655:0x0c6d, B:657:0x0c75, B:658:0x0c7e, B:660:0x0c86, B:661:0x0c8f, B:663:0x0c97, B:664:0x0ca0, B:666:0x0ca8, B:667:0x0cb1, B:669:0x0cb9, B:670:0x0cc2, B:672:0x0cca, B:673:0x0cd3, B:675:0x0cdb, B:676:0x0ce3, B:678:0x0ceb, B:679:0x0cf3, B:693:0x0d5e, B:715:0x0deb, B:717:0x0df3, B:718:0x0dfb, B:720:0x0e03, B:721:0x0e0b, B:723:0x0e13, B:724:0x0e1b, B:726:0x0e23, B:727:0x0e2b, B:729:0x0e33, B:730:0x0e3b, B:732:0x0e43, B:733:0x0e4b, B:735:0x0e53, B:736:0x0e5b, B:738:0x0e63, B:739:0x0e6b, B:741:0x0e73, B:742:0x0e7b, B:744:0x0e83, B:745:0x0e8c, B:747:0x0e94, B:748:0x0e9c, B:750:0x0ea4, B:751:0x0eac, B:753:0x0eb4, B:754:0x0ebc, B:756:0x0ec4, B:757:0x0ecc, B:759:0x0ed4, B:760:0x0edc, B:762:0x0ee4, B:763:0x0eec, B:765:0x0ef4, B:766:0x0efc, B:768:0x0f04, B:769:0x0f0c, B:771:0x0f14, B:772:0x0f1d, B:774:0x0f25, B:775:0x0f2d, B:777:0x0f35, B:778:0x0f3d, B:780:0x0f45, B:781:0x0f4e, B:783:0x0f56, B:784:0x0f60, B:786:0x0f68, B:787:0x0f71, B:789:0x0f79, B:790:0x0f83, B:792:0x0f8b, B:793:0x0f95, B:795:0x0f9d, B:796:0x0fa5, B:798:0x0fad, B:799:0x0fb5, B:801:0x0fbd, B:802:0x0fc5, B:804:0x0fcd, B:805:0x0fd5, B:807:0x0fdd, B:808:0x0fe6, B:810:0x0fee, B:811:0x0ff8, B:813:0x1000, B:814:0x1009, B:816:0x1011, B:817:0x101a, B:819:0x1022, B:820:0x102b, B:822:0x1033, B:828:0x1072, B:830:0x107a, B:831:0x1086, B:833:0x108e, B:834:0x1096, B:836:0x109e, B:837:0x10a7, B:839:0x10af, B:840:0x10b9, B:842:0x10c1, B:843:0x10ca, B:845:0x10d2, B:846:0x10da, B:848:0x10e2, B:849:0x10eb, B:851:0x10f3, B:852:0x10fb, B:854:0x1103, B:855:0x110d, B:857:0x1115, B:858:0x111e, B:860:0x1126, B:861:0x112f, B:863:0x1137, B:864:0x1145, B:866:0x114d, B:867:0x115b, B:869:0x1163, B:870:0x116c, B:872:0x1174, B:873:0x117c, B:875:0x1184, B:876:0x118c, B:878:0x1194, B:879:0x119c, B:881:0x11a4, B:882:0x11ac, B:884:0x11b4, B:885:0x11bd, B:887:0x11c5, B:888:0x11ce, B:890:0x11d8, B:891:0x11e0, B:893:0x11e8, B:894:0x11f2, B:896:0x11fa, B:897:0x1203, B:899:0x120b, B:900:0x1214, B:902:0x121c, B:903:0x1227, B:905:0x122f, B:906:0x1237, B:908:0x123f, B:909:0x1247, B:911:0x124f, B:912:0x1257, B:914:0x125f, B:915:0x1267, B:917:0x126f, B:918:0x1277, B:920:0x127f, B:922:0x128b, B:924:0x1293, B:925:0x12a7, B:927:0x12af, B:928:0x12b7, B:930:0x12bf, B:931:0x12c7, B:933:0x12cf, B:934:0x12d7, B:936:0x12df, B:937:0x12e7, B:939:0x12ef, B:940:0x12f7, B:942:0x12ff, B:943:0x1307, B:945:0x130f, B:946:0x1317, B:948:0x131f, B:949:0x1327, B:951:0x132f, B:952:0x1338, B:954:0x1340, B:955:0x1348, B:957:0x1350, B:958:0x1358, B:960:0x1360, B:961:0x1368, B:963:0x1370, B:964:0x137e, B:966:0x1386, B:967:0x138f, B:969:0x1397, B:970:0x13a1, B:972:0x13a9, B:973:0x13b3, B:975:0x13bb, B:976:0x13c3, B:978:0x13cb, B:979:0x13d3, B:981:0x13db, B:982:0x13e3, B:984:0x13eb, B:985:0x13f3, B:987:0x13fb, B:988:0x1403, B:990:0x140b, B:991:0x1413, B:993:0x141b, B:994:0x1423, B:996:0x142b, B:997:0x1433, B:999:0x143b, B:1000:0x1443, B:1002:0x144b, B:1003:0x1453, B:1005:0x145b, B:1006:0x1463, B:1008:0x146b, B:1009:0x1473, B:1011:0x147b, B:1012:0x1483, B:1014:0x148b, B:1015:0x1493, B:1017:0x149b, B:1018:0x14a4, B:1020:0x14ac, B:1021:0x14b7, B:1023:0x14bf, B:1024:0x14c8, B:1026:0x14d0, B:1027:0x14d8, B:1029:0x14e0, B:714:0x0de8, B:692:0x0d5b, B:603:0x0b74, B:605:0x0b7a, B:588:0x0b38, B:590:0x0b3e, B:573:0x0afc, B:575:0x0b02, B:558:0x0ac0, B:560:0x0ac6, B:543:0x0a84, B:545:0x0a8a, B:528:0x0a48, B:530:0x0a4e, B:203:0x0428, B:681:0x0cfb, B:683:0x0d08, B:685:0x0d14, B:687:0x0d49, B:690:0x0d53, B:695:0x0d66, B:697:0x0d73, B:699:0x0d79, B:701:0x0d81, B:703:0x0d89, B:705:0x0d91, B:707:0x0d99, B:709:0x0dd6, B:712:0x0de0), top: B:1052:0x0056, inners: #1, #2, #7, #12, #13, #14, #15, #17 }] */
    /* JADX WARN: Code duplicated, block: B:605:0x0b7a A[Catch: Exception -> 0x006a, TryCatch #4 {Exception -> 0x006a, blocks: (B:16:0x0056, B:18:0x0061, B:20:0x0067, B:23:0x006d, B:24:0x0070, B:27:0x007c, B:29:0x008a, B:31:0x0096, B:33:0x009c, B:35:0x00a6, B:37:0x00bb, B:39:0x00c3, B:40:0x00cd, B:42:0x00d5, B:43:0x00de, B:45:0x00e6, B:46:0x00ef, B:48:0x00f7, B:49:0x0100, B:51:0x0108, B:52:0x0112, B:54:0x011a, B:55:0x0124, B:57:0x012c, B:58:0x0136, B:60:0x013e, B:61:0x0147, B:63:0x014f, B:64:0x0158, B:66:0x0160, B:67:0x016a, B:69:0x0173, B:70:0x017b, B:72:0x0183, B:73:0x018c, B:75:0x0194, B:76:0x019d, B:78:0x01a5, B:80:0x01ae, B:81:0x01b2, B:82:0x01b7, B:84:0x01bf, B:204:0x042b, B:206:0x0433, B:207:0x0438, B:209:0x0440, B:210:0x0445, B:212:0x044d, B:213:0x0452, B:215:0x045a, B:216:0x0462, B:218:0x046a, B:219:0x0472, B:221:0x047a, B:222:0x0482, B:224:0x048a, B:225:0x0492, B:227:0x049a, B:229:0x04a2, B:230:0x04a6, B:231:0x04a9, B:233:0x04b1, B:235:0x04b9, B:236:0x04bd, B:237:0x04c0, B:239:0x04c8, B:241:0x04d0, B:242:0x04d4, B:243:0x04d7, B:245:0x04df, B:247:0x04e7, B:248:0x04eb, B:249:0x04ee, B:251:0x04f6, B:253:0x04fe, B:254:0x0502, B:255:0x0505, B:257:0x050d, B:258:0x0518, B:260:0x0520, B:262:0x0528, B:263:0x052c, B:264:0x052f, B:266:0x0537, B:268:0x053f, B:269:0x0543, B:270:0x0546, B:272:0x054e, B:274:0x0556, B:275:0x055a, B:276:0x055d, B:278:0x0565, B:279:0x056d, B:281:0x0575, B:282:0x057d, B:284:0x0585, B:285:0x058e, B:287:0x0596, B:288:0x059e, B:290:0x05a6, B:291:0x05af, B:293:0x05b7, B:294:0x05c0, B:296:0x05c8, B:297:0x05d1, B:299:0x05d9, B:301:0x05e1, B:302:0x05e5, B:303:0x05e8, B:305:0x05f0, B:307:0x05f8, B:308:0x05fc, B:309:0x05ff, B:311:0x0607, B:313:0x060f, B:314:0x0613, B:315:0x0616, B:317:0x061e, B:319:0x0626, B:320:0x062a, B:321:0x062d, B:323:0x0635, B:325:0x063d, B:326:0x0641, B:327:0x0644, B:329:0x064c, B:331:0x0654, B:332:0x0658, B:333:0x065b, B:335:0x0663, B:337:0x066b, B:338:0x066f, B:339:0x0672, B:341:0x067a, B:342:0x0682, B:344:0x068a, B:345:0x0692, B:347:0x069a, B:348:0x06a2, B:350:0x06aa, B:351:0x06b2, B:353:0x06ba, B:354:0x06c2, B:356:0x06ca, B:357:0x06d3, B:359:0x06db, B:360:0x06e4, B:362:0x06ec, B:363:0x06f5, B:365:0x06fd, B:366:0x0706, B:368:0x070e, B:369:0x0717, B:371:0x071f, B:372:0x0728, B:374:0x0730, B:375:0x0739, B:377:0x0741, B:378:0x074a, B:380:0x0752, B:381:0x075b, B:383:0x0761, B:384:0x0767, B:386:0x076f, B:387:0x0778, B:389:0x0780, B:390:0x0789, B:392:0x078f, B:393:0x0795, B:395:0x079b, B:396:0x07a1, B:398:0x07a9, B:399:0x07b1, B:401:0x07b7, B:402:0x07bd, B:404:0x07c5, B:405:0x07cd, B:407:0x07d5, B:408:0x07dd, B:410:0x07e5, B:411:0x07ed, B:413:0x07f3, B:414:0x07f9, B:416:0x07ff, B:417:0x0805, B:419:0x080b, B:420:0x0811, B:422:0x0817, B:423:0x081d, B:425:0x0825, B:426:0x082b, B:428:0x0833, B:429:0x0839, B:431:0x0841, B:432:0x0849, B:434:0x0851, B:435:0x0859, B:437:0x0861, B:438:0x0869, B:440:0x0871, B:441:0x0879, B:443:0x0881, B:444:0x0889, B:446:0x0891, B:447:0x0899, B:449:0x08a1, B:450:0x08a9, B:452:0x08b1, B:453:0x08b9, B:455:0x08c1, B:457:0x08d3, B:459:0x08db, B:460:0x08e4, B:462:0x08ec, B:463:0x08f4, B:465:0x08fc, B:466:0x0904, B:468:0x090c, B:469:0x0914, B:471:0x091c, B:472:0x0924, B:474:0x092c, B:475:0x0935, B:477:0x093d, B:478:0x0946, B:480:0x094e, B:481:0x0957, B:483:0x095f, B:484:0x0967, B:486:0x096f, B:487:0x0977, B:489:0x097f, B:490:0x0987, B:492:0x098f, B:493:0x0997, B:496:0x09a8, B:499:0x09b9, B:502:0x09ca, B:505:0x09db, B:507:0x09e3, B:509:0x09f1, B:510:0x09f3, B:513:0x0a04, B:516:0x0a15, B:518:0x0a1d, B:520:0x0a29, B:522:0x0a2f, B:523:0x0a39, B:525:0x0a3c, B:529:0x0a4b, B:531:0x0a51, B:533:0x0a59, B:535:0x0a65, B:537:0x0a6b, B:538:0x0a75, B:540:0x0a78, B:544:0x0a87, B:546:0x0a8d, B:548:0x0a95, B:550:0x0aa1, B:552:0x0aa7, B:553:0x0ab1, B:555:0x0ab4, B:559:0x0ac3, B:561:0x0ac9, B:563:0x0ad1, B:565:0x0add, B:567:0x0ae3, B:568:0x0aed, B:570:0x0af0, B:574:0x0aff, B:576:0x0b05, B:578:0x0b0d, B:580:0x0b19, B:582:0x0b1f, B:583:0x0b29, B:585:0x0b2c, B:589:0x0b3b, B:591:0x0b41, B:593:0x0b49, B:595:0x0b55, B:597:0x0b5b, B:598:0x0b65, B:600:0x0b68, B:604:0x0b77, B:606:0x0b7d, B:608:0x0b85, B:610:0x0b8d, B:612:0x0b93, B:614:0x0ba1, B:618:0x0bc4, B:620:0x0bcc, B:622:0x0bd8, B:623:0x0bde, B:625:0x0be4, B:626:0x0bea, B:628:0x0bf0, B:629:0x0bf6, B:631:0x0bfc, B:632:0x0c02, B:634:0x0c08, B:635:0x0c0e, B:637:0x0c14, B:638:0x0c1a, B:640:0x0c20, B:641:0x0c26, B:643:0x0c2c, B:644:0x0c32, B:646:0x0c3a, B:647:0x0c40, B:649:0x0c48, B:650:0x0c4e, B:652:0x0c56, B:654:0x0c64, B:655:0x0c6d, B:657:0x0c75, B:658:0x0c7e, B:660:0x0c86, B:661:0x0c8f, B:663:0x0c97, B:664:0x0ca0, B:666:0x0ca8, B:667:0x0cb1, B:669:0x0cb9, B:670:0x0cc2, B:672:0x0cca, B:673:0x0cd3, B:675:0x0cdb, B:676:0x0ce3, B:678:0x0ceb, B:679:0x0cf3, B:693:0x0d5e, B:715:0x0deb, B:717:0x0df3, B:718:0x0dfb, B:720:0x0e03, B:721:0x0e0b, B:723:0x0e13, B:724:0x0e1b, B:726:0x0e23, B:727:0x0e2b, B:729:0x0e33, B:730:0x0e3b, B:732:0x0e43, B:733:0x0e4b, B:735:0x0e53, B:736:0x0e5b, B:738:0x0e63, B:739:0x0e6b, B:741:0x0e73, B:742:0x0e7b, B:744:0x0e83, B:745:0x0e8c, B:747:0x0e94, B:748:0x0e9c, B:750:0x0ea4, B:751:0x0eac, B:753:0x0eb4, B:754:0x0ebc, B:756:0x0ec4, B:757:0x0ecc, B:759:0x0ed4, B:760:0x0edc, B:762:0x0ee4, B:763:0x0eec, B:765:0x0ef4, B:766:0x0efc, B:768:0x0f04, B:769:0x0f0c, B:771:0x0f14, B:772:0x0f1d, B:774:0x0f25, B:775:0x0f2d, B:777:0x0f35, B:778:0x0f3d, B:780:0x0f45, B:781:0x0f4e, B:783:0x0f56, B:784:0x0f60, B:786:0x0f68, B:787:0x0f71, B:789:0x0f79, B:790:0x0f83, B:792:0x0f8b, B:793:0x0f95, B:795:0x0f9d, B:796:0x0fa5, B:798:0x0fad, B:799:0x0fb5, B:801:0x0fbd, B:802:0x0fc5, B:804:0x0fcd, B:805:0x0fd5, B:807:0x0fdd, B:808:0x0fe6, B:810:0x0fee, B:811:0x0ff8, B:813:0x1000, B:814:0x1009, B:816:0x1011, B:817:0x101a, B:819:0x1022, B:820:0x102b, B:822:0x1033, B:828:0x1072, B:830:0x107a, B:831:0x1086, B:833:0x108e, B:834:0x1096, B:836:0x109e, B:837:0x10a7, B:839:0x10af, B:840:0x10b9, B:842:0x10c1, B:843:0x10ca, B:845:0x10d2, B:846:0x10da, B:848:0x10e2, B:849:0x10eb, B:851:0x10f3, B:852:0x10fb, B:854:0x1103, B:855:0x110d, B:857:0x1115, B:858:0x111e, B:860:0x1126, B:861:0x112f, B:863:0x1137, B:864:0x1145, B:866:0x114d, B:867:0x115b, B:869:0x1163, B:870:0x116c, B:872:0x1174, B:873:0x117c, B:875:0x1184, B:876:0x118c, B:878:0x1194, B:879:0x119c, B:881:0x11a4, B:882:0x11ac, B:884:0x11b4, B:885:0x11bd, B:887:0x11c5, B:888:0x11ce, B:890:0x11d8, B:891:0x11e0, B:893:0x11e8, B:894:0x11f2, B:896:0x11fa, B:897:0x1203, B:899:0x120b, B:900:0x1214, B:902:0x121c, B:903:0x1227, B:905:0x122f, B:906:0x1237, B:908:0x123f, B:909:0x1247, B:911:0x124f, B:912:0x1257, B:914:0x125f, B:915:0x1267, B:917:0x126f, B:918:0x1277, B:920:0x127f, B:922:0x128b, B:924:0x1293, B:925:0x12a7, B:927:0x12af, B:928:0x12b7, B:930:0x12bf, B:931:0x12c7, B:933:0x12cf, B:934:0x12d7, B:936:0x12df, B:937:0x12e7, B:939:0x12ef, B:940:0x12f7, B:942:0x12ff, B:943:0x1307, B:945:0x130f, B:946:0x1317, B:948:0x131f, B:949:0x1327, B:951:0x132f, B:952:0x1338, B:954:0x1340, B:955:0x1348, B:957:0x1350, B:958:0x1358, B:960:0x1360, B:961:0x1368, B:963:0x1370, B:964:0x137e, B:966:0x1386, B:967:0x138f, B:969:0x1397, B:970:0x13a1, B:972:0x13a9, B:973:0x13b3, B:975:0x13bb, B:976:0x13c3, B:978:0x13cb, B:979:0x13d3, B:981:0x13db, B:982:0x13e3, B:984:0x13eb, B:985:0x13f3, B:987:0x13fb, B:988:0x1403, B:990:0x140b, B:991:0x1413, B:993:0x141b, B:994:0x1423, B:996:0x142b, B:997:0x1433, B:999:0x143b, B:1000:0x1443, B:1002:0x144b, B:1003:0x1453, B:1005:0x145b, B:1006:0x1463, B:1008:0x146b, B:1009:0x1473, B:1011:0x147b, B:1012:0x1483, B:1014:0x148b, B:1015:0x1493, B:1017:0x149b, B:1018:0x14a4, B:1020:0x14ac, B:1021:0x14b7, B:1023:0x14bf, B:1024:0x14c8, B:1026:0x14d0, B:1027:0x14d8, B:1029:0x14e0, B:714:0x0de8, B:692:0x0d5b, B:603:0x0b74, B:605:0x0b7a, B:588:0x0b38, B:590:0x0b3e, B:573:0x0afc, B:575:0x0b02, B:558:0x0ac0, B:560:0x0ac6, B:543:0x0a84, B:545:0x0a8a, B:528:0x0a48, B:530:0x0a4e, B:203:0x0428, B:681:0x0cfb, B:683:0x0d08, B:685:0x0d14, B:687:0x0d49, B:690:0x0d53, B:695:0x0d66, B:697:0x0d73, B:699:0x0d79, B:701:0x0d81, B:703:0x0d89, B:705:0x0d91, B:707:0x0d99, B:709:0x0dd6, B:712:0x0de0), top: B:1052:0x0056, inners: #1, #2, #7, #12, #13, #14, #15, #17 }] */
    /* JADX INFO: renamed from: b */
    public void m15817b(boolean z10) {
        String str;
        int i10;
        String str2;
        String string;
        String string2;
        String[] strArrSplit;
        String strM16036a = C3666s.m16034a().m16036a("vdrconfig_gz", "");
        if (TextUtils.isEmpty(strM16036a)) {
            str = "vdt";
        } else {
            try {
                byte[] bArrM16482b = C3746h.m16482b(Base64.decode(strM16036a, 0));
                if (bArrM16482b != null) {
                    str = "vdt";
                    try {
                        strM16036a = new String(bArrM16482b, "UTF-8");
                    } catch (Exception unused) {
                        strM16036a = null;
                    }
                } else {
                    str = "vdt";
                }
            } catch (Exception unused2) {
                str = "vdt";
            }
        }
        if (strM16036a == null || strM16036a.length() <= 1) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM16036a);
            if (jSONObject.has("ison")) {
                if (jSONObject.getInt("ison") > 0) {
                    this.f16863b = true;
                } else {
                    this.f16863b = false;
                }
            }
            if (jSONObject.has("hysV2")) {
                this.f16996da = jSONObject.optInt("hysV2", 1);
                if (jSONObject.has("hdyfms")) {
                    String strOptString = jSONObject.optString("hdyfms");
                    if ("".equals(strOptString) || !strOptString.contains("|")) {
                        i10 = 1;
                    } else {
                        String[] strArrSplit2 = strOptString.split("\\|");
                        i10 = 1;
                        if (strArrSplit2.length >= 2) {
                            this.f16997db = Integer.parseInt(strArrSplit2[0]);
                            this.f16998dc = Integer.parseInt(strArrSplit2[1]);
                        }
                    }
                } else {
                    i10 = 1;
                }
            } else {
                i10 = 1;
            }
            if (jSONObject.has("hdynwot")) {
                this.f16999dd = jSONObject.optInt("hdynwot", 2000);
            }
            if (jSONObject.has("hyp")) {
                this.f16942cZ = jSONObject.optString("hyp", null);
            }
            if (jSONObject.has("navilane")) {
                this.f16938cV = jSONObject.optInt("navilane", 0);
            }
            if (jSONObject.has("navilane_dr")) {
                this.f16939cW = jSONObject.optInt("navilane_dr", 0);
            }
            if (jSONObject.has("navilane_uat")) {
                this.f16941cY = jSONObject.optInt("navilane_uat", 15);
            }
            if (jSONObject.has("navilane_dr_para")) {
                this.f16940cX = jSONObject.optInt("navilane_dr_para", 500);
            }
            if (jSONObject.has("bmsrco")) {
                this.f16950ch = jSONObject.optInt("bmsrco", i10);
            }
            if (jSONObject.has("bhyco")) {
                this.f16951ci = jSONObject.optInt("bhyco", 1);
            }
            if (jSONObject.has("rcapso")) {
                this.f16952cj = jSONObject.optInt("rcapso", 1);
            }
            if (jSONObject.has("rcpgn")) {
                this.f16921cE = jSONObject.optInt("rcpgn", 15);
            }
            if (jSONObject.has("rcjlgt")) {
                this.f16922cF = jSONObject.optInt("rcjlgt", 3);
            }
            if (jSONObject.has("lelogo")) {
                this.f16992dW = jSONObject.optInt("lelogo", 1);
            }
            if (jSONObject.has("hdlrc")) {
                this.f17048r = jSONObject.optInt("hdlrc", 2);
            }
            if (jSONObject.has("splprs")) {
                int iOptInt = jSONObject.optInt("splprs", -1);
                if (iOptInt < 0) {
                    this.f17001df = 0;
                } else {
                    this.f17001df = 1;
                    this.f17002dg = iOptInt;
                }
            }
            if (jSONObject.has("cbds")) {
                this.f17003dh = jSONObject.optInt("cbds");
            }
            try {
                if (jSONObject.has("hploc")) {
                    String string3 = jSONObject.getString("hploc");
                    if (!TextUtils.isEmpty(string3) && string3.contains("|") && (strArrSplit = string3.split("\\|")) != null && strArrSplit.length >= 2) {
                        if (strArrSplit[0].equals("RMS")) {
                            this.f16867bD = true;
                        } else if (strArrSplit[0].equals("BMS")) {
                            this.f16869bF = true;
                        } else if (strArrSplit[0].equals("HMS")) {
                            this.f16915bz = true;
                        } else if (strArrSplit[0].equals("HPMS")) {
                            this.f16870bG = true;
                        } else if (strArrSplit[0].equals("HMS,BMS")) {
                            this.f16864bA = true;
                        }
                        if (this.f16867bD || this.f16869bF || this.f16915bz || this.f16870bG || this.f16864bA) {
                            if (strArrSplit[1].equals("ALL")) {
                                this.f16880bQ = 1;
                            } else if (strArrSplit[1].equals("NAVI")) {
                                this.f16880bQ = 2;
                            }
                        }
                        this.f16866bC = string3 + SystemInfoUtil.COMMA + this.f16867bD + SystemInfoUtil.COMMA + this.f16870bG + SystemInfoUtil.COMMA + this.f16915bz + SystemInfoUtil.COMMA + this.f16869bF + SystemInfoUtil.COMMA + this.f16864bA + SystemInfoUtil.COMMA + this.f16880bQ;
                    }
                }
                if (jSONObject.has("hplocst")) {
                    this.f16865bB = jSONObject.optInt("hplocst", 3);
                }
                if (jSONObject.has("hdlnp")) {
                    this.f17004di = jSONObject.optInt("hdlnp", 1);
                }
                if (jSONObject.has("hdlnpt")) {
                    this.f17005dj = jSONObject.optInt("hdlnpt", 1500);
                }
                if (jSONObject.has("hdldngt")) {
                    this.f17006dk = jSONObject.optInt("hdldngt", 1800000);
                }
                if (jSONObject.has("viaduct") && (string2 = jSONObject.getString("viaduct")) != null && "RY".equals(string2)) {
                    this.f16868bE = true;
                }
            } catch (Exception unused3) {
            }
            try {
                if (jSONObject.has("cfms")) {
                    jSONObject.getJSONArray("cfms");
                }
            } catch (Exception unused4) {
            }
            try {
                if (jSONObject.has("traf_ctrl_value")) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("traf_ctrl_value");
                    if (jSONObjectOptJSONObject.has("subway_switch")) {
                        this.f16871bH = jSONObjectOptJSONObject.optInt("subway_switch");
                    }
                    if (jSONObjectOptJSONObject.has("subway_paramter")) {
                        this.f16872bI = jSONObjectOptJSONObject.optString("subway_paramter");
                    }
                    if (jSONObjectOptJSONObject.has("sub_col_prob")) {
                        str2 = "\\|";
                        try {
                            this.f16873bJ = jSONObjectOptJSONObject.optDouble("sub_col_prob");
                            if (new Random().nextDouble() > this.f16873bJ) {
                                this.f16874bK = true;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            e.printStackTrace();
                        }
                    } else {
                        str2 = "\\|";
                    }
                    if (jSONObjectOptJSONObject.has("sub_col_onland")) {
                        this.f16878bO = jSONObjectOptJSONObject.optInt("sub_col_onland");
                    }
                    if (jSONObjectOptJSONObject.has("press_col_switch")) {
                        this.f16875bL = jSONObjectOptJSONObject.optInt("press_col_switch");
                    }
                    if (jSONObjectOptJSONObject.has("press_col_prob")) {
                        this.f16876bM = jSONObjectOptJSONObject.optDouble("press_col_prob");
                        if (new Random().nextDouble() > this.f16876bM) {
                            this.f16877bN = true;
                        } else {
                            this.f16877bN = false;
                        }
                    }
                    if (jSONObjectOptJSONObject.has("traffic_switch")) {
                        this.f16887bX = jSONObjectOptJSONObject.optInt("traffic_switch");
                    }
                    if (jSONObjectOptJSONObject.has("traffic_paramter")) {
                        this.f16888bY = jSONObjectOptJSONObject.optString("traffic_paramter");
                    }
                    if (jSONObjectOptJSONObject.has("gps_checker_switch_android")) {
                        this.f16889bZ = jSONObjectOptJSONObject.optInt("gps_checker_switch_android");
                    }
                    if (jSONObjectOptJSONObject.has("gps_checker_params_android")) {
                        this.f16943ca = jSONObjectOptJSONObject.optString("gps_checker_params_android");
                    }
                    if (jSONObjectOptJSONObject.has("model")) {
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("model");
                        int i11 = 0;
                        while (i11 < jSONArrayOptJSONArray.length()) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i11);
                            int i12 = i11;
                            if (jSONObjectOptJSONObject2.has("name")) {
                                jSONObjectOptJSONObject2.optString("name");
                            }
                            i11 = i12 + 1;
                        }
                    }
                } else {
                    str2 = "\\|";
                }
            } catch (Exception e11) {
                e = e11;
                str2 = "\\|";
            }
            if (jSONObject.has("rpmp_indoor_model")) {
                jSONObject.optString("rpmp_indoor_model");
            }
            if (jSONObject.has("rpmp_indoor_md5")) {
                jSONObject.optString("rpmp_indoor_md5");
            }
            if (jSONObject.has("rpmp_indoor_ver")) {
                jSONObject.optString("rpmp_indoor_ver");
            }
            if (jSONObject.has("rpmp_indoor_switch")) {
                this.f16953ck = jSONObject.optInt("rpmp_indoor_switch");
            }
            if (jSONObject.has("ipbos")) {
                this.f16958cp = jSONObject.optInt("ipbos");
            }
            if (jSONObject.has("cell_scan_ver")) {
                this.f16879bP = jSONObject.optInt("cell_scan_ver");
            }
            if (jSONObject.has("tvurnd")) {
                this.f16963cu = jSONObject.optInt("tvurnd");
            }
            if (jSONObject.has("vo_t")) {
                if (jSONObject.getInt("vo_t") > 0) {
                    this.f17022e = true;
                } else {
                    this.f17022e = false;
                }
            }
            if (jSONObject.has("vo_ep")) {
                if (jSONObject.getInt("vo_ep") > 0) {
                    this.f17038h = true;
                } else {
                    this.f17038h = false;
                }
            }
            if (jSONObject.has("vo_sl")) {
                if (jSONObject.getInt("vo_sl") > 0) {
                    this.f16969d = true;
                } else {
                    this.f16969d = false;
                }
            }
            if (jSONObject.has("nvso")) {
                if (jSONObject.getInt("nvso") > 0) {
                    this.f17037g = true;
                } else {
                    this.f17037g = false;
                }
            }
            if (jSONObject.has("vo_d")) {
                if (jSONObject.getInt("vo_d") > 0) {
                    this.f17036f = true;
                } else {
                    this.f17036f = false;
                }
            }
            if (jSONObject.has("grrct")) {
                this.f16914by = jSONObject.optInt("grrct", 72);
            }
            if (jSONObject.has("vnrlon")) {
                if (jSONObject.getInt("vnrlon") > 0) {
                    this.f16798O = true;
                } else {
                    this.f16798O = false;
                }
            }
            if (jSONObject.has("vlogon")) {
                if (jSONObject.getInt("vlogon") > 0) {
                    this.f16799P = true;
                } else {
                    this.f16799P = false;
                }
            }
            if (jSONObject.has("vrtlog")) {
                if (jSONObject.getInt("vrtlog") > 0) {
                    this.f16903bn = true;
                } else {
                    this.f16903bn = false;
                }
            }
            if (jSONObject.has("tbs")) {
                this.f16904bo = jSONObject.getInt("tbs");
            }
            if (jSONObject.has("rls")) {
                this.f16911bv = jSONObject.getInt("rls");
            }
            if (jSONObject.has("sdth")) {
                this.f16905bp = (float) jSONObject.getDouble("sdth");
            }
            if (jSONObject.has("couth")) {
                this.f16906bq = jSONObject.getInt("couth");
            }
            if (jSONObject.has("accth")) {
                this.f16907br = (float) jSONObject.getDouble("accth");
            }
            if (jSONObject.has("lenth")) {
                this.f16908bs = (float) jSONObject.getDouble("lenth");
            }
            if (jSONObject.has("seth")) {
                this.f16909bt = (float) jSONObject.getDouble("seth");
            }
            if (jSONObject.has("vcso")) {
                if (jSONObject.getInt("vcso") > 0) {
                    this.f16800Q = true;
                } else {
                    this.f16800Q = false;
                }
            }
            if (jSONObject.has("laeso")) {
                if (jSONObject.getInt("laeso") > 0) {
                    this.f16805V = true;
                } else {
                    this.f16805V = false;
                }
            }
            if (jSONObject.has("vdro")) {
                if (jSONObject.getInt("vdro") > 0) {
                    this.f16801R = true;
                } else {
                    this.f16801R = false;
                }
            }
            if (jSONObject.has("snco")) {
                if (jSONObject.getInt("snco") > 0) {
                    this.f16802S = true;
                } else {
                    this.f16802S = false;
                }
            }
            if (jSONObject.has("vnmlo")) {
                if (jSONObject.getInt("vnmlo") > 0) {
                    this.f16804U = true;
                } else {
                    this.f16804U = false;
                }
            }
            if (jSONObject.has("vtcrf")) {
                if (jSONObject.getInt("vtcrf") > 0) {
                    this.f16910bu = true;
                } else {
                    this.f16910bu = false;
                }
            }
            if (jSONObject.has("vnsl")) {
                if (jSONObject.getInt("vnsl") > 0) {
                    this.f16854ar = true;
                } else {
                    this.f16854ar = false;
                }
            }
            if (jSONObject.has("vt_max_drift")) {
                this.f17039i = jSONObject.getInt("vt_max_drift");
            }
            if (jSONObject.has("wnsgrs")) {
                this.f16902bm = jSONObject.getInt("wnsgrs");
            }
            if (jSONObject.has("snct")) {
                this.f16803T = jSONObject.getInt("snct");
            }
            if (jSONObject.has("vd_cross")) {
                this.f17040j = jSONObject.getInt("vd_cross");
            }
            if (jSONObject.has("vpan")) {
                this.f16797N = jSONObject.getInt("vpan");
            }
            if (jSONObject.has("yw")) {
                this.f16845ai = (float) jSONObject.getDouble("yw");
            }
            if (jSONObject.has("yd1")) {
                this.f16846aj = (float) jSONObject.getDouble("yd1");
            }
            if (jSONObject.has("yd2")) {
                this.f16847ak = (float) jSONObject.getDouble("yd2");
            }
            if (jSONObject.has("yd3")) {
                this.f16848al = (float) jSONObject.getDouble("yd3");
            }
            if (jSONObject.has("yd4")) {
                this.f16849am = (float) jSONObject.getDouble("yd4");
            }
            if (jSONObject.has("yd5")) {
                this.f16850an = (float) jSONObject.getDouble("yd5");
            }
            if (jSONObject.has("yd6")) {
                this.f16851ao = (float) jSONObject.getDouble("yd6");
            }
            if (jSONObject.has("yd7")) {
                this.f16852ap = (float) jSONObject.getDouble("yd7");
            }
            if (jSONObject.has("yd8")) {
                this.f16853aq = (float) jSONObject.getDouble("yd8");
            }
            if (jSONObject.has(MapParams.PanoramaKeys.EVENT_TYPE)) {
                this.f17041k = jSONObject.getInt(MapParams.PanoramaKeys.EVENT_TYPE);
            }
            if (jSONObject.has("vwnp")) {
                this.f16785B = (float) jSONObject.getDouble("vwnp");
            }
            if (jSONObject.has("vtpct")) {
                this.f16786C = (float) jSONObject.getDouble("vtpct");
            }
            if (jSONObject.has("vr")) {
                this.f17042l = jSONObject.getInt("vr");
            }
            if (jSONObject.has("vl")) {
                this.f17043m = jSONObject.getInt("vl");
            }
            if (jSONObject.has("vg")) {
                this.f17044n = jSONObject.getInt("vg");
            }
            if (jSONObject.has("vds")) {
                this.f17049s = jSONObject.getInt("vds");
            }
            if (jSONObject.has("vnt1")) {
                this.f16843ag = jSONObject.getInt("vnt1");
            }
            if (jSONObject.has("vnt2")) {
                this.f16844ah = jSONObject.getInt("vnt2");
            }
            if (jSONObject.has("vndis")) {
                this.f16842af = jSONObject.getInt("vndis");
            }
            if (jSONObject.has("vir")) {
                this.f17050t = jSONObject.getInt("vir");
            }
            if (jSONObject.has("vzo")) {
                this.f17051u = jSONObject.getInt("vzo");
            }
            if (jSONObject.has("vte")) {
                this.f17052v = jSONObject.getInt("vte");
            }
            if (jSONObject.has("vgs")) {
                this.f17053w = jSONObject.getInt("vgs");
            }
            String str3 = str;
            if (jSONObject.has(str3)) {
                this.f17054x = jSONObject.getInt(str3);
            }
            if (jSONObject.has("voc")) {
                this.f17055y = jSONObject.getInt("voc");
            }
            if (jSONObject.has("gdco")) {
                this.f16824aN = jSONObject.getInt("gdco");
            }
            if (jSONObject.has("sopt")) {
                this.f16825aO = jSONObject.getInt("sopt");
            }
            if (jSONObject.has("vsd")) {
                this.f16784A = jSONObject.getInt("vsd");
            }
            if (jSONObject.has("vtast")) {
                this.f16826aP = jSONObject.getInt("vtast");
            }
            if (jSONObject.has("otd")) {
                this.f16827aQ = jSONObject.getInt("otd");
            }
            if (jSONObject.has("atrf")) {
                this.f16828aR = jSONObject.getInt("atrf");
            }
            if (jSONObject.has("mdin")) {
                this.f16829aS = jSONObject.getInt("mdin");
            }
            if (jSONObject.has("dmd")) {
                this.f16830aT = jSONObject.getInt("dmd");
            }
            if (jSONObject.has("tunnel_vl")) {
                this.f16894be = (float) jSONObject.getDouble("tunnel_vl");
            }
            if (jSONObject.has("vtarm")) {
                this.f16893bd = (float) jSONObject.getDouble("vtarm");
            }
            if (jSONObject.has("pms")) {
                this.f16831aU = jSONObject.getInt("pms");
            }
            if (jSONObject.has("ipblo")) {
                this.f16834aX = jSONObject.getInt("ipblo");
            }
            if (jSONObject.has("ipbwn")) {
                this.f16835aY = jSONObject.getInt("ipbwn");
            }
            if (jSONObject.has("ipbdalp")) {
                this.f16892bc = jSONObject.getInt("ipbdalp");
            }
            if (jSONObject.has("ipbalp")) {
                this.f16836aZ = (float) jSONObject.getDouble("ipbalp");
            }
            if (jSONObject.has("ipbmt")) {
                this.f16890ba = (float) jSONObject.getDouble("ipbmt");
            }
            if (jSONObject.has("ipbmth")) {
                this.f16891bb = (float) jSONObject.getDouble("ipbmth");
            }
            if (jSONObject.has("ews")) {
                this.f16901bl = jSONObject.getInt("ews");
            }
            if (jSONObject.has("mds")) {
                this.f16832aV = jSONObject.getInt("mds");
            }
            if (jSONObject.has("nps")) {
                this.f16833aW = jSONObject.getInt("nps");
            }
            if (jSONObject.has("raws")) {
                this.f16912bw = jSONObject.getInt("raws");
            }
            if (jSONObject.has("rawp")) {
                try {
                    this.f16913bx = (float) jSONObject.optDouble("rawp");
                } catch (Exception unused5) {
                }
            }
            if (jSONObject.has("tspp")) {
                try {
                    this.f16885bV = jSONObject.optInt("tspp", 0);
                } catch (Exception unused6) {
                }
            }
            if (jSONObject.has("ircbms")) {
                try {
                    this.f16886bW = jSONObject.optInt("ircbms", 0);
                } catch (Exception unused7) {
                }
            }
            if (jSONObject.has("dbds")) {
                try {
                    this.f16881bR = jSONObject.optInt("dbds", -1);
                } catch (Exception unused8) {
                }
            }
            if (jSONObject.has("spic")) {
                String strOptString2 = jSONObject.optString("spic", this.f16947ce);
                if (!TextUtils.isEmpty(strOptString2)) {
                    this.f16947ce = strOptString2;
                }
            }
            if (jSONObject.has("total_spic")) {
                try {
                    this.f16948cf = jSONObject.optInt("total_spic", 0);
                } catch (Exception unused9) {
                }
            }
            if (jSONObject.has("total_spic_2")) {
                try {
                    this.f16949cg = jSONObject.optInt("total_spic_2", 0);
                } catch (Exception unused10) {
                }
            }
            if (jSONObject.has("cfgs_params_mode0_new")) {
                String string4 = jSONObject.getString("cfgs_params_mode0_new");
                if (TextUtils.isEmpty(string4) || !string4.contains("|")) {
                    m15808d();
                } else {
                    String[] strArrSplit3 = string4.split(str2);
                    this.f16895bf = new float[strArrSplit3.length];
                    for (int i13 = 0; i13 < strArrSplit3.length; i13++) {
                        try {
                            this.f16895bf[i13] = Float.parseFloat(strArrSplit3[i13]);
                        } catch (NumberFormatException e12) {
                            e12.printStackTrace();
                        }
                    }
                }
            } else {
                m15808d();
            }
            if (jSONObject.has("cfgs_params_mode1")) {
                String string5 = jSONObject.getString("cfgs_params_mode1");
                if (TextUtils.isEmpty(string5) || !string5.contains("|")) {
                    m15809e();
                } else {
                    String[] strArrSplit4 = string5.split(str2);
                    this.f16896bg = new float[strArrSplit4.length];
                    for (int i14 = 0; i14 < strArrSplit4.length; i14++) {
                        try {
                            this.f16896bg[i14] = Float.parseFloat(strArrSplit4[i14]);
                        } catch (NumberFormatException e13) {
                            e13.printStackTrace();
                        }
                    }
                }
            } else {
                m15809e();
            }
            if (jSONObject.has("cfgs_params_mode2")) {
                String string6 = jSONObject.getString("cfgs_params_mode2");
                if (TextUtils.isEmpty(string6) || !string6.contains("|")) {
                    m15810f();
                } else {
                    String[] strArrSplit5 = string6.split(str2);
                    this.f16897bh = new float[strArrSplit5.length];
                    for (int i15 = 0; i15 < strArrSplit5.length; i15++) {
                        try {
                            this.f16897bh[i15] = Float.parseFloat(strArrSplit5[i15]);
                        } catch (NumberFormatException e14) {
                            e14.printStackTrace();
                        }
                    }
                }
            } else {
                m15810f();
            }
            if (jSONObject.has("cfgs_params_mode4")) {
                String string7 = jSONObject.getString("cfgs_params_mode4");
                if (TextUtils.isEmpty(string7) || !string7.contains("|")) {
                    m15811g();
                } else {
                    String[] strArrSplit6 = string7.split(str2);
                    this.f16898bi = new float[strArrSplit6.length];
                    for (int i16 = 0; i16 < strArrSplit6.length; i16++) {
                        try {
                            this.f16898bi[i16] = Float.parseFloat(strArrSplit6[i16]);
                        } catch (NumberFormatException e15) {
                            e15.printStackTrace();
                        }
                    }
                }
            } else {
                m15811g();
            }
            if (jSONObject.has("cfgs_params_mode5")) {
                String string8 = jSONObject.getString("cfgs_params_mode5");
                if (TextUtils.isEmpty(string8) || !string8.contains("|")) {
                    m15812h();
                } else {
                    String[] strArrSplit7 = string8.split(str2);
                    this.f16899bj = new float[strArrSplit7.length];
                    for (int i17 = 0; i17 < strArrSplit7.length; i17++) {
                        try {
                            this.f16899bj[i17] = Float.parseFloat(strArrSplit7[i17]);
                        } catch (NumberFormatException e16) {
                            e16.printStackTrace();
                        }
                    }
                }
            } else {
                m15812h();
            }
            if (jSONObject.has("cfgs_params_mode6")) {
                String string9 = jSONObject.getString("cfgs_params_mode6");
                if (TextUtils.isEmpty(string9) || !string9.contains("|")) {
                    m15813i();
                } else {
                    String[] strArrSplit8 = string9.split(str2);
                    this.f16900bk = new float[strArrSplit8.length];
                    for (int i18 = 0; i18 < strArrSplit8.length; i18++) {
                        try {
                            this.f16900bk[i18] = Float.parseFloat(strArrSplit8[i18]);
                        } catch (NumberFormatException e17) {
                            e17.printStackTrace();
                        }
                    }
                }
            } else {
                m15813i();
            }
            if (jSONObject.has("vsc") && (string = jSONObject.getString("vsc")) != null && string.contains(SystemInfoUtil.COMMA)) {
                String[] strArrSplit9 = string.split(SystemInfoUtil.COMMA);
                this.f17056z = new int[strArrSplit9.length];
                int length = strArrSplit9.length;
                int i19 = 0;
                int i20 = 0;
                while (i19 < length) {
                    String str4 = strArrSplit9[i19];
                    int i21 = length;
                    this.f17056z[i20] = 0;
                    if (str4.length() > 0) {
                        try {
                            this.f17056z[i20] = Integer.valueOf(str4).intValue();
                        } catch (Throwable unused11) {
                        }
                    }
                    i20++;
                    i19++;
                    length = i21;
                }
            }
            if (jSONObject.has("d")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("d");
                if (jSONObject2.has(MapParams.PanoramaKeys.EVENT_TYPE)) {
                    this.f16787D = jSONObject2.getInt(MapParams.PanoramaKeys.EVENT_TYPE);
                }
                if (jSONObject2.has("vr")) {
                    this.f16788E = jSONObject2.getInt("vr");
                }
                if (jSONObject2.has("vl")) {
                    this.f16789F = jSONObject2.getInt("vl");
                }
                if (jSONObject2.has("vds")) {
                    this.f16790G = jSONObject2.getInt("vds");
                }
                if (jSONObject2.has("vir")) {
                    this.f16791H = jSONObject2.getInt("vir");
                }
                if (jSONObject2.has("vzo")) {
                    this.f16792I = jSONObject2.getInt("vzo");
                }
                if (jSONObject2.has("vte")) {
                    this.f16793J = jSONObject2.getInt("vte");
                }
                if (jSONObject2.has("vgs")) {
                    this.f16794K = jSONObject2.getInt("vgs");
                }
                if (jSONObject2.has(str3)) {
                    this.f16795L = jSONObject2.getInt(str3);
                }
                if (jSONObject2.has("voc")) {
                    this.f16796M = jSONObject2.getInt("voc");
                }
            }
            if (jSONObject.has("ao")) {
                JSONObject jSONObject3 = jSONObject.getJSONObject("ao");
                if (jSONObject3.has("rn0")) {
                    this.f16807X = (float) jSONObject3.getDouble("rn0");
                }
                if (jSONObject3.has("rn1")) {
                    this.f16808Y = (float) jSONObject3.getDouble("rn1");
                }
                if (jSONObject3.has("rn2")) {
                    this.f16809Z = (float) jSONObject3.getDouble("rn2");
                }
                if (jSONObject3.has("rv0")) {
                    this.f16837aa = (float) jSONObject3.getDouble("rv0");
                }
                if (jSONObject3.has("rv1")) {
                    this.f16838ab = (float) jSONObject3.getDouble("rv1");
                }
                if (jSONObject3.has("rv2")) {
                    this.f16839ac = (float) jSONObject3.getDouble("rv2");
                }
                if (jSONObject3.has("rvb")) {
                    this.f16840ad = (float) jSONObject3.getDouble("rvb");
                }
                if (jSONObject3.has("swt")) {
                    this.f16841ae = jSONObject3.getInt("swt");
                }
            }
            if (jSONObject.has("vcr")) {
                this.f16806W = jSONObject.getInt("vcr");
            }
            if (jSONObject.has("vgrids")) {
                try {
                    JSONArray jSONArray = jSONObject.getJSONArray("vgrids");
                    int length2 = jSONArray.length();
                    for (int i22 = 0; i22 < length2; i22++) {
                        String[] strArrSplit10 = jSONArray.getString(i22).split(SystemInfoUtil.COMMA);
                        if (strArrSplit10.length == 4) {
                            ArrayList<Float> arrayList = new ArrayList<>();
                            arrayList.add(Float.valueOf(strArrSplit10[0]));
                            arrayList.add(Float.valueOf(strArrSplit10[1]));
                            arrayList.add(Float.valueOf(strArrSplit10[2]));
                            arrayList.add(Float.valueOf(strArrSplit10[3]));
                            if (this.f17023eA == null) {
                                this.f17023eA = new ArrayList<>();
                            }
                            this.f17023eA.add(arrayList);
                        }
                    }
                } catch (Exception e18) {
                    e18.printStackTrace();
                }
            }
            if (jSONObject.has("net_vdr_polygon")) {
                try {
                    JSONArray jSONArray2 = jSONObject.getJSONArray("net_vdr_polygon");
                    int length3 = jSONArray2.length();
                    for (int i23 = 0; i23 < length3; i23++) {
                        JSONObject jSONObject4 = jSONArray2.getJSONObject(i23);
                        if (jSONObject4 != null && jSONObject4.has("x1") && jSONObject4.has("x2") && jSONObject4.has("y1") && jSONObject4.has("y2")) {
                            ArrayList<Double> arrayList2 = new ArrayList<>();
                            arrayList2.add(Double.valueOf(jSONObject4.getDouble("x1")));
                            arrayList2.add(Double.valueOf(jSONObject4.getDouble("y1")));
                            arrayList2.add(Double.valueOf(jSONObject4.getDouble("x2")));
                            arrayList2.add(Double.valueOf(jSONObject4.getDouble("y2")));
                            if (this.f17024eB == null) {
                                this.f17024eB = new ArrayList<>();
                            }
                            this.f17024eB.add(arrayList2);
                        }
                    }
                } catch (Exception e19) {
                    e19.printStackTrace();
                }
                if (jSONObject.has("pps")) {
                    this.f16855as = jSONObject.getInt("pps");
                }
                if (jSONObject.has("ppsw")) {
                    this.f16856at = jSONObject.getInt("ppsw");
                }
                if (jSONObject.has("ppsv")) {
                    this.f16857au = jSONObject.getInt("ppsv");
                }
                if (jSONObject.has("ppsmt")) {
                    this.f16858av = jSONObject.getInt("ppsmt");
                }
                if (jSONObject.has("ppst")) {
                    this.f16859aw = jSONObject.getInt("ppst");
                }
                if (jSONObject.has("spef")) {
                    this.f16860ax = jSONObject.getInt("spef");
                }
                if (jSONObject.has("ppsut")) {
                    this.f16861ay = jSONObject.getInt("ppsut");
                }
                if (jSONObject.has("csps")) {
                    this.f16862az = jSONObject.getInt("csps");
                }
                if (jSONObject.has("cspd")) {
                    this.f16811aA = jSONObject.getInt("cspd");
                }
                if (jSONObject.has("cspr")) {
                    this.f16812aB = (float) jSONObject.getDouble("cspr");
                }
                if (jSONObject.has("ntb")) {
                    this.f16813aC = jSONObject.getInt("ntb");
                }
                if (jSONObject.has("hcs")) {
                    this.f16814aD = jSONObject.getInt("hcs");
                }
                if (jSONObject.has("hss")) {
                    this.f16815aE = jSONObject.getInt("hss");
                }
                if (jSONObject.has("drs")) {
                    this.f16816aF = jSONObject.getInt("drs");
                }
                if (jSONObject.has("rfdd")) {
                    this.f16817aG = jSONObject.getInt("rfdd");
                }
                if (jSONObject.has("ncls")) {
                    this.f16818aH = jSONObject.getInt("ncls");
                }
                if (jSONObject.has("nclw")) {
                    this.f16819aI = jSONObject.getInt("nclw");
                }
                if (jSONObject.has("nvwst")) {
                    this.f16820aJ = jSONObject.getInt("nvwst");
                }
                if (jSONObject.has("ctz")) {
                    this.f16821aK = (float) jSONObject.getDouble("ctz");
                }
                if (jSONObject.has("cdt")) {
                    this.f16822aL = jSONObject.getInt("cdt");
                }
                if (jSONObject.has("ccfb")) {
                    this.f16823aM = jSONObject.getInt("ccfb");
                }
                if (jSONObject.has("epoch_switch")) {
                    this.f16882bS = jSONObject.optInt("epoch_switch", 0);
                }
                if (jSONObject.has("epoch_to")) {
                    this.f16884bU = jSONObject.optDouble("epoch_to", -1.0d);
                }
                if (jSONObject.has("cl_list_switch")) {
                    this.f16944cb = jSONObject.optInt("cl_list_switch", 0);
                }
                if (jSONObject.has("cell_number")) {
                    this.f16945cc = jSONObject.optInt("cell_number", 10);
                }
                if (jSONObject.has("loc_str_length")) {
                    this.f16946cd = jSONObject.optInt("loc_str_length", 4000);
                }
                if (jSONObject.has("hrck")) {
                    this.f16954cl = jSONObject.getString("hrck");
                }
                if (jSONObject.has("hmsk")) {
                    this.f16955cm = jSONObject.getString("hmsk");
                }
                if (jSONObject.has("rmsk")) {
                    this.f16956cn = jSONObject.getString("rmsk");
                }
                if (jSONObject.has("hpstdk")) {
                    this.f16957co = jSONObject.getString("hpstdk");
                }
                if (jSONObject.has("doubt_loc_switch")) {
                    this.f16964cv = jSONObject.optInt("doubt_loc_switch", 0);
                }
                if (jSONObject.has("doubt_loc_time")) {
                    this.f16965cw = jSONObject.optInt("doubt_loc_time", 3600);
                }
                if (jSONObject.has("gps_pre_switch")) {
                    this.f16959cq = jSONObject.optInt("gps_pre_switch", 1);
                }
                if (jSONObject.has("net_pre_switch")) {
                    this.f16960cr = jSONObject.optInt("net_pre_switch", 1);
                }
                if (jSONObject.has("gps_pre_length")) {
                    this.f16961cs = jSONObject.optInt("gps_pre_length", 5);
                }
                if (jSONObject.has("net_pre_length")) {
                    this.f16962ct = jSONObject.optInt("net_pre_length", 5);
                }
            }
            try {
                if (jSONObject.has("iblqp")) {
                    String strOptString3 = jSONObject.optString("iblqp");
                    this.f16966cx = strOptString3;
                    String[] strArrSplit11 = strOptString3.split(SystemInfoUtil.COMMA);
                    if (strArrSplit11.length >= 3) {
                        this.f16918cB = Integer.parseInt(strArrSplit11[0]);
                        this.f16919cC = Integer.parseInt(strArrSplit11[1]);
                        this.f16920cD = Integer.parseInt(strArrSplit11[2]);
                    }
                }
            } catch (Exception unused12) {
            }
            if (jSONObject.has("miytp")) {
                this.f16967cy = jSONObject.optInt("miytp") + 1;
            }
            if (jSONObject.has("itptn")) {
                this.f16923cG = jSONObject.optInt("itptn ");
            }
            if (jSONObject.has("new_cl_scan_switch")) {
                this.f16968cz = jSONObject.optInt("new_cl_scan_switch", 1);
            }
            if (jSONObject.has("new_cl_scan_time")) {
                this.f16917cA = jSONObject.optInt("new_cl_scan_time", 100);
            }
            if (jSONObject.has("click_nlp_switch")) {
                this.f16924cH = jSONObject.optInt("click_nlp_switch", 0);
            }
            if (jSONObject.has("irgs")) {
                this.f16926cJ = jSONObject.optDouble("irgs");
            }
            if (jSONObject.has("pdr_indoor_switch")) {
                this.f16925cI = jSONObject.optInt("pdr_indoor_switch", 0);
            }
            if (jSONObject.has("ilprs")) {
                this.f16927cK = jSONObject.optInt("ilprs");
            }
            if (jSONObject.has("cell_scan_time")) {
                this.f16928cL = jSONObject.optLong("cell_scan_time", 30000L);
            }
            if (jSONObject.has("tunnel_mobile_switch")) {
                this.f16929cM = jSONObject.optInt("tunnel_mobile_switch", 0);
            }
            if (jSONObject.has("new_loc_cache_switch")) {
                this.f16930cN = jSONObject.optInt("new_loc_cache_switch", 1);
            }
            if (jSONObject.has("nc_same_rate")) {
                this.f16931cO = (float) jSONObject.optDouble("nc_same_rate", 0.8d);
            }
            if (jSONObject.has("cl_str_change_rate")) {
                this.f16932cP = (float) jSONObject.optDouble("cl_str_change_rate", 0.2d);
            }
            if (jSONObject.has("wf_high_freq_vdr_loss")) {
                this.f16933cQ = jSONObject.optInt("wf_high_freq_vdr_loss", 0);
            }
            if (jSONObject.has("gnssods")) {
                this.f16934cR = jSONObject.optInt("gnssods");
            }
            if (jSONObject.has("rtdrns")) {
                this.f16935cS = jSONObject.optInt("rtdrns");
            }
            if (jSONObject.has("vcsrps")) {
                this.f16936cT = jSONObject.optInt("vcsrps");
            }
            if (jSONObject.has("nlp_loc_coarse")) {
                this.f16937cU = jSONObject.optInt("nlp_loc_coarse");
            }
            if (jSONObject.has("lspfnis")) {
                this.f17000de = jSONObject.optInt("lspfnis", 1);
            }
            if (jSONObject.has("upload_ssid_switch")) {
                this.f17007dl = jSONObject.optInt("upload_ssid_switch", 1);
            }
            if (jSONObject.has("single_ssid_length_max")) {
                this.f17008dm = jSONObject.optInt("single_ssid_length_max", 30);
            }
            if (jSONObject.has("max_request_ssid_number")) {
                this.f17009dn = jSONObject.optInt("max_request_ssid_number", 64);
            }
            if (jSONObject.has("fix_telephony_crash")) {
                this.f17010do = jSONObject.optInt("fix_telephony_crash", 1);
            }
            if (jSONObject.has("is_monitor_index")) {
                this.f17011dp = jSONObject.optInt("is_monitor_index", 0);
            }
            if (jSONObject.has("monitor_frequency")) {
                this.f17012dq = jSONObject.optInt("monitor_frequency", 60000);
            }
            if (jSONObject.has("iens")) {
                this.f17013dr = jSONObject.optInt("iens");
            }
            if (jSONObject.has("kahts")) {
                this.f17014ds = jSONObject.optInt("kahts");
            }
            if (jSONObject.has("kahtsrtk")) {
                this.f17015dt = jSONObject.optInt("kahtsrtk");
            }
            if (jSONObject.has("nvlyps")) {
                this.f17016du = jSONObject.optInt("nvlyps");
            }
            if (jSONObject.has("nvlypsl")) {
                this.f17017dv = jSONObject.optInt("nvlypsl");
            }
            if (jSONObject.has("nvlypsp")) {
                String strOptString4 = jSONObject.optString("nvlypsp");
                if (strOptString4.contains(str2)) {
                    String[] strArrSplit12 = strOptString4.split(str2);
                    if (strArrSplit12.length >= 2) {
                        this.f17018dw = Integer.parseInt(strArrSplit12[0]);
                        this.f17019dx = Integer.parseInt(strArrSplit12[1]);
                    }
                }
            }
            if (jSONObject.has("nvlgfs")) {
                this.f17020dy = jSONObject.optInt("nvlgfs");
            }
            if (jSONObject.has("sppfs")) {
                this.f17021dz = jSONObject.optInt("sppfs");
            }
            if (jSONObject.has("ipsd")) {
                this.f16970dA = jSONObject.optString("ipsd");
            }
            if (jSONObject.has("nipvgdt")) {
                this.f16971dB = jSONObject.optInt("nipvgdt");
            }
            if (jSONObject.has("nipvpyt")) {
                this.f16972dC = jSONObject.optInt("nipvpyt");
            }
            if (jSONObject.has("nipvdcf")) {
                this.f16973dD = jSONObject.optInt("nipvdcf");
            }
            if (jSONObject.has("aordrl")) {
                this.f16974dE = jSONObject.optInt("aordrl");
            }
            if (jSONObject.has("locenc")) {
                this.f16975dF = jSONObject.optInt("locenc");
            }
            if (jSONObject.has("ovgs")) {
                this.f16976dG = jSONObject.optInt("ovgs", 1);
            }
            if (jSONObject.has("vgv2")) {
                this.f17045o = jSONObject.optInt("vgv2");
            }
            if (jSONObject.has("vgwv2")) {
                this.f17046p = jSONObject.optInt("vgwv2");
            }
            if (jSONObject.has("nrdnwsv2")) {
                this.f17047q = jSONObject.optInt("nrdnwsv2");
            }
            if (jSONObject.has("iubs")) {
                this.f16977dH = Integer.parseInt(jSONObject.optString("iubs", "1"));
            }
            if (jSONObject.has("iucd")) {
                this.f16978dI = jSONObject.optInt("iucd", 0);
            }
            if (jSONObject.has("hfat")) {
                this.f16979dJ = jSONObject.optInt("hfat", 10);
            }
            if (jSONObject.has("hmsLocNumber")) {
                this.f16980dK = jSONObject.optInt("hmsLocNumber", 50);
            }
            if (jSONObject.has("rtkms")) {
                this.f16981dL = jSONObject.optInt("rtkms");
            }
            if (jSONObject.has("rtkchdel")) {
                this.f16982dM = jSONObject.optInt("rtkchdel");
            }
            if (jSONObject.has("rtkrawerr")) {
                this.f16983dN = jSONObject.optInt("rtkrawerr");
            }
            if (jSONObject.has("rtkouterr")) {
                this.f16984dO = jSONObject.optInt("rtkouterr");
            }
            if (jSONObject.has("sdkouterr")) {
                this.f16985dP = jSONObject.optInt("sdkouterr");
            }
            if (jSONObject.has("rtkchaerr")) {
                this.f16986dQ = jSONObject.optInt("rtkchaerr");
            }
            if (jSONObject.has("sdkchaerr")) {
                this.f16987dR = jSONObject.optInt("sdkchaerr");
            }
            if (jSONObject.has("navchaerr")) {
                this.f16988dS = jSONObject.optInt("navchaerr");
            }
            if (jSONObject.has("navpchaerr")) {
                this.f16989dT = jSONObject.optInt("navpchaerr");
            }
            if (jSONObject.has("sdkpterr")) {
                this.f16990dU = jSONObject.optInt("sdkpterr");
            }
            if (jSONObject.has("rtkecs")) {
                this.f16991dV = jSONObject.optInt("rtkecs");
            }
            if (jSONObject.has("bfwtl")) {
                this.f16993dX = jSONObject.optInt("bfwtl");
            }
            if (jSONObject.has("ocav")) {
                this.f16994dY = jSONObject.optInt("ocav");
            }
            if (jSONObject.has("hdrs")) {
                this.f16995dZ = jSONObject.optInt("hdrs");
            }
            if (jSONObject.has("iohd")) {
                this.f17026eb = jSONObject.optInt("iohd", 1);
            }
            if (jSONObject.has("ulti")) {
                this.f17027ec = jSONObject.optLong("ulti", 86400000L);
            }
            if (jSONObject.has("sfos")) {
                this.f17028ed = jSONObject.optInt("sfos", 1);
            }
            if (jSONObject.has("csdv")) {
                this.f17029ee = jSONObject.optInt("csdv", 30);
            }
            if (jSONObject.has("frlsi")) {
                this.f17030ef = jSONObject.optInt("frlsi", 30);
            }
        } catch (Exception e20) {
            e20.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m15818c() {
        if (this.f17032ew == null) {
            this.f17032ew = new Handler();
        }
        boolean z10 = true;
        boolean z11 = System.currentTimeMillis() - this.f17031ev > 86400000;
        String strM16036a = C3666s.m16034a().m16036a("vdrconfig_gz", "");
        if (strM16036a != null && !"".equals(strM16036a)) {
            z10 = z11;
        }
        if (z10) {
            this.f17031ev = System.currentTimeMillis();
            C3666s.m16034a().m16038b("vdrtt", this.f17031ev);
            Handler handler = this.f17032ew;
            if (handler != null) {
                handler.postDelayed(new Runnable() { // from class: com.baidu.location.b.c.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ExecutorService executorServiceM16083c = C3671x.m16081a().m16083c();
                        C3650c c3650c = C3650c.this;
                        if (executorServiceM16083c != null) {
                            c3650c.m16458a(executorServiceM16083c, C3742d.f17734f);
                        } else {
                            c3650c.m16460b(C3742d.f17734f);
                        }
                    }
                }, 5000L);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m15815a(double d10, double d11) {
        this.f17034ey = d10;
        this.f17035ez = d11;
    }

    /* JADX INFO: renamed from: a */
    public void m15816a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f17033ex = str;
    }

    @Override // com.baidu.location.p075e.AbstractC3744f
    /* JADX INFO: renamed from: a */
    public void mo15756a(boolean z10) {
        String str;
        if (!z10 || (str = this.f17765ej) == null) {
            m15814j();
        } else {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("data")) {
                    String string = jSONObject.getString("data");
                    C3666s.m16034a().m16039b("vdrconfig", "");
                    C3666s.m16034a().m16039b("vdrconfig_gz", string);
                    m15817b(true);
                } else if (!this.f16810a) {
                    m15818c();
                    this.f16810a = true;
                }
            } catch (Exception unused) {
                if (!this.f16810a) {
                    m15818c();
                    this.f16810a = true;
                }
            }
        }
        Map<String, Object> map = this.f17767el;
        if (map != null) {
            map.clear();
        }
    }

    /* JADX INFO: renamed from: b */
    public static C3650c m15807b() {
        return a.f17059a;
    }
}
