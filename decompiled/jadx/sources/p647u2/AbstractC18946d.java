package p647u2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p631t2.C18615i0;

/* JADX INFO: renamed from: u2.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC18946d {

    /* JADX INFO: renamed from: a */
    public final int f96212a;

    /* JADX INFO: renamed from: u2.d$b */
    public static final class b extends AbstractC18946d {

        /* JADX INFO: renamed from: b */
        public final long f96213b;

        /* JADX INFO: renamed from: c */
        public final List<c> f96214c;

        /* JADX INFO: renamed from: d */
        public final List<b> f96215d;

        public b(int i10, long j10) {
            super(i10);
            this.f96213b = j10;
            this.f96214c = new ArrayList();
            this.f96215d = new ArrayList();
        }

        /* JADX INFO: renamed from: b */
        public void m92053b(b bVar) {
            this.f96215d.add(bVar);
        }

        /* JADX INFO: renamed from: c */
        public void m92054c(c cVar) {
            this.f96214c.add(cVar);
        }

        /* JADX INFO: renamed from: d */
        public b m92055d(int i10) {
            int size = this.f96215d.size();
            for (int i11 = 0; i11 < size; i11++) {
                b bVar = this.f96215d.get(i11);
                if (bVar.f96212a == i10) {
                    return bVar;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: e */
        public c m92056e(int i10) {
            int size = this.f96214c.size();
            for (int i11 = 0; i11 < size; i11++) {
                c cVar = this.f96214c.get(i11);
                if (cVar.f96212a == i10) {
                    return cVar;
                }
            }
            return null;
        }

        @Override // p647u2.AbstractC18946d
        public String toString() {
            return AbstractC18946d.m92052a(this.f96212a) + " leaves: " + Arrays.toString(this.f96214c.toArray()) + " containers: " + Arrays.toString(this.f96215d.toArray());
        }
    }

    /* JADX INFO: renamed from: u2.d$c */
    public static final class c extends AbstractC18946d {

        /* JADX INFO: renamed from: b */
        public final C18615i0 f96216b;

        public c(int i10, C18615i0 c18615i0) {
            super(i10);
            this.f96216b = c18615i0;
        }
    }

    public AbstractC18946d(int i10) {
        this.f96212a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static String m92052a(int i10) {
        return "" + ((char) ((i10 >> 24) & 255)) + ((char) ((i10 >> 16) & 255)) + ((char) ((i10 >> 8) & 255)) + ((char) (i10 & 255));
    }

    public String toString() {
        return m92052a(this.f96212a);
    }
}
