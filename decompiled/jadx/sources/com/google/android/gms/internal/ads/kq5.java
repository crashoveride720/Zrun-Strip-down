package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import com.baidu.platform.comapi.map.NodeType;
import com.jieli.jl_bt_ota.BuildConfig;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
import p771z2.C20946b2;
import p771z2.C20976h2;
import p771z2.C20982i3;
import p771z2.C21001m2;
import p771z2.C21002m3;
import p771z2.C21020q1;
import p771z2.C21056x2;

/* JADX INFO: loaded from: classes4.dex */
public final class kq5 implements xn5, lq5 {

    /* JADX INFO: renamed from: A */
    public boolean f51538A;

    /* JADX INFO: renamed from: a */
    public final Context f51539a;

    /* JADX INFO: renamed from: c */
    public final mq5 f51541c;

    /* JADX INFO: renamed from: d */
    public final PlaybackSession f51542d;

    /* JADX INFO: renamed from: j */
    public String f51548j;

    /* JADX INFO: renamed from: k */
    public PlaybackMetrics.Builder f51549k;

    /* JADX INFO: renamed from: l */
    public int f51550l;

    /* JADX INFO: renamed from: o */
    public C8933ek f51553o;

    /* JADX INFO: renamed from: p */
    public jq5 f51554p;

    /* JADX INFO: renamed from: q */
    public jq5 f51555q;

    /* JADX INFO: renamed from: r */
    public jq5 f51556r;

    /* JADX INFO: renamed from: s */
    public lv5 f51557s;

    /* JADX INFO: renamed from: t */
    public lv5 f51558t;

    /* JADX INFO: renamed from: u */
    public lv5 f51559u;

    /* JADX INFO: renamed from: v */
    public boolean f51560v;

    /* JADX INFO: renamed from: w */
    public boolean f51561w;

    /* JADX INFO: renamed from: x */
    public int f51562x;

    /* JADX INFO: renamed from: y */
    public int f51563y;

    /* JADX INFO: renamed from: z */
    public int f51564z;

    /* JADX INFO: renamed from: b */
    public final Executor f51540b = si1.m55700a();

    /* JADX INFO: renamed from: f */
    public final C9615wu f51544f = new C9615wu();

    /* JADX INFO: renamed from: g */
    public final C9539ut f51545g = new C9539ut();

    /* JADX INFO: renamed from: i */
    public final HashMap f51547i = new HashMap();

    /* JADX INFO: renamed from: h */
    public final HashMap f51546h = new HashMap();

    /* JADX INFO: renamed from: e */
    public final long f51543e = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: m */
    public int f51551m = 0;

    /* JADX INFO: renamed from: n */
    public int f51552n = 0;

    public kq5(Context context, PlaybackSession playbackSession) {
        this.f51539a = context.getApplicationContext();
        this.f51542d = playbackSession;
        dq5 dq5Var = new dq5(dq5.f46129h);
        this.f51541c = dq5Var;
        dq5Var.mo48324f(this);
    }

    @SuppressLint({"SwitchIntDef"})
    /* JADX INFO: renamed from: s */
    public static int m51893s(int i10) {
        switch (m93.m52715j(i10)) {
            case NodeType.E_TRAFFIC_UGC /* 6002 */:
                return 24;
            case 6003:
                return 28;
            case 6004:
                return 25;
            case 6005:
                return 26;
            default:
                return 27;
        }
    }

    /* JADX INFO: renamed from: t */
    public static kq5 m51894t(Context context) {
        MediaMetricsManager mediaMetricsManagerM98243a = C21002m3.m98243a(context.getSystemService("media_metrics"));
        if (mediaMetricsManagerM98243a == null) {
            return null;
        }
        return new kq5(context, mediaMetricsManagerM98243a.createPlaybackSession());
    }

    /* JADX INFO: renamed from: A */
    public final boolean m51895A(jq5 jq5Var) {
        if (jq5Var != null) {
            return jq5Var.f50943c.equals(this.f51541c.mo48318G0());
        }
        return false;
    }

    /* JADX INFO: renamed from: B */
    public final void m51896B(long j10, lv5 lv5Var, int i10) {
        if (Objects.equals(this.f51557s, lv5Var)) {
            return;
        }
        int i11 = this.f51557s == null ? 1 : 0;
        this.f51557s = lv5Var;
        m51906o(1, j10, lv5Var, i11);
    }

