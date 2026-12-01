package ae;

/* JADX INFO: renamed from: ae.m */
/* JADX INFO: loaded from: classes3.dex */
public final class C0193m extends AbstractC0203w {

    /* JADX INFO: renamed from: a */
    public final int f784a;

    /* JADX INFO: renamed from: b */
    public final int f785b;

    /* JADX INFO: renamed from: c */
    public final boolean f786c;

    public C0193m(int i10, int i11, boolean z10) {
        this.f784a = i10;
        this.f785b = i11;
        this.f786c = z10;
    }

    @Override // ae.AbstractC0203w
    /* JADX INFO: renamed from: a */
    public final int mo895a() {
        return this.f784a;
    }

    @Override // ae.AbstractC0203w
    /* JADX INFO: renamed from: b */
    public final int mo896b() {
        return this.f785b;
    }

    @Override // ae.AbstractC0203w
    /* JADX INFO: renamed from: c */
    public final boolean mo897c() {
        return this.f786c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0203w) {
            AbstractC0203w abstractC0203w = (AbstractC0203w) obj;
            if (this.f784a == abstractC0203w.mo895a() && this.f785b == abstractC0203w.mo896b() && this.f786c == abstractC0203w.mo897c()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (true != this.f786c ? 1237 : 1231) ^ ((((this.f784a ^ 1000003) * 1000003) ^ this.f785b) * 1000003);
    }

    public final String toString() {
        int i10 = this.f784a;
        int length = String.valueOf(i10).length();
        int i11 = this.f785b;
        int length2 = String.valueOf(i11).length();
        boolean z10 = this.f786c;
        StringBuilder sb2 = new StringBuilder(length + 59 + length2 + 26 + String.valueOf(z10).length() + 1);
        sb2.append("OfflineAdConfig{impressionPrerequisite=");
        sb2.append(i10);
        sb2.append(", clickPrerequisite=");
        sb2.append(i11);
        sb2.append(", notificationFlowEnabled=");
        sb2.append(z10);
        sb2.append("}");
        return sb2.toString();
    }
}
