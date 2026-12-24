// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.imm20200930.models;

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
 * {@link ListBatchesResponseBody} extends {@link TeaModel}
 *
 * <p>ListBatchesResponseBody</p>
 */
public class ListBatchesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Batches")
    private java.util.List<DataIngestion> batches;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListBatchesResponseBody(Builder builder) {
        this.batches = builder.batches;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListBatchesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return batches
     */
    public java.util.List<DataIngestion> getBatches() {
        return this.batches;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<DataIngestion> batches; 
        private String nextToken; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListBatchesResponseBody model) {
            this.batches = model.batches;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of batch tasks.</p>
         */
        public Builder batches(java.util.List<DataIngestion> batches) {
            this.batches = batches;
            return this;
        }

        /**
         * <p>The pagination token.
         * If the total number of files exceeds the value of MaxResults, this token is used for pagination. The list of file information is returned in lexicographical order starting from the NextToken value.
         * Leave this parameter empty when you call this operation for the first time.</p>
         * 
         * <strong>example:</strong>
         * <p>MTIzNDU2Nzg6aW1tdGVzdDpleGFtcGxlYnVja2V0OmRhdGFzZXQwMDE6b3NzOi8vZXhhbXBsZWJ1Y2tldC9zYW1wbGVvYmplY3QxLmpw****</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>FEDC9B1F-30F2-4C1F-8ED2-B7860187****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListBatchesResponseBody build() {
            return new ListBatchesResponseBody(this);
        } 

    } 

}
