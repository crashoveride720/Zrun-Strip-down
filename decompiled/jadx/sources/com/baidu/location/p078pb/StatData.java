package com.baidu.location.p078pb;

import com.google.protobuf.micro.CodedInputStreamMicro;
import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import com.google.protobuf.micro.MessageMicro;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class StatData extends MessageMicro {
    public static final int ACCS_FIELD_NUMBER = 5;
    public static final int COSTS_FIELD_NUMBER = 6;
    public static final int LOAD_FAIL_CNT_FIELD_NUMBER = 2;
    public static final int LOAD_SUCC_CNT_FIELD_NUMBER = 1;
    public static final int LOC_FAIL_CNT_FIELD_NUMBER = 4;
    public static final int LOC_SUCC_CNT_FIELD_NUMBER = 3;
    private List<Integer> accs_;
    private int cachedSize;
    private List<Integer> costs_;
    private boolean hasLoadFailCnt;
    private boolean hasLoadSuccCnt;
    private boolean hasLocFailCnt;
    private boolean hasLocSuccCnt;
    private int loadSuccCnt_ = 0;
    private int loadFailCnt_ = 0;
    private int locSuccCnt_ = 0;
    private int locFailCnt_ = 0;

    public StatData() {
        List<Integer> list = Collections.EMPTY_LIST;
        this.accs_ = list;
        this.costs_ = list;
        this.cachedSize = -1;
    }

    public static StatData parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (StatData) new StatData().mergeFrom(bArr);
    }

    public StatData addAccs(int i10) {
        if (this.accs_.isEmpty()) {
            this.accs_ = new ArrayList();
        }
        this.accs_.add(Integer.valueOf(i10));
        return this;
    }

    public StatData addCosts(int i10) {
        if (this.costs_.isEmpty()) {
            this.costs_ = new ArrayList();
        }
        this.costs_.add(Integer.valueOf(i10));
        return this;
    }

    public final StatData clear() {
        clearLoadSuccCnt();
        clearLoadFailCnt();
        clearLocSuccCnt();
        clearLocFailCnt();
        clearAccs();
        clearCosts();
        this.cachedSize = -1;
        return this;
    }

    public StatData clearAccs() {
        this.accs_ = Collections.EMPTY_LIST;
        return this;
    }

    public StatData clearCosts() {
        this.costs_ = Collections.EMPTY_LIST;
        return this;
    }

    public StatData clearLoadFailCnt() {
        this.hasLoadFailCnt = false;
        this.loadFailCnt_ = 0;
        return this;
    }

    public StatData clearLoadSuccCnt() {
        this.hasLoadSuccCnt = false;
        this.loadSuccCnt_ = 0;
        return this;
    }

    public StatData clearLocFailCnt() {
        this.hasLocFailCnt = false;
        this.locFailCnt_ = 0;
        return this;
    }

    public StatData clearLocSuccCnt() {
        this.hasLocSuccCnt = false;
        this.locSuccCnt_ = 0;
        return this;
    }

    public int getAccs(int i10) {
        return this.accs_.get(i10).intValue();
    }

    public int getAccsCount() {
        return this.accs_.size();
    }

    public List<Integer> getAccsList() {
        return this.accs_;
    }

    @Override // com.google.protobuf.micro.MessageMicro
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getCosts(int i10) {
        return this.costs_.get(i10).intValue();
    }

    public int getCostsCount() {
        return this.costs_.size();
    }

    public List<Integer> getCostsList() {
        return this.costs_;
    }

    public int getLoadFailCnt() {
        return this.loadFailCnt_;
    }

    public int getLoadSuccCnt() {
        return this.loadSuccCnt_;
    }

    public int getLocFailCnt() {
        return this.locFailCnt_;
    }

    public int getLocSuccCnt() {
        return this.locSuccCnt_;
    }

    @Override // com.google.protobuf.micro.MessageMicro
    public int getSerializedSize() {
        int iComputeInt32SizeNoTag = 0;
        int iComputeInt32Size = hasLoadSuccCnt() ? CodedOutputStreamMicro.computeInt32Size(1, getLoadSuccCnt()) : 0;
        if (hasLoadFailCnt()) {
            iComputeInt32Size += CodedOutputStreamMicro.computeInt32Size(2, getLoadFailCnt());
        }
        if (hasLocSuccCnt()) {
            iComputeInt32Size += CodedOutputStreamMicro.computeInt32Size(3, getLocSuccCnt());
        }
        if (hasLocFailCnt()) {
            iComputeInt32Size += CodedOutputStreamMicro.computeInt32Size(4, getLocFailCnt());
        }
        Iterator<Integer> it = getAccsList().iterator();
        int iComputeInt32SizeNoTag2 = 0;
        while (it.hasNext()) {
            iComputeInt32SizeNoTag2 += CodedOutputStreamMicro.computeInt32SizeNoTag(it.next().intValue());
        }
        int size = iComputeInt32Size + iComputeInt32SizeNoTag2 + getAccsList().size();
        Iterator<Integer> it2 = getCostsList().iterator();
        while (it2.hasNext()) {
            iComputeInt32SizeNoTag += CodedOutputStreamMicro.computeInt32SizeNoTag(it2.next().intValue());
        }
        int size2 = size + iComputeInt32SizeNoTag + getCostsList().size();
        this.cachedSize = size2;
        return size2;
    }

    public boolean hasLoadFailCnt() {
        return this.hasLoadFailCnt;
    }

    public boolean hasLoadSuccCnt() {
        return this.hasLoadSuccCnt;
    }

    public boolean hasLocFailCnt() {
        return this.hasLocFailCnt;
    }

    public boolean hasLocSuccCnt() {
        return this.hasLocSuccCnt;
    }

    public final boolean isInitialized() {
        return true;
    }

    @Override // com.google.protobuf.micro.MessageMicro
    public StatData mergeFrom(CodedInputStreamMicro codedInputStreamMicro) throws IOException {
        while (true) {
            int tag = codedInputStreamMicro.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 8) {
                setLoadSuccCnt(codedInputStreamMicro.readInt32());
            } else if (tag == 16) {
                setLoadFailCnt(codedInputStreamMicro.readInt32());
            } else if (tag == 24) {
                setLocSuccCnt(codedInputStreamMicro.readInt32());
            } else if (tag == 32) {
                setLocFailCnt(codedInputStreamMicro.readInt32());
            } else if (tag == 40) {
                addAccs(codedInputStreamMicro.readInt32());
            } else if (tag == 48) {
                addCosts(codedInputStreamMicro.readInt32());
            } else if (!parseUnknownField(codedInputStreamMicro, tag)) {
                break;
            }
        }
        return this;
    }

    public StatData setAccs(int i10, int i11) {
        this.accs_.set(i10, Integer.valueOf(i11));
        return this;
    }

    public StatData setCosts(int i10, int i11) {
        this.costs_.set(i10, Integer.valueOf(i11));
        return this;
    }

    public StatData setLoadFailCnt(int i10) {
        this.hasLoadFailCnt = true;
        this.loadFailCnt_ = i10;
        return this;
    }

    public StatData setLoadSuccCnt(int i10) {
        this.hasLoadSuccCnt = true;
        this.loadSuccCnt_ = i10;
        return this;
    }

    public StatData setLocFailCnt(int i10) {
        this.hasLocFailCnt = true;
        this.locFailCnt_ = i10;
        return this;
    }

    public StatData setLocSuccCnt(int i10) {
        this.hasLocSuccCnt = true;
        this.locSuccCnt_ = i10;
        return this;
    }

    @Override // com.google.protobuf.micro.MessageMicro
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasLoadSuccCnt()) {
            codedOutputStreamMicro.writeInt32(1, getLoadSuccCnt());
        }
        if (hasLoadFailCnt()) {
            codedOutputStreamMicro.writeInt32(2, getLoadFailCnt());
        }
        if (hasLocSuccCnt()) {
            codedOutputStreamMicro.writeInt32(3, getLocSuccCnt());
        }
        if (hasLocFailCnt()) {
            codedOutputStreamMicro.writeInt32(4, getLocFailCnt());
        }
        Iterator<Integer> it = getAccsList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.writeInt32(5, it.next().intValue());
        }
        Iterator<Integer> it2 = getCostsList().iterator();
        while (it2.hasNext()) {
            codedOutputStreamMicro.writeInt32(6, it2.next().intValue());
        }
    }

    public static StatData parseFrom(CodedInputStreamMicro codedInputStreamMicro) throws IOException {
        return new StatData().mergeFrom(codedInputStreamMicro);
    }
}
