// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link ListTopJobInfoRequest} extends {@link RequestModel}
 *
 * <p>ListTopJobInfoRequest</p>
 */
public class ListTopJobInfoRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("metric")
    @com.aliyun.core.annotation.Validation(required = true)
    private String metric;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("endTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("jobInfoType")
    private String jobInfoType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("projectList")
    private java.util.List<String> projectList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("quotaNicknameList")
    private java.util.List<String> quotaNicknameList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("region")
    private String region;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("startTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long startTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("topN")
    private Integer topN;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("type")
    private String type;

    private ListTopJobInfoRequest(Builder builder) {
        super(builder);
        this.metric = builder.metric;
        this.endTime = builder.endTime;
        this.jobInfoType = builder.jobInfoType;
        this.projectList = builder.projectList;
        this.quotaNicknameList = builder.quotaNicknameList;
        this.region = builder.region;
        this.startTime = builder.startTime;
        this.tenantId = builder.tenantId;
        this.topN = builder.topN;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListTopJobInfoRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return metric
     */
    public String getMetric() {
        return this.metric;
    }

    /**
     * @return endTime
     */
    public Long getEndTime() {
        return this.endTime;
    }

    /**
     * @return jobInfoType
     */
    public String getJobInfoType() {
        return this.jobInfoType;
    }

    /**
     * @return projectList
     */
    public java.util.List<String> getProjectList() {
        return this.projectList;
    }

    /**
     * @return quotaNicknameList
     */
    public java.util.List<String> getQuotaNicknameList() {
        return this.quotaNicknameList;
    }

    /**
     * @return region
     */
    public String getRegion() {
        return this.region;
    }

    /**
     * @return startTime
     */
    public Long getStartTime() {
        return this.startTime;
    }

    /**
     * @return tenantId
     */
    public String getTenantId() {
        return this.tenantId;
    }

    /**
     * @return topN
     */
    public Integer getTopN() {
        return this.topN;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder extends Request.Builder<ListTopJobInfoRequest, Builder> {
        private String metric; 
        private Long endTime; 
        private String jobInfoType; 
        private java.util.List<String> projectList; 
        private java.util.List<String> quotaNicknameList; 
        private String region; 
        private Long startTime; 
        private String tenantId; 
        private Integer topN; 
        private String type; 

        private Builder() {
            super();
        } 

        private Builder(ListTopJobInfoRequest request) {
            super(request);
            this.metric = request.metric;
            this.endTime = request.endTime;
            this.jobInfoType = request.jobInfoType;
            this.projectList = request.projectList;
            this.quotaNicknameList = request.quotaNicknameList;
            this.region = request.region;
            this.startTime = request.startTime;
            this.tenantId = request.tenantId;
            this.topN = request.topN;
            this.type = request.type;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder metric(String metric) {
            this.putPathParameter("metric", metric);
            this.metric = metric;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder endTime(Long endTime) {
            this.putQueryParameter("endTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * jobInfoType.
         */
        public Builder jobInfoType(String jobInfoType) {
            this.putQueryParameter("jobInfoType", jobInfoType);
            this.jobInfoType = jobInfoType;
            return this;
        }

        /**
         * projectList.
         */
        public Builder projectList(java.util.List<String> projectList) {
            String projectListShrink = shrink(projectList, "projectList", "simple");
            this.putQueryParameter("projectList", projectListShrink);
            this.projectList = projectList;
            return this;
        }

        /**
         * quotaNicknameList.
         */
        public Builder quotaNicknameList(java.util.List<String> quotaNicknameList) {
            String quotaNicknameListShrink = shrink(quotaNicknameList, "quotaNicknameList", "simple");
            this.putQueryParameter("quotaNicknameList", quotaNicknameListShrink);
            this.quotaNicknameList = quotaNicknameList;
            return this;
        }

        /**
         * region.
         */
        public Builder region(String region) {
            this.putQueryParameter("region", region);
            this.region = region;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder startTime(Long startTime) {
            this.putQueryParameter("startTime", startTime);
            this.startTime = startTime;
            return this;
        }

        /**
         * tenantId.
         */
        public Builder tenantId(String tenantId) {
            this.putQueryParameter("tenantId", tenantId);
            this.tenantId = tenantId;
            return this;
        }

        /**
         * topN.
         */
        public Builder topN(Integer topN) {
            this.putQueryParameter("topN", topN);
            this.topN = topN;
            return this;
        }

        /**
         * type.
         */
        public Builder type(String type) {
            this.putQueryParameter("type", type);
            this.type = type;
            return this;
        }

        @Override
        public ListTopJobInfoRequest build() {
            return new ListTopJobInfoRequest(this);
        } 

    } 

}
