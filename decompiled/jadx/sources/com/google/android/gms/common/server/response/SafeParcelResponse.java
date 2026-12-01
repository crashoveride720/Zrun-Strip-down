package com.google.android.gms.common.server.response;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.google.android.gms.common.internal.C8690k;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p490n6.C16412h0;
import p614rp.C18237m;
import p614rp.C18248r0;
import p640tb.C18860w2;
import pe.C17455a;
import pe.C17456b;
import se.C18463b;
import se.C18464c;
import se.C18473l;
import se.C18474m;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
public class SafeParcelResponse extends FastSafeParcelableJsonResponse {
    public static final Parcelable.Creator<SafeParcelResponse> CREATOR = new C8741e();
    private final int zaa;
    private final Parcel zab;
    private final int zac;
    private final zan zad;
    private final String zae;
    private int zaf;
    private int zag;

    private SafeParcelResponse(SafeParcelable safeParcelable, zan zanVar, String str) {
        this.zaa = 1;
        Parcel parcelObtain = Parcel.obtain();
        this.zab = parcelObtain;
        safeParcelable.writeToParcel(parcelObtain, 0);
        this.zac = 1;
        this.zad = (zan) C8690k.m45797i(zanVar);
        this.zae = (String) C8690k.m45797i(str);
        this.zaf = 2;
    }

