package p516oe;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.AbstractC8627e;
import com.google.android.gms.common.api.AbstractC8628f;
import com.google.android.gms.common.api.C8623a;
import com.google.android.gms.common.api.C8623a.d;
import com.google.android.gms.common.api.C8636m;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.C8688j;
import com.google.android.gms.common.internal.C8690k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import p306ef.C13351j;
import p490n6.C16412h0;
import p578qe.C17660e;
import p743y0.C20363a;
import se.C18463b;

/* JADX INFO: renamed from: oe.a0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C16775a0<O extends C8623a.d> implements AbstractC8628f.a, AbstractC8628f.b {

    /* JADX INFO: renamed from: b */
    public final C8623a.f f87072b;

    /* JADX INFO: renamed from: c */
    public final C16777b<O> f87073c;

    /* JADX INFO: renamed from: d */
    public final C16816q f87074d;

    /* JADX INFO: renamed from: g */
    public final int f87077g;

    /* JADX INFO: renamed from: h */
    public final BinderC16817q0 f87078h;

    /* JADX INFO: renamed from: i */
    public boolean f87079i;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C16786e f87083m;

    /* JADX INFO: renamed from: a */
    public final Queue<AbstractC16831x0> f87071a = new LinkedList();

    /* JADX INFO: renamed from: e */
    public final Set<C16833y0> f87075e = new HashSet();

    /* JADX INFO: renamed from: f */
    public final Map<C16798i<?>, C16809m0> f87076f = new HashMap();

    /* JADX INFO: renamed from: j */
    public final List<C16781c0> f87080j = new ArrayList();

    /* JADX INFO: renamed from: k */
    public ConnectionResult f87081k = null;

    /* JADX INFO: renamed from: l */
    public int f87082l = 0;

    public C16775a0(C16786e c16786e, AbstractC8627e<O> abstractC8627e) {
        this.f87083m = c16786e;
        C8623a.f fVarM45625i = abstractC8627e.m45625i(c16786e.f87124p.getLooper(), this);
        this.f87072b = fVarM45625i;
        this.f87073c = abstractC8627e.m45622f();
        this.f87074d = new C16816q();
        this.f87077g = abstractC8627e.m45624h();
        if (fVarM45625i.mo45609d()) {
            this.f87078h = abstractC8627e.m45626j(c16786e.f87115g, c16786e.f87124p);
        } else {
            this.f87078h = null;
        }
    }

    /* JADX INFO: renamed from: y */
    public static /* bridge */ /* synthetic */ void m83967y(C16775a0 c16775a0, C16781c0 c16781c0) {
        if (c16775a0.f87080j.contains(c16781c0) && !c16775a0.f87079i) {
            if (c16775a0.f87072b.isConnected()) {
                c16775a0.m83988f();
            } else {
                c16775a0.m83970B();
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public static /* bridge */ /* synthetic */ void m83968z(C16775a0 c16775a0, C16781c0 c16781c0) {
        Feature[] featureArrMo84084g;
        if (c16775a0.f87080j.remove(c16781c0)) {
            c16775a0.f87083m.f87124p.removeMessages(15, c16781c0);
            c16775a0.f87083m.f87124p.removeMessages(16, c16781c0);
            Feature feature = c16781c0.f87098b;
            ArrayList arrayList = new ArrayList(c16775a0.f87071a.size());
            for (AbstractC16831x0 abstractC16831x0 : c16775a0.f87071a) {
                if ((abstractC16831x0 instanceof AbstractC16799i0) && (featureArrMo84084g = ((AbstractC16799i0) abstractC16831x0).mo84084g(c16775a0)) != null && C18463b.m89616b(featureArrMo84084g, feature)) {
                    arrayList.add(abstractC16831x0);
                }
            }
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                AbstractC16831x0 abstractC16831x1 = (AbstractC16831x0) arrayList.get(i10);
                c16775a0.f87071a.remove(abstractC16831x1);
                abstractC16831x1.mo84129b(new C8636m(feature));
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m83969A() {
        C8690k.m45792d(this.f87083m.f87124p);
        this.f87081k = null;
    }

    /* JADX INFO: renamed from: B */
    public final void m83970B() {
        C8690k.m45792d(this.f87083m.f87124p);
        if (this.f87072b.isConnected() || this.f87072b.isConnecting()) {
            return;
        }
        try {
            C16786e c16786e = this.f87083m;
            int iM45685b = c16786e.f87117i.m45685b(c16786e.f87115g, this.f87072b);
            if (iM45685b == 0) {
                C16786e c16786e2 = this.f87083m;
                C8623a.f fVar = this.f87072b;
                C16787e0 c16787e0 = new C16787e0(c16786e2, fVar, this.f87073c);
                if (fVar.mo45609d()) {
                    ((BinderC16817q0) C8690k.m45797i(this.f87078h)).m84121o2(c16787e0);
                }
                try {
                    this.f87072b.m45607b(c16787e0);
                    return;
                } catch (SecurityException e10) {
                    m83973E(new ConnectionResult(10), e10);
                    return;
                }
            }
            ConnectionResult connectionResult = new ConnectionResult(iM45685b, null);
            String name = this.f87072b.getClass().getName();
            String string = connectionResult.toString();
            StringBuilder sb2 = new StringBuilder(name.length() + 35 + string.length());
            sb2.append("The service for ");
            sb2.append(name);
            sb2.append(" is not available: ");
            sb2.append(string);
            Log.w("GoogleApiManager", sb2.toString());
            m83973E(connectionResult, null);
        } catch (IllegalStateException e11) {
            m83973E(new ConnectionResult(10), e11);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m83971C(AbstractC16831x0 abstractC16831x0) {
        C8690k.m45792d(this.f87083m.f87124p);
        if (this.f87072b.isConnected()) {
            if (m83994l(abstractC16831x0)) {
                m83991i();
                return;
            } else {
                this.f87071a.add(abstractC16831x0);
                return;
            }
        }
        this.f87071a.add(abstractC16831x0);
        ConnectionResult connectionResult = this.f87081k;
        if (connectionResult == null || !connectionResult.hasResolution()) {
            m83970B();
        } else {
            m83973E(this.f87081k, null);
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m83972D() {
        this.f87082l++;
    }

    /* JADX INFO: renamed from: E */
    public final void m83973E(ConnectionResult connectionResult, Exception exc) {
        C8690k.m45792d(this.f87083m.f87124p);
        BinderC16817q0 binderC16817q0 = this.f87078h;
        if (binderC16817q0 != null) {
            binderC16817q0.m84122v3();
        }
        m83969A();
        this.f87083m.f87117i.m45686c();
        m83985c(connectionResult);
        if ((this.f87072b instanceof C17660e) && connectionResult.getErrorCode() != 24) {
            this.f87083m.f87112d = true;
            C16786e c16786e = this.f87083m;
            c16786e.f87124p.sendMessageDelayed(c16786e.f87124p.obtainMessage(19), 300000L);
        }
        if (connectionResult.getErrorCode() == 4) {
            m83986d(C16786e.f87106s);
            return;
        }
        if (this.f87071a.isEmpty()) {
            this.f87081k = connectionResult;
            return;
        }
        C16786e c16786e2 = this.f87083m;
        if (exc != null) {
            C8690k.m45792d(c16786e2.f87124p);
            m83987e(null, exc, false);
            return;
        }
        boolean z10 = c16786e2.f87125q;
        C16777b<O> c16777b = this.f87073c;
        if (!z10) {
            m83986d(C16786e.m84032h(c16777b, connectionResult));
            return;
        }
        m83987e(C16786e.m84032h(c16777b, connectionResult), null, true);
        if (this.f87071a.isEmpty() || m83995m(connectionResult) || this.f87083m.m84053g(connectionResult, this.f87077g)) {
            return;
        }
        if (connectionResult.getErrorCode() == 18) {
            this.f87079i = true;
        }
        if (!this.f87079i) {
            m83986d(C16786e.m84032h(this.f87073c, connectionResult));
        } else {
            C16786e c16786e3 = this.f87083m;
            c16786e3.f87124p.sendMessageDelayed(Message.obtain(c16786e3.f87124p, 9, this.f87073c), this.f87083m.f87109a);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m83974F(ConnectionResult connectionResult) {
        C8690k.m45792d(this.f87083m.f87124p);
        C8623a.f fVar = this.f87072b;
        String name = fVar.getClass().getName();
        String strValueOf = String.valueOf(connectionResult);
        StringBuilder sb2 = new StringBuilder(name.length() + 25 + strValueOf.length());
        sb2.append("onSignInFailed for ");
        sb2.append(name);
        sb2.append(" with ");
        sb2.append(strValueOf);
        fVar.disconnect(sb2.toString());
        m83973E(connectionResult, null);
    }

    /* JADX INFO: renamed from: G */
    public final void m83975G(C16833y0 c16833y0) {
        C8690k.m45792d(this.f87083m.f87124p);
        this.f87075e.add(c16833y0);
    }

    /* JADX INFO: renamed from: H */
    public final void m83976H() {
        C8690k.m45792d(this.f87083m.f87124p);
        if (this.f87079i) {
            m83970B();
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m83977I() {
        C8690k.m45792d(this.f87083m.f87124p);
        m83986d(C16786e.f87105r);
        this.f87074d.m84116d();
        for (C16798i c16798i : (C16798i[]) this.f87076f.keySet().toArray(new C16798i[0])) {
            m83971C(new C16829w0(c16798i, new C13351j()));
        }
        m83985c(new ConnectionResult(4));
        if (this.f87072b.isConnected()) {
            this.f87072b.m45612g(new C16834z(this));
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m83978J() {
        C8690k.m45792d(this.f87083m.f87124p);
        if (this.f87079i) {
            m83993k();
            C16786e c16786e = this.f87083m;
            m83986d(c16786e.f87116h.mo45648g(c16786e.f87115g) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
            this.f87072b.disconnect("Timing out connection while resuming.");
        }
    }

    /* JADX INFO: renamed from: L */
    public final boolean m83979L() {
        return this.f87072b.isConnected();
    }

    /* JADX INFO: renamed from: M */
    public final boolean m83980M() {
        return this.f87072b.mo45609d();
    }

    @Override // p516oe.InterfaceC16783d
    /* JADX INFO: renamed from: P */
    public final void mo83981P(Bundle bundle) {
        if (Looper.myLooper() == this.f87083m.f87124p.getLooper()) {
            m83989g();
        } else {
            this.f87083m.f87124p.post(new RunnableC16828w(this));
        }
    }

    @Override // p516oe.InterfaceC16783d
    /* JADX INFO: renamed from: X */
    public final void mo83982X(int i10) {
        if (Looper.myLooper() == this.f87083m.f87124p.getLooper()) {
            m83990h(i10);
        } else {
            this.f87083m.f87124p.post(new RunnableC16830x(this, i10));
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m83983a() {
        return m83996n(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final Feature m83984b(Feature[] featureArr) {
        if (featureArr != null && featureArr.length != 0) {
            Feature[] featureArrM45614j = this.f87072b.m45614j();
            if (featureArrM45614j == null) {
                featureArrM45614j = new Feature[0];
            }
            C20363a c20363a = new C20363a(featureArrM45614j.length);
            for (Feature feature : featureArrM45614j) {
                c20363a.put(feature.getName(), Long.valueOf(feature.getVersion()));
            }
            for (Feature feature2 : featureArr) {
                Long l10 = (Long) c20363a.get(feature2.getName());
                if (l10 == null || l10.longValue() < feature2.getVersion()) {
                    return feature2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m83985c(ConnectionResult connectionResult) {
        Iterator<C16833y0> it = this.f87075e.iterator();
        while (it.hasNext()) {
            it.next().m84135b(this.f87073c, connectionResult, C8688j.m45785a(connectionResult, ConnectionResult.RESULT_SUCCESS) ? this.f87072b.m45606a() : null);
        }
        this.f87075e.clear();
    }

    /* JADX INFO: renamed from: d */
    public final void m83986d(Status status) {
        C8690k.m45792d(this.f87083m.f87124p);
        m83987e(status, null, false);
    }

    /* JADX INFO: renamed from: e */
    public final void m83987e(Status status, Exception exc, boolean z10) {
        C8690k.m45792d(this.f87083m.f87124p);
        if ((status == null) == (exc == null)) {
            C16412h0.m82600a("Status XOR exception should be null");
            return;
        }
        Iterator<AbstractC16831x0> it = this.f87071a.iterator();
        while (it.hasNext()) {
            AbstractC16831x0 next = it.next();
            if (!z10 || next.f87201a == 2) {
                if (status != null) {
                    next.mo84128a(status);
                } else {
                    next.mo84129b(exc);
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m83988f() {
        ArrayList arrayList = new ArrayList(this.f87071a);
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC16831x0 abstractC16831x0 = (AbstractC16831x0) arrayList.get(i10);
            if (!this.f87072b.isConnected()) {
                return;
            }
            if (m83994l(abstractC16831x0)) {
                this.f87071a.remove(abstractC16831x0);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m83989g() {
        m83969A();
        m83985c(ConnectionResult.RESULT_SUCCESS);
        m83993k();
        Iterator<C16809m0> it = this.f87076f.values().iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw null;
        }
        m83988f();
        m83991i();
    }

    /* JADX INFO: renamed from: h */
    public final void m83990h(int i10) {
        m83969A();
        this.f87079i = true;
        this.f87074d.m84115c(i10, this.f87072b.m45615k());
        C16786e c16786e = this.f87083m;
        c16786e.f87124p.sendMessageDelayed(Message.obtain(c16786e.f87124p, 9, this.f87073c), this.f87083m.f87109a);
        C16786e c16786e2 = this.f87083m;
        c16786e2.f87124p.sendMessageDelayed(Message.obtain(c16786e2.f87124p, 11, this.f87073c), this.f87083m.f87110b);
        this.f87083m.f87117i.m45686c();
        Iterator<C16809m0> it = this.f87076f.values().iterator();
        while (it.hasNext()) {
            it.next().f87162a.run();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m83991i() {
        this.f87083m.f87124p.removeMessages(12, this.f87073c);
        C16786e c16786e = this.f87083m;
        c16786e.f87124p.sendMessageDelayed(c16786e.f87124p.obtainMessage(12, this.f87073c), this.f87083m.f87111c);
    }

    /* JADX INFO: renamed from: j */
    public final void m83992j(AbstractC16831x0 abstractC16831x0) {
        abstractC16831x0.mo84132d(this.f87074d, m83980M());
        try {
            abstractC16831x0.mo84130c(this);
        } catch (DeadObjectException unused) {
            mo83982X(1);
            this.f87072b.disconnect("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m83993k() {
        if (this.f87079i) {
            this.f87083m.f87124p.removeMessages(11, this.f87073c);
            this.f87083m.f87124p.removeMessages(9, this.f87073c);
            this.f87079i = false;
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m83994l(AbstractC16831x0 abstractC16831x0) {
        if (!(abstractC16831x0 instanceof AbstractC16799i0)) {
            m83992j(abstractC16831x0);
            return true;
        }
        AbstractC16799i0 abstractC16799i0 = (AbstractC16799i0) abstractC16831x0;
        Feature featureM83984b = m83984b(abstractC16799i0.mo84084g(this));
        if (featureM83984b == null) {
            m83992j(abstractC16831x0);
            return true;
        }
        String name = this.f87072b.getClass().getName();
        String name2 = featureM83984b.getName();
        long version = featureM83984b.getVersion();
        StringBuilder sb2 = new StringBuilder(name.length() + 77 + String.valueOf(name2).length());
        sb2.append(name);
        sb2.append(" could not execute call because it requires feature (");
        sb2.append(name2);
        sb2.append(", ");
        sb2.append(version);
        sb2.append(").");
        Log.w("GoogleApiManager", sb2.toString());
        if (!this.f87083m.f87125q || !abstractC16799i0.mo84083f(this)) {
            abstractC16799i0.mo84129b(new C8636m(featureM83984b));
            return true;
        }
        C16781c0 c16781c0 = new C16781c0(this.f87073c, featureM83984b, null);
        int iIndexOf = this.f87080j.indexOf(c16781c0);
        List<C16781c0> list = this.f87080j;
        if (iIndexOf >= 0) {
            C16781c0 c16781c1 = list.get(iIndexOf);
            this.f87083m.f87124p.removeMessages(15, c16781c1);
            C16786e c16786e = this.f87083m;
            c16786e.f87124p.sendMessageDelayed(Message.obtain(c16786e.f87124p, 15, c16781c1), this.f87083m.f87109a);
            return false;
        }
        list.add(c16781c0);
        C16786e c16786e2 = this.f87083m;
        c16786e2.f87124p.sendMessageDelayed(Message.obtain(c16786e2.f87124p, 15, c16781c0), this.f87083m.f87109a);
        C16786e c16786e3 = this.f87083m;
        c16786e3.f87124p.sendMessageDelayed(Message.obtain(c16786e3.f87124p, 16, c16781c0), this.f87083m.f87110b);
        ConnectionResult connectionResult = new ConnectionResult(2, null);
        if (m83995m(connectionResult)) {
            return false;
        }
        this.f87083m.m84053g(connectionResult, this.f87077g);
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m83995m(ConnectionResult connectionResult) {
        synchronized (C16786e.f87107t) {
            try {
                C16786e c16786e = this.f87083m;
                if (c16786e.f87121m == null || !c16786e.f87122n.contains(this.f87073c)) {
                    return false;
                }
                this.f87083m.f87121m.m84027s(connectionResult, this.f87077g);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final boolean m83996n(boolean z10) {
        C8690k.m45792d(this.f87083m.f87124p);
        if (!this.f87072b.isConnected() || this.f87076f.size() != 0) {
            return false;
        }
        if (!this.f87074d.m84117e()) {
            this.f87072b.disconnect("Timing out service connection.");
            return true;
        }
        if (z10) {
            m83991i();
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final int m83997o() {
        return this.f87077g;
    }

    /* JADX INFO: renamed from: p */
    public final int m83998p() {
        return this.f87082l;
    }

    /* JADX INFO: renamed from: q */
    public final ConnectionResult m83999q() {
        C8690k.m45792d(this.f87083m.f87124p);
        return this.f87081k;
    }

    /* JADX INFO: renamed from: s */
    public final C8623a.f m84000s() {
        return this.f87072b;
    }

    /* JADX INFO: renamed from: u */
    public final Map<C16798i<?>, C16809m0> m84001u() {
        return this.f87076f;
    }

    @Override // p516oe.InterfaceC16804k
    /* JADX INFO: renamed from: z0 */
    public final void mo84002z0(ConnectionResult connectionResult) {
        m83973E(connectionResult, null);
    }
}
