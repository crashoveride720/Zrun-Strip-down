package p634t5;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;
import p743y0.C20363a;

/* JADX INFO: renamed from: t5.c */
/* JADX INFO: loaded from: classes.dex */
public class C18692c extends AbstractC18691b {

    /* JADX INFO: renamed from: d */
    public final SparseIntArray f94999d;

    /* JADX INFO: renamed from: e */
    public final Parcel f95000e;

    /* JADX INFO: renamed from: f */
    public final int f95001f;

    /* JADX INFO: renamed from: g */
    public final int f95002g;

    /* JADX INFO: renamed from: h */
    public final String f95003h;

    /* JADX INFO: renamed from: i */
    public int f95004i;

    /* JADX INFO: renamed from: j */
    public int f95005j;

    /* JADX INFO: renamed from: k */
    public int f95006k;

    public C18692c(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C20363a(), new C20363a(), new C20363a());
    }

    @Override // p634t5.AbstractC18691b
    /* JADX INFO: renamed from: A */
    public void mo90719A(byte[] bArr) {
        Parcel parcel = this.f95000e;
        if (bArr == null) {
            parcel.writeInt(-1);
        } else {
            parcel.writeInt(bArr.length);
            this.f95000e.writeByteArray(bArr);
        }
    }

    @Override // p634t5.AbstractC18691b
    /* JADX INFO: renamed from: C */
    public void mo90721C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f95000e, 0);
    }

    @Override // p634t5.AbstractC18691b
    /* JADX INFO: renamed from: E */
    public void mo90723E(int i10) {
        this.f95000e.writeInt(i10);
    }

    @Override // p634t5.AbstractC18691b
    /* JADX INFO: renamed from: G */
    public void mo90725G(Parcelable parcelable) {
        this.f95000e.writeParcelable(parcelable, 0);
    }

    @Override // p634t5.AbstractC18691b
    /* JADX INFO: renamed from: I */
    public void mo90727I(String str) {
        this.f95000e.writeString(str);
    }

    @Override // p634t5.AbstractC18691b
    /* JADX INFO: renamed from: a */
    public void mo90733a() {
        int i10 = this.f95004i;
        if (i10 >= 0) {
            int i11 = this.f94999d.get(i10);
            int iDataPosition = this.f95000e.dataPosition();
            this.f95000e.setDataPosition(i11);
            this.f95000e.writeInt(iDataPosition - i11);
            this.f95000e.setDataPosition(iDataPosition);
        }
    }

    @Override // p634t5.AbstractC18691b
    /* JADX INFO: renamed from: b */
    public AbstractC18691b mo90734b() {
        Parcel parcel = this.f95000e;
        int iDataPosition = parcel.dataPosition();
        int i10 = this.f95005j;
        if (i10 == this.f95001f) {
            i10 = this.f95002g;
        }
        return new C18692c(parcel, iDataPosition, i10, this.f95003h + "  ", this.f94996a, this.f94997b, this.f94998c);
    }

    @Override // p634t5.AbstractC18691b
    /* JADX INFO: renamed from: g */
    public boolean mo90739g() {
        return this.f95000e.readInt() != 0;
    }

    @Override // p634t5.AbstractC18691b
    /* JADX INFO: renamed from: i */
    public byte[] mo90741i() {
        int i10 = this.f95000e.readInt();
        if (i10 < 0) {
            return null;
        }
        byte[] bArr = new byte[i10];
        this.f95000e.readByteArray(bArr);
        return bArr;
    }

    @Override // p634t5.AbstractC18691b
    /* JADX INFO: renamed from: k */
    public CharSequence mo90743k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f95000e);
    }

    @Override // p634t5.AbstractC18691b
    /* JADX INFO: renamed from: m */
    public boolean mo90745m(int i10) {
        while (true) {
            int i11 = this.f95005j;
            int i12 = this.f95002g;
            int i13 = this.f95006k;
            if (i11 >= i12) {
                return i13 == i10;
            }
            if (i13 == i10) {
                return true;
            }
            if (String.valueOf(i13).compareTo(String.valueOf(i10)) > 0) {
                return false;
            }
            this.f95000e.setDataPosition(this.f95005j);
            int i14 = this.f95000e.readInt();
            this.f95006k = this.f95000e.readInt();
            this.f95005j += i14;
        }
    }

    @Override // p634t5.AbstractC18691b
    /* JADX INFO: renamed from: o */
    public int mo90747o() {
        return this.f95000e.readInt();
    }

    @Override // p634t5.AbstractC18691b
    /* JADX INFO: renamed from: q */
    public <T extends Parcelable> T mo90749q() {
        return (T) this.f95000e.readParcelable(getClass().getClassLoader());
    }

    @Override // p634t5.AbstractC18691b
    /* JADX INFO: renamed from: s */
    public String mo90751s() {
        return this.f95000e.readString();
    }

    @Override // p634t5.AbstractC18691b
    /* JADX INFO: renamed from: w */
    public void mo90755w(int i10) {
        mo90733a();
        this.f95004i = i10;
        this.f94999d.put(i10, this.f95000e.dataPosition());
        mo90723E(0);
        mo90723E(i10);
    }

    @Override // p634t5.AbstractC18691b
    /* JADX INFO: renamed from: y */
    public void mo90757y(boolean z10) {
        this.f95000e.writeInt(z10 ? 1 : 0);
    }

    public C18692c(Parcel parcel, int i10, int i11, String str, C20363a<String, Method> c20363a, C20363a<String, Method> c20363a2, C20363a<String, Class> c20363a3) {
        super(c20363a, c20363a2, c20363a3);
        this.f94999d = new SparseIntArray();
        this.f95004i = -1;
        this.f95006k = -1;
        this.f95000e = parcel;
        this.f95001f = i10;
        this.f95002g = i11;
        this.f95005j = i10;
        this.f95003h = str;
    }
}
