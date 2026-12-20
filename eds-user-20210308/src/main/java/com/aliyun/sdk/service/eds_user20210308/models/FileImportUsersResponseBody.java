// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_user20210308.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link FileImportUsersResponseBody} extends {@link TeaModel}
 *
 * <p>FileImportUsersResponseBody</p>
 */
public class FileImportUsersResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("BatchNo")
    private Long batchNo;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private FileImportUsersResponseBody(Builder builder) {
        this.batchNo = builder.batchNo;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static FileImportUsersResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return batchNo
     */
    public Long getBatchNo() {
        return this.batchNo;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Long batchNo; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(FileImportUsersResponseBody model) {
            this.batchNo = model.batchNo;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The batch number of the current user import.</p>
         * 
         * <strong>example:</strong>
         * <p>1000123456789012</p>
         */
        public Builder batchNo(Long batchNo) {
            this.batchNo = batchNo;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public FileImportUsersResponseBody build() {
            return new FileImportUsersResponseBody(this);
        } 

    } 

}
