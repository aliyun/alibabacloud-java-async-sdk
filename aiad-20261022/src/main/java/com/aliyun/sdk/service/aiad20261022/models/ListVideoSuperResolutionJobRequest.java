// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aiad20261022.models;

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
 * {@link ListVideoSuperResolutionJobRequest} extends {@link RequestModel}
 *
 * <p>ListVideoSuperResolutionJobRequest</p>
 */
public class ListVideoSuperResolutionJobRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(maximum = 100, minimum = 1)
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    @com.aliyun.core.annotation.Validation(maxLength = 32)
    private String status;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TeamId")
    private String teamId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("YikeLang")
    private String yikeLang;

    private ListVideoSuperResolutionJobRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.status = builder.status;
        this.teamId = builder.teamId;
        this.yikeLang = builder.yikeLang;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListVideoSuperResolutionJobRequest create() {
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
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return teamId
     */
    public String getTeamId() {
        return this.teamId;
    }

    /**
     * @return yikeLang
     */
    public String getYikeLang() {
        return this.yikeLang;
    }

    public static final class Builder extends Request.Builder<ListVideoSuperResolutionJobRequest, Builder> {
        private String regionId; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String status; 
        private String teamId; 
        private String yikeLang; 

        private Builder() {
            super();
        } 

        private Builder(ListVideoSuperResolutionJobRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.status = request.status;
            this.teamId = request.teamId;
            this.yikeLang = request.yikeLang;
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
         * <p>The page number. Pages start from 1. Default value: 1. Do not set this parameter to null. The pagination offset, which is calculated by using the formula (PageNumber - 1) × PageSize, cannot exceed 2147483647.</p>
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
         * <p>The number of jobs to return on each page. Valid values: 1 to 100. Default value: 20. Do not set this parameter to null.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The status of the jobs to query. Valid values: CREATED, EXECUTING, FINISHED, and FAILED. You can specify only one status at a time. The value is case-insensitive and leading or trailing spaces are ignored. If this parameter is omitted or an empty string is passed, jobs in all statuses are queried. The value can be up to 32 characters in length and cannot contain control characters.</p>
         * 
         * <strong>example:</strong>
         * <p>FINISHED</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>The ID of the team to which the query scope belongs. Only teams under the current account are supported. If this parameter is omitted, the default team is used.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456_default</p>
         */
        public Builder teamId(String teamId) {
            this.putQueryParameter("TeamId", teamId);
            this.teamId = teamId;
            return this;
        }

        /**
         * <p>The optional language for displaying error messages, such as zh-CN and en-US. This parameter only affects the displayed text and does not change the error code or job status.</p>
         * 
         * <strong>example:</strong>
         * <p>zh-CN</p>
         */
        public Builder yikeLang(String yikeLang) {
            this.putQueryParameter("YikeLang", yikeLang);
            this.yikeLang = yikeLang;
            return this;
        }

        @Override
        public ListVideoSuperResolutionJobRequest build() {
            return new ListVideoSuperResolutionJobRequest(this);
        } 

    } 

}
