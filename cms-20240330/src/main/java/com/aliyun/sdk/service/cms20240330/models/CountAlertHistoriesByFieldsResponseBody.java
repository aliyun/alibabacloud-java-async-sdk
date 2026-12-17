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
 * {@link CountAlertHistoriesByFieldsResponseBody} extends {@link TeaModel}
 *
 * <p>CountAlertHistoriesByFieldsResponseBody</p>
 */
public class CountAlertHistoriesByFieldsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private java.util.Map<String, java.util.Map<String, ?>> data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("totalCount")
    private Long totalCount;

    private CountAlertHistoriesByFieldsResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CountAlertHistoriesByFieldsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.Map<String, java.util.Map<String, ?>> getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.Map<String, java.util.Map<String, ?>> data; 
        private String requestId; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(CountAlertHistoriesByFieldsResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The aggregation data. The key is the name of the field used for grouping.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;workspace&quot;:{&quot;test2&quot;:15}}</p>
         */
        public Builder data(java.util.Map<String, java.util.Map<String, ?>> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>350779DC-980D-58FD-BECB-D2275D2487CA</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of alert history records that meet the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>6370</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public CountAlertHistoriesByFieldsResponseBody build() {
            return new CountAlertHistoriesByFieldsResponseBody(this);
        } 

    } 

}
