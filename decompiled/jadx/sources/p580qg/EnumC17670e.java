package p580qg;

import java.util.List;

/* JADX INFO: renamed from: qg.e */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC17670e {
    OTHER(Object.class),
    PURE_BARCODE(Void.class),
    POSSIBLE_FORMATS(List.class),
    TRY_HARDER(Void.class),
    CHARACTER_SET(String.class),
    ALLOWED_LENGTHS(int[].class),
    ASSUME_CODE_39_CHECK_DIGIT(Void.class),
    ASSUME_GS1(Void.class),
    RETURN_CODABAR_START_END(Void.class),
    NEED_RESULT_POINT_CALLBACK(InterfaceC17686u.class),
    ALLOWED_EAN_EXTENSIONS(int[].class);


    /* JADX INFO: renamed from: a */
    public final Class<?> f90300a;

    EnumC17670e(Class cls) {
        this.f90300a = cls;
    }

    /* JADX INFO: renamed from: a */
    public Class<?> m86236a() {
        return this.f90300a;
    }
}
