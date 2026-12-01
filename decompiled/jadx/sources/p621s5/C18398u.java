package p621s5;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: s5.u */
/* JADX INFO: loaded from: classes.dex */
public class C18398u extends AbstractC18382j {

    /* JADX INFO: renamed from: R */
    public int f93920R;

    /* JADX INFO: renamed from: P */
    public ArrayList<AbstractC18382j> f93918P = new ArrayList<>();

    /* JADX INFO: renamed from: Q */
    public boolean f93919Q = true;

    /* JADX INFO: renamed from: S */
    public boolean f93921S = false;

    /* JADX INFO: renamed from: T */
    public int f93922T = 0;

    /* JADX INFO: renamed from: s5.u$a */
    public class a extends C18394q {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC18382j f93923a;

        public a(AbstractC18382j abstractC18382j) {
            this.f93923a = abstractC18382j;
        }

        @Override // p621s5.C18394q, p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: k */
        public void mo89178k(AbstractC18382j abstractC18382j) {
            this.f93923a.mo89249e0();
            abstractC18382j.mo89243a0(this);
        }
    }

    /* JADX INFO: renamed from: s5.u$b */
    public class b extends C18394q {
        public b() {
        }

        @Override // p621s5.C18394q, p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: b */
        public void mo89176b(AbstractC18382j abstractC18382j) {
            C18398u.this.f93918P.remove(abstractC18382j);
            if (C18398u.this.mo89230K()) {
                return;
            }
            C18398u.this.m89239V(AbstractC18382j.i.f93886c, false);
            C18398u c18398u = C18398u.this;
            c18398u.f93829B = true;
            c18398u.m89239V(AbstractC18382j.i.f93885b, false);
        }
    }

    /* JADX INFO: renamed from: s5.u$c */
    public static class c extends C18394q {

        /* JADX INFO: renamed from: a */
        public C18398u f93926a;

        public c(C18398u c18398u) {
            this.f93926a = c18398u;
        }

        @Override // p621s5.C18394q, p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: f */
        public void mo89177f(AbstractC18382j abstractC18382j) {
            C18398u c18398u = this.f93926a;
            if (c18398u.f93921S) {
                return;
            }
            c18398u.m89262m0();
            this.f93926a.f93921S = true;
        }

        @Override // p621s5.C18394q, p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: k */
        public void mo89178k(AbstractC18382j abstractC18382j) {
            C18398u c18398u = this.f93926a;
            int i10 = c18398u.f93920R - 1;
            c18398u.f93920R = i10;
            if (i10 == 0) {
                c18398u.f93921S = false;
                c18398u.m89268s();
            }
            abstractC18382j.mo89243a0(this);
        }
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public C18398u mo89260l0(long j10) {
        return (C18398u) super.mo89260l0(j10);
    }

