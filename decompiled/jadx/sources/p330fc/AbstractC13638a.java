package p330fc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p456ld.C15681b0;

/* JADX INFO: renamed from: fc.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC13638a {

    /* JADX INFO: renamed from: a */
    public final int f76195a;

    /* JADX INFO: renamed from: fc.a$a */
    public static final class a extends AbstractC13638a {

        /* JADX INFO: renamed from: b */
        public final long f76196b;

        /* JADX INFO: renamed from: c */
        public final List<b> f76197c;

        /* JADX INFO: renamed from: d */
        public final List<a> f76198d;

        public a(int i10, long j10) {
            super(i10);
            this.f76196b = j10;
            this.f76197c = new ArrayList();
            this.f76198d = new ArrayList();
        }

        /* JADX INFO: renamed from: d */
        public void m72718d(a aVar) {
            this.f76198d.add(aVar);
        }

        /* JADX INFO: renamed from: e */
        public void m72719e(b bVar) {
            this.f76197c.add(bVar);
        }

        /* JADX INFO: renamed from: f */
        public a m72720f(int i10) {
            int size = this.f76198d.size();
            for (int i11 = 0; i11 < size; i11++) {
                a aVar = this.f76198d.get(i11);
                if (aVar.f76195a == i10) {
                    return aVar;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: g */
        public b m72721g(int i10) {
            int size = this.f76197c.size();
            for (int i11 = 0; i11 < size; i11++) {
                b bVar = this.f76197c.get(i11);
                if (bVar.f76195a == i10) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // p330fc.AbstractC13638a
        public String toString() {
            String strM72715a = AbstractC13638a.m72715a(this.f76195a);
            String string = Arrays.toString(this.f76197c.toArray());
            String string2 = Arrays.toString(this.f76198d.toArray());
            StringBuilder sb2 = new StringBuilder(String.valueOf(strM72715a).length() + 22 + String.valueOf(string).length() + String.valueOf(string2).length());
            sb2.append(strM72715a);
            sb2.append(" leaves: ");
            sb2.append(string);
            sb2.append(" containers: ");
            sb2.append(string2);
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: fc.a$b */
    public static final class b extends AbstractC13638a {

        /* JADX INFO: renamed from: b */
        public final C15681b0 f76199b;

        public b(int i10, C15681b0 c15681b0) {
            super(i10);
            this.f76199b = c15681b0;
        }
    }

    public AbstractC13638a(int i10) {
        this.f76195a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static String m72715a(int i10) {
        StringBuilder sb2 = new StringBuilder(4);
        sb2.append((char) ((i10 >> 24) & 255));
        sb2.append((char) ((i10 >> 16) & 255));
        sb2.append((char) ((i10 >> 8) & 255));
        sb2.append((char) (i10 & 255));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static int m72716b(int i10) {
        return i10 & 16777215;
    }

    /* JADX INFO: renamed from: c */
    public static int m72717c(int i10) {
        return (i10 >> 24) & 255;
    }

    public String toString() {
        return m72715a(this.f76195a);
    }
}
