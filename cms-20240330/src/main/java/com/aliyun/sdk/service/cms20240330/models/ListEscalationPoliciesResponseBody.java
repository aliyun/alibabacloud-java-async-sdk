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
 * {@link ListEscalationPoliciesResponseBody} extends {@link TeaModel}
 *
 * <p>ListEscalationPoliciesResponseBody</p>
 */
public class ListEscalationPoliciesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("escalationPolicyList")
    private java.util.List<IncidentEscalationPolicyForView> escalationPolicyList;

    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ListEscalationPoliciesResponseBody(Builder builder) {
        this.escalationPolicyList = builder.escalationPolicyList;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListEscalationPoliciesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return escalationPolicyList
     */
    public java.util.List<IncidentEscalationPolicyForView> getEscalationPolicyList() {
        return this.escalationPolicyList;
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
        private java.util.List<IncidentEscalationPolicyForView> escalationPolicyList; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListEscalationPoliciesResponseBody model) {
            this.escalationPolicyList = model.escalationPolicyList;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of alert escalation policies returned on the current page.</p>
         */
        public Builder escalationPolicyList(java.util.List<IncidentEscalationPolicyForView> escalationPolicyList) {
            this.escalationPolicyList = escalationPolicyList;
            return this;
        }

        /**
         * <p>The maximum number of entries returned in the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token used to retrieve the next page. To retrieve the next page, pass this value to the nextToken request parameter. Pagination ends when the token is empty. Even if the number of entries on the current page reaches the value of maxResults, the next page may still be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>ZXhhbXBsZS1jdXJzb3ItMQ==</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>cms_7c4b26d4eb314f7b829ae2fe78965103</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListEscalationPoliciesResponseBody build() {
            return new ListEscalationPoliciesResponseBody(this);
        } 

    } 

}