    /* JADX INFO: renamed from: C */
    public final void m51897C(long j10, lv5 lv5Var, int i10) {
        if (Objects.equals(this.f51558t, lv5Var)) {
            return;
        }
        int i11 = this.f51558t == null ? 1 : 0;
        this.f51558t = lv5Var;
        m51906o(0, j10, lv5Var, i11);
    }

    /* JADX INFO: renamed from: D */
    public final void m51898D(long j10, lv5 lv5Var, int i10) {
        if (Objects.equals(this.f51559u, lv5Var)) {
            return;
        }
        int i11 = this.f51559u == null ? 1 : 0;
        this.f51559u = lv5Var;
        m51906o(2, j10, lv5Var, i11);
    }

    @Override // com.google.android.gms.internal.ads.xn5
    /* JADX INFO: renamed from: b */
    public final void mo51899b(vn5 vn5Var, int i10, long j10, long j11) {
        iy5 iy5Var = vn5Var.f58661d;
        if (iy5Var != null) {
            String strMo48321c = this.f51541c.mo48321c(vn5Var.f58659b, iy5Var);
            HashMap map = this.f51547i;
            Long l10 = (Long) map.get(strMo48321c);
            HashMap map2 = this.f51546h;
            Long l11 = (Long) map2.get(strMo48321c);
            map.put(strMo48321c, Long.valueOf((l10 == null ? 0L : l10.longValue()) + j10));
            map2.put(strMo48321c, Long.valueOf((l11 != null ? l11.longValue() : 0L) + ((long) i10)));
        }
    }

