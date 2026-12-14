// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.domain20180129.models;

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
 * {@link TransferInCheckMailTokenResponseBody} extends {@link TeaModel}
 *
 * <p>TransferInCheckMailTokenResponseBody</p>
 */
public class TransferInCheckMailTokenResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("FailList")
    private FailList failList;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SuccessList")
    private SuccessList successList;

    private TransferInCheckMailTokenResponseBody(Builder builder) {
        this.failList = builder.failList;
        this.requestId = builder.requestId;
        this.successList = builder.successList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TransferInCheckMailTokenResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return failList
     */
    public FailList getFailList() {
        return this.failList;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return successList
     */
    public SuccessList getSuccessList() {
        return this.successList;
    }

    public static final class Builder {
        private FailList failList; 
        private String requestId; 
        private SuccessList successList; 

        private Builder() {
        } 

        private Builder(TransferInCheckMailTokenResponseBody model) {
            this.failList = model.failList;
            this.requestId = model.requestId;
            this.successList = model.successList;
        } 

        /**
         * FailList.
         */
        public Builder failList(FailList failList) {
            this.failList = failList;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>AF7D4DCE-0776-47F2-A9B2-6FB85A87AA60</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * SuccessList.
         */
        public Builder successList(SuccessList successList) {
            this.successList = successList;
            return this;
        }

        public TransferInCheckMailTokenResponseBody build() {
            return new TransferInCheckMailTokenResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link TransferInCheckMailTokenResponseBody} extends {@link TeaModel}
     *
     * <p>TransferInCheckMailTokenResponseBody</p>
     */
    public static class FailList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FailDomain")
        private java.util.List<String> failDomain;

        private FailList(Builder builder) {
            this.failDomain = builder.failDomain;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FailList create() {
            return builder().build();
        }

        /**
         * @return failDomain
         */
        public java.util.List<String> getFailDomain() {
            return this.failDomain;
        }

        public static final class Builder {
            private java.util.List<String> failDomain; 

            private Builder() {
            } 

            private Builder(FailList model) {
                this.failDomain = model.failDomain;
            } 

            /**
             * FailDomain.
             */
            public Builder failDomain(java.util.List<String> failDomain) {
                this.failDomain = failDomain;
                return this;
            }

            public FailList build() {
                return new FailList(this);
            } 

        } 

    }
    /**
     * 
     * {@link TransferInCheckMailTokenResponseBody} extends {@link TeaModel}
     *
     * <p>TransferInCheckMailTokenResponseBody</p>
     */
    public static class SuccessList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("SuccessDomain")
        private java.util.List<String> successDomain;

        private SuccessList(Builder builder) {
            this.successDomain = builder.successDomain;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SuccessList create() {
            return builder().build();
        }

        /**
         * @return successDomain
         */
        public java.util.List<String> getSuccessDomain() {
            return this.successDomain;
        }

        public static final class Builder {
            private java.util.List<String> successDomain; 

            private Builder() {
            } 

            private Builder(SuccessList model) {
                this.successDomain = model.successDomain;
            } 

            /**
             * SuccessDomain.
             */
            public Builder successDomain(java.util.List<String> successDomain) {
                this.successDomain = successDomain;
                return this;
            }

            public SuccessList build() {
                return new SuccessList(this);
            } 

        } 

    }
}
