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
 * {@link ListIncidentTimelinesRequest} extends {@link RequestModel}
 *
 * <p>ListIncidentTimelinesRequest</p>
 */
public class ListIncidentTimelinesRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("changeType")
    private String changeType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("endTime")
    private Long endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("incidentUuid")
    private String incidentUuid;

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
    @com.aliyun.core.annotation.NameInMap("startTime")
    private Long startTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("title")
    private String title;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("type")
    private String type;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    private ListIncidentTimelinesRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.changeType = builder.changeType;
        this.endTime = builder.endTime;
        this.incidentUuid = builder.incidentUuid;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.operator = builder.operator;
        this.startTime = builder.startTime;
        this.title = builder.title;
        this.type = builder.type;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListIncidentTimelinesRequest create() {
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
     * @return changeType
     */
    public String getChangeType() {
        return this.changeType;
    }

    /**
     * @return endTime
     */
    public Long getEndTime() {
        return this.endTime;
    }

    /**
     * @return incidentUuid
     */
    public String getIncidentUuid() {
        return this.incidentUuid;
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
     * @return startTime
     */
    public Long getStartTime() {
        return this.startTime;
    }

    /**
     * @return title
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<ListIncidentTimelinesRequest, Builder> {
        private String regionId; 
        private String changeType; 
        private Long endTime; 
        private String incidentUuid; 
        private Integer maxResults; 
        private String nextToken; 
        private String operator; 
        private Long startTime; 
        private String title; 
        private String type; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(ListIncidentTimelinesRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.changeType = request.changeType;
            this.endTime = request.endTime;
            this.incidentUuid = request.incidentUuid;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.operator = request.operator;
            this.startTime = request.startTime;
            this.title = request.title;
            this.type = request.type;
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
         * <p>Filters the timeline by the change type. Valid values:</p>
         * <ul>
         * <li>IncidentCreation: Creates an incident.</li>
         * <li>EventAssociation: Associates an event.</li>
         * <li>IncidentAcknowledgement: Acknowledges an incident.</li>
         * <li>IncidentResolution: Resolves an incident.</li>
         * <li>IncidentEscalation: Escalates an incident.</li>
         * <li>NotificationSuppression: Suppresses notifications.</li>
         * <li>IncidentReassignment: Reassigns the handler of an incident.</li>
         * <li>NoteCreation: Adds a note.</li>
         * <li>SeverityChange: Changes the severity level.</li>
         * <li>IncidentReopen: Reopens an incident.</li>
         * <li>IncidentClosure: Closes an incident.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>NotificationSuppression</p>
         */
        public Builder changeType(String changeType) {
            this.putQueryParameter("changeType", changeType);
            this.changeType = changeType;
            return this;
        }

        /**
         * <p>The end time of the query time range. The time is a UNIX timestamp in milliseconds and is inclusive. If you omit this parameter, the current server time is used. The maximum query time span is 30 days.</p>
         * 
         * <strong>example:</strong>
         * <p>1784628693000</p>
         */
        public Builder endTime(Long endTime) {
            this.putQueryParameter("endTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The unique UUID of the incident.</p>
         * 
         * <strong>example:</strong>
         * <p>incident-uuid-001</p>
         */
        public Builder incidentUuid(String incidentUuid) {
            this.putQueryParameter("incidentUuid", incidentUuid);
            this.incidentUuid = incidentUuid;
            return this;
        }

        /**
         * <p>The maximum number of results to return.</p>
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
         * <p>The pagination token. You can omit this parameter when you query the first page. To query the next page, pass the nextToken value from the previous response.</p>
         * 
         * <strong>example:</strong>
         * <p>dGltZWxpbmUtcGFnZS1leGFtcGxl</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>Filters the timeline by the contact ID of the operator.</p>
         * 
         * <strong>example:</strong>
         * <p>contact-123</p>
         */
        public Builder operator(String operator) {
            this.putQueryParameter("operator", operator);
            this.operator = operator;
            return this;
        }

        /**
         * <p>The start time of the query time range. The time is a UNIX timestamp in milliseconds and is inclusive. If you omit this parameter, the start time is 30 days before the end time.</p>
         * 
         * <strong>example:</strong>
         * <p>1784625093000</p>
         */
        public Builder startTime(Long startTime) {
            this.putQueryParameter("startTime", startTime);
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>Filters the timeline by the title of the record. Specify the text included in the title.</p>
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
         * <p>Filters the timeline by the operation source. A value of sys indicates a system operation, and a value of user indicates a user operation.</p>
         * 
         * <strong>example:</strong>
         * <p>sys</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("type", type);
            this.type = type;
            return this;
        }

        /**
         * <p>The workspace ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>default-cms-xxxx-cn-hangzhou</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public ListIncidentTimelinesRequest build() {
            return new ListIncidentTimelinesRequest(this);
        } 

    } 

}