    @Override // com.google.android.gms.internal.ads.xn5
    /* JADX INFO: renamed from: c */
    public final void mo51900c(vn5 vn5Var, C9237mq c9237mq, C9237mq c9237mq2, int i10) {
        if (i10 == 1) {
            this.f51560v = true;
            i10 = 1;
        }
        this.f51550l = i10;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0169  */
    /* JADX WARN: Code duplicated, block: B:133:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:136:0x01e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x01eb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:141:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:142:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:144:0x0205  */
    /* JADX WARN: Code duplicated, block: B:145:0x020b  */
    /* JADX WARN: Code duplicated, block: B:147:0x020f  */
    /* JADX WARN: Code duplicated, block: B:148:0x0212  */
    /* JADX WARN: Code duplicated, block: B:150:0x0216  */
    /* JADX WARN: Code duplicated, block: B:151:0x021a  */
    /* JADX WARN: Code duplicated, block: B:153:0x021e  */
    /* JADX WARN: Code duplicated, block: B:154:0x0226  */
    /* JADX WARN: Code duplicated, block: B:156:0x022a  */
    /* JADX WARN: Code duplicated, block: B:157:0x0236  */
    /* JADX WARN: Code duplicated, block: B:167:0x0283  */
    /* JADX WARN: Code duplicated, block: B:169:0x0288  */
    /* JADX WARN: Code duplicated, block: B:171:0x028d  */
    @Override // com.google.android.gms.internal.ads.xn5
    /* JADX INFO: renamed from: e */
    public final void mo51901e(InterfaceC9425rr interfaceC9425rr, wn5 wn5Var) {
        int i10;
        int i11;
        int iM51893s;
        int i12;
        int errorCode;
        int iM52726u;
        zzq zzqVar;
        int i13;
        int i14;
        if (wn5Var.m57491c() == 0) {
            return;
        }
        for (int i15 = 0; i15 < wn5Var.m57491c(); i15++) {
            int iM57492d = wn5Var.m57492d(i15);
            vn5 vn5VarM57489a = wn5Var.m57489a(iM57492d);
            if (iM57492d == 0) {
                this.f51541c.mo48322d(vn5VarM57489a);
            } else {
                mq5 mq5Var = this.f51541c;
                if (iM57492d == 11) {
                    mq5Var.mo48319a(vn5VarM57489a, this.f51550l);
                } else {
                    mq5Var.mo48323e(vn5VarM57489a);
                }
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (wn5Var.m57490b(0)) {
            vn5 vn5VarM57489a2 = wn5Var.m57489a(0);
            if (this.f51549k != null) {
                m51907p(vn5VarM57489a2.f58659b, vn5VarM57489a2.f58661d);
            }
        }
        if (wn5Var.m57490b(2) && this.f51549k != null) {
            m94 m94VarM52668a = interfaceC9425rr.mo52908g().m52668a();
            int size = m94VarM52668a.size();
            int i16 = 0;
            loop1: while (true) {
                if (i16 >= size) {
                    zzqVar = null;
                    break;
                }
                m60 m60Var = (m60) m94VarM52668a.get(i16);
                int i17 = 0;
                while (true) {
                    i14 = i16 + 1;
                    if (i17 < m60Var.f52458a) {
                        if (m60Var.m52657c(i17) && (zzqVar = m60Var.m52655a(i17).f52285t) != null) {
                            break loop1;
                        } else {
                            i17++;
                        }
                    }
                }
                i16 = i14;
            }
            if (zzqVar != null) {
                PlaybackMetrics.Builder builder = this.f51549k;
                String str = m93.f52494a;
                PlaybackMetrics.Builder builderM98232a = C20976h2.m98232a(builder);
                int i18 = 0;
                while (true) {
                    if (i18 >= zzqVar.zzb) {
                        i13 = 1;
                        break;
                    }
                    UUID uuid = zzqVar.zza(i18).zza;
                    if (uuid.equals(wj3.f59134d)) {
                        i13 = 3;
                        break;
                    } else if (uuid.equals(wj3.f59135e)) {
                        i13 = 2;
                        break;
                    } else {
                        if (uuid.equals(wj3.f59133c)) {
                            i13 = 6;
                            break;
                        }
                        i18++;
                    }
                }
                builderM98232a.setDrmType(i13);
            }
        }
        if (wn5Var.m57490b(1011)) {
            this.f51564z++;
        }
        C8933ek c8933ek = this.f51553o;
        if (c8933ek != null) {
            Context context = this.f51539a;
            int i19 = c8933ek.f46994a;
            if (i19 == 1001) {
                i12 = 20;
            } else {
                lj5 lj5Var = (lj5) c8933ek;
                boolean z10 = lj5Var.f52039c == 1;
                int i20 = lj5Var.f52043g;
                Throwable cause = c8933ek.getCause();
                cause.getClass();
                if (cause instanceof IOException) {
                    if (cause instanceof kf5) {
                        iM52726u = ((kf5) cause).f51364c;
                        i12 = 5;
                    } else if (cause instanceof C8896dj) {
                        iM52726u = 0;
                        i12 = 11;
                    } else {
                        boolean z11 = cause instanceof jd5;
                        if (z11 || (cause instanceof oi5)) {
                            if (fk2.m49326a(context).m49328c() == 1) {
                                iM52726u = 0;
                                i12 = 3;
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    iM52726u = 0;
                                    i12 = 6;
                                } else if (cause2 instanceof SocketTimeoutException) {
                                    iM52726u = 0;
                                    i12 = 7;
                                } else if (z11 && ((jd5) cause).f50736b == 1) {
                                    iM52726u = 0;
                                    i12 = 4;
                                } else {
                                    iM52726u = 0;
                                    i12 = 8;
                                }
                            }
                        } else if (i19 == 1002) {
                            i12 = 21;
                        } else if (cause instanceof av5) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                errorCode = m93.m52726u(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                iM51893s = m51893s(errorCode);
                                int i21 = iM51893s;
                                iM52726u = errorCode;
                                i12 = i21;
                            } else if (cause3 instanceof MediaDrmResetException) {
                                i12 = 27;
                            } else if (cause3 instanceof NotProvisionedException) {
                                i12 = 24;
                            } else if (cause3 instanceof DeniedByServerException) {
                                i12 = 29;
                            } else if (cause3 instanceof kv5) {
                                iM52726u = 0;
                                i12 = 23;
                            } else {
                                i12 = 30;
                            }
                        } else if ((cause instanceof ia5) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            if ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) {
                                i12 = 32;
                            } else {
                                iM52726u = 0;
                                i12 = 31;
                            }
                        } else {
                            iM52726u = 0;
                            i12 = 9;
                        }
                    }
                } else if (z10) {
                    i12 = 35;
                    if (i20 != 0 && i20 != 1) {
                        if (!z10 && i20 == 3) {
                            i12 = 15;
                        } else if (!z10 && i20 == 2) {
                            iM52726u = 0;
                            i12 = 23;
                        } else if (cause instanceof pw5) {
                            iM52726u = m93.m52726u(((pw5) cause).f54678d);
                            i12 = 13;
                        } else {
                            iM51893s = 14;
                            if (cause instanceof jw5) {
                                errorCode = ((jw5) cause).f51011a;
                            } else if (cause instanceof OutOfMemoryError) {
                                i12 = 14;
                            } else if (cause instanceof os5) {
                                i12 = 17;
                            } else if (cause instanceof rs5) {
                                errorCode = ((rs5) cause).f55789a;
                                iM51893s = 18;
                            } else if (cause instanceof MediaCodec.CryptoException) {
                                errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                                iM51893s = m51893s(errorCode);
                            } else {
                                i12 = 22;
                            }
                            int i22 = iM51893s;
                            iM52726u = errorCode;
                            i12 = i22;
                        }
                    }
                } else if (!z10) {
                    if (!z10) {
                    }
                    if (cause instanceof pw5) {
                        iM52726u = m93.m52726u(((pw5) cause).f54678d);
                        i12 = 13;
                    } else {
                        iM51893s = 14;
                        if (cause instanceof jw5) {
                            errorCode = ((jw5) cause).f51011a;
                        } else if (cause instanceof OutOfMemoryError) {
                            i12 = 14;
                        } else if (cause instanceof os5) {
                            i12 = 17;
                        } else if (cause instanceof rs5) {
                            errorCode = ((rs5) cause).f55789a;
                            iM51893s = 18;
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            iM51893s = m51893s(errorCode);
                        } else {
                            i12 = 22;
                        }
                        int i23 = iM51893s;
                        iM52726u = errorCode;
                        i12 = i23;
                    }
                } else {
                    if (!z10) {
                    }
                    if (cause instanceof pw5) {
                        iM52726u = m93.m52726u(((pw5) cause).f54678d);
                        i12 = 13;
                    } else {
                        iM51893s = 14;
                        if (cause instanceof jw5) {
                            errorCode = ((jw5) cause).f51011a;
                        } else if (cause instanceof OutOfMemoryError) {
                            i12 = 14;
                        } else if (cause instanceof os5) {
                            i12 = 17;
                        } else if (cause instanceof rs5) {
                            errorCode = ((rs5) cause).f55789a;
                            iM51893s = 18;
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            iM51893s = m51893s(errorCode);
                        } else {
                            i12 = 22;
                        }
                        int i24 = iM51893s;
                        iM52726u = errorCode;
                        i12 = i24;
                    }
                }
                final PlaybackErrorEvent playbackErrorEventBuild = C21056x2.m98414a().setTimeSinceCreatedMillis(jElapsedRealtime - this.f51543e).setErrorCode(i12).setSubErrorCode(iM52726u).setException(c8933ek).build();
                this.f51540b.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.iq5
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f50035a.m51910v(playbackErrorEventBuild);
                    }
                });
                this.f51538A = true;
                this.f51553o = null;
            }
            iM52726u = 0;
            final PlaybackErrorEvent playbackErrorEventBuild2 = C21056x2.m98414a().setTimeSinceCreatedMillis(jElapsedRealtime - this.f51543e).setErrorCode(i12).setSubErrorCode(iM52726u).setException(c8933ek).build();
            this.f51540b.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.iq5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f50035a.m51910v(playbackErrorEventBuild2);
                }
            });
            this.f51538A = true;
            this.f51553o = null;
        }
        if (wn5Var.m57490b(2)) {
            m70 m70VarMo52908g = interfaceC9425rr.mo52908g();
            boolean zM52669b = m70VarMo52908g.m52669b(2);
            boolean zM52669b2 = m70VarMo52908g.m52669b(1);
            boolean zM52669b3 = m70VarMo52908g.m52669b(3);
            if (zM52669b || zM52669b2) {
                if (!zM52669b) {
                    m51896B(jElapsedRealtime, null, 0);
                }
                if (!zM52669b2) {
                    m51897C(jElapsedRealtime, null, 0);
                }
                if (!zM52669b3) {
                    m51898D(jElapsedRealtime, null, 0);
                }
            } else if (zM52669b3) {
                zM52669b3 = true;
                if (!zM52669b) {
                    m51896B(jElapsedRealtime, null, 0);
                }
                if (!zM52669b2) {
                    m51897C(jElapsedRealtime, null, 0);
                }
                if (!zM52669b3) {
                    m51898D(jElapsedRealtime, null, 0);
                }
            }
        }
        if (m51895A(this.f51554p)) {
            lv5 lv5Var = this.f51554p.f50941a;
            if (lv5Var.f52289x != -1) {
                m51896B(jElapsedRealtime, lv5Var, 0);
                this.f51554p = null;
            }
        }
        if (m51895A(this.f51555q)) {
            m51897C(jElapsedRealtime, this.f51555q.f50941a, 0);
            this.f51555q = null;
        }
        if (m51895A(this.f51556r)) {
            m51898D(jElapsedRealtime, this.f51556r.f50941a, 0);
            this.f51556r = null;
        }
        switch (fk2.m49326a(this.f51539a).m49328c()) {
            case 0:
                i10 = 0;
                break;
            case 1:
                i10 = 9;
                break;
            case 2:
                i10 = 2;
                break;
            case 3:
                i10 = 4;
                break;
            case 4:
                i10 = 5;
                break;
            case 5:
                i10 = 6;
                break;
            case 6:
            case 8:
            default:
                i10 = 1;
                break;
            case 7:
                i10 = 3;
                break;
            case 9:
                i10 = 8;
                break;
            case 10:
                i10 = 7;
                break;
        }
        if (i10 != this.f51552n) {
            this.f51552n = i10;
            final NetworkEvent networkEventBuild = C20946b2.m98220a().setNetworkType(i10).setTimeSinceCreatedMillis(jElapsedRealtime - this.f51543e).build();
            this.f51540b.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.eq5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f47081a.m51911w(networkEventBuild);
                }
            });
        }
        if (interfaceC9425rr.mo52872H0() != 2) {
            this.f51560v = false;
        }
        if (((sn5) interfaceC9425rr).m55751i() == null) {
            this.f51561w = false;
        } else if (wn5Var.m57490b(10)) {
            this.f51561w = true;
        }
        int iMo52872H0 = interfaceC9425rr.mo52872H0();
        if (this.f51560v) {
            i11 = 5;
        } else if (this.f51561w) {
            i11 = 13;
        } else {
            i11 = 4;
            if (iMo52872H0 == 4) {
                i11 = 11;
            } else if (iMo52872H0 == 2) {
                int i25 = this.f51551m;
                if (i25 == 0 || i25 == 2 || i25 == 12) {
                    i11 = 2;
                } else if (interfaceC9425rr.mo52875J0()) {
                    i11 = interfaceC9425rr.mo52879L0() != 0 ? 10 : 6;
                } else {
                    i11 = 7;
                }
            } else if (iMo52872H0 != 3) {
                i11 = (iMo52872H0 != 1 || this.f51551m == 0) ? this.f51551m : 12;
            } else if (interfaceC9425rr.mo52875J0()) {
                i11 = interfaceC9425rr.mo52879L0() != 0 ? 9 : 3;
            }
        }
        if (this.f51551m != i11) {
            this.f51551m = i11;
            this.f51538A = true;
            final PlaybackStateEvent playbackStateEventBuild = C20982i3.m98235a().setState(this.f51551m).setTimeSinceCreatedMillis(jElapsedRealtime - this.f51543e).build();
            this.f51540b.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.fq5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f47708a.m51912x(playbackStateEventBuild);
                }
            });
        }
        if (wn5Var.m57490b(1028)) {
            this.f51541c.mo48320b(wn5Var.m57489a(1028));
        }
    }

    @Override // com.google.android.gms.internal.ads.xn5
    /* JADX INFO: renamed from: g */
    public final void mo46620g(vn5 vn5Var, C8933ek c8933ek) {
        this.f51553o = c8933ek;
    }

    @Override // com.google.android.gms.internal.ads.lq5
    /* JADX INFO: renamed from: h */
    public final void mo51902h(vn5 vn5Var, String str, boolean z10) {
        iy5 iy5Var = vn5Var.f58661d;
        if ((iy5Var == null || !iy5Var.m50982b()) && str.equals(this.f51548j)) {
            m51908r();
        }
        this.f51546h.remove(str);
        this.f51547i.remove(str);
    }

    @Override // com.google.android.gms.internal.ads.xn5
    /* JADX INFO: renamed from: i */
    public final void mo51903i(vn5 vn5Var, ey5 ey5Var) {
        iy5 iy5Var = vn5Var.f58661d;
        if (iy5Var == null) {
            return;
        }
        lv5 lv5Var = ey5Var.f47238b;
        lv5Var.getClass();
        jq5 jq5Var = new jq5(lv5Var, 0, this.f51541c.mo48321c(vn5Var.f58659b, iy5Var));
        int i10 = ey5Var.f47237a;
        if (i10 != 0) {
            if (i10 == 1) {
                this.f51555q = jq5Var;
                return;
            } else if (i10 != 2) {
                if (i10 != 3) {
                    return;
                }
                this.f51556r = jq5Var;
                return;
            }
        }
        this.f51554p = jq5Var;
    }

    @Override // com.google.android.gms.internal.ads.xn5
    /* JADX INFO: renamed from: j */
    public final void mo46622j(vn5 vn5Var, zx5 zx5Var, ey5 ey5Var, IOException iOException, boolean z10) {
    }

    @Override // com.google.android.gms.internal.ads.xn5
    /* JADX INFO: renamed from: k */
    public final void mo51904k(vn5 vn5Var, cj5 cj5Var) {
        this.f51562x += cj5Var.f45378g;
        this.f51563y += cj5Var.f45376e;
    }

    @Override // com.google.android.gms.internal.ads.lq5
    /* JADX INFO: renamed from: m */
    public final void mo51905m(vn5 vn5Var, String str) {
        iy5 iy5Var = vn5Var.f58661d;
        if (iy5Var == null || !iy5Var.m50982b()) {
            m51908r();
            this.f51548j = str;
            this.f51549k = C21001m2.m98242a().setPlayerName("AndroidXMedia3").setPlayerVersion(BuildConfig.VERSION_NAME);
            m51907p(vn5Var.f58659b, iy5Var);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m51906o(int i10, long j10, lv5 lv5Var, int i11) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = C21020q1.m98365a(i10).setTimeSinceCreatedMillis(j10 - this.f51543e);
        if (lv5Var != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(i11 != 1 ? 1 : 2);
            String str = lv5Var.f52280o;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = lv5Var.f52281p;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = lv5Var.f52276k;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i12 = lv5Var.f52275j;
            if (i12 != -1) {
                timeSinceCreatedMillis.setBitrate(i12);
            }
            int i13 = lv5Var.f52288w;
            if (i13 != -1) {
                timeSinceCreatedMillis.setWidth(i13);
            }
            int i14 = lv5Var.f52289x;
            if (i14 != -1) {
                timeSinceCreatedMillis.setHeight(i14);
            }
            int i15 = lv5Var.f52256I;
            if (i15 != -1) {
                timeSinceCreatedMillis.setChannelCount(i15);
            }
            int i16 = lv5Var.f52258K;
            if (i16 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i16);
            }
            String str4 = lv5Var.f52269d;
            if (str4 != null) {
                String str5 = m93.f52494a;
                String[] strArrSplit = str4.split("-", -1);
                Pair pairCreate = Pair.create(strArrSplit[0], strArrSplit.length >= 2 ? strArrSplit[1] : null);
                timeSinceCreatedMillis.setLanguage((String) pairCreate.first);
                Object obj = pairCreate.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f10 = lv5Var.f52248A;
            if (f10 != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f10);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.f51538A = true;
        final TrackChangeEvent trackChangeEventBuild = timeSinceCreatedMillis.build();
        this.f51540b.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.gq5
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f48482a.m51913y(trackChangeEventBuild);
            }
        });
    }

    /* JADX INFO: renamed from: p */
    public final void m51907p(AbstractC9653xv abstractC9653xv, iy5 iy5Var) {
        int iMo47405e;
        PlaybackMetrics.Builder builder = this.f51549k;
        if (iy5Var == null || (iMo47405e = abstractC9653xv.mo47405e(iy5Var.f50140a)) == -1) {
            return;
        }
        C9539ut c9539ut = this.f51545g;
        int i10 = 0;
        abstractC9653xv.mo47404d(iMo47405e, c9539ut, false);
        C9615wu c9615wu = this.f51544f;
        abstractC9653xv.mo47403b(c9539ut.f58076c, c9615wu, 0L);
        C9216m5 c9216m5 = c9615wu.f59355c.f54286b;
        if (c9216m5 != null) {
            int iM52716k = m93.m52716k(c9216m5.f52437a);
            if (iM52716k == 0) {
                i10 = 3;
            } else if (iM52716k != 1) {
                i10 = iM52716k != 2 ? 1 : 4;
            } else {
                i10 = 5;
            }
        }
        builder.setStreamType(i10);
        long j10 = c9615wu.f59364l;
        if (j10 != -9223372036854775807L && !c9615wu.f59362j && !c9615wu.f59360h && !c9615wu.m57605b()) {
            builder.setMediaDurationMillis(m93.m52698S(j10));
        }
        builder.setPlaybackType(true != c9615wu.m57605b() ? 1 : 2);
        this.f51538A = true;
    }

    @Override // com.google.android.gms.internal.ads.xn5
    /* JADX INFO: renamed from: q */
    public final void mo46628q(vn5 vn5Var, df0 df0Var) {
        jq5 jq5Var = this.f51554p;
        if (jq5Var != null) {
            lv5 lv5Var = jq5Var.f50941a;
            if (lv5Var.f52289x == -1) {
                gt5 gt5VarM52485a = lv5Var.m52485a();
                gt5VarM52485a.m49952B0(df0Var.f45925a);
                gt5VarM52485a.m49954C0(df0Var.f45926b);
                this.f51554p = new jq5(gt5VarM52485a.m50013q(), 0, jq5Var.f50943c);
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m51908r() {
        PlaybackMetrics.Builder builder = this.f51549k;
        if (builder != null && this.f51538A) {
            builder.setAudioUnderrunCount(this.f51564z);
            this.f51549k.setVideoFramesDropped(this.f51562x);
            this.f51549k.setVideoFramesPlayed(this.f51563y);
            Long l10 = (Long) this.f51546h.get(this.f51548j);
            this.f51549k.setNetworkTransferDurationMillis(l10 == null ? 0L : l10.longValue());
            Long l11 = (Long) this.f51547i.get(this.f51548j);
            this.f51549k.setNetworkBytesRead(l11 == null ? 0L : l11.longValue());
            this.f51549k.setStreamSource((l11 == null || l11.longValue() <= 0) ? 0 : 1);
            final PlaybackMetrics playbackMetricsBuild = this.f51549k.build();
            this.f51540b.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.hq5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f49431a.m51914z(playbackMetricsBuild);
                }
            });
        }
        this.f51549k = null;
        this.f51548j = null;
        this.f51564z = 0;
        this.f51562x = 0;
        this.f51563y = 0;
        this.f51557s = null;
        this.f51558t = null;
        this.f51559u = null;
        this.f51538A = false;
    }

    /* JADX INFO: renamed from: u */
    public final LogSessionId m51909u() {
        return this.f51542d.getSessionId();
    }

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ void m51910v(PlaybackErrorEvent playbackErrorEvent) {
        this.f51542d.reportPlaybackErrorEvent(playbackErrorEvent);
    }

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ void m51911w(NetworkEvent networkEvent) {
        this.f51542d.reportNetworkEvent(networkEvent);
    }

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ void m51912x(PlaybackStateEvent playbackStateEvent) {
        this.f51542d.reportPlaybackStateEvent(playbackStateEvent);
    }

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ void m51913y(TrackChangeEvent trackChangeEvent) {
        this.f51542d.reportTrackChangeEvent(trackChangeEvent);
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ void m51914z(PlaybackMetrics playbackMetrics) {
        this.f51542d.reportPlaybackMetrics(playbackMetrics);
    }
}
