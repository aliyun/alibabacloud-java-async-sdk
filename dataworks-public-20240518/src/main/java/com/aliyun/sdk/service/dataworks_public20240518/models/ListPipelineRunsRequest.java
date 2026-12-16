// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataworks_public20240518.models;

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
 * {@link ListPipelineRunsRequest} extends {@link RequestModel}
 *
 * <p>ListPipelineRunsRequest</p>
 */
public class ListPipelineRunsRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Creator")
    private String creator;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ModifyTimeFrom")
    @com.aliyun.core.annotation.Validation()
    private Long modifyTimeFrom;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ModifyTimeTo")
    @com.aliyun.core.annotation.Validation()
    private Long modifyTimeTo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ObjectId")
    private String objectId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    @com.aliyun.core.annotation.Validation(maximum = 2147483647, minimum = 1)
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(maximum = 100, minimum = 10)
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProjectId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long projectId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    private ListPipelineRunsRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.creator = builder.creator;
        this.modifyTimeFrom = builder.modifyTimeFrom;
        this.modifyTimeTo = builder.modifyTimeTo;
        this.objectId = builder.objectId;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.projectId = builder.projectId;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListPipelineRunsRequest create() {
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
     * @return creator
     */
    public String getCreator() {
        return this.creator;
    }

    /**
     * @return modifyTimeFrom
     */
    public Long getModifyTimeFrom() {
        return this.modifyTimeFrom;
    }

    /**
     * @return modifyTimeTo
     */
    public Long getModifyTimeTo() {
        return this.modifyTimeTo;
    }

    /**
     * @return objectId
     */
    public String getObjectId() {
        return this.objectId;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return projectId
     */
    public Long getProjectId() {
        return this.projectId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder extends Request.Builder<ListPipelineRunsRequest, Builder> {
        private String regionId; 
        private String creator; 
        private Long modifyTimeFrom; 
        private Long modifyTimeTo; 
        private String objectId; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private Long projectId; 
        private String status; 

        private Builder() {
            super();
        } 

        private Builder(ListPipelineRunsRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.creator = request.creator;
            this.modifyTimeFrom = request.modifyTimeFrom;
            this.modifyTimeTo = request.modifyTimeTo;
            this.objectId = request.objectId;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.projectId = request.projectId;
            this.status = request.status;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The creator of the deployment pipeline. This parameter is used as a filter condition.</p>
         * 
         * <strong>example:</strong>
         * <p>110755000425****</p>
         */
        public Builder creator(String creator) {
            this.putQueryParameter("Creator", creator);
            this.creator = creator;
            return this;
        }

        /**
         * <p>The lower bound of the last update time of the pipeline. The value is a UNIX timestamp in milliseconds and is inclusive. You can specify only the lower bound. If you do not specify this parameter, the lower bound is not limited. If you specify both this parameter and ModifyTimeTo, the value of this parameter must be less than or equal to the value of ModifyTimeTo. This parameter is used to filter the last update time of the pipeline and does not indicate the exact time of the production offline event.</p>
         * 
         * <strong>example:</strong>
         * <p>1793548800000</p>
         */
        public Builder modifyTimeFrom(Long modifyTimeFrom) {
            this.putQueryParameter("ModifyTimeFrom", modifyTimeFrom);
            this.modifyTimeFrom = modifyTimeFrom;
            return this;
        }

        /**
         * <p>The upper bound of the last update time of the pipeline. The value is a UNIX timestamp in milliseconds and is inclusive. You can specify only the upper bound. If you do not specify this parameter, the upper bound is not limited. If you specify both this parameter and ModifyTimeFrom, the value of this parameter must be greater than or equal to the value of ModifyTimeFrom. This parameter is used to filter the last update time of the pipeline and does not indicate the exact time of the production offline event.</p>
         * 
         * <strong>example:</strong>
         * <p>1793635200000</p>
         */
        public Builder modifyTimeTo(Long modifyTimeTo) {
            this.putQueryParameter("ModifyTimeTo", modifyTimeTo);
            this.modifyTimeTo = modifyTimeTo;
            return this;
        }

        /**
         * <p>The ID of the deployment object.</p>
         * 
         * <strong>example:</strong>
         * <p>860438872620113XXXX</p>
         */
        public Builder objectId(String objectId) {
            this.putQueryParameter("ObjectId", objectId);
            this.objectId = objectId;
            return this;
        }

        /**
         * <p>The page number. Pages start from 1. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page. Default value: 10. Maximum value: 100.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The ID of the DataWorks workspace. You can log on to the <a href="https://workbench.data.aliyun.com/console">DataWorks console</a> and go to the Workspace Management page to obtain the ID.</p>
         * <p>This parameter specifies the DataWorks workspace in which you invoke the current API.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        public Builder projectId(Long projectId) {
            this.putQueryParameter("ProjectId", projectId);
            this.projectId = projectId;
            return this;
        }

        /**
         * <p>The current status of the deployment pipeline. This parameter is used as a filter condition.</p>
         * <p>Valid values:</p>
         * <ul>
         * <li>Init: The pipeline is initialized.</li>
         * <li>Running: The pipeline is running.</li>
         * <li>Success: The pipeline succeeded.</li>
         * <li>Fail: The pipeline failed.</li>
         * <li>Termination: The pipeline is terminated.</li>
         * <li>Cancel: The pipeline is canceled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        @Override
        public ListPipelineRunsRequest build() {
            return new ListPipelineRunsRequest(this);
        } 

    } 

}