    /* JADX INFO: renamed from: B0 */
    public final void m89311B0() {
        c cVar = new c(this);
        Iterator<AbstractC18382j> it = this.f93918P.iterator();
        while (it.hasNext()) {
            it.next().mo89245c(cVar);
        }
        this.f93920R = this.f93918P.size();
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: K */
    public boolean mo89230K() {
        for (int i10 = 0; i10 < this.f93918P.size(); i10++) {
            if (this.f93918P.get(i10).mo89230K()) {
                return true;
            }
        }
        return false;
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: L */
    public boolean mo89163L() {
        int size = this.f93918P.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!this.f93918P.get(i10).mo89163L()) {
                return false;
            }
        }
        return true;
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: X */
    public void mo89240X(View view) {
        super.mo89240X(view);
        int size = this.f93918P.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f93918P.get(i10).mo89240X(view);
        }
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: Z */
    public void mo89242Z() {
        this.f93836I = 0L;
        b bVar = new b();
        for (int i10 = 0; i10 < this.f93918P.size(); i10++) {
            AbstractC18382j abstractC18382j = this.f93918P.get(i10);
            abstractC18382j.mo89245c(bVar);
            abstractC18382j.mo89242Z();
            long jM89228H = abstractC18382j.m89228H();
            boolean z10 = this.f93919Q;
            long j10 = this.f93836I;
            if (z10) {
                this.f93836I = Math.max(j10, jM89228H);
            } else {
                abstractC18382j.f93838K = j10;
                this.f93836I = j10 + jM89228H;
            }
        }
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: c0 */
    public void mo89246c0(View view) {
        super.mo89246c0(view);
        int size = this.f93918P.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f93918P.get(i10).mo89246c0(view);
        }
    }

    @Override // p621s5.AbstractC18382j
    public void cancel() {
        super.cancel();
        int size = this.f93918P.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f93918P.get(i10).cancel();
        }
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: e0 */
    public void mo89249e0() {
        ArrayList<AbstractC18382j> arrayList;
        if (this.f93918P.isEmpty()) {
            m89262m0();
            m89268s();
            return;
        }
        m89311B0();
        if (this.f93919Q) {
            Iterator<AbstractC18382j> it = this.f93918P.iterator();
            while (it.hasNext()) {
                it.next().mo89249e0();
            }
            return;
        }
        int i10 = 1;
        while (true) {
            int size = this.f93918P.size();
            arrayList = this.f93918P;
            if (i10 >= size) {
                break;
            }
            arrayList.get(i10 - 1).mo89245c(new a(this.f93918P.get(i10)));
            i10++;
        }
        AbstractC18382j abstractC18382j = arrayList.get(0);
        if (abstractC18382j != null) {
            abstractC18382j.mo89249e0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: f0 */
    public void mo89251f0(long j10, long j11) {
        long j12;
        long jM89228H = m89228H();
        long j13 = 0;
        if (this.f93856r != null) {
            if (j10 < 0 && j11 < 0) {
                return;
            }
            if (j10 > jM89228H && j11 > jM89228H) {
                return;
            }
        }
        boolean z10 = j10 < j11;
        if ((j10 >= 0 && j11 < 0) || (j10 <= jM89228H && j11 > jM89228H)) {
            this.f93829B = false;
            m89239V(AbstractC18382j.i.f93884a, z10);
        }
        if (!this.f93919Q) {
            int iM89318u0 = m89318u0(j11);
            if (j10 >= j11) {
                while (true) {
                    if (iM89318u0 < this.f93918P.size()) {
                        AbstractC18382j abstractC18382j = this.f93918P.get(iM89318u0);
                        long j14 = abstractC18382j.f93838K;
                        j12 = j13;
                        long j15 = j10 - j14;
                        if (j15 < j12) {
                            break;
                        }
                        abstractC18382j.mo89251f0(j15, j11 - j14);
                        iM89318u0++;
                        j13 = j12;
                    }
                }
            } else {
                j12 = 0;
                while (iM89318u0 >= 0) {
                    AbstractC18382j abstractC18382j2 = this.f93918P.get(iM89318u0);
                    long j16 = abstractC18382j2.f93838K;
                    long j17 = j10 - j16;
                    abstractC18382j2.mo89251f0(j17, j11 - j16);
                    if (j17 >= 0) {
                        break;
                    } else {
                        iM89318u0--;
                    }
                }
            }
            if (this.f93856r != null) {
                if ((j10 > jM89228H || j11 > jM89228H) && (j10 >= 0 || j11 < j12)) {
                    return;
                }
                if (j10 > jM89228H) {
                    this.f93829B = true;
                }
                m89239V(AbstractC18382j.i.f93885b, z10);
            }
        }
        for (int i10 = 0; i10 < this.f93918P.size(); i10++) {
            this.f93918P.get(i10).mo89251f0(j10, j11);
        }
        j12 = j13;
        if (this.f93856r != null) {
            if (j10 > jM89228H) {
                return;
            } else {
                return;
            }
            if (j10 > jM89228H) {
                this.f93829B = true;
            }
            m89239V(AbstractC18382j.i.f93885b, z10);
        }
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: h0 */
    public void mo89254h0(AbstractC18382j.e eVar) {
        super.mo89254h0(eVar);
        this.f93922T |= 8;
        int size = this.f93918P.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f93918P.get(i10).mo89254h0(eVar);
        }
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: i */
    public void mo60761i(C18400w c18400w) {
        if (m89232N(c18400w.f93929b)) {
            for (AbstractC18382j abstractC18382j : this.f93918P) {
                if (abstractC18382j.m89232N(c18400w.f93929b)) {
                    abstractC18382j.mo60761i(c18400w);
                    c18400w.f93930c.add(abstractC18382j);
                }
            }
        }
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: j0 */
    public void mo89257j0(AbstractC18376g abstractC18376g) {
        super.mo89257j0(abstractC18376g);
        this.f93922T |= 4;
        if (this.f93918P != null) {
            for (int i10 = 0; i10 < this.f93918P.size(); i10++) {
                this.f93918P.get(i10).mo89257j0(abstractC18376g);
            }
        }
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: k */
    public void mo89258k(C18400w c18400w) {
        super.mo89258k(c18400w);
        int size = this.f93918P.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f93918P.get(i10).mo89258k(c18400w);
        }
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: k0 */
    public void mo89259k0(AbstractC18396s abstractC18396s) {
        super.mo89259k0(abstractC18396s);
        this.f93922T |= 2;
        int size = this.f93918P.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f93918P.get(i10).mo89259k0(abstractC18396s);
        }
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: l */
    public void mo60762l(C18400w c18400w) {
        if (m89232N(c18400w.f93929b)) {
            for (AbstractC18382j abstractC18382j : this.f93918P) {
                if (abstractC18382j.m89232N(c18400w.f93929b)) {
                    abstractC18382j.mo60762l(c18400w);
                    c18400w.f93930c.add(abstractC18382j);
                }
            }
        }
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: n0 */
    public String mo89264n0(String str) {
        String strMo89264n0 = super.mo89264n0(str);
        for (int i10 = 0; i10 < this.f93918P.size(); i10++) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strMo89264n0);
            sb2.append("\n");
            sb2.append(this.f93918P.get(i10).mo89264n0(str + "  "));
            strMo89264n0 = sb2.toString();
        }
        return strMo89264n0;
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: o */
    public AbstractC18382j clone() {
        C18398u c18398u = (C18398u) super.clone();
        c18398u.f93918P = new ArrayList<>();
        int size = this.f93918P.size();
        for (int i10 = 0; i10 < size; i10++) {
            c18398u.m89315r0(this.f93918P.get(i10).clone());
        }
        return c18398u;
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public C18398u mo89245c(AbstractC18382j.h hVar) {
        return (C18398u) super.mo89245c(hVar);
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public C18398u mo89247d(View view) {
        for (int i10 = 0; i10 < this.f93918P.size(); i10++) {
            this.f93918P.get(i10).mo89247d(view);
        }
        return (C18398u) super.mo89247d(view);
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: q */
    public void mo89266q(ViewGroup viewGroup, C18401x c18401x, C18401x c18401x2, ArrayList<C18400w> arrayList, ArrayList<C18400w> arrayList2) {
        long jM89223C = m89223C();
        int size = this.f93918P.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC18382j abstractC18382j = this.f93918P.get(i10);
            if (jM89223C > 0 && (this.f93919Q || i10 == 0)) {
                long jM89223C2 = abstractC18382j.m89223C();
                if (jM89223C2 > 0) {
                    abstractC18382j.mo89260l0(jM89223C2 + jM89223C);
                } else {
                    abstractC18382j.mo89260l0(jM89223C);
                }
            }
            abstractC18382j.mo89266q(viewGroup, c18401x, c18401x2, arrayList, arrayList2);
        }
    }

    /* JADX INFO: renamed from: q0 */
    public C18398u m89314q0(AbstractC18382j abstractC18382j) {
        m89315r0(abstractC18382j);
        long j10 = this.f93841c;
        if (j10 >= 0) {
            abstractC18382j.mo89252g0(j10);
        }
        if ((this.f93922T & 1) != 0) {
            abstractC18382j.mo89255i0(m89271v());
        }
        if ((this.f93922T & 2) != 0) {
            m89275z();
            abstractC18382j.mo89259k0(null);
        }
        if ((this.f93922T & 4) != 0) {
            abstractC18382j.mo89257j0(m89274y());
        }
        if ((this.f93922T & 8) != 0) {
            abstractC18382j.mo89254h0(m89270u());
        }
        return this;
    }

    /* JADX INFO: renamed from: r0 */
    public final void m89315r0(AbstractC18382j abstractC18382j) {
        this.f93918P.add(abstractC18382j);
        abstractC18382j.f93856r = this;
    }

    /* JADX INFO: renamed from: s0 */
    public AbstractC18382j m89316s0(int i10) {
        if (i10 < 0 || i10 >= this.f93918P.size()) {
            return null;
        }
        return this.f93918P.get(i10);
    }

    /* JADX INFO: renamed from: t0 */
    public int m89317t0() {
        return this.f93918P.size();
    }

    /* JADX INFO: renamed from: u0 */
    public final int m89318u0(long j10) {
        int i10 = 1;
        while (true) {
            int size = this.f93918P.size();
            ArrayList<AbstractC18382j> arrayList = this.f93918P;
            if (i10 >= size) {
                return arrayList.size() - 1;
            }
            if (arrayList.get(i10).f93838K > j10) {
                return i10 - 1;
            }
            i10++;
        }
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public C18398u mo89243a0(AbstractC18382j.h hVar) {
        return (C18398u) super.mo89243a0(hVar);
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public C18398u mo89244b0(View view) {
        for (int i10 = 0; i10 < this.f93918P.size(); i10++) {
            this.f93918P.get(i10).mo89244b0(view);
        }
        return (C18398u) super.mo89244b0(view);
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public C18398u mo89252g0(long j10) {
        ArrayList<AbstractC18382j> arrayList;
        super.mo89252g0(j10);
        if (this.f93841c >= 0 && (arrayList = this.f93918P) != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f93918P.get(i10).mo89252g0(j10);
            }
        }
        return this;
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public C18398u mo89255i0(TimeInterpolator timeInterpolator) {
        this.f93922T |= 1;
        ArrayList<AbstractC18382j> arrayList = this.f93918P;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f93918P.get(i10).mo89255i0(timeInterpolator);
            }
        }
        return (C18398u) super.mo89255i0(timeInterpolator);
    }

    /* JADX INFO: renamed from: z0 */
    public C18398u m89323z0(int i10) {
        if (i10 == 0) {
            this.f93919Q = true;
            return this;
        }
        if (i10 == 1) {
            this.f93919Q = false;
            return this;
        }
        throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i10);
    }
}
