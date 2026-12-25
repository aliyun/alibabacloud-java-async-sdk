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
 * {@link ListIncidentEventsRequest} extends {@link RequestModel}
 *
 * <p>ListIncidentEventsRequest</p>
 */
public class ListIncidentEventsRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("arrayIndex")
    private String arrayIndex;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("dimension")
    private String dimension;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("endTime")
    private Long endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("groupBy")
    private String groupBy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("incidentUuid")
    private String incidentUuid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("labels")
    private String labels;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("resourceDomain")
    private String resourceDomain;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("resourceEntityId")
    private String resourceEntityId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("resourceEntityType")
    private String resourceEntityType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("resourceProps")
    private String resourceProps;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("resourceTags")
    private String resourceTags;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("severity")
    private String severity;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("startTime")
    private Long startTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("status")
    private Integer status;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("textIndex")
    private String textIndex;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("title")
    private String title;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    private ListIncidentEventsRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.arrayIndex = builder.arrayIndex;
        this.dimension = builder.dimension;
        this.endTime = builder.endTime;
        this.groupBy = builder.groupBy;
        this.incidentUuid = builder.incidentUuid;
        this.labels = builder.labels;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.resourceDomain = builder.resourceDomain;
        this.resourceEntityId = builder.resourceEntityId;
        this.resourceEntityType = builder.resourceEntityType;
        this.resourceProps = builder.resourceProps;
        this.resourceTags = builder.resourceTags;
        this.severity = builder.severity;
        this.startTime = builder.startTime;
        this.status = builder.status;
        this.textIndex = builder.textIndex;
        this.title = builder.title;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListIncidentEventsRequest create() {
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
     * @return arrayIndex
     */
    public String getArrayIndex() {
        return this.arrayIndex;
    }

    /**
     * @return dimension
     */
    public String getDimension() {
        return this.dimension;
    }

    /**
     * @return endTime
     */
    public Long getEndTime() {
        return this.endTime;
    }

    /**
     * @return groupBy
     */
    public String getGroupBy() {
        return this.groupBy;
    }

    /**
     * @return incidentUuid
     */
    public String getIncidentUuid() {
        return this.incidentUuid;
    }

    /**
     * @return labels
     */
    public String getLabels() {
        return this.labels;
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
     * @return resourceDomain
     */
    public String getResourceDomain() {
        return this.resourceDomain;
    }

    /**
     * @return resourceEntityId
     */
    public String getResourceEntityId() {
        return this.resourceEntityId;
    }

    /**
     * @return resourceEntityType
     */
    public String getResourceEntityType() {
        return this.resourceEntityType;
    }

    /**
     * @return resourceProps
     */
    public String getResourceProps() {
        return this.resourceProps;
    }

    /**
     * @return resourceTags
     */
    public String getResourceTags() {
        return this.resourceTags;
    }

    /**
     * @return severity
     */
    public String getSeverity() {
        return this.severity;
    }

    /**
     * @return startTime
     */
    public Long getStartTime() {
        return this.startTime;
    }

    /**
     * @return status
     */
    public Integer getStatus() {
        return this.status;
    }

    /**
     * @return textIndex
     */
    public String getTextIndex() {
        return this.textIndex;
    }

    /**
     * @return title
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<ListIncidentEventsRequest, Builder> {
        private String regionId; 
        private String arrayIndex; 
        private String dimension; 
        private Long endTime; 
        private String groupBy; 
        private String incidentUuid; 
        private String labels; 
        private Integer maxResults; 
        private String nextToken; 
        private String resourceDomain; 
        private String resourceEntityId; 
        private String resourceEntityType; 
        private String resourceProps; 
        private String resourceTags; 
        private String severity; 
        private Long startTime; 
        private Integer status; 
        private String textIndex; 
        private String title; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(ListIncidentEventsRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.arrayIndex = request.arrayIndex;
            this.dimension = request.dimension;
            this.endTime = request.endTime;
            this.groupBy = request.groupBy;
            this.incidentUuid = request.incidentUuid;
            this.labels = request.labels;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.resourceDomain = request.resourceDomain;
            this.resourceEntityId = request.resourceEntityId;
            this.resourceEntityType = request.resourceEntityType;
            this.resourceProps = request.resourceProps;
            this.resourceTags = request.resourceTags;
            this.severity = request.severity;
            this.startTime = request.startTime;
            this.status = request.status;
            this.textIndex = request.textIndex;
            this.title = request.title;
            this.workspace = request.workspace;
        } 

        /**
         * regionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("regionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The array index used for filtering.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder arrayIndex(String arrayIndex) {
            this.putQueryParameter("arrayIndex", arrayIndex);
            this.arrayIndex = arrayIndex;
            return this;
        }

        /**
         * <p>The dimension. Valid values: 1 (bill ID), 2 (order number), 3 (approval ticket), and 4 (invoice title).</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;API&quot;,&quot;ParentUid&quot;]</p>
         */
        public Builder dimension(String dimension) {
            this.putQueryParameter("dimension", dimension);
            this.dimension = dimension;
            return this;
        }

        /**
         * <p>The end time of the query time range, inclusive. Use a UNIX timestamp in milliseconds. The maximum time span between the start time and end time is 30 days.</p>
         * 
         * <strong>example:</strong>
         * <p>1782950400000</p>
         */
        public Builder endTime(Long endTime) {
            this.putQueryParameter("endTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The field path.</p>
         * 
         * <strong>example:</strong>
         * <p>Region&quot;</p>
         */
        public Builder groupBy(String groupBy) {
            this.putQueryParameter("groupBy", groupBy);
            this.groupBy = groupBy;
            return this;
        }

        /**
         * <p>The UUID of the associated incident used for filtering.</p>
         * 
         * <strong>example:</strong>
         * <p>a1b2c3d4-e5f6-7890-abcd-ef1234567890</p>
         */
        public Builder incidentUuid(String incidentUuid) {
            this.putQueryParameter("incidentUuid", incidentUuid);
            this.incidentUuid = incidentUuid;
            return this;
        }

        /**
         * <p>Filters resources by labels. The available labels are described as follows:</p>
         * <ul>
         * <li>metricCategory: the description of the metric category.</li>
         * <li>alertEnable: specifies whether to enable alerting.</li>
         * <li>alertUnit: the recommended alert unit.</li>
         * <li>unitFactor: the unit conversion factor.</li>
         * <li>minAlertPeriod: the minimum alert period.</li>
         * <li>productCategory: the product category.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;name&quot;:&quot;productCategory&quot;,&quot;value&quot;:&quot;enhanced_nat_gateway&quot;}]</p>
         */
        public Builder labels(String labels) {
            this.putQueryParameter("labels", labels);
            this.labels = labels;
            return this;
        }

        /**
         * <p>The maximum number of results to return. The maximum value is 200.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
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
         * <p>eyJjdXJzb3IiOjEwfQ==</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The resource domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs</p>
         */
        public Builder resourceDomain(String resourceDomain) {
            this.putQueryParameter("resourceDomain", resourceDomain);
            this.resourceDomain = resourceDomain;
            return this;
        }

        /**
         * <p>The resource entity ID.</p>
         * 
         * <strong>example:</strong>
         * <p>i-xxxxxxxxxxxx</p>
         */
        public Builder resourceEntityId(String resourceEntityId) {
            this.putQueryParameter("resourceEntityId", resourceEntityId);
            this.resourceEntityId = resourceEntityId;
            return this;
        }

        /**
         * <p>The resource entity type.</p>
         * 
         * <strong>example:</strong>
         * <p>instance</p>
         */
        public Builder resourceEntityType(String resourceEntityType) {
            this.putQueryParameter("resourceEntityType", resourceEntityType);
            this.resourceEntityType = resourceEntityType;
            return this;
        }

        /**
         * <p>The resource property conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder resourceProps(String resourceProps) {
            this.putQueryParameter("resourceProps", resourceProps);
            this.resourceProps = resourceProps;
            return this;
        }

        /**
         * <p>The resource tags.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;key&quot;:&quot;env&quot;,&quot;value&quot;:&quot;prod&quot;}]</p>
         */
        public Builder resourceTags(String resourceTags) {
            this.putQueryParameter("resourceTags", resourceTags);
            this.resourceTags = resourceTags;
            return this;
        }

        /**
         * <p>The severity level.</p>
         * 
         * <strong>example:</strong>
         * <p>P1</p>
         */
        public Builder severity(String severity) {
            this.putQueryParameter("severity", severity);
            this.severity = severity;
            return this;
        }

        /**
         * <p>The start time of the query time range, inclusive. Use a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1782864000000</p>
         */
        public Builder startTime(Long startTime) {
            this.putQueryParameter("startTime", startTime);
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>Filters events by status. Valid values: <code>1</code> (alert event), <code>2</code> (one-time event), and <code>100</code> (alert recovery event).</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder status(Integer status) {
            this.putQueryParameter("status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>The text index used for filtering.</p>
         * 
         * <strong>example:</strong>
         * <p>keyword</p>
         */
        public Builder textIndex(String textIndex) {
            this.putQueryParameter("textIndex", textIndex);
            this.textIndex = textIndex;
            return this;
        }

        /**
         * <p>The session title.</p>
         * 
         * <strong>example:</strong>
         * <p>testLive</p>
         */
        public Builder title(String title) {
            this.putQueryParameter("title", title);
            this.title = title;
            return this;
        }

        /**
         * <p>The workspace ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>workspace-test</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public ListIncidentEventsRequest build() {
            return new ListIncidentEventsRequest(this);
        } 

    } 

}