    public static <T extends FastJsonResponse & SafeParcelable> SafeParcelResponse from(T t10) {
        String str = (String) C8690k.m45797i(t10.getClass().getCanonicalName());
        zan zanVar = new zan(t10.getClass());
        zaF(zanVar, t10);
        zanVar.zac();
        zanVar.zad();
        return new SafeParcelResponse(t10, zanVar, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void zaF(zan zanVar, FastJsonResponse fastJsonResponse) {
        Class<?> cls = fastJsonResponse.getClass();
        if (zanVar.zaf(cls)) {
            return;
        }
        Map<String, FastJsonResponse.Field<?, ?>> fieldMappings = fastJsonResponse.getFieldMappings();
        zanVar.zae(cls, fieldMappings);
        Iterator<String> it = fieldMappings.keySet().iterator();
        while (it.hasNext()) {
            FastJsonResponse.Field<?, ?> field = fieldMappings.get(it.next());
            Class<? extends FastJsonResponse> cls2 = field.zag;
            if (cls2 != null) {
                try {
                    zaF(zanVar, cls2.newInstance());
                } catch (IllegalAccessException e10) {
                    String strValueOf = String.valueOf(((Class) C8690k.m45797i(field.zag)).getCanonicalName());
                    throw new IllegalStateException(strValueOf.length() != 0 ? "Could not access object of type ".concat(strValueOf) : new String("Could not access object of type "), e10);
                } catch (InstantiationException e11) {
                    String strValueOf2 = String.valueOf(((Class) C8690k.m45797i(field.zag)).getCanonicalName());
                    throw new IllegalStateException(strValueOf2.length() != 0 ? "Could not instantiate an object of type ".concat(strValueOf2) : new String("Could not instantiate an object of type "), e11);
                }
            }
        }
    }

    private final void zaG(FastJsonResponse.Field<?, ?> field) {
        if (field.zaf == -1) {
            C18248r0.m88772a("Field does not have a valid safe parcelable field id.");
            return;
        }
        Parcel parcel = this.zab;
        if (parcel == null) {
            C18248r0.m88772a("Internal Parcel object is null.");
            return;
        }
        int i10 = this.zaf;
        if (i10 == 0) {
            this.zag = C17456b.m85378a(parcel);
            this.zaf = 1;
        } else {
            if (i10 == 1) {
                return;
            }
            C18248r0.m88772a("Attempted to parse JSON with a SafeParcelResponse object that is already filled with data.");
        }
    }

    private final void zaH(StringBuilder sb2, Map<String, FastJsonResponse.Field<?, ?>> map, Parcel parcel) {
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry<String, FastJsonResponse.Field<?, ?>> entry : map.entrySet()) {
            sparseArray.put(entry.getValue().getSafeParcelableFieldId(), entry);
        }
        sb2.append('{');
        int iM85342G = C17455a.m85342G(parcel);
        boolean z10 = false;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            Map.Entry entry2 = (Map.Entry) sparseArray.get(C17455a.m85366v(iM85370z));
            if (entry2 != null) {
                if (z10) {
                    sb2.append(SystemInfoUtil.COMMA);
                }
                String str = (String) entry2.getKey();
                FastJsonResponse.Field field = (FastJsonResponse.Field) entry2.getValue();
                sb2.append("\"");
                sb2.append(str);
                sb2.append("\":");
                if (field.zaj()) {
                    int i10 = field.zac;
                    switch (i10) {
                        case 0:
                            zaJ(sb2, field, FastJsonResponse.zaD(field, Integer.valueOf(C17455a.m85337B(parcel, iM85370z))));
                            break;
                        case 1:
                            zaJ(sb2, field, FastJsonResponse.zaD(field, C17455a.m85347c(parcel, iM85370z)));
                            break;
                        case 2:
                            zaJ(sb2, field, FastJsonResponse.zaD(field, Long.valueOf(C17455a.m85339D(parcel, iM85370z))));
                            break;
                        case 3:
                            zaJ(sb2, field, FastJsonResponse.zaD(field, Float.valueOf(C17455a.m85369y(parcel, iM85370z))));
                            break;
                        case 4:
                            zaJ(sb2, field, FastJsonResponse.zaD(field, Double.valueOf(C17455a.m85368x(parcel, iM85370z))));
                            break;
                        case 5:
                            zaJ(sb2, field, FastJsonResponse.zaD(field, C17455a.m85345a(parcel, iM85370z)));
                            break;
                        case 6:
                            zaJ(sb2, field, FastJsonResponse.zaD(field, Boolean.valueOf(C17455a.m85367w(parcel, iM85370z))));
                            break;
                        case 7:
                            zaJ(sb2, field, FastJsonResponse.zaD(field, C17455a.m85360p(parcel, iM85370z)));
                            break;
                        case 8:
                        case 9:
                            zaJ(sb2, field, FastJsonResponse.zaD(field, C17455a.m85351g(parcel, iM85370z)));
                            break;
                        case 10:
                            Bundle bundleM85350f = C17455a.m85350f(parcel, iM85370z);
                            HashMap map2 = new HashMap();
                            for (String str2 : bundleM85350f.keySet()) {
                                map2.put(str2, (String) C8690k.m45797i(bundleM85350f.getString(str2)));
                            }
                            zaJ(sb2, field, FastJsonResponse.zaD(field, map2));
                            break;
                        case 11:
                            C16412h0.m82600a("Method does not accept concrete type.");
                            return;
                        default:
                            C18860w2.m91605a(36, "Unknown field out type = ", i10);
                            return;
                    }
                } else if (field.zad) {
                    sb2.append("[");
                    switch (field.zac) {
                        case 0:
                            C18463b.m89619e(sb2, C17455a.m85354j(parcel, iM85370z));
                            break;
                        case 1:
                            C18463b.m89621g(sb2, C17455a.m85348d(parcel, iM85370z));
                            break;
                        case 2:
                            C18463b.m89620f(sb2, C17455a.m85356l(parcel, iM85370z));
                            break;
                        case 3:
                            C18463b.m89618d(sb2, C17455a.m85353i(parcel, iM85370z));
                            break;
                        case 4:
                            C18463b.m89617c(sb2, C17455a.m85352h(parcel, iM85370z));
                            break;
                        case 5:
                            C18463b.m89621g(sb2, C17455a.m85346b(parcel, iM85370z));
                            break;
                        case 6:
                            C18463b.m89622h(sb2, C17455a.m85349e(parcel, iM85370z));
                            break;
                        case 7:
                            C18463b.m89623i(sb2, C17455a.m85361q(parcel, iM85370z));
                            break;
                        case 8:
                        case 9:
                        case 10:
                            C18237m.m88688a("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                            return;
                        case 11:
                            Parcel[] parcelArrM85358n = C17455a.m85358n(parcel, iM85370z);
                            int length = parcelArrM85358n.length;
                            for (int i11 = 0; i11 < length; i11++) {
                                if (i11 > 0) {
                                    sb2.append(SystemInfoUtil.COMMA);
                                }
                                parcelArrM85358n[i11].setDataPosition(0);
                                zaH(sb2, field.zah(), parcelArrM85358n[i11]);
                            }
                            break;
                        default:
                            C18248r0.m88772a("Unknown field type out.");
                            return;
                    }
                    sb2.append("]");
                } else {
                    switch (field.zac) {
                        case 0:
                            sb2.append(C17455a.m85337B(parcel, iM85370z));
                            break;
                        case 1:
                            sb2.append(C17455a.m85347c(parcel, iM85370z));
                            break;
                        case 2:
                            sb2.append(C17455a.m85339D(parcel, iM85370z));
                            break;
                        case 3:
                            sb2.append(C17455a.m85369y(parcel, iM85370z));
                            break;
                        case 4:
                            sb2.append(C17455a.m85368x(parcel, iM85370z));
                            break;
                        case 5:
                            sb2.append(C17455a.m85345a(parcel, iM85370z));
                            break;
                        case 6:
                            sb2.append(C17455a.m85367w(parcel, iM85370z));
                            break;
                        case 7:
                            String strM85360p = C17455a.m85360p(parcel, iM85370z);
                            sb2.append("\"");
                            sb2.append(C18473l.m89653a(strM85360p));
                            sb2.append("\"");
                            break;
                        case 8:
                            byte[] bArrM85351g = C17455a.m85351g(parcel, iM85370z);
                            sb2.append("\"");
                            sb2.append(C18464c.m89624a(bArrM85351g));
                            sb2.append("\"");
                            break;
                        case 9:
                            byte[] bArrM85351g2 = C17455a.m85351g(parcel, iM85370z);
                            sb2.append("\"");
                            sb2.append(C18464c.m89625b(bArrM85351g2));
                            sb2.append("\"");
                            break;
                        case 10:
                            Bundle bundleM85350f2 = C17455a.m85350f(parcel, iM85370z);
                            Set<String> setKeySet = bundleM85350f2.keySet();
                            sb2.append("{");
                            boolean z11 = true;
                            for (String str3 : setKeySet) {
                                if (!z11) {
                                    sb2.append(SystemInfoUtil.COMMA);
                                }
                                sb2.append("\"");
                                sb2.append(str3);
                                sb2.append("\":\"");
                                sb2.append(C18473l.m89653a(bundleM85350f2.getString(str3)));
                                sb2.append("\"");
                                z11 = false;
                            }
                            sb2.append("}");
                            break;
                        case 11:
                            Parcel parcelM85357m = C17455a.m85357m(parcel, iM85370z);
                            parcelM85357m.setDataPosition(0);
                            zaH(sb2, field.zah(), parcelM85357m);
                            break;
                        default:
                            C18248r0.m88772a("Unknown field type out");
                            return;
                    }
                }
                z10 = true;
            }
        }
        if (parcel.dataPosition() == iM85342G) {
            sb2.append('}');
            return;
        }
        StringBuilder sb3 = new StringBuilder(37);
        sb3.append("Overread allowed size end=");
        sb3.append(iM85342G);
        throw new C17455a.a(sb3.toString(), parcel);
    }

    private static final void zaI(StringBuilder sb2, int i10, Object obj) {
        switch (i10) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb2.append(obj);
                break;
            case 7:
                sb2.append("\"");
                sb2.append(C18473l.m89653a(C8690k.m45797i(obj).toString()));
                sb2.append("\"");
                break;
            case 8:
                sb2.append("\"");
                sb2.append(C18464c.m89624a((byte[]) obj));
                sb2.append("\"");
                break;
            case 9:
                sb2.append("\"");
                sb2.append(C18464c.m89625b((byte[]) obj));
                sb2.append("\"");
                break;
            case 10:
                C18474m.m89654a(sb2, (HashMap) C8690k.m45797i(obj));
                break;
            case 11:
                C16412h0.m82600a("Method does not accept concrete type.");
                break;
            default:
                C18860w2.m91605a(26, "Unknown type = ", i10);
                break;
        }
    }

