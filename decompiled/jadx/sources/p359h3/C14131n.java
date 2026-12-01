package p359h3;

import android.content.Context;
import android.graphics.Point;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.accessibility.CaptioningManager;
import androidx.media3.common.C1072a;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.RandomAccess;
import kg.AbstractC15387p;
import kg.AbstractC15400v0;
import kg.AbstractC15407z;
import ng.C16475f;
import p004a3.ExecutorC0113u0;
import p321f3.C13527j1;
import p321f3.InterfaceC13505c0;
import p416jg.InterfaceC14893p;
import p567q2.AbstractC17569k0;
import p567q2.C17550b;
import p567q2.C17571l0;
import p567q2.C17573m0;
import p567q2.C17575n0;
import p593r2.C17976d;
import p631t2.C18598a;
import p631t2.C18642w;
import p631t2.C18643w0;
import p745y2.C20471p0;
import p745y2.C20523y3;
import p745y2.InterfaceC20513w3;
import p745y2.InterfaceC20518x3;

/* JADX INFO: renamed from: h3.n */
/* JADX INFO: loaded from: classes.dex */
public class C14131n extends AbstractC14115b0 implements InterfaceC20518x3.a {

    /* JADX INFO: renamed from: l */
    public static final AbstractC15400v0<Integer> f77987l = AbstractC15400v0.m79693b(new Comparator() { // from class: h3.d
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C14131n.m74402t((Integer) obj, (Integer) obj2);
        }
    });

    /* JADX INFO: renamed from: d */
    public final Object f77988d;

    /* JADX INFO: renamed from: e */
    public final Context f77989e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC14142y.b f77990f;

    /* JADX INFO: renamed from: g */
    public e f77991g;

    /* JADX INFO: renamed from: h */
    public Thread f77992h;

    /* JADX INFO: renamed from: i */
    public g f77993i;

    /* JADX INFO: renamed from: j */
    public C17550b f77994j;

    /* JADX INFO: renamed from: k */
    public Boolean f77995k;

    /* JADX INFO: renamed from: h3.n$b */
    public static final class b extends i<b> implements Comparable<b> {

        /* JADX INFO: renamed from: e */
        public final int f77996e;

        /* JADX INFO: renamed from: f */
        public final boolean f77997f;

        /* JADX INFO: renamed from: g */
        public final String f77998g;

        /* JADX INFO: renamed from: h */
        public final e f77999h;

        /* JADX INFO: renamed from: i */
        public final boolean f78000i;

        /* JADX INFO: renamed from: j */
        public final int f78001j;

        /* JADX INFO: renamed from: k */
        public final int f78002k;

        /* JADX INFO: renamed from: l */
        public final int f78003l;

        /* JADX INFO: renamed from: m */
        public final boolean f78004m;

        /* JADX INFO: renamed from: n */
        public final boolean f78005n;

        /* JADX INFO: renamed from: o */
        public final int f78006o;

        /* JADX INFO: renamed from: p */
        public final int f78007p;

        /* JADX INFO: renamed from: q */
        public final boolean f78008q;

        /* JADX INFO: renamed from: r */
        public final int f78009r;

        /* JADX INFO: renamed from: s */
        public final int f78010s;

        /* JADX INFO: renamed from: t */
        public final int f78011t;

        /* JADX INFO: renamed from: u */
        public final int f78012u;

        /* JADX INFO: renamed from: v */
        public final boolean f78013v;

        /* JADX INFO: renamed from: w */
        public final boolean f78014w;

        /* JADX INFO: renamed from: x */
        public final boolean f78015x;

        public b(int i10, C17571l0 c17571l0, int i11, e eVar, int i12, boolean z10, InterfaceC14893p<C1072a> interfaceC14893p, int i13) {
            int i14;
            int iM74386F;
            int iM74386F2;
            super(i10, c17571l0, i11);
            this.f77999h = eVar;
            int i15 = eVar.f78056y0 ? 24 : 16;
            this.f78004m = eVar.f78052u0 && (i13 & i15) != 0;
            this.f77998g = C14131n.m74395S(this.f78099d.f4693d);
            this.f78000i = InterfaceC20518x3.m96829D(i12, false);
            int i16 = 0;
            while (true) {
                i14 = Integer.MAX_VALUE;
                if (i16 >= eVar.f89634p.size()) {
                    iM74386F = 0;
                    i16 = Integer.MAX_VALUE;
                    break;
                } else {
                    iM74386F = C14131n.m74386F(this.f78099d, eVar.f89634p.get(i16), false);
                    if (iM74386F > 0) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
            this.f78002k = i16;
            this.f78001j = iM74386F;
            this.f78003l = C14131n.m74389J(this.f78099d.f4695f, eVar.f89635q);
            C1072a c1072a = this.f78099d;
            int i17 = c1072a.f4695f;
            this.f78005n = i17 == 0 || (i17 & 1) != 0;
            this.f78008q = (c1072a.f4694e & 1) != 0;
            this.f78015x = C14131n.m74392N(c1072a);
            C1072a c1072a2 = this.f78099d;
            int i18 = c1072a2.f4679G;
            this.f78009r = i18;
            this.f78010s = c1072a2.f4680H;
            int i19 = c1072a2.f4699j;
            this.f78011t = i19;
            this.f77997f = (i19 == -1 || i19 <= eVar.f89637s) && (i18 == -1 || i18 <= eVar.f89636r) && interfaceC14893p.apply(c1072a2);
            String[] strArrM90429j0 = C18643w0.m90429j0();
            int i20 = 0;
            while (true) {
                if (i20 >= strArrM90429j0.length) {
                    iM74386F2 = 0;
                    i20 = Integer.MAX_VALUE;
                    break;
                } else {
                    iM74386F2 = C14131n.m74386F(this.f78099d, strArrM90429j0[i20], false);
                    if (iM74386F2 > 0) {
                        break;
                    } else {
                        i20++;
                    }
                }
            }
            this.f78006o = i20;
            this.f78007p = iM74386F2;
            for (int i21 = 0; i21 < eVar.f89638t.size(); i21++) {
                String str = this.f78099d.f4704o;
                if (str != null && str.equals(eVar.f89638t.get(i21))) {
                    i14 = i21;
                    break;
                }
            }
            this.f78012u = i14;
            this.f78013v = InterfaceC20518x3.m96833j(i12) == 128;
            this.f78014w = InterfaceC20518x3.m96838s(i12) == 64;
            this.f77996e = m74428f(i12, z10, i15);
        }

        /* JADX INFO: renamed from: c */
        public static int m74423c(List<b> list, List<b> list2) {
            return ((b) Collections.max(list)).compareTo((b) Collections.max(list2));
        }

        /* JADX INFO: renamed from: e */
        public static AbstractC15407z<b> m74424e(int i10, C17571l0 c17571l0, e eVar, int[] iArr, boolean z10, InterfaceC14893p<C1072a> interfaceC14893p, int i11) {
            AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
            for (int i12 = 0; i12 < c17571l0.f89556a; i12++) {
                aVarM79731s.mo79454a(new b(i10, c17571l0, i12, eVar, iArr[i12], z10, interfaceC14893p, i11));
            }
            return aVarM79731s.m79747m();
        }

        @Override // p359h3.C14131n.i
        /* JADX INFO: renamed from: a */
        public int mo74425a() {
            return this.f77996e;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            AbstractC15400v0 abstractC15400v0Mo79372g = (this.f77997f && this.f78000i) ? C14131n.f77987l : C14131n.f77987l.mo79372g();
            AbstractC15387p abstractC15387pMo79658f = AbstractC15387p.m79655j().mo79659g(this.f78000i, bVar.f78000i).mo79658f(Integer.valueOf(this.f78002k), Integer.valueOf(bVar.f78002k), AbstractC15400v0.m79694d().mo79372g()).mo79656d(this.f78001j, bVar.f78001j).mo79656d(this.f78003l, bVar.f78003l).mo79659g(this.f78008q, bVar.f78008q).mo79659g(this.f78005n, bVar.f78005n).mo79658f(Integer.valueOf(this.f78006o), Integer.valueOf(bVar.f78006o), AbstractC15400v0.m79694d().mo79372g()).mo79656d(this.f78007p, bVar.f78007p).mo79659g(this.f77997f, bVar.f77997f).mo79658f(Integer.valueOf(this.f78012u), Integer.valueOf(bVar.f78012u), AbstractC15400v0.m79694d().mo79372g());
            if (this.f77999h.f89615B) {
                abstractC15387pMo79658f = abstractC15387pMo79658f.mo79658f(Integer.valueOf(this.f78011t), Integer.valueOf(bVar.f78011t), C14131n.f77987l.mo79372g());
            }
            AbstractC15387p abstractC15387pMo79658f2 = abstractC15387pMo79658f.mo79659g(this.f78013v, bVar.f78013v).mo79659g(this.f78014w, bVar.f78014w).mo79659g(this.f78015x, bVar.f78015x).mo79658f(Integer.valueOf(this.f78009r), Integer.valueOf(bVar.f78009r), abstractC15400v0Mo79372g).mo79658f(Integer.valueOf(this.f78010s), Integer.valueOf(bVar.f78010s), abstractC15400v0Mo79372g);
            if (Objects.equals(this.f77998g, bVar.f77998g)) {
                abstractC15387pMo79658f2 = abstractC15387pMo79658f2.mo79658f(Integer.valueOf(this.f78011t), Integer.valueOf(bVar.f78011t), abstractC15400v0Mo79372g);
            }
            return abstractC15387pMo79658f2.mo79661i();
        }

        /* JADX INFO: renamed from: f */
        public final int m74428f(int i10, boolean z10, int i11) {
            if (!InterfaceC20518x3.m96829D(i10, this.f77999h.f78041A0)) {
                return 0;
            }
            if (!this.f77997f && !this.f77999h.f78051t0) {
                return 0;
            }
            e eVar = this.f77999h;
            if (eVar.f89639u.f89649a == 2 && !C14131n.m74396T(eVar, i10, this.f78099d)) {
                return 0;
            }
            if (!InterfaceC20518x3.m96829D(i10, false) || !this.f77997f || this.f78099d.f4699j == -1) {
                return 1;
            }
            e eVar2 = this.f77999h;
            if (eVar2.f89616C || eVar2.f89615B) {
                return 1;
            }
            return ((!eVar2.f78043C0 && z10) || eVar2.f89639u.f89649a == 2 || (i10 & i11) == 0) ? 1 : 2;
        }

        @Override // p359h3.C14131n.i
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public boolean mo74426b(b bVar) {
            int i10;
            String str;
            int i11;
            if (!this.f77999h.f78054w0 && ((i11 = this.f78099d.f4679G) == -1 || i11 != bVar.f78099d.f4679G)) {
                return false;
            }
            if (!this.f78004m && ((str = this.f78099d.f4704o) == null || !TextUtils.equals(str, bVar.f78099d.f4704o))) {
                return false;
            }
            e eVar = this.f77999h;
            if (!eVar.f78053v0 && ((i10 = this.f78099d.f4680H) == -1 || i10 != bVar.f78099d.f4680H)) {
                return false;
            }
            if (eVar.f78055x0) {
                return true;
            }
            return this.f78013v == bVar.f78013v && this.f78014w == bVar.f78014w;
        }
    }

    /* JADX INFO: renamed from: h3.n$c */
    public static final class c extends i<c> implements Comparable<c> {

        /* JADX INFO: renamed from: e */
        public final int f78016e;

        /* JADX INFO: renamed from: f */
        public final int f78017f;

        public c(int i10, C17571l0 c17571l0, int i11, e eVar, int i12) {
            super(i10, c17571l0, i11);
            this.f78016e = InterfaceC20518x3.m96829D(i12, eVar.f78041A0) ? 1 : 0;
            this.f78017f = this.f78099d.m5407e();
        }

        /* JADX INFO: renamed from: c */
        public static int m74430c(List<c> list, List<c> list2) {
            return list.get(0).compareTo(list2.get(0));
        }

        /* JADX INFO: renamed from: e */
        public static AbstractC15407z<c> m74431e(int i10, C17571l0 c17571l0, e eVar, int[] iArr) {
            AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
            for (int i11 = 0; i11 < c17571l0.f89556a; i11++) {
                aVarM79731s.mo79454a(new c(i10, c17571l0, i11, eVar, iArr[i11]));
            }
            return aVarM79731s.m79747m();
        }

        @Override // p359h3.C14131n.i
        /* JADX INFO: renamed from: a */
        public int mo74425a() {
            return this.f78016e;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return Integer.compare(this.f78017f, cVar.f78017f);
        }

        @Override // p359h3.C14131n.i
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public boolean mo74426b(c cVar) {
            return false;
        }
    }

    /* JADX INFO: renamed from: h3.n$d */
    public static final class d implements Comparable<d> {

        /* JADX INFO: renamed from: a */
        public final boolean f78018a;

        /* JADX INFO: renamed from: b */
        public final boolean f78019b;

        public d(C1072a c1072a, int i10) {
            this.f78018a = (c1072a.f4694e & 1) != 0;
            this.f78019b = InterfaceC20518x3.m96829D(i10, false);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return AbstractC15387p.m79655j().mo79659g(this.f78019b, dVar.f78019b).mo79659g(this.f78018a, dVar.f78018a).mo79661i();
        }
    }

    /* JADX INFO: renamed from: h3.n$f */
    public static final class f {

        /* JADX INFO: renamed from: d */
        public static final String f78075d = C18643w0.m90449t0(0);

        /* JADX INFO: renamed from: e */
        public static final String f78076e = C18643w0.m90449t0(1);

        /* JADX INFO: renamed from: f */
        public static final String f78077f = C18643w0.m90449t0(2);

        /* JADX INFO: renamed from: a */
        public final int f78078a;

        /* JADX INFO: renamed from: b */
        public final int[] f78079b;

        /* JADX INFO: renamed from: c */
        public final int f78080c;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && f.class == obj.getClass()) {
                f fVar = (f) obj;
                if (this.f78078a == fVar.f78078a && Arrays.equals(this.f78079b, fVar.f78079b) && this.f78080c == fVar.f78080c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((this.f78078a * 31) + Arrays.hashCode(this.f78079b)) * 31) + this.f78080c;
        }
    }

    /* JADX INFO: renamed from: h3.n$g */
    public static class g {

        /* JADX INFO: renamed from: a */
        public final Spatializer f78081a;

        /* JADX INFO: renamed from: b */
        public final boolean f78082b;

        /* JADX INFO: renamed from: c */
        public final Handler f78083c;

        /* JADX INFO: renamed from: d */
        public final Spatializer$OnSpatializerStateChangedListener f78084d;

        /* JADX INFO: renamed from: h3.n$g$a */
        public class a implements Spatializer$OnSpatializerStateChangedListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C14131n f78085a;

            public a(C14131n c14131n) {
                this.f78085a = c14131n;
            }

            public void onSpatializerAvailableChanged(Spatializer spatializer, boolean z10) {
                this.f78085a.m74411Q();
            }

            public void onSpatializerEnabledChanged(Spatializer spatializer, boolean z10) {
                this.f78085a.m74411Q();
            }
        }

        public g(Context context, C14131n c14131n, Boolean bool) {
            AudioManager audioManagerM87642c = context == null ? null : C17976d.m87642c(context);
            if (audioManagerM87642c == null || (bool != null && bool.booleanValue())) {
                this.f78081a = null;
                this.f78082b = false;
                this.f78083c = null;
                this.f78084d = null;
                return;
            }
            Spatializer spatializer = audioManagerM87642c.getSpatializer();
            this.f78081a = spatializer;
            this.f78082b = spatializer.getImmersiveAudioLevel() != 0;
            a aVar = new a(c14131n);
            this.f78084d = aVar;
            Handler handler = new Handler((Looper) C18598a.m90020i(Looper.myLooper()));
            this.f78083c = handler;
            Objects.requireNonNull(handler);
            spatializer.addOnSpatializerStateChangedListener(new ExecutorC0113u0(handler), aVar);
        }

        /* JADX INFO: renamed from: a */
        public boolean m74468a(C17550b c17550b, C1072a c1072a) {
            int i10;
            if (Objects.equals(c1072a.f4704o, "audio/eac3-joc")) {
                i10 = c1072a.f4679G;
                if (i10 == 16) {
                    i10 = 12;
                }
            } else if (Objects.equals(c1072a.f4704o, "audio/iamf")) {
                i10 = c1072a.f4679G;
                if (i10 == -1) {
                    i10 = 6;
                }
            } else {
                boolean zEquals = Objects.equals(c1072a.f4704o, "audio/ac4");
                int i11 = c1072a.f4679G;
                i10 = (zEquals && (i11 == 18 || i11 == 21)) ? 24 : i11;
            }
            int iM90370K = C18643w0.m90370K(i10);
            if (iM90370K == 0) {
                return false;
            }
            AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iM90370K);
            int i12 = c1072a.f4680H;
            if (i12 != -1) {
                channelMask.setSampleRate(i12);
            }
            return C14136s.m74489a(C18598a.m90016e(this.f78081a)).canBeSpatialized(c17550b.m85629a().f89418a, channelMask.build());
        }

        /* JADX INFO: renamed from: b */
        public boolean m74469b() {
            return C14136s.m74489a(C18598a.m90016e(this.f78081a)).isAvailable();
        }

        /* JADX INFO: renamed from: c */
        public boolean m74470c() {
            return C14136s.m74489a(C18598a.m90016e(this.f78081a)).isEnabled();
        }

        /* JADX INFO: renamed from: d */
        public boolean m74471d() {
            return this.f78082b;
        }

        /* JADX INFO: renamed from: e */
        public void m74472e() {
            Spatializer$OnSpatializerStateChangedListener spatializer$OnSpatializerStateChangedListener;
            Spatializer spatializer = this.f78081a;
            if (spatializer == null || (spatializer$OnSpatializerStateChangedListener = this.f78084d) == null || this.f78083c == null) {
                return;
            }
            spatializer.removeOnSpatializerStateChangedListener(spatializer$OnSpatializerStateChangedListener);
            this.f78083c.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: renamed from: h3.n$h */
    public static final class h extends i<h> implements Comparable<h> {

        /* JADX INFO: renamed from: e */
        public final int f78087e;

        /* JADX INFO: renamed from: f */
        public final boolean f78088f;

        /* JADX INFO: renamed from: g */
        public final boolean f78089g;

        /* JADX INFO: renamed from: h */
        public final boolean f78090h;

        /* JADX INFO: renamed from: i */
        public final int f78091i;

        /* JADX INFO: renamed from: j */
        public final int f78092j;

        /* JADX INFO: renamed from: k */
        public final int f78093k;

        /* JADX INFO: renamed from: l */
        public final int f78094l;

        /* JADX INFO: renamed from: m */
        public final boolean f78095m;

        public h(int i10, C17571l0 c17571l0, int i11, e eVar, int i12, String str, String str2) {
            int iM74386F;
            super(i10, c17571l0, i11);
            int i13 = 0;
            this.f78088f = InterfaceC20518x3.m96829D(i12, false);
            int i14 = this.f78099d.f4694e & (~eVar.f89643y);
            this.f78089g = (i14 & 1) != 0;
            this.f78090h = (i14 & 2) != 0;
            AbstractC15407z<String> abstractC15407zM79720D = str2 != null ? AbstractC15407z.m79720D(str2) : eVar.f89640v.isEmpty() ? AbstractC15407z.m79720D("") : eVar.f89640v;
            int i15 = 0;
            while (true) {
                if (i15 >= abstractC15407zM79720D.size()) {
                    i15 = Integer.MAX_VALUE;
                    iM74386F = 0;
                    break;
                } else {
                    iM74386F = C14131n.m74386F(this.f78099d, abstractC15407zM79720D.get(i15), eVar.f89644z);
                    if (iM74386F > 0) {
                        break;
                    } else {
                        i15++;
                    }
                }
            }
            this.f78091i = i15;
            this.f78092j = iM74386F;
            int iM74389J = C14131n.m74389J(this.f78099d.f4695f, str2 != null ? 1088 : eVar.f89641w);
            this.f78093k = iM74389J;
            this.f78095m = (1088 & this.f78099d.f4695f) != 0;
            int iM74386F2 = C14131n.m74386F(this.f78099d, str, C14131n.m74395S(str) == null);
            this.f78094l = iM74386F2;
            boolean z10 = iM74386F > 0 || (eVar.f89640v.isEmpty() && iM74389J > 0) || this.f78089g || (this.f78090h && iM74386F2 > 0);
            if (InterfaceC20518x3.m96829D(i12, eVar.f78041A0) && z10) {
                i13 = 1;
            }
            this.f78087e = i13;
        }

        /* JADX INFO: renamed from: c */
        public static int m74473c(List<h> list, List<h> list2) {
            return list.get(0).compareTo(list2.get(0));
        }

        /* JADX INFO: renamed from: e */
        public static AbstractC15407z<h> m74474e(int i10, C17571l0 c17571l0, e eVar, int[] iArr, String str, String str2) {
            AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
            for (int i11 = 0; i11 < c17571l0.f89556a; i11++) {
                aVarM79731s.mo79454a(new h(i10, c17571l0, i11, eVar, iArr[i11], str, str2));
            }
            return aVarM79731s.m79747m();
        }

        @Override // p359h3.C14131n.i
        /* JADX INFO: renamed from: a */
        public int mo74425a() {
            return this.f78087e;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(h hVar) {
            AbstractC15387p abstractC15387pMo79656d = AbstractC15387p.m79655j().mo79659g(this.f78088f, hVar.f78088f).mo79658f(Integer.valueOf(this.f78091i), Integer.valueOf(hVar.f78091i), AbstractC15400v0.m79694d().mo79372g()).mo79656d(this.f78092j, hVar.f78092j).mo79656d(this.f78093k, hVar.f78093k).mo79659g(this.f78089g, hVar.f78089g).mo79658f(Boolean.valueOf(this.f78090h), Boolean.valueOf(hVar.f78090h), this.f78092j == 0 ? AbstractC15400v0.m79694d() : AbstractC15400v0.m79694d().mo79372g()).mo79656d(this.f78094l, hVar.f78094l);
            if (this.f78093k == 0) {
                abstractC15387pMo79656d = abstractC15387pMo79656d.mo79660h(this.f78095m, hVar.f78095m);
            }
            return abstractC15387pMo79656d.mo79661i();
        }

        @Override // p359h3.C14131n.i
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public boolean mo74426b(h hVar) {
            return false;
        }
    }

    /* JADX INFO: renamed from: h3.n$i */
    public static abstract class i<T extends i<T>> {

        /* JADX INFO: renamed from: a */
        public final int f78096a;

        /* JADX INFO: renamed from: b */
        public final C17571l0 f78097b;

        /* JADX INFO: renamed from: c */
        public final int f78098c;

        /* JADX INFO: renamed from: d */
        public final C1072a f78099d;

        /* JADX INFO: renamed from: h3.n$i$a */
        public interface a<T extends i<T>> {
            /* JADX INFO: renamed from: a */
            List<T> mo74366a(int i10, C17571l0 c17571l0, int[] iArr);
        }

        public i(int i10, C17571l0 c17571l0, int i11) {
            this.f78096a = i10;
            this.f78097b = c17571l0;
            this.f78098c = i11;
            this.f78099d = c17571l0.m85769a(i11);
        }

        /* JADX INFO: renamed from: a */
        public abstract int mo74425a();

        /* JADX INFO: renamed from: b */
        public abstract boolean mo74426b(T t10);
    }

    /* JADX INFO: renamed from: h3.n$j */
    public static final class j extends i<j> {

        /* JADX INFO: renamed from: e */
        public final boolean f78100e;

        /* JADX INFO: renamed from: f */
        public final e f78101f;

        /* JADX INFO: renamed from: g */
        public final boolean f78102g;

        /* JADX INFO: renamed from: h */
        public final boolean f78103h;

        /* JADX INFO: renamed from: i */
        public final boolean f78104i;

        /* JADX INFO: renamed from: j */
        public final int f78105j;

        /* JADX INFO: renamed from: k */
        public final int f78106k;

        /* JADX INFO: renamed from: l */
        public final int f78107l;

        /* JADX INFO: renamed from: m */
        public final int f78108m;

        /* JADX INFO: renamed from: n */
        public final int f78109n;

        /* JADX INFO: renamed from: o */
        public final int f78110o;

        /* JADX INFO: renamed from: p */
        public final boolean f78111p;

        /* JADX INFO: renamed from: q */
        public final int f78112q;

        /* JADX INFO: renamed from: r */
        public final boolean f78113r;

        /* JADX INFO: renamed from: s */
        public final int f78114s;

        /* JADX INFO: renamed from: t */
        public final boolean f78115t;

        /* JADX INFO: renamed from: u */
        public final boolean f78116u;

        /* JADX INFO: renamed from: v */
        public final int f78117v;

        /* JADX WARN: Code duplicated, block: B:31:0x004b  */
        /* JADX WARN: Code duplicated, block: B:51:0x0079  */
        public j(int i10, C17571l0 c17571l0, int i11, e eVar, int i12, String str, int i13, boolean z10) {
            boolean z11;
            boolean z12;
            int i14;
            int iM74386F;
            C1072a c1072a;
            int i15;
            int i16;
            int i17;
            C1072a c1072a2;
            int i18;
            int i19;
            int i20;
            super(i10, c17571l0, i11);
            this.f78101f = eVar;
            int i21 = eVar.f78049r0 ? 24 : 16;
            this.f78113r = eVar.f78048q0 && (i13 & i21) != 0;
            if (!z10 || (((i18 = (c1072a2 = this.f78099d).f4711v) != -1 && i18 > eVar.f89619a) || ((i19 = c1072a2.f4712w) != -1 && i19 > eVar.f89620b))) {
                z11 = false;
            } else {
                float f10 = c1072a2.f4715z;
                if ((f10 == -1.0f || f10 <= eVar.f89621c) && ((i20 = c1072a2.f4699j) == -1 || i20 <= eVar.f89622d)) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            this.f78100e = z11;
            if (!z10 || (((i15 = (c1072a = this.f78099d).f4711v) != -1 && i15 < eVar.f89623e) || ((i16 = c1072a.f4712w) != -1 && i16 < eVar.f89624f))) {
                z12 = false;
            } else {
                float f11 = c1072a.f4715z;
                if ((f11 == -1.0f || f11 >= eVar.f89625g) && ((i17 = c1072a.f4699j) == -1 || i17 >= eVar.f89626h)) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            }
            this.f78102g = z12;
            this.f78103h = InterfaceC20518x3.m96829D(i12, false);
            C1072a c1072a3 = this.f78099d;
            float f12 = c1072a3.f4715z;
            this.f78104i = f12 != -1.0f && f12 >= 10.0f;
            this.f78105j = c1072a3.f4699j;
            this.f78106k = c1072a3.m5407e();
            int i22 = 0;
            while (true) {
                i14 = Integer.MAX_VALUE;
                if (i22 >= eVar.f89632n.size()) {
                    i22 = Integer.MAX_VALUE;
                    iM74386F = 0;
                    break;
                } else {
                    iM74386F = C14131n.m74386F(this.f78099d, eVar.f89632n.get(i22), false);
                    if (iM74386F > 0) {
                        break;
                    } else {
                        i22++;
                    }
                }
            }
            this.f78108m = i22;
            this.f78109n = iM74386F;
            this.f78110o = C14131n.m74389J(this.f78099d.f4695f, eVar.f89633o);
            int i23 = this.f78099d.f4695f;
            this.f78111p = i23 == 0 || (i23 & 1) != 0;
            this.f78112q = C14131n.m74386F(this.f78099d, str, C14131n.m74395S(str) == null);
            for (int i24 = 0; i24 < eVar.f89631m.size(); i24++) {
                String str2 = this.f78099d.f4704o;
                if (str2 != null && str2.equals(eVar.f89631m.get(i24))) {
                    i14 = i24;
                    break;
                }
            }
            this.f78107l = i14;
            this.f78115t = InterfaceC20518x3.m96833j(i12) == 128;
            this.f78116u = InterfaceC20518x3.m96838s(i12) == 64;
            this.f78117v = C14131n.m74390K(this.f78099d.f4704o);
            this.f78114s = m74483l(i12, i21);
        }

        /* JADX INFO: renamed from: e */
        public static int m74479e(j jVar, j jVar2) {
            AbstractC15387p abstractC15387pMo79659g = AbstractC15387p.m79655j().mo79659g(jVar.f78103h, jVar2.f78103h).mo79658f(Integer.valueOf(jVar.f78108m), Integer.valueOf(jVar2.f78108m), AbstractC15400v0.m79694d().mo79372g()).mo79656d(jVar.f78109n, jVar2.f78109n).mo79656d(jVar.f78110o, jVar2.f78110o).mo79659g(jVar.f78111p, jVar2.f78111p).mo79656d(jVar.f78112q, jVar2.f78112q).mo79659g(jVar.f78104i, jVar2.f78104i).mo79659g(jVar.f78100e, jVar2.f78100e).mo79659g(jVar.f78102g, jVar2.f78102g).mo79658f(Integer.valueOf(jVar.f78107l), Integer.valueOf(jVar2.f78107l), AbstractC15400v0.m79694d().mo79372g()).mo79659g(jVar.f78115t, jVar2.f78115t).mo79659g(jVar.f78116u, jVar2.f78116u);
            if (jVar.f78115t && jVar.f78116u) {
                abstractC15387pMo79659g = abstractC15387pMo79659g.mo79656d(jVar.f78117v, jVar2.f78117v);
            }
            return abstractC15387pMo79659g.mo79661i();
        }

        /* JADX INFO: renamed from: f */
        public static int m74480f(j jVar, j jVar2) {
            AbstractC15400v0 abstractC15400v0Mo79372g = (jVar.f78100e && jVar.f78103h) ? C14131n.f77987l : C14131n.f77987l.mo79372g();
            AbstractC15387p abstractC15387pM79655j = AbstractC15387p.m79655j();
            if (jVar.f78101f.f89615B) {
                abstractC15387pM79655j = abstractC15387pM79655j.mo79658f(Integer.valueOf(jVar.f78105j), Integer.valueOf(jVar2.f78105j), C14131n.f77987l.mo79372g());
            }
            return abstractC15387pM79655j.mo79658f(Integer.valueOf(jVar.f78106k), Integer.valueOf(jVar2.f78106k), abstractC15400v0Mo79372g).mo79658f(Integer.valueOf(jVar.f78105j), Integer.valueOf(jVar2.f78105j), abstractC15400v0Mo79372g).mo79661i();
        }

        /* JADX INFO: renamed from: g */
        public static int m74481g(List<j> list, List<j> list2) {
            return AbstractC15387p.m79655j().mo79658f((j) Collections.max(list, new Comparator() { // from class: h3.w
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C14131n.j.m74479e((C14131n.j) obj, (C14131n.j) obj2);
                }
            }), (j) Collections.max(list2, new Comparator() { // from class: h3.w
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C14131n.j.m74479e((C14131n.j) obj, (C14131n.j) obj2);
                }
            }), new Comparator() { // from class: h3.w
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C14131n.j.m74479e((C14131n.j) obj, (C14131n.j) obj2);
                }
            }).mo79656d(list.size(), list2.size()).mo79658f((j) Collections.max(list, new Comparator() { // from class: h3.x
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C14131n.j.m74480f((C14131n.j) obj, (C14131n.j) obj2);
                }
            }), (j) Collections.max(list2, new Comparator() { // from class: h3.x
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C14131n.j.m74480f((C14131n.j) obj, (C14131n.j) obj2);
                }
            }), new Comparator() { // from class: h3.x
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C14131n.j.m74480f((C14131n.j) obj, (C14131n.j) obj2);
                }
            }).mo79661i();
        }

        /* JADX INFO: renamed from: h */
        public static AbstractC15407z<j> m74482h(int i10, C17571l0 c17571l0, e eVar, int[] iArr, String str, int i11, Point point) {
            int iM74387G = C14131n.m74387G(c17571l0, point != null ? point.x : eVar.f89627i, point != null ? point.y : eVar.f89628j, eVar.f89630l);
            AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
            for (int i12 = 0; i12 < c17571l0.f89556a; i12++) {
                int iM5407e = c17571l0.m85769a(i12).m5407e();
                aVarM79731s.mo79454a(new j(i10, c17571l0, i12, eVar, iArr[i12], str, i11, iM74387G == Integer.MAX_VALUE || (iM5407e != -1 && iM5407e <= iM74387G)));
            }
            return aVarM79731s.m79747m();
        }

        @Override // p359h3.C14131n.i
        /* JADX INFO: renamed from: a */
        public int mo74425a() {
            return this.f78114s;
        }

        /* JADX INFO: renamed from: l */
        public final int m74483l(int i10, int i11) {
            if ((this.f78099d.f4695f & 16384) != 0 || !InterfaceC20518x3.m96829D(i10, this.f78101f.f78041A0)) {
                return 0;
            }
            if (!this.f78100e && !this.f78101f.f78047p0) {
                return 0;
            }
            if (!InterfaceC20518x3.m96829D(i10, false) || !this.f78102g || !this.f78100e || this.f78099d.f4699j == -1) {
                return 1;
            }
            e eVar = this.f78101f;
            return (eVar.f89616C || eVar.f89615B || (i10 & i11) == 0) ? 1 : 2;
        }

        @Override // p359h3.C14131n.i
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public boolean mo74426b(j jVar) {
            if (!this.f78113r && !Objects.equals(this.f78099d.f4704o, jVar.f78099d.f4704o)) {
                return false;
            }
            if (this.f78101f.f78050s0) {
                return true;
            }
            return this.f78115t == jVar.f78115t && this.f78116u == jVar.f78116u;
        }
    }

    public C14131n(C17575n0 c17575n0, InterfaceC14142y.b bVar, Context context) {
        this.f77988d = new Object();
        this.f77989e = context != null ? context.getApplicationContext() : null;
        this.f77990f = bVar;
        if (c17575n0 instanceof e) {
            this.f77991g = (e) c17575n0;
        } else {
            this.f77991g = e.f78020G0.m74440f().m74465d0(c17575n0).mo74462F();
        }
        this.f77994j = C17550b.f89404h;
        if (this.f77991g.f78057z0 && context == null) {
            C18642w.m90344i("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    /* JADX INFO: renamed from: C */
    public static void m74383C(AbstractC14115b0.a aVar, e eVar, InterfaceC14142y.a[] aVarArr) {
        int iM74357d = aVar.m74357d();
        for (int i10 = 0; i10 < iM74357d; i10++) {
            C13527j1 c13527j1M74359f = aVar.m74359f(i10);
            if (eVar.m74443i(i10, c13527j1M74359f)) {
                f fVarM74442h = eVar.m74442h(i10, c13527j1M74359f);
                aVarArr[i10] = (fVarM74442h == null || fVarM74442h.f78079b.length == 0) ? null : new InterfaceC14142y.a(c13527j1M74359f.m72396b(fVarM74442h.f78078a), fVarM74442h.f78079b, fVarM74442h.f78080c);
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public static void m74384D(AbstractC14115b0.a aVar, C17575n0 c17575n0, InterfaceC14142y.a[] aVarArr) {
        int iM74357d = aVar.m74357d();
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < iM74357d; i10++) {
            m74385E(aVar.m74359f(i10), c17575n0, map);
        }
        m74385E(aVar.m74361h(), c17575n0, map);
        for (int i11 = 0; i11 < iM74357d; i11++) {
            C17573m0 c17573m0 = (C17573m0) map.get(Integer.valueOf(aVar.m74358e(i11)));
            if (c17573m0 != null) {
                aVarArr[i11] = (c17573m0.f89577b.isEmpty() || aVar.m74359f(i11).m72398d(c17573m0.f89576a) == -1) ? null : new InterfaceC14142y.a(c17573m0.f89576a, C16475f.m82791n(c17573m0.f89577b));
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public static void m74385E(C13527j1 c13527j1, C17575n0 c17575n0, Map<Integer, C17573m0> map) {
        C17573m0 c17573m0;
        for (int i10 = 0; i10 < c13527j1.f75720a; i10++) {
            C17573m0 c17573m1 = c17575n0.f89617D.get(c13527j1.m72396b(i10));
            if (c17573m1 != null && ((c17573m0 = map.get(Integer.valueOf(c17573m1.m85779a()))) == null || (c17573m0.f89577b.isEmpty() && !c17573m1.f89577b.isEmpty()))) {
                map.put(Integer.valueOf(c17573m1.m85779a()), c17573m1);
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public static int m74386F(C1072a c1072a, String str, boolean z10) {
        if (!TextUtils.isEmpty(str) && str.equals(c1072a.f4693d)) {
            return 4;
        }
        String strM74395S = m74395S(str);
        String strM74395S2 = m74395S(c1072a.f4693d);
        if (strM74395S2 == null || strM74395S == null) {
            return (z10 && strM74395S2 == null) ? 1 : 0;
        }
        if (strM74395S2.startsWith(strM74395S) || strM74395S.startsWith(strM74395S2)) {
            return 3;
        }
        return C18643w0.m90407b1(strM74395S2, "-")[0].equals(C18643w0.m90407b1(strM74395S, "-")[0]) ? 2 : 0;
    }

    /* JADX INFO: renamed from: G */
    public static int m74387G(C17571l0 c17571l0, int i10, int i11, boolean z10) {
        int i12;
        int i13 = Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE && i11 != Integer.MAX_VALUE) {
            for (int i14 = 0; i14 < c17571l0.f89556a; i14++) {
                C1072a c1072aM85769a = c17571l0.m85769a(i14);
                int i15 = c1072aM85769a.f4711v;
                if (i15 > 0 && (i12 = c1072aM85769a.f4712w) > 0) {
                    Point pointM74365c = C14119d0.m74365c(z10, i10, i11, i15, i12);
                    int i16 = c1072aM85769a.f4711v;
                    int i17 = c1072aM85769a.f4712w;
                    int i18 = i16 * i17;
                    if (i16 >= ((int) (pointM74365c.x * 0.98f)) && i17 >= ((int) (pointM74365c.y * 0.98f)) && i18 < i13) {
                        i13 = i18;
                    }
                }
            }
        }
        return i13;
    }

    /* JADX INFO: renamed from: I */
    public static String m74388I(Context context) {
        CaptioningManager captioningManager;
        Locale locale;
        if (context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
            return null;
        }
        return C18643w0.m90398Y(locale);
    }

    /* JADX INFO: renamed from: J */
    public static int m74389J(int i10, int i11) {
        if (i10 == 0 || i10 != i11) {
            return Integer.bitCount(i10 & i11);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: K */
    public static int m74390K(String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
            case "video/dolby-vision":
                return 5;
            case "video/av01":
                return 4;
            case "video/hevc":
                return 3;
            case "video/avc":
                return 1;
            case "video/x-vnd.on2.vp9":
                return 2;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: M */
    public static boolean m74391M(C1072a c1072a) {
        String str = c1072a.f4704o;
        if (str == null) {
            return false;
        }
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
            case "audio/ac3":
            case "audio/ac4":
            case "audio/eac3":
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: N */
    public static boolean m74392N(C1072a c1072a) {
        String str = c1072a.f4704o;
        if (str == null) {
            return false;
        }
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
            case "audio/ac4":
            case "audio/iamf":
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: O */
    public static void m74393O(e eVar, AbstractC14115b0.a aVar, int[][][] iArr, C20523y3[] c20523y3Arr, InterfaceC14142y[] interfaceC14142yArr) {
        int i10 = -1;
        boolean z10 = false;
        int i11 = 0;
        for (int i12 = 0; i12 < aVar.m74357d(); i12++) {
            int iM74358e = aVar.m74358e(i12);
            InterfaceC14142y interfaceC14142y = interfaceC14142yArr[i12];
            if (iM74358e != 1 && interfaceC14142y != null) {
                return;
            }
            if (iM74358e == 1 && interfaceC14142y != null && interfaceC14142y.length() == 1) {
                if (m74396T(eVar, iArr[i12][aVar.m74359f(i12).m72398d(interfaceC14142y.mo72415h())][interfaceC14142y.mo74341b(0)], interfaceC14142y.mo72416k())) {
                    i11++;
                    i10 = i12;
                }
            }
        }
        if (i11 == 1) {
            int i13 = eVar.f89639u.f89650b ? 1 : 2;
            C20523y3 c20523y3 = c20523y3Arr[i10];
            if (c20523y3 != null && c20523y3.f101126b) {
                z10 = true;
            }
            c20523y3Arr[i10] = new C20523y3(i13, z10);
        }
    }

    /* JADX INFO: renamed from: P */
    public static void m74394P(AbstractC14115b0.a aVar, int[][][] iArr, C20523y3[] c20523y3Arr, InterfaceC14142y[] interfaceC14142yArr) {
        boolean z10;
        int i10 = -1;
        int i11 = -1;
        int i12 = 0;
        while (true) {
            if (i12 >= aVar.m74357d()) {
                z10 = true;
                break;
            }
            int iM74358e = aVar.m74358e(i12);
            InterfaceC14142y interfaceC14142y = interfaceC14142yArr[i12];
            if ((iM74358e == 1 || iM74358e == 2) && interfaceC14142y != null && m74397U(iArr[i12], aVar.m74359f(i12), interfaceC14142y)) {
                if (iM74358e == 1) {
                    if (i11 != -1) {
                        z10 = false;
                        break;
                    }
                    i11 = i12;
                } else {
                    if (i10 != -1) {
                        z10 = false;
                        break;
                    }
                    i10 = i12;
                }
            }
            i12++;
        }
        if (z10 && ((i11 == -1 || i10 == -1) ? false : true)) {
            C20523y3 c20523y3 = new C20523y3(0, true);
            c20523y3Arr[i11] = c20523y3;
            c20523y3Arr[i10] = c20523y3;
        }
    }

    /* JADX INFO: renamed from: S */
    public static String m74395S(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    /* JADX INFO: renamed from: T */
    public static boolean m74396T(e eVar, int i10, C1072a c1072a) {
        if (InterfaceC20518x3.m96831I(i10) == 0) {
            return false;
        }
        if (eVar.f89639u.f89651c && (InterfaceC20518x3.m96831I(i10) & 2048) == 0) {
            return false;
        }
        if (eVar.f89639u.f89650b) {
            boolean z10 = (c1072a.f4682J == 0 && c1072a.f4683K == 0) ? false : true;
            boolean z11 = (InterfaceC20518x3.m96831I(i10) & 1024) != 0;
            if (z10 && !z11) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: U */
    public static boolean m74397U(int[][] iArr, C13527j1 c13527j1, InterfaceC14142y interfaceC14142y) {
        if (interfaceC14142y == null) {
            return false;
        }
        int iM72398d = c13527j1.m72398d(interfaceC14142y.mo72415h());
        for (int i10 = 0; i10 < interfaceC14142y.length(); i10++) {
            if (InterfaceC20518x3.m96835m(iArr[iM72398d][interfaceC14142y.mo74341b(i10)]) != 32) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ List m74398p(final C14131n c14131n, final e eVar, boolean z10, int[] iArr, int i10, C17571l0 c17571l0, int[] iArr2) {
        c14131n.getClass();
        return b.m74424e(i10, c17571l0, eVar, iArr2, z10, new InterfaceC14893p() { // from class: h3.m
            @Override // p416jg.InterfaceC14893p
            public final boolean apply(Object obj) {
                return this.f77985a.m74410L((C1072a) obj, eVar);
            }
        }, iArr[i10]);
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ int m74402t(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    /* JADX INFO: renamed from: H */
    public e m74409H() {
        e eVar;
        synchronized (this.f77988d) {
            eVar = this.f77991g;
        }
        return eVar;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m74410L(C1072a c1072a, e eVar) {
        int i10;
        g gVar;
        g gVar2;
        if (!eVar.f78057z0) {
            return true;
        }
        Boolean bool = this.f77995k;
        if ((bool != null && bool.booleanValue()) || (i10 = c1072a.f4679G) == -1 || i10 <= 2) {
            return true;
        }
        if (!m74391M(c1072a) || (Build.VERSION.SDK_INT >= 32 && (gVar2 = this.f77993i) != null && gVar2.m74471d())) {
            return Build.VERSION.SDK_INT >= 32 && (gVar = this.f77993i) != null && gVar.m74471d() && this.f77993i.m74469b() && this.f77993i.m74470c() && this.f77993i.m74468a(this.f77994j, c1072a);
        }
        return true;
    }

    /* JADX INFO: renamed from: Q */
    public final void m74411Q() {
        boolean z10;
        g gVar;
        synchronized (this.f77988d) {
            try {
                z10 = this.f77991g.f78057z0 && Build.VERSION.SDK_INT >= 32 && (gVar = this.f77993i) != null && gVar.m74471d();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z10) {
            m74370e();
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m74412R(InterfaceC20513w3 interfaceC20513w3) {
        boolean z10;
        synchronized (this.f77988d) {
            z10 = this.f77991g.f78044D0;
        }
        if (z10) {
            m74371f(interfaceC20513w3);
        }
    }

    /* JADX INFO: renamed from: V */
    public InterfaceC14142y.a[] m74413V(AbstractC14115b0.a aVar, int[][][] iArr, int[] iArr2, e eVar) throws C20471p0 {
        String str;
        int iM74357d = aVar.m74357d();
        InterfaceC14142y.a[] aVarArr = new InterfaceC14142y.a[iM74357d];
        Pair<InterfaceC14142y.a, Integer> pairM74414W = m74414W(aVar, iArr, iArr2, eVar);
        if (pairM74414W != null) {
            aVarArr[((Integer) pairM74414W.second).intValue()] = (InterfaceC14142y.a) pairM74414W.first;
        }
        if (pairM74414W == null) {
            str = null;
        } else {
            Object obj = pairM74414W.first;
            str = ((InterfaceC14142y.a) obj).f78118a.m85769a(((InterfaceC14142y.a) obj).f78119b[0]).f4693d;
        }
        Pair<InterfaceC14142y.a, Integer> pairM74419b0 = m74419b0(aVar, iArr, iArr2, eVar, str);
        String str2 = str;
        Pair<InterfaceC14142y.a, Integer> pairM74415X = (eVar.f89614A || pairM74419b0 == null) ? m74415X(aVar, iArr, eVar) : null;
        if (pairM74415X != null) {
            aVarArr[((Integer) pairM74415X.second).intValue()] = (InterfaceC14142y.a) pairM74415X.first;
        } else if (pairM74419b0 != null) {
            aVarArr[((Integer) pairM74419b0.second).intValue()] = (InterfaceC14142y.a) pairM74419b0.first;
        }
        Pair<InterfaceC14142y.a, Integer> pairM74417Z = m74417Z(aVar, iArr, eVar, str2);
        if (pairM74417Z != null) {
            aVarArr[((Integer) pairM74417Z.second).intValue()] = (InterfaceC14142y.a) pairM74417Z.first;
        }
        for (int i10 = 0; i10 < iM74357d; i10++) {
            int iM74358e = aVar.m74358e(i10);
            if (iM74358e != 2 && iM74358e != 1 && iM74358e != 3 && iM74358e != 4) {
                aVarArr[i10] = m74416Y(iM74358e, aVar.m74359f(i10), iArr[i10], eVar);
            }
        }
        return aVarArr;
    }

    /* JADX INFO: renamed from: W */
    public Pair<InterfaceC14142y.a, Integer> m74414W(AbstractC14115b0.a aVar, int[][][] iArr, final int[] iArr2, final e eVar) throws C20471p0 {
        final boolean z10 = false;
        for (int i10 = 0; i10 < aVar.m74357d(); i10++) {
            if (2 == aVar.m74358e(i10) && aVar.m74359f(i10).f75720a > 0) {
                z10 = true;
                break;
            }
        }
        return m74418a0(1, aVar, iArr, new i.a() { // from class: h3.i
            @Override // p359h3.C14131n.i.a
            /* JADX INFO: renamed from: a */
            public final List mo74366a(int i11, C17571l0 c17571l0, int[] iArr3) {
                return C14131n.m74398p(this.f77978a, eVar, z10, iArr2, i11, c17571l0, iArr3);
            }
        }, new Comparator() { // from class: h3.j
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C14131n.b.m74423c((List) obj, (List) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: X */
    public Pair<InterfaceC14142y.a, Integer> m74415X(AbstractC14115b0.a aVar, int[][][] iArr, final e eVar) throws C20471p0 {
        if (eVar.f89639u.f89649a == 2) {
            return null;
        }
        return m74418a0(4, aVar, iArr, new i.a() { // from class: h3.e
            @Override // p359h3.C14131n.i.a
            /* JADX INFO: renamed from: a */
            public final List mo74366a(int i10, C17571l0 c17571l0, int[] iArr2) {
                return C14131n.c.m74431e(i10, c17571l0, eVar, iArr2);
            }
        }, new Comparator() { // from class: h3.f
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C14131n.c.m74430c((List) obj, (List) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: Y */
    public InterfaceC14142y.a m74416Y(int i10, C13527j1 c13527j1, int[][] iArr, e eVar) throws C20471p0 {
        if (eVar.f89639u.f89649a == 2) {
            return null;
        }
        int i11 = 0;
        C17571l0 c17571l0 = null;
        d dVar = null;
        for (int i12 = 0; i12 < c13527j1.f75720a; i12++) {
            C17571l0 c17571l0M72396b = c13527j1.m72396b(i12);
            int[] iArr2 = iArr[i12];
            for (int i13 = 0; i13 < c17571l0M72396b.f89556a; i13++) {
                if (InterfaceC20518x3.m96829D(iArr2[i13], eVar.f78041A0)) {
                    d dVar2 = new d(c17571l0M72396b.m85769a(i13), iArr2[i13]);
                    if (dVar == null || dVar2.compareTo(dVar) > 0) {
                        c17571l0 = c17571l0M72396b;
                        i11 = i13;
                        dVar = dVar2;
                    }
                }
            }
        }
        if (c17571l0 == null) {
            return null;
        }
        return new InterfaceC14142y.a(c17571l0, i11);
    }

    /* JADX INFO: renamed from: Z */
    public Pair<InterfaceC14142y.a, Integer> m74417Z(AbstractC14115b0.a aVar, int[][][] iArr, final e eVar, final String str) throws C20471p0 {
        if (eVar.f89639u.f89649a == 2) {
            return null;
        }
        final String strM74388I = eVar.f89642x ? m74388I(this.f77989e) : null;
        return m74418a0(3, aVar, iArr, new i.a() { // from class: h3.k
            @Override // p359h3.C14131n.i.a
            /* JADX INFO: renamed from: a */
            public final List mo74366a(int i10, C17571l0 c17571l0, int[] iArr2) {
                return C14131n.h.m74474e(i10, c17571l0, eVar, iArr2, str, strM74388I);
            }
        }, new Comparator() { // from class: h3.l
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C14131n.h.m74473c((List) obj, (List) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: a0 */
    public final <T extends i<T>> Pair<InterfaceC14142y.a, Integer> m74418a0(int i10, AbstractC14115b0.a aVar, int[][][] iArr, i.a<T> aVar2, Comparator<List<T>> comparator) {
        int i11;
        RandomAccess randomAccessM79720D;
        AbstractC14115b0.a aVar3 = aVar;
        ArrayList arrayList = new ArrayList();
        int iM74357d = aVar3.m74357d();
        int i12 = 0;
        while (i12 < iM74357d) {
            if (i10 == aVar3.m74358e(i12)) {
                C13527j1 c13527j1M74359f = aVar3.m74359f(i12);
                for (int i13 = 0; i13 < c13527j1M74359f.f75720a; i13++) {
                    C17571l0 c17571l0M72396b = c13527j1M74359f.m72396b(i13);
                    List<T> listMo74366a = aVar2.mo74366a(i12, c17571l0M72396b, iArr[i12][i13]);
                    boolean[] zArr = new boolean[c17571l0M72396b.f89556a];
                    int i14 = 0;
                    while (i14 < c17571l0M72396b.f89556a) {
                        T t10 = listMo74366a.get(i14);
                        int iMo74425a = t10.mo74425a();
                        if (zArr[i14] || iMo74425a == 0) {
                            i11 = iM74357d;
                        } else {
                            if (iMo74425a == 1) {
                                randomAccessM79720D = AbstractC15407z.m79720D(t10);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(t10);
                                int i15 = i14 + 1;
                                while (i15 < c17571l0M72396b.f89556a) {
                                    T t11 = listMo74366a.get(i15);
                                    int i16 = iM74357d;
                                    if (t11.mo74425a() == 2 && t10.mo74426b(t11)) {
                                        arrayList2.add(t11);
                                        zArr[i15] = true;
                                    }
                                    i15++;
                                    iM74357d = i16;
                                }
                                randomAccessM79720D = arrayList2;
                            }
                            i11 = iM74357d;
                            arrayList.add(randomAccessM79720D);
                        }
                        i14++;
                        iM74357d = i11;
                    }
                }
            }
            i12++;
            aVar3 = aVar;
            iM74357d = iM74357d;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i17 = 0; i17 < list.size(); i17++) {
            iArr2[i17] = ((i) list.get(i17)).f78098c;
        }
        i iVar = (i) list.get(0);
        return Pair.create(new InterfaceC14142y.a(iVar.f78097b, iArr2), Integer.valueOf(iVar.f78096a));
    }

    @Override // p359h3.AbstractC14121e0
    /* JADX INFO: renamed from: b */
    public InterfaceC20518x3.a mo74368b() {
        return this;
    }

    /* JADX INFO: renamed from: b0 */
    public Pair<InterfaceC14142y.a, Integer> m74419b0(AbstractC14115b0.a aVar, int[][][] iArr, final int[] iArr2, final e eVar, final String str) throws C20471p0 {
        Context context;
        final Point pointM90382Q = null;
        if (eVar.f89639u.f89649a == 2) {
            return null;
        }
        if (eVar.f89629k && (context = this.f77989e) != null) {
            pointM90382Q = C18643w0.m90382Q(context);
        }
        return m74418a0(2, aVar, iArr, new i.a() { // from class: h3.g
            @Override // p359h3.C14131n.i.a
            /* JADX INFO: renamed from: a */
            public final List mo74366a(int i10, C17571l0 c17571l0, int[] iArr3) {
                return C14131n.j.m74482h(i10, c17571l0, eVar, iArr3, str, iArr2[i10], pointM90382Q);
            }
        }, new Comparator() { // from class: h3.h
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C14131n.j.m74481g((List) obj, (List) obj2);
            }
        });
    }

    @Override // p745y2.InterfaceC20518x3.a
    /* JADX INFO: renamed from: c */
    public void mo74420c(InterfaceC20513w3 interfaceC20513w3) {
        m74412R(interfaceC20513w3);
    }

    /* JADX INFO: renamed from: c0 */
    public void m74421c0(C17575n0 c17575n0) {
        if (c17575n0 instanceof e) {
            m74422d0((e) c17575n0);
        }
        m74422d0(new e.a().m74465d0(c17575n0).mo74462F());
    }

    /* JADX INFO: renamed from: d0 */
    public final void m74422d0(e eVar) {
        boolean zEquals;
        C18598a.m90016e(eVar);
        synchronized (this.f77988d) {
            zEquals = this.f77991g.equals(eVar);
            this.f77991g = eVar;
        }
        if (zEquals) {
            return;
        }
        if (eVar.f78057z0 && this.f77989e == null) {
            C18642w.m90344i("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        m74370e();
    }

    @Override // p359h3.AbstractC14121e0
    /* JADX INFO: renamed from: g */
    public boolean mo74372g() {
        return true;
    }

    @Override // p359h3.AbstractC14121e0
    /* JADX INFO: renamed from: i */
    public void mo74373i() {
        g gVar;
        synchronized (this.f77988d) {
            try {
                Thread thread = this.f77992h;
                if (thread != null) {
                    C18598a.m90019h(thread == Thread.currentThread(), "DefaultTrackSelector is accessed on the wrong thread.");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (Build.VERSION.SDK_INT >= 32 && (gVar = this.f77993i) != null) {
            gVar.m74472e();
            this.f77993i = null;
        }
        super.mo74373i();
    }

    @Override // p359h3.AbstractC14121e0
    /* JADX INFO: renamed from: k */
    public void mo74374k(C17550b c17550b) {
        if (this.f77994j.equals(c17550b)) {
            return;
        }
        this.f77994j = c17550b;
        m74411Q();
    }

    @Override // p359h3.AbstractC14115b0
    /* JADX INFO: renamed from: o */
    public final Pair<C20523y3[], InterfaceC14142y[]> mo74353o(AbstractC14115b0.a aVar, int[][][] iArr, int[] iArr2, InterfaceC13505c0.b bVar, AbstractC17569k0 abstractC17569k0) throws C20471p0 {
        e eVar;
        Context context;
        synchronized (this.f77988d) {
            this.f77992h = Thread.currentThread();
            eVar = this.f77991g;
        }
        if (this.f77995k == null && (context = this.f77989e) != null) {
            this.f77995k = Boolean.valueOf(C18643w0.m90355C0(context));
        }
        if (eVar.f78057z0 && Build.VERSION.SDK_INT >= 32 && this.f77993i == null) {
            this.f77993i = new g(this.f77989e, this, this.f77995k);
        }
        int iM74357d = aVar.m74357d();
        InterfaceC14142y.a[] aVarArrM74413V = m74413V(aVar, iArr, iArr2, eVar);
        m74384D(aVar, eVar, aVarArrM74413V);
        m74383C(aVar, eVar, aVarArrM74413V);
        for (int i10 = 0; i10 < iM74357d; i10++) {
            int iM74358e = aVar.m74358e(i10);
            if (eVar.m74441g(i10) || eVar.f89618E.contains(Integer.valueOf(iM74358e))) {
                aVarArrM74413V[i10] = null;
            }
        }
        InterfaceC14142y[] interfaceC14142yArrMo74339a = this.f77990f.mo74339a(aVarArrM74413V, m74367a(), bVar, abstractC17569k0);
        C20523y3[] c20523y3Arr = new C20523y3[iM74357d];
        for (int i11 = 0; i11 < iM74357d; i11++) {
            c20523y3Arr[i11] = (eVar.m74441g(i11) || eVar.f89618E.contains(Integer.valueOf(aVar.m74358e(i11))) || (aVar.m74358e(i11) != -2 && interfaceC14142yArrMo74339a[i11] == null)) ? null : C20523y3.f101124c;
        }
        if (eVar.f78042B0) {
            m74394P(aVar, iArr, c20523y3Arr, interfaceC14142yArrMo74339a);
        }
        if (eVar.f89639u.f89649a != 0) {
            m74393O(eVar, aVar, iArr, c20523y3Arr, interfaceC14142yArrMo74339a);
        }
        return Pair.create(c20523y3Arr, interfaceC14142yArrMo74339a);
    }

    public C14131n(Context context, InterfaceC14142y.b bVar) {
        this(context, e.f78020G0, bVar);
    }

    public C14131n(Context context, C17575n0 c17575n0, InterfaceC14142y.b bVar) {
        this(c17575n0, bVar, context);
    }

    public C14131n(Context context) {
        this(context, new C14112a.b());
    }

    /* JADX INFO: renamed from: h3.n$e */
    public static final class e extends C17575n0 {

        /* JADX INFO: renamed from: G0 */
        public static final e f78020G0;

        /* JADX INFO: renamed from: H0 */
        @Deprecated
        public static final e f78021H0;

        /* JADX INFO: renamed from: I0 */
        public static final String f78022I0;

        /* JADX INFO: renamed from: J0 */
        public static final String f78023J0;

        /* JADX INFO: renamed from: K0 */
        public static final String f78024K0;

        /* JADX INFO: renamed from: L0 */
        public static final String f78025L0;

        /* JADX INFO: renamed from: M0 */
        public static final String f78026M0;

        /* JADX INFO: renamed from: N0 */
        public static final String f78027N0;

        /* JADX INFO: renamed from: O0 */
        public static final String f78028O0;

        /* JADX INFO: renamed from: P0 */
        public static final String f78029P0;

        /* JADX INFO: renamed from: Q0 */
        public static final String f78030Q0;

        /* JADX INFO: renamed from: R0 */
        public static final String f78031R0;

        /* JADX INFO: renamed from: S0 */
        public static final String f78032S0;

        /* JADX INFO: renamed from: T0 */
        public static final String f78033T0;

        /* JADX INFO: renamed from: U0 */
        public static final String f78034U0;

        /* JADX INFO: renamed from: V0 */
        public static final String f78035V0;

        /* JADX INFO: renamed from: W0 */
        public static final String f78036W0;

        /* JADX INFO: renamed from: X0 */
        public static final String f78037X0;

        /* JADX INFO: renamed from: Y0 */
        public static final String f78038Y0;

        /* JADX INFO: renamed from: Z0 */
        public static final String f78039Z0;

        /* JADX INFO: renamed from: a1 */
        public static final String f78040a1;

        /* JADX INFO: renamed from: A0 */
        public final boolean f78041A0;

        /* JADX INFO: renamed from: B0 */
        public final boolean f78042B0;

        /* JADX INFO: renamed from: C0 */
        public final boolean f78043C0;

        /* JADX INFO: renamed from: D0 */
        public final boolean f78044D0;

        /* JADX INFO: renamed from: E0 */
        public final SparseArray<Map<C13527j1, f>> f78045E0;

        /* JADX INFO: renamed from: F0 */
        public final SparseBooleanArray f78046F0;

        /* JADX INFO: renamed from: p0 */
        public final boolean f78047p0;

        /* JADX INFO: renamed from: q0 */
        public final boolean f78048q0;

        /* JADX INFO: renamed from: r0 */
        public final boolean f78049r0;

        /* JADX INFO: renamed from: s0 */
        public final boolean f78050s0;

        /* JADX INFO: renamed from: t0 */
        public final boolean f78051t0;

        /* JADX INFO: renamed from: u0 */
        public final boolean f78052u0;

        /* JADX INFO: renamed from: v0 */
        public final boolean f78053v0;

        /* JADX INFO: renamed from: w0 */
        public final boolean f78054w0;

        /* JADX INFO: renamed from: x0 */
        public final boolean f78055x0;

        /* JADX INFO: renamed from: y0 */
        public final boolean f78056y0;

        /* JADX INFO: renamed from: z0 */
        public final boolean f78057z0;

        static {
            e eVarMo74462F = new a().mo74462F();
            f78020G0 = eVarMo74462F;
            f78021H0 = eVarMo74462F;
            f78022I0 = C18643w0.m90449t0(1000);
            f78023J0 = C18643w0.m90449t0(1001);
            f78024K0 = C18643w0.m90449t0(1002);
            f78025L0 = C18643w0.m90449t0(1003);
            f78026M0 = C18643w0.m90449t0(1004);
            f78027N0 = C18643w0.m90449t0(1005);
            f78028O0 = C18643w0.m90449t0(1006);
            f78029P0 = C18643w0.m90449t0(1007);
            f78030Q0 = C18643w0.m90449t0(1008);
            f78031R0 = C18643w0.m90449t0(1009);
            f78032S0 = C18643w0.m90449t0(1010);
            f78033T0 = C18643w0.m90449t0(1011);
            f78034U0 = C18643w0.m90449t0(ARPMessageType.MSG_TYPE_MUSIC_RESET);
            f78035V0 = C18643w0.m90449t0(ARPMessageType.MSG_TYPE_MUSIC_RESET_RES);
            f78036W0 = C18643w0.m90449t0(1014);
            f78037X0 = C18643w0.m90449t0(1015);
            f78038Y0 = C18643w0.m90449t0(1016);
            f78039Z0 = C18643w0.m90449t0(1017);
            f78040a1 = C18643w0.m90449t0(1018);
        }

        public e(a aVar) {
            super(aVar);
            this.f78047p0 = aVar.f78058F;
            this.f78048q0 = aVar.f78059G;
            this.f78049r0 = aVar.f78060H;
            this.f78050s0 = aVar.f78061I;
            this.f78051t0 = aVar.f78062J;
            this.f78052u0 = aVar.f78063K;
            this.f78053v0 = aVar.f78064L;
            this.f78054w0 = aVar.f78065M;
            this.f78055x0 = aVar.f78066N;
            this.f78056y0 = aVar.f78067O;
            this.f78057z0 = aVar.f78068P;
            this.f78041A0 = aVar.f78069Q;
            this.f78042B0 = aVar.f78070R;
            this.f78043C0 = aVar.f78071S;
            this.f78044D0 = aVar.f78072T;
            this.f78045E0 = aVar.f78073U;
            this.f78046F0 = aVar.f78074V;
        }

        /* JADX INFO: renamed from: c */
        public static boolean m74437c(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i10 = 0; i10 < size; i10++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i10)) < 0) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: d */
        public static boolean m74438d(SparseArray<Map<C13527j1, f>> sparseArray, SparseArray<Map<C13527j1, f>> sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i10 = 0; i10 < size; i10++) {
                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i10));
                if (iIndexOfKey < 0 || !m74439e(sparseArray.valueAt(i10), sparseArray2.valueAt(iIndexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: e */
        public static boolean m74439e(Map<C13527j1, f> map, Map<C13527j1, f> map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry<C13527j1, f> entry : map.entrySet()) {
                C13527j1 key = entry.getKey();
                if (!map2.containsKey(key) || !Objects.equals(entry.getValue(), map2.get(key))) {
                    return false;
                }
            }
            return true;
        }

        @Override // p567q2.C17575n0
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (super.equals(eVar) && this.f78047p0 == eVar.f78047p0 && this.f78048q0 == eVar.f78048q0 && this.f78049r0 == eVar.f78049r0 && this.f78050s0 == eVar.f78050s0 && this.f78051t0 == eVar.f78051t0 && this.f78052u0 == eVar.f78052u0 && this.f78053v0 == eVar.f78053v0 && this.f78054w0 == eVar.f78054w0 && this.f78055x0 == eVar.f78055x0 && this.f78056y0 == eVar.f78056y0 && this.f78057z0 == eVar.f78057z0 && this.f78041A0 == eVar.f78041A0 && this.f78042B0 == eVar.f78042B0 && this.f78043C0 == eVar.f78043C0 && this.f78044D0 == eVar.f78044D0 && m74437c(this.f78046F0, eVar.f78046F0) && m74438d(this.f78045E0, eVar.f78045E0)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: f */
        public a m74440f() {
            return new a();
        }

        /* JADX INFO: renamed from: g */
        public boolean m74441g(int i10) {
            return this.f78046F0.get(i10);
        }

        @Deprecated
        /* JADX INFO: renamed from: h */
        public f m74442h(int i10, C13527j1 c13527j1) {
            Map<C13527j1, f> map = this.f78045E0.get(i10);
            if (map != null) {
                return map.get(c13527j1);
            }
            return null;
        }

        @Override // p567q2.C17575n0
        public int hashCode() {
            return ((((((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.f78047p0 ? 1 : 0)) * 31) + (this.f78048q0 ? 1 : 0)) * 31) + (this.f78049r0 ? 1 : 0)) * 31) + (this.f78050s0 ? 1 : 0)) * 31) + (this.f78051t0 ? 1 : 0)) * 31) + (this.f78052u0 ? 1 : 0)) * 31) + (this.f78053v0 ? 1 : 0)) * 31) + (this.f78054w0 ? 1 : 0)) * 31) + (this.f78055x0 ? 1 : 0)) * 31) + (this.f78056y0 ? 1 : 0)) * 31) + (this.f78057z0 ? 1 : 0)) * 31) + (this.f78041A0 ? 1 : 0)) * 31) + (this.f78042B0 ? 1 : 0)) * 31) + (this.f78043C0 ? 1 : 0)) * 31) + (this.f78044D0 ? 1 : 0);
        }

        @Deprecated
        /* JADX INFO: renamed from: i */
        public boolean m74443i(int i10, C13527j1 c13527j1) {
            Map<C13527j1, f> map = this.f78045E0.get(i10);
            return map != null && map.containsKey(c13527j1);
        }

        /* JADX INFO: renamed from: h3.n$e$a */
        public static final class a extends C17575n0.c {

            /* JADX INFO: renamed from: F */
            public boolean f78058F;

            /* JADX INFO: renamed from: G */
            public boolean f78059G;

            /* JADX INFO: renamed from: H */
            public boolean f78060H;

            /* JADX INFO: renamed from: I */
            public boolean f78061I;

            /* JADX INFO: renamed from: J */
            public boolean f78062J;

            /* JADX INFO: renamed from: K */
            public boolean f78063K;

            /* JADX INFO: renamed from: L */
            public boolean f78064L;

            /* JADX INFO: renamed from: M */
            public boolean f78065M;

            /* JADX INFO: renamed from: N */
            public boolean f78066N;

            /* JADX INFO: renamed from: O */
            public boolean f78067O;

            /* JADX INFO: renamed from: P */
            public boolean f78068P;

            /* JADX INFO: renamed from: Q */
            public boolean f78069Q;

            /* JADX INFO: renamed from: R */
            public boolean f78070R;

            /* JADX INFO: renamed from: S */
            public boolean f78071S;

            /* JADX INFO: renamed from: T */
            public boolean f78072T;

            /* JADX INFO: renamed from: U */
            public final SparseArray<Map<C13527j1, f>> f78073U;

            /* JADX INFO: renamed from: V */
            public final SparseBooleanArray f78074V;

            public a(e eVar) {
                super(eVar);
                this.f78058F = eVar.f78047p0;
                this.f78059G = eVar.f78048q0;
                this.f78060H = eVar.f78049r0;
                this.f78061I = eVar.f78050s0;
                this.f78062J = eVar.f78051t0;
                this.f78063K = eVar.f78052u0;
                this.f78064L = eVar.f78053v0;
                this.f78065M = eVar.f78054w0;
                this.f78066N = eVar.f78055x0;
                this.f78067O = eVar.f78056y0;
                this.f78068P = eVar.f78057z0;
                this.f78069Q = eVar.f78041A0;
                this.f78070R = eVar.f78042B0;
                this.f78071S = eVar.f78043C0;
                this.f78072T = eVar.f78044D0;
                this.f78073U = m74461b0(eVar.f78045E0);
                this.f78074V = eVar.f78046F0.clone();
            }

            /* JADX INFO: renamed from: b0 */
            public static SparseArray<Map<C13527j1, f>> m74461b0(SparseArray<Map<C13527j1, f>> sparseArray) {
                SparseArray<Map<C13527j1, f>> sparseArray2 = new SparseArray<>();
                for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                    sparseArray2.put(sparseArray.keyAt(i10), new HashMap(sparseArray.valueAt(i10)));
                }
                return sparseArray2;
            }

            @Override // p567q2.C17575n0.c
            /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
            public e mo74462F() {
                return new e(this);
            }

            /* JADX INFO: renamed from: c0 */
            public final void m74464c0() {
                this.f78058F = true;
                this.f78059G = false;
                this.f78060H = true;
                this.f78061I = false;
                this.f78062J = true;
                this.f78063K = false;
                this.f78064L = false;
                this.f78065M = false;
                this.f78066N = false;
                this.f78067O = true;
                this.f78068P = true;
                this.f78069Q = true;
                this.f78070R = false;
                this.f78071S = true;
                this.f78072T = false;
            }

            /* JADX INFO: renamed from: d0 */
            public a m74465d0(C17575n0 c17575n0) {
                super.m85817H(c17575n0);
                return this;
            }

            /* JADX INFO: renamed from: e0 */
            public a m74466e0(boolean z10) {
                this.f78068P = z10;
                return this;
            }

            /* JADX INFO: renamed from: f0 */
            public a m74467f0(boolean z10) {
                super.m85818I(z10);
                return this;
            }

            public a() {
                this.f78073U = new SparseArray<>();
                this.f78074V = new SparseBooleanArray();
                m74464c0();
            }

            @Deprecated
            public a(Context context) {
                this();
            }
        }
    }
}
