// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link UpdateUserClawResponseBody} extends {@link TeaModel}
 *
 * <p>UpdateUserClawResponseBody</p>
 */
public class UpdateUserClawResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private UpdateUserClawResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateUserClawResponseBody create() {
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

        private Builder(UpdateUserClawResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * Data.
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * RequestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public UpdateUserClawResponseBody build() {
            return new UpdateUserClawResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link UpdateUserClawResponseBody} extends {@link TeaModel}
     *
     * <p>UpdateUserClawResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ClawId")
        private String clawId;

        private Data(Builder builder) {
            this.clawId = builder.clawId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return clawId
         */
        public String getClawId() {
            return this.clawId;
        }

        public static final class Builder {
            private String clawId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.clawId = model.clawId;
            } 

            /**
             * ClawId.
             */
            public Builder clawId(String clawId) {
                this.clawId = clawId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
