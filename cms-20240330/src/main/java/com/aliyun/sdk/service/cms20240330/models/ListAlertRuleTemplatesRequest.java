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
 * {@link ListAlertRuleTemplatesRequest} extends {@link RequestModel}
 *
 * <p>ListAlertRuleTemplatesRequest</p>
 */
public class ListAlertRuleTemplatesRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("alertRuleTemplateId")
    private String alertRuleTemplateId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("bizSource")
    private String bizSource;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("includeDetails")
    private Boolean includeDetails;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    private ListAlertRuleTemplatesRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.alertRuleTemplateId = builder.alertRuleTemplateId;
        this.bizSource = builder.bizSource;
        this.includeDetails = builder.includeDetails;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAlertRuleTemplatesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return alertRuleTemplateId
     */
    public String getAlertRuleTemplateId() {
        return this.alertRuleTemplateId;
    }

    /**
     * @return bizSource
     */
    public String getBizSource() {
        return this.bizSource;
    }

    /**
     * @return includeDetails
     */
    public Boolean getIncludeDetails() {
        return this.includeDetails;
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

    public static final class Builder extends Request.Builder<ListAlertRuleTemplatesRequest, Builder> {
        private String regionId; 
        private String alertRuleTemplateId; 
        private String bizSource; 
        private Boolean includeDetails; 
        private Integer maxResults; 
        private String nextToken; 

        private Builder() {
            super();
        } 

        private Builder(ListAlertRuleTemplatesRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.alertRuleTemplateId = request.alertRuleTemplateId;
            this.bizSource = request.bizSource;
            this.includeDetails = request.includeDetails;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The UUID of the alert rule template.</p>
         * 
         * <strong>example:</strong>
         * <p>a1b2c3d4-e5f6-7890-1234-567890abcdef</p>
         */
        public Builder alertRuleTemplateId(String alertRuleTemplateId) {
            this.putQueryParameter("alertRuleTemplateId", alertRuleTemplateId);
            this.alertRuleTemplateId = alertRuleTemplateId;
            return this;
        }

        /**
         * <p>The business source (monitoring type). Valid values:</p>
         * <ul>
         * <li>CI: CloudInsight.</li>
         * <li>CMS_ENT: Hybrid Cloud Monitoring.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CMS_ENT</p>
         */
        public Builder bizSource(String bizSource) {
            this.putQueryParameter("bizSource", bizSource);
            this.bizSource = bizSource;
            return this;
        }

        /**
         * <p>Specifies whether to include the detailed information of the templates. If this parameter is set to false, only the alertTemplateId, displayNameCn, displayNameEn, descriptionCn, and descriptionEn fields are returned.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder includeDetails(Boolean includeDetails) {
            this.putQueryParameter("includeDetails", includeDetails);
            this.includeDetails = includeDetails;
            return this;
        }

        /**
         * <p>The maximum number of results to return per request.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("maxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The page number to query. The value starts from 1 and is passed as a string. When you query the next page based on the previous response, pass the page number before the first hyphen in the nextToken value of the response.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        @Override
        public ListAlertRuleTemplatesRequest build() {
            return new ListAlertRuleTemplatesRequest(this);
        } 

    } 

}
