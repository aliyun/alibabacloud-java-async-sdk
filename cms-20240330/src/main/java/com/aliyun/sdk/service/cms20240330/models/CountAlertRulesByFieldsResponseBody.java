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
 * {@link CountAlertRulesByFieldsResponseBody} extends {@link TeaModel}
 *
 * <p>CountAlertRulesByFieldsResponseBody</p>
 */
public class CountAlertRulesByFieldsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private java.util.Map<String, java.util.Map<String, ?>> data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("totalCount")
    private String totalCount;

    private CountAlertRulesByFieldsResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CountAlertRulesByFieldsResponseBody create() {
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
    public String getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.Map<String, java.util.Map<String, ?>> data; 
        private String requestId; 
        private String totalCount; 

        private Builder() {
        } 

        private Builder(CountAlertRulesByFieldsResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The key is the name of the field used for grouping.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;level&quot;:{&quot;CRITICAL&quot;:1}}</p>
         */
        public Builder data(java.util.Map<String, java.util.Map<String, ?>> data) {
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

        /**
         * <p>The total number of rules that meet the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>66</p>
         */
        public Builder totalCount(String totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public CountAlertRulesByFieldsResponseBody build() {
            return new CountAlertRulesByFieldsResponseBody(this);
        } 

    } 

}
