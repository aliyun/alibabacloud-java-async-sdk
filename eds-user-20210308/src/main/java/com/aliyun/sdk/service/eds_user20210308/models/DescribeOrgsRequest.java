// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_user20210308.models;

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
 * {@link DescribeOrgsRequest} extends {@link RequestModel}
 *
 * <p>DescribeOrgsRequest</p>
 */
public class DescribeOrgsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessChannel")
    private String businessChannel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IncludeOrgIds")
    private java.util.List<String> includeOrgIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IsQueryAllSubOrgs")
    private Boolean isQueryAllSubOrgs;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    @com.aliyun.core.annotation.Validation(maximum = 500, minimum = 1)
    private Long maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrgName")
    private String orgName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ParentOrgId")
    private String parentOrgId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ShowExtras")
    private java.util.Map<String, ?> showExtras;

    private DescribeOrgsRequest(Builder builder) {
        super(builder);
        this.businessChannel = builder.businessChannel;
        this.includeOrgIds = builder.includeOrgIds;
        this.isQueryAllSubOrgs = builder.isQueryAllSubOrgs;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.orgName = builder.orgName;
        this.parentOrgId = builder.parentOrgId;
        this.showExtras = builder.showExtras;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeOrgsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return businessChannel
     */
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    /**
     * @return includeOrgIds
     */
    public java.util.List<String> getIncludeOrgIds() {
        return this.includeOrgIds;
    }

    /**
     * @return isQueryAllSubOrgs
     */
    public Boolean getIsQueryAllSubOrgs() {
        return this.isQueryAllSubOrgs;
    }

    /**
     * @return maxResults
     */
    public Long getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return orgName
     */
    public String getOrgName() {
        return this.orgName;
    }

    /**
     * @return parentOrgId
     */
    public String getParentOrgId() {
        return this.parentOrgId;
    }

    /**
     * @return showExtras
     */
    public java.util.Map<String, ?> getShowExtras() {
        return this.showExtras;
    }

    public static final class Builder extends Request.Builder<DescribeOrgsRequest, Builder> {
        private String businessChannel; 
        private java.util.List<String> includeOrgIds; 
        private Boolean isQueryAllSubOrgs; 
        private Long maxResults; 
        private String nextToken; 
        private String orgName; 
        private String parentOrgId; 
        private java.util.Map<String, ?> showExtras; 

        private Builder() {
            super();
        } 

        private Builder(DescribeOrgsRequest request) {
            super(request);
            this.businessChannel = request.businessChannel;
            this.includeOrgIds = request.includeOrgIds;
            this.isQueryAllSubOrgs = request.isQueryAllSubOrgs;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.orgName = request.orgName;
            this.parentOrgId = request.parentOrgId;
            this.showExtras = request.showExtras;
        } 

        /**
         * <p>The business channel.</p>
         * 
         * <strong>example:</strong>
         * <p>ENTERPRISE</p>
         */
        public Builder businessChannel(String businessChannel) {
            this.putQueryParameter("BusinessChannel", businessChannel);
            this.businessChannel = businessChannel;
            return this;
        }

        /**
         * <p>The list of organization IDs to query.</p>
         */
        public Builder includeOrgIds(java.util.List<String> includeOrgIds) {
            this.putQueryParameter("IncludeOrgIds", includeOrgIds);
            this.includeOrgIds = includeOrgIds;
            return this;
        }

        /**
         * <p>Specifies whether to query all subordinate organizations when a parent organization is specified.</p>
         */
        public Builder isQueryAllSubOrgs(Boolean isQueryAllSubOrgs) {
            this.putQueryParameter("IsQueryAllSubOrgs", isQueryAllSubOrgs);
            this.isQueryAllSubOrgs = isQueryAllSubOrgs;
            return this;
        }

        /**
         * <p>The maximum number of results to return. Valid values: 1 to 100. Default value: 100.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Long maxResults) {
            this.putQueryParameter("MaxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token. Set the value to the NextToken parameter returned by the previous API call.</p>
         * 
         * <strong>example:</strong>
         * <p>AAAAAV3MpHK****</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The name of the organization.</p>
         * 
         * <strong>example:</strong>
         * <p>Product Department</p>
         */
        public Builder orgName(String orgName) {
            this.putQueryParameter("OrgName", orgName);
            this.orgName = orgName;
            return this;
        }

        /**
         * <p>The ID of the parent organization.</p>
         * 
         * <strong>example:</strong>
         * <p>org-11fs****</p>
         */
        public Builder parentOrgId(String parentOrgId) {
            this.putQueryParameter("ParentOrgId", parentOrgId);
            this.parentOrgId = parentOrgId;
            return this;
        }

        /**
         * <p>The switch mapping for additional response information. This parameter controls whether to return organization paths and resource policy information.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;OrgPath&quot;:true}</p>
         */
        public Builder showExtras(java.util.Map<String, ?> showExtras) {
            String showExtrasShrink = shrink(showExtras, "ShowExtras", "json");
            this.putQueryParameter("ShowExtras", showExtrasShrink);
            this.showExtras = showExtras;
            return this;
        }

        @Override
        public DescribeOrgsRequest build() {
            return new DescribeOrgsRequest(this);
        } 

    } 

}
