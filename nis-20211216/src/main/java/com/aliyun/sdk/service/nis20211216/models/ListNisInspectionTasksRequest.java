// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.nis20211216.models;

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
 * {@link ListNisInspectionTasksRequest} extends {@link RequestModel}
 *
 * <p>ListNisInspectionTasksRequest</p>
 */
public class ListNisInspectionTasksRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InspectionName")
    @com.aliyun.core.annotation.Validation(maxLength = 128, minLength = 1)
    private String inspectionName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InspectionProject")
    @com.aliyun.core.annotation.Validation(maxLength = 64, minLength = 1)
    private String inspectionProject;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InspectionTaskId")
    @com.aliyun.core.annotation.Validation(maxLength = 128, minLength = 1)
    private String inspectionTaskId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    @com.aliyun.core.annotation.Validation(maximum = 100, minimum = 1)
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    @com.aliyun.core.annotation.Validation(maxLength = 50, minLength = 1)
    private String status;

    private ListNisInspectionTasksRequest(Builder builder) {
        super(builder);
        this.inspectionName = builder.inspectionName;
        this.inspectionProject = builder.inspectionProject;
        this.inspectionTaskId = builder.inspectionTaskId;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListNisInspectionTasksRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return inspectionName
     */
    public String getInspectionName() {
        return this.inspectionName;
    }

    /**
     * @return inspectionProject
     */
    public String getInspectionProject() {
        return this.inspectionProject;
    }

    /**
     * @return inspectionTaskId
     */
    public String getInspectionTaskId() {
        return this.inspectionTaskId;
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
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder extends Request.Builder<ListNisInspectionTasksRequest, Builder> {
        private String inspectionName; 
        private String inspectionProject; 
        private String inspectionTaskId; 
        private Integer maxResults; 
        private String nextToken; 
        private String status; 

        private Builder() {
            super();
        } 

        private Builder(ListNisInspectionTasksRequest request) {
            super(request);
            this.inspectionName = request.inspectionName;
            this.inspectionProject = request.inspectionProject;
            this.inspectionTaskId = request.inspectionTaskId;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.status = request.status;
        } 

        /**
         * <p>The name of the inspection task.</p>
         * 
         * <strong>example:</strong>
         * <p>NIS inspection</p>
         */
        public Builder inspectionName(String inspectionName) {
            this.putQueryParameter("InspectionName", inspectionName);
            this.inspectionName = inspectionName;
            return this;
        }

        /**
         * <p>The category of the inspection plan used by the inspection task. Valid values: basic and customized.</p>
         * 
         * <strong>example:</strong>
         * <p>basic</p>
         */
        public Builder inspectionProject(String inspectionProject) {
            this.putQueryParameter("InspectionProject", inspectionProject);
            this.inspectionProject = inspectionProject;
            return this;
        }

        /**
         * <p>The ID of the inspection task.</p>
         * 
         * <strong>example:</strong>
         * <p>ni-8svm******hzr7fh79</p>
         */
        public Builder inspectionTaskId(String inspectionTaskId) {
            this.putQueryParameter("InspectionTaskId", inspectionTaskId);
            this.inspectionTaskId = inspectionTaskId;
            return this;
        }

        /**
         * <p>The number of entries per page. Valid values: 1 to 100. Default value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("MaxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The query token. The value is the NextToken value returned by the previous API call.</p>
         * 
         * <strong>example:</strong>
         * <p>hKrS+MVXkuOgztXnvdml1/R9jhHkiH8eW3CfaOYU0CEL7yiT0zae6J8v1zYNg+d1</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The running status of the task. Valid values:</p>
         * <ul>
         * <li><p>Creating: The task is being created.</p>
         * </li>
         * <li><p>Active: The task is enabled.</p>
         * </li>
         * <li><p>Running: The task is running.</p>
         * </li>
         * <li><p>Inactive: The task is disabled.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Active</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        @Override
        public ListNisInspectionTasksRequest build() {
            return new ListNisInspectionTasksRequest(this);
        } 

    } 

}
