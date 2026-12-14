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
 * {@link ListIncidentsRequest} extends {@link RequestModel}
 *
 * <p>ListIncidentsRequest</p>
 */
public class ListIncidentsRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("arrayIndex")
    private String arrayIndex;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("endTime")
    private Long endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("operator")
    private String operator;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("owner")
    private String owner;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("participant")
    private String participant;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("planId")
    private String planId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("relatedIncidentUuid")
    private String relatedIncidentUuid;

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
    @com.aliyun.core.annotation.NameInMap("rootCauseCategory")
    private String rootCauseCategory;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("severity")
    private String severity;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("solution")
    private String solution;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("startTime")
    private Long startTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("state")
    private String state;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tags")
    private String tags;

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

    private ListIncidentsRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.arrayIndex = builder.arrayIndex;
        this.endTime = builder.endTime;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.operator = builder.operator;
        this.owner = builder.owner;
        this.participant = builder.participant;
        this.planId = builder.planId;
        this.relatedIncidentUuid = builder.relatedIncidentUuid;
        this.resourceDomain = builder.resourceDomain;
        this.resourceEntityId = builder.resourceEntityId;
        this.resourceEntityType = builder.resourceEntityType;
        this.resourceProps = builder.resourceProps;
        this.resourceTags = builder.resourceTags;
        this.rootCauseCategory = builder.rootCauseCategory;
        this.severity = builder.severity;
        this.solution = builder.solution;
        this.startTime = builder.startTime;
        this.state = builder.state;
        this.tags = builder.tags;
        this.textIndex = builder.textIndex;
        this.title = builder.title;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListIncidentsRequest create() {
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
     * @return endTime
     */
    public Long getEndTime() {
        return this.endTime;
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
     * @return operator
     */
    public String getOperator() {
        return this.operator;
    }

    /**
     * @return owner
     */
    public String getOwner() {
        return this.owner;
    }

    /**
     * @return participant
     */
    public String getParticipant() {
        return this.participant;
    }

    /**
     * @return planId
     */
    public String getPlanId() {
        return this.planId;
    }

    /**
     * @return relatedIncidentUuid
     */
    public String getRelatedIncidentUuid() {
        return this.relatedIncidentUuid;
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
     * @return rootCauseCategory
     */
    public String getRootCauseCategory() {
        return this.rootCauseCategory;
    }

    /**
     * @return severity
     */
    public String getSeverity() {
        return this.severity;
    }

    /**
     * @return solution
     */
    public String getSolution() {
        return this.solution;
    }

    /**
     * @return startTime
     */
    public Long getStartTime() {
        return this.startTime;
    }

    /**
     * @return state
     */
    public String getState() {
        return this.state;
    }

    /**
     * @return tags
     */
    public String getTags() {
        return this.tags;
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

    public static final class Builder extends Request.Builder<ListIncidentsRequest, Builder> {
        private String regionId; 
        private String arrayIndex; 
        private Long endTime; 
        private Integer maxResults; 
        private String nextToken; 
        private String operator; 
        private String owner; 
        private String participant; 
        private String planId; 
        private String relatedIncidentUuid; 
        private String resourceDomain; 
        private String resourceEntityId; 
        private String resourceEntityType; 
        private String resourceProps; 
        private String resourceTags; 
        private String rootCauseCategory; 
        private String severity; 
        private String solution; 
        private Long startTime; 
        private String state; 
        private String tags; 
        private String textIndex; 
        private String title; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(ListIncidentsRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.arrayIndex = request.arrayIndex;
            this.endTime = request.endTime;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.operator = request.operator;
            this.owner = request.owner;
            this.participant = request.participant;
            this.planId = request.planId;
            this.relatedIncidentUuid = request.relatedIncidentUuid;
            this.resourceDomain = request.resourceDomain;
            this.resourceEntityId = request.resourceEntityId;
            this.resourceEntityType = request.resourceEntityType;
            this.resourceProps = request.resourceProps;
            this.resourceTags = request.resourceTags;
            this.rootCauseCategory = request.rootCauseCategory;
            this.severity = request.severity;
            this.solution = request.solution;
            this.startTime = request.startTime;
            this.state = request.state;
            this.tags = request.tags;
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
         * <p>The array node index.</p>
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
         * <p>The effective end time.</p>
         * 
         * <strong>example:</strong>
         * <p>1762949372000</p>
         */
        public Builder endTime(Long endTime) {
            this.putQueryParameter("endTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The maximum number of results to return for the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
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
         * <p>aW5jaWRlbnQtbmV4dC1wYWdlLTI=</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The comparison operator that determines how to match tag values.</p>
         * 
         * <strong>example:</strong>
         * <p>lessThan</p>
         */
        public Builder operator(String operator) {
            this.putQueryParameter("operator", operator);
            this.operator = operator;
            return this;
        }

        /**
         * <p>The memory owner.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder owner(String owner) {
            this.putQueryParameter("owner", owner);
            this.owner = owner;
            return this;
        }

        /**
         * <p>The account ID of the participant.</p>
         * 
         * <strong>example:</strong>
         * <p>user-contact-001</p>
         */
        public Builder participant(String participant) {
            this.putQueryParameter("participant", participant);
            this.participant = participant;
            return this;
        }

        /**
         * <p>The backup plan ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1300000107</p>
         */
        public Builder planId(String planId) {
            this.putQueryParameter("planId", planId);
            this.planId = planId;
            return this;
        }

        /**
         * <p>The UUID of the associated incident.</p>
         * 
         * <strong>example:</strong>
         * <p>The UUID of the target incident to disassociate.</p>
         */
        public Builder relatedIncidentUuid(String relatedIncidentUuid) {
            this.putQueryParameter("relatedIncidentUuid", relatedIncidentUuid);
            this.relatedIncidentUuid = relatedIncidentUuid;
            return this;
        }

        /**
         * <p>The resource product, such as ECS.</p>
         * 
         * <strong>example:</strong>
         * <p>ECS</p>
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
         * <p>i-bp1234567890abcdef</p>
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
         * <p>ACS::ECS::Instance</p>
         */
        public Builder resourceEntityType(String resourceEntityType) {
            this.putQueryParameter("resourceEntityType", resourceEntityType);
            this.resourceEntityType = resourceEntityType;
            return this;
        }

        /**
         * <p>The list of resource properties.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;resourceDomain&quot;:&quot;ECS&quot;}]</p>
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
         * <p>The root cause category.</p>
         * 
         * <strong>example:</strong>
         * <p>CONFIGURATION_ERROR</p>
         */
        public Builder rootCauseCategory(String rootCauseCategory) {
            this.putQueryParameter("rootCauseCategory", rootCauseCategory);
            this.rootCauseCategory = rootCauseCategory;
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
         * <p>The solution description.</p>
         * 
         * <strong>example:</strong>
         * <p>Normal operation is restored after restarting the service</p>
         */
        public Builder solution(String solution) {
            this.putQueryParameter("solution", solution);
            this.solution = solution;
            return this;
        }

        /**
         * <p>The effective start time.</p>
         * 
         * <strong>example:</strong>
         * <p>1764296003000</p>
         */
        public Builder startTime(Long startTime) {
            this.putQueryParameter("startTime", startTime);
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The collector state.</p>
         * 
         * <strong>example:</strong>
         * <p>triggered</p>
         */
        public Builder state(String state) {
            this.putQueryParameter("state", state);
            this.state = state;
            return this;
        }

        /**
         * <p>The tag array.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;key&quot;:&quot;biz_line&quot;,&quot;value&quot;:&quot;02 Cloud Payment Gateway&quot;}]</p>
         */
        public Builder tags(String tags) {
            this.putQueryParameter("tags", tags);
            this.tags = tags;
            return this;
        }

        /**
         * <p>The text node index.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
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
         * <p>The workspace name.</p>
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
        public ListIncidentsRequest build() {
            return new ListIncidentsRequest(this);
        } 

    } 

}
