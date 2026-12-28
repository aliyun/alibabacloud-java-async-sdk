// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link CountAlertHistoriesByTimeResponseBody} extends {@link TeaModel}
 *
 * <p>CountAlertHistoriesByTimeResponseBody</p>
 */
public class CountAlertHistoriesByTimeResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private CountAlertHistoriesByTimeResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CountAlertHistoriesByTimeResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.List<Data> getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<Data> data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(CountAlertHistoriesByTimeResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of time series statistical data. Each element represents the data at a specific point in time.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>8FDE2569-626B-5176-9844-28877A*****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public CountAlertHistoriesByTimeResponseBody build() {
            return new CountAlertHistoriesByTimeResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CountAlertHistoriesByTimeResponseBody} extends {@link TeaModel}
     *
     * <p>CountAlertHistoriesByTimeResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("subGroupFieldValue")
        private String subGroupFieldValue;

        @com.aliyun.core.annotation.NameInMap("ts")
        private Long ts;

        @com.aliyun.core.annotation.NameInMap("value")
        private Long value;

        private Data(Builder builder) {
            this.subGroupFieldValue = builder.subGroupFieldValue;
            this.ts = builder.ts;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return subGroupFieldValue
         */
        public String getSubGroupFieldValue() {
            return this.subGroupFieldValue;
        }

        /**
         * @return ts
         */
        public Long getTs() {
            return this.ts;
        }

        /**
         * @return value
         */
        public Long getValue() {
            return this.value;
        }

        public static final class Builder {
            private String subGroupFieldValue; 
            private Long ts; 
            private Long value; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.subGroupFieldValue = model.subGroupFieldValue;
                this.ts = model.ts;
                this.value = model.value;
            } 

            /**
             * <p>The value of the sub-grouping query field. If the value is null, it represents the total count at this point in time.</p>
             * 
             * <strong>example:</strong>
             * <p>CRITICAL</p>
             */
            public Builder subGroupFieldValue(String subGroupFieldValue) {
                this.subGroupFieldValue = subGroupFieldValue;
                return this;
            }

            /**
             * <p>The timestamp corresponding to the statistical data point.</p>
             * 
             * <strong>example:</strong>
             * <p>1739866071668</p>
             */
            public Builder ts(Long ts) {
                this.ts = ts;
                return this;
            }

            /**
             * <p>The number of alert history records.</p>
             * 
             * <strong>example:</strong>
             * <p>15</p>
             */
            public Builder value(Long value) {
                this.value = value;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
