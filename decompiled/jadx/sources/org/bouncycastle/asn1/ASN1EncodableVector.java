package org.bouncycastle.asn1;

import com.baidu.p057b.C3582i;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class ASN1EncodableVector {
    private static final int DEFAULT_CAPACITY = 10;
    static final ASN1Encodable[] EMPTY_ELEMENTS = new ASN1Encodable[0];
    private boolean copyOnWrite;
    private int elementCount;
    private ASN1Encodable[] elements;

    public ASN1EncodableVector(int i10) {
        if (i10 < 0) {
            C16412h0.m82600a("'initialCapacity' must not be negative");
            throw null;
        }
        this.elements = i10 == 0 ? EMPTY_ELEMENTS : new ASN1Encodable[i10];
        this.elementCount = 0;
        this.copyOnWrite = false;
    }

    public static ASN1Encodable[] cloneElements(ASN1Encodable[] aSN1EncodableArr) {
        return aSN1EncodableArr.length < 1 ? EMPTY_ELEMENTS : (ASN1Encodable[]) aSN1EncodableArr.clone();
    }

    private void reallocate(int i10) {
        ASN1Encodable[] aSN1EncodableArr = new ASN1Encodable[Math.max(this.elements.length, i10 + (i10 >> 1))];
        System.arraycopy(this.elements, 0, aSN1EncodableArr, 0, this.elementCount);
        this.elements = aSN1EncodableArr;
        this.copyOnWrite = false;
    }

    public void add(ASN1Encodable aSN1Encodable) {
        if (aSN1Encodable == null) {
            C3582i.m15514a("'element' cannot be null");
            return;
        }
        int length = this.elements.length;
        int i10 = this.elementCount + 1;
        if (this.copyOnWrite | (i10 > length)) {
            reallocate(i10);
        }
        this.elements[this.elementCount] = aSN1Encodable;
        this.elementCount = i10;
    }

    public void addAll(ASN1EncodableVector aSN1EncodableVector) {
        String str;
        if (aSN1EncodableVector != null) {
            int size = aSN1EncodableVector.size();
            if (size < 1) {
                return;
            }
            int length = this.elements.length;
            int i10 = this.elementCount + size;
            int i11 = 0;
            if ((i10 > length) | this.copyOnWrite) {
                reallocate(i10);
            }
            do {
                ASN1Encodable aSN1Encodable = aSN1EncodableVector.get(i11);
                if (aSN1Encodable != null) {
                    this.elements[this.elementCount + i11] = aSN1Encodable;
                    i11++;
                } else {
                    str = "'other' elements cannot be null";
                }
            } while (i11 < size);
            this.elementCount = i10;
            return;
        }
        str = "'other' cannot be null";
        C3582i.m15514a(str);
    }

    public ASN1Encodable[] copyElements() {
        int i10 = this.elementCount;
        if (i10 == 0) {
            return EMPTY_ELEMENTS;
        }
        ASN1Encodable[] aSN1EncodableArr = new ASN1Encodable[i10];
        System.arraycopy(this.elements, 0, aSN1EncodableArr, 0, i10);
        return aSN1EncodableArr;
    }

    public ASN1Encodable get(int i10) {
        if (i10 < this.elementCount) {
            return this.elements[i10];
        }
        throw new ArrayIndexOutOfBoundsException(i10 + " >= " + this.elementCount);
    }

    public int size() {
        return this.elementCount;
    }

    public ASN1Encodable[] takeElements() {
        int i10 = this.elementCount;
        if (i10 == 0) {
            return EMPTY_ELEMENTS;
        }
        ASN1Encodable[] aSN1EncodableArr = this.elements;
        if (aSN1EncodableArr.length == i10) {
            this.copyOnWrite = true;
            return aSN1EncodableArr;
        }
        ASN1Encodable[] aSN1EncodableArr2 = new ASN1Encodable[i10];
        System.arraycopy(aSN1EncodableArr, 0, aSN1EncodableArr2, 0, i10);
        return aSN1EncodableArr2;
    }

    public ASN1EncodableVector() {
        this(10);
    }
}
