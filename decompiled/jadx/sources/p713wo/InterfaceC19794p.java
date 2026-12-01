package p713wo;

/* JADX INFO: renamed from: wo.p */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC19794p {

    /* JADX INFO: renamed from: wo.p$a */
    public static final class a implements InterfaceC19794p {

        /* JADX INFO: renamed from: a */
        public final String f98569a;

        /* JADX INFO: renamed from: b */
        public final CharSequence f98570b;

        public a(String str, CharSequence charSequence) {
            str.getClass();
            charSequence.getClass();
            this.f98569a = str;
            this.f98570b = charSequence;
        }

        @Override // p713wo.InterfaceC19794p
        public C19785g toInstant() {
            throw new C19786h(this.f98569a + " when parsing an Instant from \"" + C19793o.m94419r(this.f98570b, 64) + '\"');
        }
    }

    /* JADX INFO: renamed from: wo.p$b */
    public static final class b implements InterfaceC19794p {

        /* JADX INFO: renamed from: a */
        public final long f98571a;

        /* JADX INFO: renamed from: b */
        public final int f98572b;

        public b(long j10, int i10) {
            this.f98571a = j10;
            this.f98572b = i10;
        }

        @Override // p713wo.InterfaceC19794p
        public C19785g toInstant() {
            long j10 = this.f98571a;
            C19785g.a aVar = C19785g.f98560c;
            if (j10 >= aVar.m94400d().m94395d() && this.f98571a <= aVar.m94399c().m94395d()) {
                return aVar.m94397a(this.f98571a, this.f98572b);
            }
            throw new C19786h("The parsed date is outside the range representable by Instant (Unix epoch second " + this.f98571a + ')');
        }
    }

    C19785g toInstant();
}