    private static final void zaJ(StringBuilder sb2, FastJsonResponse.Field<?, ?> field, Object obj) {
        if (!field.zab) {
            zaI(sb2, field.zaa, obj);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        sb2.append("[");
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 != 0) {
                sb2.append(SystemInfoUtil.COMMA);
            }
            zaI(sb2, field.zaa, arrayList.get(i10));
        }
        sb2.append("]");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final <T extends FastJsonResponse> void addConcreteTypeArrayInternal(FastJsonResponse.Field field, String str, ArrayList<T> arrayList) {
        zaG((FastJsonResponse.Field<?, ?>) field);
        ArrayList arrayList2 = new ArrayList();
        ((ArrayList) C8690k.m45797i(arrayList)).size();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList2.add(((SafeParcelResponse) arrayList.get(i10)).zaE());
        }
        C17456b.m85400w(this.zab, field.getSafeParcelableFieldId(), arrayList2, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final <T extends FastJsonResponse> void addConcreteTypeInternal(FastJsonResponse.Field field, String str, T t10) {
        zaG((FastJsonResponse.Field<?, ?>) field);
        C17456b.m85399v(this.zab, field.getSafeParcelableFieldId(), ((SafeParcelResponse) t10).zaE(), true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final Map<String, FastJsonResponse.Field<?, ?>> getFieldMappings() {
        zan zanVar = this.zad;
        if (zanVar == null) {
            return null;
        }
        return zanVar.zab((String) C8690k.m45797i(this.zae));
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public final Object getValueObject(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public final boolean isPrimitiveFieldSet(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void setBooleanInternal(FastJsonResponse.Field<?, ?> field, String str, boolean z10) {
        zaG(field);
        C17456b.m85384g(this.zab, field.getSafeParcelableFieldId(), z10);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void setDecodedBytesInternal(FastJsonResponse.Field<?, ?> field, String str, byte[] bArr) {
        zaG(field);
        C17456b.m85387j(this.zab, field.getSafeParcelableFieldId(), bArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void setIntegerInternal(FastJsonResponse.Field<?, ?> field, String str, int i10) {
        zaG(field);
        C17456b.m85393p(this.zab, field.getSafeParcelableFieldId(), i10);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void setLongInternal(FastJsonResponse.Field<?, ?> field, String str, long j10) {
        zaG(field);
        C17456b.m85397t(this.zab, field.getSafeParcelableFieldId(), j10);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void setStringInternal(FastJsonResponse.Field<?, ?> field, String str, String str2) {
        zaG(field);
        C17456b.m85402y(this.zab, field.getSafeParcelableFieldId(), str2, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void setStringMapInternal(FastJsonResponse.Field<?, ?> field, String str, Map<String, String> map) {
        zaG(field);
        Bundle bundle = new Bundle();
        for (String str2 : ((Map) C8690k.m45797i(map)).keySet()) {
            bundle.putString(str2, map.get(str2));
        }
        C17456b.m85386i(this.zab, field.getSafeParcelableFieldId(), bundle, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void setStringsInternal(FastJsonResponse.Field<?, ?> field, String str, ArrayList<String> arrayList) {
        zaG(field);
        int size = ((ArrayList) C8690k.m45797i(arrayList)).size();
        String[] strArr = new String[size];
        for (int i10 = 0; i10 < size; i10++) {
            strArr[i10] = arrayList.get(i10);
        }
        C17456b.m85403z(this.zab, field.getSafeParcelableFieldId(), strArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final String toString() {
        C8690k.m45798j(this.zad, "Cannot convert to JSON on client side.");
        Parcel parcelZaE = zaE();
        parcelZaE.setDataPosition(0);
        StringBuilder sb2 = new StringBuilder(100);
        zaH(sb2, (Map) C8690k.m45797i(this.zad.zab((String) C8690k.m45797i(this.zae))), parcelZaE);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85393p(parcel, 1, this.zaa);
        C17456b.m85399v(parcel, 2, zaE(), false);
        C17456b.m85401x(parcel, 3, this.zac != 0 ? this.zad : null, i10, false);
        C17456b.m85379b(parcel, iM85378a);
    }

    public final Parcel zaE() {
        int i10 = this.zaf;
        if (i10 == 0) {
            int iM85378a = C17456b.m85378a(this.zab);
            this.zag = iM85378a;
            C17456b.m85379b(this.zab, iM85378a);
            this.zaf = 2;
        } else if (i10 == 1) {
            C17456b.m85379b(this.zab, this.zag);
            this.zaf = 2;
        }
        return this.zab;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void zab(FastJsonResponse.Field<?, ?> field, String str, BigDecimal bigDecimal) {
        zaG(field);
        C17456b.m85380c(this.zab, field.getSafeParcelableFieldId(), bigDecimal, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void zad(FastJsonResponse.Field<?, ?> field, String str, ArrayList<BigDecimal> arrayList) {
        zaG(field);
        int size = ((ArrayList) C8690k.m45797i(arrayList)).size();
        BigDecimal[] bigDecimalArr = new BigDecimal[size];
        for (int i10 = 0; i10 < size; i10++) {
            bigDecimalArr[i10] = arrayList.get(i10);
        }
        C17456b.m85381d(this.zab, field.getSafeParcelableFieldId(), bigDecimalArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void zaf(FastJsonResponse.Field<?, ?> field, String str, BigInteger bigInteger) {
        zaG(field);
        C17456b.m85382e(this.zab, field.getSafeParcelableFieldId(), bigInteger, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void zah(FastJsonResponse.Field<?, ?> field, String str, ArrayList<BigInteger> arrayList) {
        zaG(field);
        int size = ((ArrayList) C8690k.m45797i(arrayList)).size();
        BigInteger[] bigIntegerArr = new BigInteger[size];
        for (int i10 = 0; i10 < size; i10++) {
            bigIntegerArr[i10] = arrayList.get(i10);
        }
        C17456b.m85383f(this.zab, field.getSafeParcelableFieldId(), bigIntegerArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void zak(FastJsonResponse.Field<?, ?> field, String str, ArrayList<Boolean> arrayList) {
        zaG(field);
        int size = ((ArrayList) C8690k.m45797i(arrayList)).size();
        boolean[] zArr = new boolean[size];
        for (int i10 = 0; i10 < size; i10++) {
            zArr[i10] = arrayList.get(i10).booleanValue();
        }
        C17456b.m85385h(this.zab, field.getSafeParcelableFieldId(), zArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void zan(FastJsonResponse.Field<?, ?> field, String str, double d10) {
        zaG(field);
        C17456b.m85388k(this.zab, field.getSafeParcelableFieldId(), d10);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void zap(FastJsonResponse.Field<?, ?> field, String str, ArrayList<Double> arrayList) {
        zaG(field);
        int size = ((ArrayList) C8690k.m45797i(arrayList)).size();
        double[] dArr = new double[size];
        for (int i10 = 0; i10 < size; i10++) {
            dArr[i10] = arrayList.get(i10).doubleValue();
        }
        C17456b.m85389l(this.zab, field.getSafeParcelableFieldId(), dArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void zar(FastJsonResponse.Field<?, ?> field, String str, float f10) {
        zaG(field);
        C17456b.m85390m(this.zab, field.getSafeParcelableFieldId(), f10);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void zat(FastJsonResponse.Field<?, ?> field, String str, ArrayList<Float> arrayList) {
        zaG(field);
        int size = ((ArrayList) C8690k.m45797i(arrayList)).size();
        float[] fArr = new float[size];
        for (int i10 = 0; i10 < size; i10++) {
            fArr[i10] = arrayList.get(i10).floatValue();
        }
        C17456b.m85391n(this.zab, field.getSafeParcelableFieldId(), fArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void zaw(FastJsonResponse.Field<?, ?> field, String str, ArrayList<Integer> arrayList) {
        zaG(field);
        int size = ((ArrayList) C8690k.m45797i(arrayList)).size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = arrayList.get(i10).intValue();
        }
        C17456b.m85394q(this.zab, field.getSafeParcelableFieldId(), iArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void zaz(FastJsonResponse.Field<?, ?> field, String str, ArrayList<Long> arrayList) {
        zaG(field);
        int size = ((ArrayList) C8690k.m45797i(arrayList)).size();
        long[] jArr = new long[size];
        for (int i10 = 0; i10 < size; i10++) {
            jArr[i10] = arrayList.get(i10).longValue();
        }
        C17456b.m85398u(this.zab, field.getSafeParcelableFieldId(), jArr, true);
    }

    public SafeParcelResponse(int i10, Parcel parcel, zan zanVar) {
        this.zaa = i10;
        this.zab = (Parcel) C8690k.m45797i(parcel);
        this.zac = 2;
        this.zad = zanVar;
        this.zae = zanVar == null ? null : zanVar.zaa();
        this.zaf = 2;
    }

    public SafeParcelResponse(zan zanVar, String str) {
        this.zaa = 1;
        this.zab = Parcel.obtain();
        this.zac = 0;
        this.zad = (zan) C8690k.m45797i(zanVar);
        this.zae = (String) C8690k.m45797i(str);
        this.zaf = 0;
    }
}
