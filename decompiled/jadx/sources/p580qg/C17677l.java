package p580qg;

import gh.C13965b;
import gh.C13966b0;
import gh.C13968d;
import gh.C13970f;
import gh.C13972h;
import gh.C13974j;
import gh.C13976l;
import gh.C13979o;
import gh.C13985u;
import java.util.Map;
import kh.C15412d;
import p013ah.C0226b;
import p490n6.C16412h0;
import p606rg.C18140c;
import p732xg.C20165b;
import ph.C17463c;

/* JADX INFO: renamed from: qg.l */
/* JADX INFO: loaded from: classes4.dex */
public final class C17677l implements InterfaceC17687v {

    /* JADX INFO: renamed from: qg.l$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f90324a;

        static {
            int[] iArr = new int[EnumC17666a.values().length];
            f90324a = iArr;
            try {
                iArr[EnumC17666a.EAN_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f90324a[EnumC17666a.UPC_E.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f90324a[EnumC17666a.EAN_13.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f90324a[EnumC17666a.UPC_A.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f90324a[EnumC17666a.QR_CODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f90324a[EnumC17666a.CODE_39.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f90324a[EnumC17666a.CODE_93.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f90324a[EnumC17666a.CODE_128.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f90324a[EnumC17666a.ITF.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f90324a[EnumC17666a.PDF_417.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f90324a[EnumC17666a.CODABAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f90324a[EnumC17666a.DATA_MATRIX.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f90324a[EnumC17666a.AZTEC.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    @Override // p580qg.InterfaceC17687v
    /* JADX INFO: renamed from: a */
    public C20165b mo1153a(String str, EnumC17666a enumC17666a, int i10, int i11, Map<EnumC17672g, ?> map) throws C17688w {
        InterfaceC17687v c13976l;
        switch (a.f90324a[enumC17666a.ordinal()]) {
            case 1:
                c13976l = new C13976l();
                break;
            case 2:
                c13976l = new C13966b0();
                break;
            case 3:
                c13976l = new C13974j();
                break;
            case 4:
                c13976l = new C13985u();
                break;
            case 5:
                c13976l = new C17463c();
                break;
            case 6:
                c13976l = new C13970f();
                break;
            case 7:
                c13976l = new C13972h();
                break;
            case 8:
                c13976l = new C13968d();
                break;
            case 9:
                c13976l = new C13979o();
                break;
            case 10:
                c13976l = new C15412d();
                break;
            case 11:
                c13976l = new C13965b();
                break;
            case 12:
                c13976l = new C0226b();
                break;
            case 13:
                c13976l = new C18140c();
                break;
            default:
                C16412h0.m82600a("No encoder available for format ".concat(String.valueOf(enumC17666a)));
                return null;
        }
        return c13976l.mo1153a(str, enumC17666a, i10, i11, map);
    }

    /* JADX INFO: renamed from: b */
    public C20165b m86251b(String str, EnumC17666a enumC17666a, int i10, int i11) throws C17688w {
        return mo1153a(str, enumC17666a, i10, i11, null);
    }
}
