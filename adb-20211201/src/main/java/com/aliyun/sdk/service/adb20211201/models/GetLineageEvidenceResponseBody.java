// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.adb20211201.models;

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
 * {@link GetLineageEvidenceResponseBody} extends {@link TeaModel}
 *
 * <p>GetLineageEvidenceResponseBody</p>
 */
public class GetLineageEvidenceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetLineageEvidenceResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetLineageEvidenceResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetLineageEvidenceResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The details of the lineage evidence. If no corresponding evidence is found, the details are empty.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1AD222E9-E606-4A42-BF6D-8A4442913CEF</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetLineageEvidenceResponseBody build() {
            return new GetLineageEvidenceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetLineageEvidenceResponseBody} extends {@link TeaModel}
     *
     * <p>GetLineageEvidenceResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ProcessId")
        private String processId;

        @com.aliyun.core.annotation.NameInMap("RawSql")
        private String rawSql;

        private Data(Builder builder) {
            this.processId = builder.processId;
            this.rawSql = builder.rawSql;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return processId
         */
        public String getProcessId() {
            return this.processId;
        }

        /**
         * @return rawSql
         */
        public String getRawSql() {
            return this.rawSql;
        }

        public static final class Builder {
            private String processId; 
            private String rawSql; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.processId = model.processId;
                this.rawSql = model.rawSql;
            } 

            /**
             * <p>The process ID of the lineage evidence, which corresponds to the ProcessId in the request.</p>
             * 
             * <strong>example:</strong>
             * <p>202608061234567890</p>
             */
            public Builder processId(String processId) {
                this.processId = processId;
                return this;
            }

            /**
             * <p>The raw SQL recorded in the evidence, which may contain comments and literals. If the evidence originates from Spark, this field is an empty string.</p>
             * 
             * <strong>example:</strong>
             * <p>INSERT INTO sales.order_summary SELECT order_id, amount FROM sales.orders</p>
             */
            public Builder rawSql(String rawSql) {
                this.rawSql = rawSql;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
