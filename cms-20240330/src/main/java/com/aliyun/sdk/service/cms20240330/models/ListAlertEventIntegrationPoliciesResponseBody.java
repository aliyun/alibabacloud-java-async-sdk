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
 * {@link ListAlertEventIntegrationPoliciesResponseBody} extends {@link TeaModel}
 *
 * <p>ListAlertEventIntegrationPoliciesResponseBody</p>
 */
public class ListAlertEventIntegrationPoliciesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("alertEventIntegrationPolicyList")
    private java.util.List<AlertEventIntegrationPolicyForView> alertEventIntegrationPolicyList;

    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ListAlertEventIntegrationPoliciesResponseBody(Builder builder) {
        this.alertEventIntegrationPolicyList = builder.alertEventIntegrationPolicyList;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAlertEventIntegrationPoliciesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return alertEventIntegrationPolicyList
     */
    public java.util.List<AlertEventIntegrationPolicyForView> getAlertEventIntegrationPolicyList() {
        return this.alertEventIntegrationPolicyList;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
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
        private java.util.List<AlertEventIntegrationPolicyForView> alertEventIntegrationPolicyList; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListAlertEventIntegrationPoliciesResponseBody model) {
            this.alertEventIntegrationPolicyList = model.alertEventIntegrationPolicyList;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of integrations.</p>
         */
        public Builder alertEventIntegrationPolicyList(java.util.List<AlertEventIntegrationPolicyForView> alertEventIntegrationPolicyList) {
            this.alertEventIntegrationPolicyList = alertEventIntegrationPolicyList;
            return this;
        }

        /**
         * <p>The maximum number of results returned.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token.</p>
         * 
         * <strong>example:</strong>
         * <p>OCAQV0pBqldexv7EidbIZw==</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>264C3E89-BE6E-5F82-A484-CE9C2196C7DC</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListAlertEventIntegrationPoliciesResponseBody build() {
            return new ListAlertEventIntegrationPoliciesResponseBody(this);
        } 

    } 

}
