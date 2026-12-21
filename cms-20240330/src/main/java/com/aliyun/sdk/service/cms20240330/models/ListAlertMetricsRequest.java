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
 * {@link ListAlertMetricsRequest} extends {@link RequestModel}
 *
 * <p>ListAlertMetricsRequest</p>
 */
public class ListAlertMetricsRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("alertMetricId")
    private String alertMetricId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("group")
    private String group;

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

    private ListAlertMetricsRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.alertMetricId = builder.alertMetricId;
        this.group = builder.group;
        this.includeDetails = builder.includeDetails;
        this.lang = builder.lang;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAlertMetricsRequest create() {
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
     * @return alertMetricId
     */
    public String getAlertMetricId() {
        return this.alertMetricId;
    }

    /**
     * @return group
     */
    public String getGroup() {
        return this.group;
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

    public static final class Builder extends Request.Builder<ListAlertMetricsRequest, Builder> {
        private String regionId; 
        private String alertMetricId; 
        private String group; 
        private Boolean includeDetails; 
        private String lang; 
        private Integer maxResults; 
        private String nextToken; 

        private Builder() {
            super();
        } 

        private Builder(ListAlertMetricsRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.alertMetricId = request.alertMetricId;
            this.group = request.group;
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
         * <p>The unique ID of the metric.</p>
         * 
         * <strong>example:</strong>
         * <p>cpu.usage</p>
         */
        public Builder alertMetricId(String alertMetricId) {
            this.putQueryParameter("alertMetricId", alertMetricId);
            this.alertMetricId = alertMetricId;
            return this;
        }

        /**
         * <p>The metric group ID used to filter metrics within the group.</p>
         * 
         * <strong>example:</strong>
         * <p>web-service-group</p>
         */
        public Builder group(String group) {
            this.putQueryParameter("group", group);
            this.group = group;
            return this;
        }

        /**
         * <p>Specifies whether to include detail fields such as exprTemplate, params, and filters.</p>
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
         * <p>Specifies the language for the alert metric text. If you pass <code>en</code> (case-insensitive), the English metric data is used. If you omit this parameter or pass other values, the default metric data is used.</p>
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
         * <p>1004</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("maxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The page number to query, passed as a string. The starting page and default page are both page 1.</p>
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
        public ListAlertMetricsRequest build() {
            return new ListAlertMetricsRequest(this);
        } 

    } 

}
