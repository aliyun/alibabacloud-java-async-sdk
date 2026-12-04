// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link ListQuotaRoutingRulesResponseBody} extends {@link TeaModel}
 *
 * <p>ListQuotaRoutingRulesResponseBody</p>
 */
public class ListQuotaRoutingRulesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private java.util.List<String> data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ListQuotaRoutingRulesResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListQuotaRoutingRulesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.List<String> getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<String> data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListQuotaRoutingRulesResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of routing rule names for the specified sub-quota.</p>
         */
        public Builder data(java.util.List<String> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The ID of the request. You can use the request ID to query request logs and troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListQuotaRoutingRulesResponseBody build() {
            return new ListQuotaRoutingRulesResponseBody(this);
        } 

    } 

}
