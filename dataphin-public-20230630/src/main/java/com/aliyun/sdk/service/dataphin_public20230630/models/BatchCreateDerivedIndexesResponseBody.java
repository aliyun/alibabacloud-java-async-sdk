// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataphin_public20230630.models;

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
 * {@link BatchCreateDerivedIndexesResponseBody} extends {@link TeaModel}
 *
 * <p>BatchCreateDerivedIndexesResponseBody</p>
 */
public class BatchCreateDerivedIndexesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private BatchCreateDerivedIndexesResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BatchCreateDerivedIndexesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private Integer httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(BatchCreateDerivedIndexesResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The result code of the request. If the request fails, check Message to troubleshoot parameter, permission, or business validation errors.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The mapping between the created derived metrics and their corresponding aggregate tables.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code of the request. The business success depends on Success and the specific operation result.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The result message of the request. If the request fails, use Code and RequestId to locate the issue.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The trace ID of the request. Provide this value when troubleshooting API errors. It cannot be used as a model ID or an asynchronous query credential.</p>
         * 
         * <strong>example:</strong>
         * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. If the value is false, check Code and Message. If the value is true, read Data.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public BatchCreateDerivedIndexesResponseBody build() {
            return new BatchCreateDerivedIndexesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link BatchCreateDerivedIndexesResponseBody} extends {@link TeaModel}
     *
     * <p>BatchCreateDerivedIndexesResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DerivedIndexId")
        private Long derivedIndexId;

        @com.aliyun.core.annotation.NameInMap("DomainSummaryId")
        private Long domainSummaryId;

        private Items(Builder builder) {
            this.derivedIndexId = builder.derivedIndexId;
            this.domainSummaryId = builder.domainSummaryId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return derivedIndexId
         */
        public Long getDerivedIndexId() {
            return this.derivedIndexId;
        }

        /**
         * @return domainSummaryId
         */
        public Long getDomainSummaryId() {
            return this.domainSummaryId;
        }

        public static final class Builder {
            private Long derivedIndexId; 
            private Long domainSummaryId; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.derivedIndexId = model.derivedIndexId;
                this.domainSummaryId = model.domainSummaryId;
            } 

            /**
             * <p>The ID of the newly created derived metric for this item. It can be used individually for UpdateDerivedIndex, or aggregated into DerivedIndexIdList to call SubmitDerivedIndex.</p>
             * 
             * <strong>example:</strong>
             * <p>223556</p>
             */
            public Builder derivedIndexId(Long derivedIndexId) {
                this.derivedIndexId = derivedIndexId;
                return this;
            }

            /**
             * <p>The ID of the aggregate table to which this item belongs. Multiple items may share the same aggregate table. Pass this value to the ModelId parameter of GetSummaryTable. Do not put it into DerivedIndexIdList.</p>
             * 
             * <strong>example:</strong>
             * <p>223553</p>
             */
            public Builder domainSummaryId(Long domainSummaryId) {
                this.domainSummaryId = domainSummaryId;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
    /**
     * 
     * {@link BatchCreateDerivedIndexesResponseBody} extends {@link TeaModel}
     *
     * <p>BatchCreateDerivedIndexesResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Items")
        private java.util.List<Items> items;

        private Data(Builder builder) {
            this.items = builder.items;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return items
         */
        public java.util.List<Items> getItems() {
            return this.items;
        }

        public static final class Builder {
            private java.util.List<Items> items; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.items = model.items;
            } 

            /**
             * <p>The items. The order corresponds one-to-one with Command.Items, matching by the same index starting from the first element.</p>
             */
            public Builder items(java.util.List<Items> items) {
                this.items = items;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
