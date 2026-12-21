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
 * {@link ListAlertMetricGroupsRequest} extends {@link RequestModel}
 *
 * <p>ListAlertMetricGroupsRequest</p>
 */
public class ListAlertMetricGroupsRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("alertMetricGroupId")
    private String alertMetricGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("alertMetricGroupIdPrefix")
    private String alertMetricGroupIdPrefix;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("datasourceType")
    private String datasourceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("includeDetails")
    private Boolean includeDetails;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    private ListAlertMetricGroupsRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.alertMetricGroupId = builder.alertMetricGroupId;
        this.alertMetricGroupIdPrefix = builder.alertMetricGroupIdPrefix;
        this.datasourceType = builder.datasourceType;
        this.includeDetails = builder.includeDetails;
        this.lang = builder.lang;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAlertMetricGroupsRequest create() {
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
     * @return alertMetricGroupId
     */
    public String getAlertMetricGroupId() {
        return this.alertMetricGroupId;
    }

    /**
     * @return alertMetricGroupIdPrefix
     */
    public String getAlertMetricGroupIdPrefix() {
        return this.alertMetricGroupIdPrefix;
    }

    /**
     * @return datasourceType
     */
    public String getDatasourceType() {
        return this.datasourceType;
    }

    /**
     * @return includeDetails
     */
    public Boolean getIncludeDetails() {
        return this.includeDetails;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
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

    public static final class Builder extends Request.Builder<ListAlertMetricGroupsRequest, Builder> {
        private String regionId; 
        private String alertMetricGroupId; 
        private String alertMetricGroupIdPrefix; 
        private String datasourceType; 
        private Boolean includeDetails; 
        private String lang; 
        private Integer maxResults; 
        private String nextToken; 

        private Builder() {
            super();
        } 

        private Builder(ListAlertMetricGroupsRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.alertMetricGroupId = request.alertMetricGroupId;
            this.alertMetricGroupIdPrefix = request.alertMetricGroupIdPrefix;
            this.datasourceType = request.datasourceType;
            this.includeDetails = request.includeDetails;
            this.lang = request.lang;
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
         * <p>The ID of the alert metric group.</p>
         * 
         * <strong>example:</strong>
         * <p>group-ecs</p>
         */
        public Builder alertMetricGroupId(String alertMetricGroupId) {
            this.putQueryParameter("alertMetricGroupId", alertMetricGroupId);
            this.alertMetricGroupId = alertMetricGroupId;
            return this;
        }

        /**
         * <p>Filters the results by the prefix of the alert metric group ID. If a non-empty value is specified, only groups whose IDs start with this value are returned.</p>
         * 
         * <strong>example:</strong>
         * <p>group-</p>
         */
        public Builder alertMetricGroupIdPrefix(String alertMetricGroupIdPrefix) {
            this.putQueryParameter("alertMetricGroupIdPrefix", alertMetricGroupIdPrefix);
            this.alertMetricGroupIdPrefix = alertMetricGroupIdPrefix;
            return this;
        }

        /**
         * <p>The data source type used to filter alert metric groups that support a specific data source type.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs</p>
         */
        public Builder datasourceType(String datasourceType) {
            this.putQueryParameter("datasourceType", datasourceType);
            this.datasourceType = datasourceType;
            return this;
        }

        /**
         * <p>Specifies whether to include configuration details such as params and filters.</p>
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
         * <p>Specifies the display language for the alert metric group content. If you specify <code>en</code>, the English version of the group content is queried. The value <code>en</code> is case-insensitive.</p>
         * 
         * <strong>example:</strong>
         * <p>en</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The maximum number of results to return.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("maxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token.</p>
         * 
         * <strong>example:</strong>
         * <p>aa9d0e569b880xxx</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        @Override
        public ListAlertMetricGroupsRequest build() {
            return new ListAlertMetricGroupsRequest(this);
        } 

    } 

}
