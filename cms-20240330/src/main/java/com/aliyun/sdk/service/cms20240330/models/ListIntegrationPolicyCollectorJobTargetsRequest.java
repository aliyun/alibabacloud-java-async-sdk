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
 * {@link ListIntegrationPolicyCollectorJobTargetsRequest} extends {@link RequestModel}
 *
 * <p>ListIntegrationPolicyCollectorJobTargetsRequest</p>
 */
public class ListIntegrationPolicyCollectorJobTargetsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("bindResourceId")
    private String bindResourceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("collectorName")
    private String collectorName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("collectorReleaseName")
    private String collectorReleaseName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("integrationPolicyId")
    private String integrationPolicyId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("jobName")
    private String jobName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("jobNameFilter")
    private String jobNameFilter;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("labels")
    private java.util.Map<String, String> labels;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private String maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("state")
    private String state;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("targetIp")
    private String targetIp;

    private ListIntegrationPolicyCollectorJobTargetsRequest(Builder builder) {
        super(builder);
        this.bindResourceId = builder.bindResourceId;
        this.collectorName = builder.collectorName;
        this.collectorReleaseName = builder.collectorReleaseName;
        this.integrationPolicyId = builder.integrationPolicyId;
        this.jobName = builder.jobName;
        this.jobNameFilter = builder.jobNameFilter;
        this.labels = builder.labels;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.state = builder.state;
        this.targetIp = builder.targetIp;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListIntegrationPolicyCollectorJobTargetsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return bindResourceId
     */
    public String getBindResourceId() {
        return this.bindResourceId;
    }

    /**
     * @return collectorName
     */
    public String getCollectorName() {
        return this.collectorName;
    }

    /**
     * @return collectorReleaseName
     */
    public String getCollectorReleaseName() {
        return this.collectorReleaseName;
    }

    /**
     * @return integrationPolicyId
     */
    public String getIntegrationPolicyId() {
        return this.integrationPolicyId;
    }

    /**
     * @return jobName
     */
    public String getJobName() {
        return this.jobName;
    }

    /**
     * @return jobNameFilter
     */
    public String getJobNameFilter() {
        return this.jobNameFilter;
    }

    /**
     * @return labels
     */
    public java.util.Map<String, String> getLabels() {
        return this.labels;
    }

    /**
     * @return maxResults
     */
    public String getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return state
     */
    public String getState() {
        return this.state;
    }

    /**
     * @return targetIp
     */
    public String getTargetIp() {
        return this.targetIp;
    }

    public static final class Builder extends Request.Builder<ListIntegrationPolicyCollectorJobTargetsRequest, Builder> {
        private String bindResourceId; 
        private String collectorName; 
        private String collectorReleaseName; 
        private String integrationPolicyId; 
        private String jobName; 
        private String jobNameFilter; 
        private java.util.Map<String, String> labels; 
        private String maxResults; 
        private String nextToken; 
        private String state; 
        private String targetIp; 

        private Builder() {
            super();
        } 

        private Builder(ListIntegrationPolicyCollectorJobTargetsRequest request) {
            super(request);
            this.bindResourceId = request.bindResourceId;
            this.collectorName = request.collectorName;
            this.collectorReleaseName = request.collectorReleaseName;
            this.integrationPolicyId = request.integrationPolicyId;
            this.jobName = request.jobName;
            this.jobNameFilter = request.jobNameFilter;
            this.labels = request.labels;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.state = request.state;
            this.targetIp = request.targetIp;
        } 

        /**
         * <p>The bound resource ID. This parameter is used when the policy ID is unavailable in container scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>ca1234b1234567abc1def2a34b56789ab</p>
         */
        public Builder bindResourceId(String bindResourceId) {
            this.putQueryParameter("bindResourceId", bindResourceId);
            this.bindResourceId = bindResourceId;
            return this;
        }

        /**
         * <p>The name of the collector used in scenarios without a release. You can obtain the collectorName from the response of ListIntegrationPolicyCollectors and pass it together with integrationPolicyId.</p>
         * 
         * <strong>example:</strong>
         * <p>sample-probe</p>
         */
        public Builder collectorName(String collectorName) {
            this.putQueryParameter("collectorName", collectorName);
            this.collectorName = collectorName;
            return this;
        }

        /**
         * <p>The release name of the collector.</p>
         * 
         * <strong>example:</strong>
         * <p>collector:sample-probe:sample:policy-1a2345678b9c01234d5678901ef2a345</p>
         */
        public Builder collectorReleaseName(String collectorReleaseName) {
            this.putQueryParameter("collectorReleaseName", collectorReleaseName);
            this.collectorReleaseName = collectorReleaseName;
            return this;
        }

        /**
         * <p>The policy ID.</p>
         * 
         * <strong>example:</strong>
         * <p>policy-1a2345678b9c01234d5678901ef2a345</p>
         */
        public Builder integrationPolicyId(String integrationPolicyId) {
            this.putQueryParameter("integrationPolicyId", integrationPolicyId);
            this.integrationPolicyId = integrationPolicyId;
            return this;
        }

        /**
         * <p>The job name. If this parameter is specified, the target list is queried.</p>
         * 
         * <strong>example:</strong>
         * <p>prometheus</p>
         */
        public Builder jobName(String jobName) {
            this.putQueryParameter("jobName", jobName);
            this.jobName = jobName;
            return this;
        }

        /**
         * <p>The keyword used to filter collection tasks by performing a contains match on the task name.</p>
         * 
         * <strong>example:</strong>
         * <p>prom</p>
         */
        public Builder jobNameFilter(String jobNameFilter) {
            this.putQueryParameter("jobNameFilter", jobNameFilter);
            this.jobNameFilter = jobNameFilter;
            return this;
        }

        /**
         * <p>The service discovery or target labels. This parameter takes effect only when the target list is queried.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;job&quot;:&quot;prometheus&quot;}</p>
         */
        public Builder labels(java.util.Map<String, String> labels) {
            String labelsShrink = shrink(labels, "labels", "json");
            this.putQueryParameter("labels", labelsShrink);
            this.labels = labels;
            return this;
        }

        /**
         * <p>The maximum number of entries to return on a single page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(String maxResults) {
            this.putQueryParameter("maxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token.</p>
         * 
         * <strong>example:</strong>
         * <p>pagecursor0000000000000000000000000000000000000000000000000000000000000000000002</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The target state, such as up, down, or unknown. This parameter takes effect only when the target list is queried.</p>
         * 
         * <strong>example:</strong>
         * <p>down</p>
         */
        public Builder state(String state) {
            this.putQueryParameter("state", state);
            this.state = state;
            return this;
        }

        /**
         * <p>The target IP address. This parameter takes effect only when the target list is queried.</p>
         * 
         * <strong>example:</strong>
         * <p>127.0.0.1</p>
         */
        public Builder targetIp(String targetIp) {
            this.putQueryParameter("targetIp", targetIp);
            this.targetIp = targetIp;
            return this;
        }

        @Override
        public ListIntegrationPolicyCollectorJobTargetsRequest build() {
            return new ListIntegrationPolicyCollectorJobTargetsRequest(this);
        } 

    } 

}
